package com.dynatrace.android.agent;

import androidx.constraintlayout.widget.R$styleable;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.dynatrace.agent.RumEventDispatcher;
import com.dynatrace.agent.events.error.ErrorEvent;
import com.dynatrace.android.agent.GuardedEventDispatcher;
import com.dynatrace.android.agent.conf.AgentMode;
import com.dynatrace.android.agent.conf.Configuration;
import com.dynatrace.android.agent.conf.PrivacyRules;
import com.dynatrace.android.agent.crash.JavaStacktraceProcessor;
import com.dynatrace.android.agent.crash.PlatformType;
import com.dynatrace.android.agent.crash.StacktraceData;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.mixed.SessionInformationGenerator;
import com.dynatrace.android.agent.util.Utility;
import java.net.HttpURLConnection;
import java.util.Iterator;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class DTXActionImpl extends CustomSegment implements DTXAction {
    private static final String LOGTAG = Global.LOG_PREFIX + "DTXActionImpl";
    private static ConcurrentHashMap orphanEvents = new ConcurrentHashMap();
    protected Vector childEventVector;
    protected int endActionSequenceNum;
    protected boolean forwardToGrail;
    int numberOfParentActions;

    protected void notifyChildAdded(CustomSegment customSegment) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public DTXActionImpl(String str, EventType eventType, long j, Session session, int i, boolean z, DTXActionImpl dTXActionImpl) {
        super(str, 5, eventType, j, session, i, z);
        this.endActionSequenceNum = -1;
        this.childEventVector = new Vector();
        this.numberOfParentActions = 0;
        this.parentAction = dTXActionImpl;
        if (dTXActionImpl == null) {
            this.rootAction = this;
        } else {
            this.rootAction = dTXActionImpl.rootAction;
        }
        this.forwardToGrail = z;
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, "New action " + str);
        }
        if (nameMissing()) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, "The action name is null or empty hence this action will be deactivated");
            }
            disable();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static DTXAction createAction(String str, DTXAction dTXAction) {
        Session determineActiveSession;
        int i;
        long j;
        DTXActionImpl dTXActionImpl = dTXAction instanceof DTXActionImpl ? (DTXActionImpl) dTXAction : null;
        if (dTXActionImpl != null) {
            long tagId = dTXActionImpl.getTagId();
            determineActiveSession = dTXActionImpl.session;
            i = dTXActionImpl.serverId;
            j = tagId;
        } else {
            determineActiveSession = Session.determineActiveSession(false);
            i = AdkSettings.getInstance().serverId;
            j = 0;
        }
        Session session = determineActiveSession;
        int i2 = i;
        DTXActionImpl dTXActionImpl2 = new DTXActionImpl(str, EventType.ACTION_MANUAL, j, session, i2, true, dTXActionImpl);
        if (dTXActionImpl != null && dTXActionImpl.isFinished()) {
            dTXActionImpl2.disable();
        }
        if (j != 0) {
            int i3 = dTXActionImpl.numberOfParentActions + 1;
            dTXActionImpl2.numberOfParentActions = i3;
            if (i3 >= 10) {
                if (Global.DEBUG) {
                    Utility.zlogW(LOGTAG, String.format("Maximum depth of actions reached (10). Discarding creation of '%s'", dTXActionImpl2.getName()));
                }
                return dTXActionImpl2;
            }
            if (dTXActionImpl2.isLimitNumberOfAllowedUserEventsExceed()) {
                int incrementAndGetDroppedEvents = dTXActionImpl2.incrementAndGetDroppedEvents();
                if (Global.DEBUG) {
                    Utility.zlogD(LOGTAG, "Limit of actions is reached for user actions, dropped events: " + incrementAndGetDroppedEvents);
                }
                dTXActionImpl2.disable();
                return dTXActionImpl2;
            }
            dTXActionImpl.addChildEvent(dTXActionImpl2);
        }
        ActionThreadLocal.addAction(dTXActionImpl2);
        Core.addEvent(str, 1, j, dTXActionImpl2, session, i2, new String[0]);
        return dTXActionImpl2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void addOrphanEvent(CustomSegment customSegment) {
        Configuration configuration = AdkSettings.getInstance().getConfiguration();
        if (configuration == null || configuration.mode != AgentMode.SAAS) {
            Vector vector = (Vector) orphanEvents.get(Long.valueOf(Utility.getCurrentThreadId()));
            if (vector == null) {
                vector = new Vector();
                orphanEvents.put(Long.valueOf(Utility.getCurrentThreadId()), vector);
            }
            vector.add(customSegment);
        }
    }

    static Vector getOrphanEvents() {
        Configuration configuration = AdkSettings.getInstance().getConfiguration();
        if (configuration == null || configuration.mode != AgentMode.SAAS) {
            return (Vector) orphanEvents.remove(Long.valueOf(Utility.getCurrentThreadId()));
        }
        return null;
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public void leaveAction() {
        leaveAction(true);
        sendSfmForDroppedEventsIfNeeded();
    }

    public void discardAction() {
        leaveAction(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void leaveAction(boolean z) {
        DTXActionImpl dTXActionImpl;
        if (isFinalized()) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, String.format("Action %s is already closed", getName()));
                return;
            }
            return;
        }
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("Action %s closing ... saving=%b", getName(), Boolean.valueOf(z)));
        }
        ActionThreadLocal.removeAction(this);
        boolean preconditions = getPreconditions();
        if (preconditions) {
            this.mEventEndTime = this.session.getRunningTime();
            adoptOrphans();
            leaveInnerActions(z);
            this.endActionSequenceNum = Utility.getEventSeqNum();
            if (z) {
                dTXActionImpl = this;
                Core.addEvent(getName(), 2, getParentTagId(), dTXActionImpl, this.session, this.serverId, new String[0]);
            } else {
                dTXActionImpl = this;
                dTXActionImpl.updateEndTime();
                Core.removeFromCalloutTable(dTXActionImpl);
            }
        } else {
            dTXActionImpl = this;
            dTXActionImpl.leaveInnerActions(false);
            dTXActionImpl.updateEndTime();
            Core.removeFromCalloutTable(dTXActionImpl);
        }
        CustomSegment customSegment = dTXActionImpl.parentAction;
        if (customSegment != null && (customSegment instanceof DTXAutoAction)) {
            ((DTXAutoAction) customSegment).onLeaveAction(dTXActionImpl);
        }
        if (Global.DEBUG) {
            String str = LOGTAG;
            Utility.zlogD(str, String.format("Action %s closed: shouldSave=%b rc=%b", dTXActionImpl.getName(), Boolean.valueOf(z), Boolean.valueOf(preconditions)));
            if (preconditions) {
                return;
            }
            Utility.zlogW(str, String.format("Discard %s tagId=%d capture state=%b", dTXActionImpl.getName(), Long.valueOf(dTXActionImpl.getTagId()), Boolean.valueOf(preconditions)));
        }
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final void reportEvent(String str) {
        addChildEvent(str, 4, new String[0]);
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final void reportValue(String str, int i) {
        addChildEvent(str, 6, String.valueOf(i));
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final void reportValue(String str, long j) {
        addChildEvent(str, 6, String.valueOf(j));
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final void reportValue(String str, double d) {
        addChildEvent(str, 7, String.valueOf(d));
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final void reportValue(String str, String str2) {
        addChildEvent(str, 8, str2);
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final void reportError(final String str, final int i) {
        Utility.devLog("dtxEventGeneration", "reportError within action context, errorName: " + str + ", errorCode: " + i);
        if (str != null && getPreconditions()) {
            Core.GUARDED_EVENT_DISPATCHER.executeWithVerification(this.session, new GuardedEventDispatcher.GuardedOperation() { // from class: com.dynatrace.android.agent.DTXActionImpl$$ExternalSyntheticLambda0
                @Override // com.dynatrace.android.agent.GuardedEventDispatcher.GuardedOperation
                public final void execute(RumEventDispatcher rumEventDispatcher) {
                    DTXActionImpl.m184$r8$lambda$rGCMKuSC2QCfa6WtTwvj7fV34s(DTXActionImpl.this, str, i, rumEventDispatcher);
                }
            });
            addChildEvent(str, 9, String.valueOf(i));
        }
    }

    /* renamed from: $r8$lambda$r-GCMKuSC2QCfa6WtTwvj7fV34s, reason: not valid java name */
    public static /* synthetic */ void m184$r8$lambda$rGCMKuSC2QCfa6WtTwvj7fV34s(DTXActionImpl dTXActionImpl, String str, int i, RumEventDispatcher rumEventDispatcher) {
        PrivacyRules privacyRules = dTXActionImpl.session.getPrivacyRules();
        EventType eventType = EventType.EVENT_API;
        if (privacyRules.shouldCollectEvent(eventType)) {
            JSONObject generateErrorEvent = ErrorEvent.generateErrorEvent(str, i, true);
            if (generateErrorEvent != null) {
                rumEventDispatcher.dispatchEvent(generateErrorEvent, TimeLineProvider.getSystemTime(), 0L, SessionInformationGenerator.generate(dTXActionImpl.session), true);
                return;
            }
            return;
        }
        Utility.devLog("dtxEventGeneration", "action reportError eventType shouldn't be collected, because of data collection level: " + eventType);
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final void reportError(final String str, final Throwable th) {
        StacktraceData process;
        Utility.devLog("dtxEventGeneration", "reportError within action context, errorName: " + str + ", throwable: " + th);
        if (str != null && getPreconditions()) {
            if (th != null) {
                Core.GUARDED_EVENT_DISPATCHER.executeWithVerification(this.session, new GuardedEventDispatcher.GuardedOperation() { // from class: com.dynatrace.android.agent.DTXActionImpl$$ExternalSyntheticLambda1
                    @Override // com.dynatrace.android.agent.GuardedEventDispatcher.GuardedOperation
                    public final void execute(RumEventDispatcher rumEventDispatcher) {
                        DTXActionImpl.$r8$lambda$nu3oUSR04wVQMUu0ml9wR880TCk(DTXActionImpl.this, th, str, rumEventDispatcher);
                    }
                });
            }
            int i = AdkSettings.getInstance().getConfiguration().mode == AgentMode.APP_MON ? 10 : Integer.MAX_VALUE;
            if (th == null) {
                process = new StacktraceData(null, null, null, PlatformType.JAVA);
            } else {
                process = new JavaStacktraceProcessor(th, i).process();
            }
            addChildEvent(str, 10, process.getName(), process.getReason(), process.getStacktrace(), process.getType().getProtocolValue());
        }
    }

    public static /* synthetic */ void $r8$lambda$nu3oUSR04wVQMUu0ml9wR880TCk(DTXActionImpl dTXActionImpl, Throwable th, String str, RumEventDispatcher rumEventDispatcher) {
        PrivacyRules privacyRules = dTXActionImpl.session.getPrivacyRules();
        EventType eventType = EventType.EVENT_API;
        if (privacyRules.shouldCollectEvent(eventType)) {
            JSONObject errorExceptionEvent = ErrorEvent.errorExceptionEvent(th, str, true);
            if (errorExceptionEvent != null) {
                rumEventDispatcher.dispatchEvent(errorExceptionEvent, TimeLineProvider.getSystemTime(), 0L, SessionInformationGenerator.generate(dTXActionImpl.session), true);
                return;
            }
            return;
        }
        Utility.devLog("dtxEventGeneration", "action reportError eventType shouldn't be collected, because of data collection level: " + eventType);
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final boolean isFinished() {
        return isFinalized();
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final void cancel() {
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, "Action '" + getName() + "' was canceled by the developer");
        }
        discardAction();
    }

    void reportError(PlatformType platformType, String str, String str2, String str3, String str4) {
        if (platformType == null || str == null) {
            return;
        }
        addChildEvent(str, 20, Utility.truncateString(str2, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION), Utility.truncateString(str3, 1000), Utility.truncateString(str4, 128000), platformType.getProtocolValue());
    }

    @Override // com.dynatrace.android.agent.DTXAction
    @Deprecated
    public void tagRequest(HttpURLConnection httpURLConnection) {
        internalTagRequest(httpURLConnection);
    }

    WebReqTag internalTagRequest(HttpURLConnection httpURLConnection) {
        WebReqTag internalTagRequest;
        if (httpURLConnection == null || (internalTagRequest = internalTagRequest()) == null) {
            return null;
        }
        try {
            httpURLConnection.setRequestProperty(Dynatrace.getRequestTagHeader(), internalTagRequest.toString());
            return internalTagRequest;
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogE(LOGTAG, e.toString());
            }
            return internalTagRequest;
        }
    }

    public String tagRequest() {
        return WebReqTag.tagToString(internalTagRequest());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public WebReqTag internalTagRequest() {
        WebReqTag internalRequestTag = getInternalRequestTag();
        if (internalRequestTag == null) {
            return null;
        }
        addChildEvent(new CustomSegment(internalRequestTag.toString(), R$styleable.ConstraintLayout_Layout_layout_goneMarginStart, EventType.PLACEHOLDER, getTagId(), this.session, this.serverId, this.forwardToGrail));
        return internalRequestTag;
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final String getRequestTagHeader() {
        return Dynatrace.getRequestTagHeader();
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public String getRequestTag() {
        return WebReqTag.tagToString(getInternalRequestTag());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public WebReqTag getInternalRequestTag() {
        if (!getPreconditions() || !this.session.getPrivacyRules().shouldCollectEvent(EventType.WEB_REQUEST)) {
            return null;
        }
        if (isLimitNumberOfAllowedUserEventsExceed()) {
            int incrementAndGetDroppedEvents = incrementAndGetDroppedEvents();
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, "Limit of actions is reached for web requests, dropped events: " + incrementAndGetDroppedEvents);
            }
            return null;
        }
        return new WebReqTag(getTagId(), this.serverId, this.session);
    }

    public final void addChildEvent(CustomSegment customSegment) {
        if (customSegment == null || !customSegment.isEnabled()) {
            return;
        }
        incrementChildEvents();
        this.childEventVector.add(customSegment);
        notifyChildAdded(customSegment);
    }

    private void addChildEvent(String str, int i, String... strArr) {
        if (getPreconditions()) {
            if (isLimitNumberOfAllowedUserEventsExceed()) {
                int incrementAndGetDroppedEvents = incrementAndGetDroppedEvents();
                if (Global.DEBUG) {
                    Utility.zlogD(LOGTAG, "Limit of actions is reached for reporting values, dropped events: " + incrementAndGetDroppedEvents);
                    return;
                }
                return;
            }
            CustomSegment addEvent = Core.addEvent(str, i, getTagId(), null, this.session, this.serverId, strArr);
            if (addEvent != null) {
                addChildEvent(addEvent);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean getPreconditions() {
        if (isFinalized()) {
            return false;
        }
        if (this.numberOfParentActions >= 10) {
            if (Global.DEBUG) {
                Utility.zlogW(LOGTAG, String.format("Maximum depth of actions reached (10). Discarding creation of '%s'", getName()));
            }
            return false;
        }
        return Dynatrace.getCaptureStatus();
    }

    @Deprecated
    protected void adoptOrphans() {
        Vector orphanEvents2 = getOrphanEvents();
        if (orphanEvents2 == null) {
            return;
        }
        Iterator it = orphanEvents2.iterator();
        while (it.hasNext()) {
            CustomSegment customSegment = (CustomSegment) it.next();
            if (customSegment.getStartTime() > getStartTime() && customSegment.getStartTime() < getEndTime()) {
                if (Global.DEBUG) {
                    Utility.zlogD(LOGTAG, String.format("%s adopting %s tagId=%s", getName(), customSegment.getName(), Long.valueOf(customSegment.getTagId())));
                }
                customSegment.setParentTagId(getTagId());
                addChildEvent(customSegment);
            } else if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, String.format("%s not adopting %s tagId=%s", getName(), customSegment.getName(), Long.valueOf(customSegment.getTagId())));
            }
        }
    }

    protected void leaveInnerActions(boolean z) {
        Vector vector = this.childEventVector;
        if (vector == null) {
            return;
        }
        synchronized (vector) {
            try {
                for (int size = this.childEventVector.size() - 1; size >= 0; size--) {
                    CustomSegment customSegment = (CustomSegment) this.childEventVector.get(size);
                    if (customSegment.getType() == 5) {
                        ((DTXActionImpl) customSegment).leaveAction(z);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Vector<CustomSegment> getChildEventVector() {
        Vector<CustomSegment> vector;
        synchronized (this.childEventVector) {
            vector = new Vector<>(this.childEventVector);
        }
        return vector;
    }

    public void removeChildEvent(String str) {
        if (str == null) {
            return;
        }
        Iterator<CustomSegment> it = getChildEventVector().iterator();
        while (it.hasNext()) {
            CustomSegment next = it.next();
            if (next.getName().equals(str)) {
                this.childEventVector.remove(next);
                Core.removeFromCalloutTable(next);
                if (Global.DEBUG) {
                    Utility.zlogD(LOGTAG, "Removing child: " + str);
                    return;
                }
                return;
            }
        }
    }

    @Override // com.dynatrace.android.agent.CustomSegment, com.dynatrace.android.agent.Segment
    public StringBuilder createEventData() {
        StringBuilder sb = new StringBuilder();
        sb.append("et=");
        sb.append(this.eventType.getProtocolId());
        sb.append("&na=");
        sb.append(Utility.urlEncode(getName()));
        sb.append("&it=");
        sb.append(Utility.getCurrentThreadId());
        sb.append("&ca=");
        sb.append(getTagId());
        sb.append("&pa=");
        sb.append(getParentTagId());
        sb.append("&s0=");
        sb.append(getLcSeqNum());
        sb.append("&t0=");
        sb.append(getStartTime());
        sb.append("&s1=");
        sb.append(this.endActionSequenceNum);
        sb.append("&t1=");
        sb.append(getEndTime() - getStartTime());
        sb.append("&fw=");
        sb.append(this.forwardToGrail ? "1" : "0");
        return sb;
    }

    public int getNumberOfParentActions() {
        return this.numberOfParentActions;
    }
}
