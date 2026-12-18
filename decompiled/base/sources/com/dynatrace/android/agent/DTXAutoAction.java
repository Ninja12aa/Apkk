package com.dynatrace.android.agent;

import com.dynatrace.android.agent.conf.Configuration;
import com.dynatrace.android.agent.conf.ConfigurationPreset;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.useraction.AppStartPlaceholderSegment;
import com.dynatrace.android.useraction.LifecyclePlaceholderSegment;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes.dex */
public class DTXAutoAction extends DTXActionImpl {
    private static volatile DTXAutoAction theAutoAction;
    private boolean abandonThis;
    private volatile int actionCount;
    private volatile long adjustedEndTime;
    private volatile boolean graceTimeOver;
    private volatile boolean hasDiscardedAppStart;
    private volatile boolean hasEvents;
    private volatile boolean haveAction;
    private volatile boolean haveWebReq;
    private boolean modifiedName;
    private volatile Timer theTimer;
    private volatile boolean waitTimeStarted;
    private volatile int webReqCount;
    private static final String LOGTAG = Global.LOG_PREFIX + "DTXAutoAction";
    static int graceTime = ConfigurationPreset.generateImproperConfiguration().graceTime;
    static int waitTime = ConfigurationPreset.generateImproperConfiguration().waitTime;
    static boolean sendEmptyActions = true;
    static UserActionModifier autoUserActionModifier = null;
    private static List outstandingGaua = Collections.synchronizedList(new ArrayList(5));

    /* JADX INFO: Access modifiers changed from: protected */
    public DTXAutoAction(String str, Session session, int i, boolean z) {
        super(str, EventType.ACTION_AUTO, 0L, session, i, z, null);
        this.adjustedEndTime = 0L;
        this.webReqCount = 0;
        this.actionCount = 0;
        this.haveWebReq = false;
        this.haveAction = false;
        this.hasEvents = false;
        this.hasDiscardedAppStart = false;
        this.waitTimeStarted = false;
        this.abandonThis = false;
        this.theTimer = null;
        this.modifiedName = false;
        Core.addEvent(str, 1, getParentTagId(), this, session, i, new String[0]);
    }

    public static DTXAutoAction createAutoAction(String str, Session session, int i) {
        return createAutoAction(str, session, i, true);
    }

    static DTXAutoAction createAutoAction(String str, Session session, int i, boolean z) {
        DTXAutoAction dTXAutoAction = new DTXAutoAction(str, session, i, z);
        swapGaua(dTXAutoAction);
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("onUA: new GAUA %s @ %d", str, Long.valueOf(dTXAutoAction.getStartTime())));
        }
        if (autoUserActionModifier != null) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, "invoking the AUA modifier on the current auto action");
            }
            autoUserActionModifier.modify(new ExposedUserAction(dTXAutoAction));
        }
        return dTXAutoAction;
    }

    public static DTXAutoAction getAutoAction() {
        return theAutoAction;
    }

    public static void setAutoInstrProperties(Configuration configuration) {
        graceTime = configuration.graceTime;
        waitTime = configuration.waitTime;
        sendEmptyActions = configuration.sendEmptyAction;
        autoUserActionModifier = configuration.autoUserActionModifier;
    }

    private static synchronized DTXAutoAction swapGaua(DTXAutoAction dTXAutoAction) {
        DTXAutoAction dTXAutoAction2;
        synchronized (DTXAutoAction.class) {
            dTXAutoAction2 = theAutoAction;
            theAutoAction = dTXAutoAction;
            if (dTXAutoAction2 != null) {
                outstandingGaua.add(dTXAutoAction2);
            }
        }
        return dTXAutoAction2;
    }

    public static void closeAll() {
        ArrayList arrayList;
        swapGaua(null);
        synchronized (outstandingGaua) {
            arrayList = new ArrayList(outstandingGaua);
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            try {
                ((DTXAutoAction) obj).leaveAction();
            } catch (Exception e) {
                if (Global.DEBUG) {
                    Utility.zlogE(LOGTAG, "GAUA close all internal errors", e);
                }
            }
        }
    }

    public void startTimer() {
        startTimer(graceTime);
        markOverrideEndTime();
    }

    public void startTimerIfNeeded() {
        if (this.theTimer == null) {
            startTimer(graceTime);
        }
    }

    public void startTimer(int i) {
        cancelTimer();
        if (i <= 0) {
            onTimerPop(0);
            return;
        }
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("onUA: start grace period for %s", getName()));
        }
        long j = i;
        startTimer(j, j, 0, false);
    }

    private void startTimer(long j, long j2, int i, boolean z) {
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("onUA: startTimer for %s delay=%dms period=%dms #period=%d", getName(), Long.valueOf(j), Long.valueOf(j2), Integer.valueOf(i)));
        }
        TimerTask timerTask = new TimerTask(i, z) { // from class: com.dynatrace.android.agent.DTXAutoAction.1
            int intervals;
            final /* synthetic */ boolean val$execOnEachInterval;
            final /* synthetic */ int val$numPeriods;

            {
                this.val$numPeriods = i;
                this.val$execOnEachInterval = z;
                this.intervals = i;
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                int i2 = this.intervals;
                if (i2 > 0) {
                    this.intervals = i2 - 1;
                    if (!this.val$execOnEachInterval) {
                        return;
                    }
                } else {
                    DTXAutoAction.this.cancelTimer();
                }
                DTXAutoAction.this.onTimerPop(this.intervals);
            }
        };
        for (int i2 = 3; i2 > 0; i2--) {
            try {
                getTimer(true).schedule(timerTask, j, j2);
                return;
            } catch (IllegalArgumentException unused) {
                return;
            } catch (IllegalStateException unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onTimerPop(int i) {
        DTXAutoAction dTXAutoAction;
        int i2;
        this.graceTimeOver = true;
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("onUA: onTimerPop for %s intv=%d WR=%d action=%d", getName(), Integer.valueOf(i), Integer.valueOf(this.webReqCount), Integer.valueOf(this.actionCount)));
        }
        if (!this.waitTimeStarted) {
            bootGauaOff(this, true);
        }
        if (this.webReqCount <= 0 && this.actionCount <= 0) {
            dTXAutoAction = this;
        } else {
            if (!this.waitTimeStarted) {
                this.waitTimeStarted = true;
                if (isLoadingApplicationAction() && this.actionCount > 0) {
                    Iterator<CustomSegment> it = getChildEventVector().iterator();
                    AppStartPlaceholderSegment appStartPlaceholderSegment = null;
                    boolean z = false;
                    while (it.hasNext()) {
                        CustomSegment next = it.next();
                        if (next instanceof LifecyclePlaceholderSegment) {
                            z = true;
                        } else if (next instanceof AppStartPlaceholderSegment) {
                            appStartPlaceholderSegment = (AppStartPlaceholderSegment) next;
                        }
                    }
                    if (!z && appStartPlaceholderSegment != null) {
                        if (Global.DEBUG) {
                            Utility.zlogD(LOGTAG, "onUA: detected pending AppStart action after grace period; dropping AppStart action");
                        }
                        removeChildEvent(appStartPlaceholderSegment.getName());
                        this.hasDiscardedAppStart = true;
                        appStartPlaceholderSegment.discardAction();
                    }
                }
                if (Global.DEBUG) {
                    Utility.zlogD(LOGTAG, String.format("onUA: starting waiting period for %s", getName()));
                }
                long sessionRunningTime = waitTime - (getSessionRunningTime() - getStartTime());
                if (sessionRunningTime > 1000) {
                    i2 = 1000;
                } else {
                    if (sessionRunningTime < 0) {
                        sessionRunningTime = 0;
                    }
                    i2 = 100;
                }
                long j = i2;
                startTimer(j, j, Math.round(((float) sessionRunningTime) / i2) - 1, true);
                return;
            }
            dTXAutoAction = this;
            if (i > 0) {
                return;
            }
        }
        dTXAutoAction.cancelTimer();
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("onUA: closing %s", dTXAutoAction.getName()));
        }
        dTXAutoAction.leaveAction();
    }

    public void cancelTimer() {
        cancelTimer(getTimer(false));
    }

    private void cancelTimer(Timer timer) {
        this.graceTimeOver = this.waitTimeStarted;
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, "onUA: cancel timer=" + timer + " graceTimeOver=" + this.graceTimeOver);
        }
        if (timer != null) {
            timer.cancel();
            timer.purge();
        }
    }

    private synchronized Timer getTimer(boolean z) {
        Timer timer;
        try {
            if (z) {
                if (this.theTimer != null) {
                    cancelTimer(this.theTimer);
                }
                timer = new Timer(LOGTAG);
                this.theTimer = timer;
            } else {
                timer = this.theTimer;
                this.theTimer = null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return timer;
    }

    private synchronized void bootGauaOff(DTXAutoAction dTXAutoAction, boolean z) {
        if (theAutoAction == dTXAutoAction) {
            theAutoAction = null;
            if (z && dTXAutoAction != null) {
                outstandingGaua.add(dTXAutoAction);
            }
        }
    }

    @Override // com.dynatrace.android.agent.DTXActionImpl, com.dynatrace.android.agent.DTXAction
    public void tagRequest(HttpURLConnection httpURLConnection) {
        if (this.graceTimeOver) {
            return;
        }
        super.tagRequest(httpURLConnection);
    }

    @Override // com.dynatrace.android.agent.DTXActionImpl
    public String tagRequest() {
        if (this.graceTimeOver) {
            return Dynatrace.getRequestTag();
        }
        return super.tagRequest();
    }

    @Override // com.dynatrace.android.agent.DTXActionImpl, com.dynatrace.android.agent.DTXAction
    public String getRequestTag() {
        if (this.graceTimeOver) {
            return Dynatrace.getRequestTag();
        }
        return super.getRequestTag();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.dynatrace.android.agent.DTXActionImpl
    public WebReqTag getInternalRequestTag() {
        if (this.graceTimeOver) {
            return null;
        }
        return super.getInternalRequestTag();
    }

    @Override // com.dynatrace.android.agent.DTXActionImpl
    protected void notifyChildAdded(CustomSegment customSegment) {
        if (customSegment == null) {
            return;
        }
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("onUA: add child %s to %s", customSegment.getName(), getName()));
        }
        int type = customSegment.getType();
        if (type == 5) {
            this.actionCount++;
            this.haveAction = true;
        } else if (type == 100 || type == 110) {
            this.webReqCount++;
            this.haveWebReq = true;
        } else {
            this.hasEvents = isAnEvent(customSegment);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.dynatrace.android.agent.DTXAutoAction$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$dynatrace$android$agent$EventType;

        static {
            int[] iArr = new int[EventType.values().length];
            $SwitchMap$com$dynatrace$android$agent$EventType = iArr;
            try {
                iArr[EventType.VALUE_INT64.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dynatrace$android$agent$EventType[EventType.VALUE_DOUBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dynatrace$android$agent$EventType[EventType.VALUE_STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dynatrace$android$agent$EventType[EventType.ERROR_INT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dynatrace$android$agent$EventType[EventType.ERROR_EXCEPTION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dynatrace$android$agent$EventType[EventType.NAMED_EVENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private boolean isAnEvent(CustomSegment customSegment) {
        switch (AnonymousClass2.$SwitchMap$com$dynatrace$android$agent$EventType[customSegment.getEventType().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return true;
            default:
                return false;
        }
    }

    @Override // com.dynatrace.android.agent.DTXActionImpl, com.dynatrace.android.agent.DTXAction
    public void leaveAction() {
        cancelTimer();
        this.waitTimeStarted = true;
        this.graceTimeOver = true;
        boolean z = false;
        bootGauaOff(this, false);
        outstandingGaua.remove(this);
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("onUA: leave %s - abandon=%b WR=%b action=%b modified=%b eT=%d", getName(), Boolean.valueOf(this.abandonThis), Boolean.valueOf(this.haveWebReq), Boolean.valueOf(this.haveAction), Boolean.valueOf(this.hasEvents), Long.valueOf(this.adjustedEndTime)));
        }
        if (this.abandonThis) {
            super.leaveAction(false);
            return;
        }
        boolean z2 = ((this.haveWebReq || this.haveAction) && this.adjustedEndTime > 0) || sendEmptyActions || this.hasEvents;
        if (z2 && isLoadingApplicationAction()) {
            if (this.actionCount == 0) {
                if (this.hasDiscardedAppStart) {
                    if (Global.DEBUG) {
                        Utility.zlogD(LOGTAG, String.format("onUA: dropping AUA %s after already dropping AppStart action", getName()));
                    }
                }
            } else {
                Iterator<CustomSegment> it = getChildEventVector().iterator();
                AppStartPlaceholderSegment appStartPlaceholderSegment = null;
                boolean z3 = false;
                while (it.hasNext()) {
                    CustomSegment next = it.next();
                    if (next instanceof LifecyclePlaceholderSegment) {
                        z3 = true;
                    } else if (next instanceof AppStartPlaceholderSegment) {
                        appStartPlaceholderSegment = (AppStartPlaceholderSegment) next;
                    }
                }
                if (!z3 && appStartPlaceholderSegment != null) {
                    appStartPlaceholderSegment.discardAction();
                    if (Global.DEBUG) {
                        Utility.zlogD(LOGTAG, String.format("onUA: dropping pending AppStart action because AUA %s is closed", getName()));
                    }
                }
            }
            super.leaveAction(z);
        }
        z = z2;
        super.leaveAction(z);
    }

    private boolean isLoadingApplicationAction() {
        return getName().equals("Loading " + AdkSettings.applName);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.dynatrace.android.agent.DTXActionImpl
    public boolean getPreconditions() {
        return super.getPreconditions();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.dynatrace.android.agent.CustomSegment
    public long getOverrideEndTime() {
        if (this.haveWebReq || this.haveAction) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, String.format("onUA: use adjusted eT=%d dur=%d", Long.valueOf(this.adjustedEndTime), Long.valueOf(this.adjustedEndTime - getStartTime())));
            }
            return this.adjustedEndTime;
        }
        if (this.adjustedEndTime > 0) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, String.format("onUA (empty): use adjusted eT=%d dur=%d", Long.valueOf(this.adjustedEndTime), Long.valueOf(this.adjustedEndTime - getStartTime())));
            }
            return this.adjustedEndTime;
        }
        return super.getOverrideEndTime();
    }

    public synchronized void markOverrideEndTime() {
        if (isFinalized()) {
            return;
        }
        this.adjustedEndTime = getSessionRunningTime();
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("onUA: new eT=%d dur=%d", Long.valueOf(this.adjustedEndTime), Long.valueOf(this.adjustedEndTime - getStartTime())));
        }
    }

    public int onWrFinished(long j) {
        if (isFinalized()) {
            return this.webReqCount;
        }
        if (this.webReqCount > 0 && j == getTagId()) {
            markOverrideEndTime();
            this.webReqCount--;
        }
        return this.webReqCount;
    }

    public void onLeaveAction(DTXActionImpl dTXActionImpl) {
        if (getChildEventVector().contains(dTXActionImpl)) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, String.format("onUA: child %s of %s done", dTXActionImpl.getName(), getName()));
            }
            markOverrideEndTime();
            this.actionCount--;
        }
    }

    @Override // com.dynatrace.android.agent.DTXActionImpl
    public void discardAction() {
        this.abandonThis = true;
        leaveAction();
    }

    @Override // com.dynatrace.android.agent.DTXActionImpl
    public void removeChildEvent(String str) {
        if (str.startsWith(WebReqTag.getTagPrefix())) {
            this.webReqCount--;
        } else {
            this.actionCount--;
        }
        super.removeChildEvent(str);
    }

    @Override // com.dynatrace.android.agent.DTXActionImpl, com.dynatrace.android.agent.CustomSegment, com.dynatrace.android.agent.Segment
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
        sb.append("&mo=");
        sb.append(this.modifiedName ? "1" : "0");
        sb.append("&fw=");
        sb.append(((DTXActionImpl) this).forwardToGrail ? "1" : "0");
        return sb;
    }

    public boolean isGraceTimeOver() {
        return this.graceTimeOver;
    }

    public void cancelGracefully() {
        this.abandonThis = true;
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, "AutoAction '" + getName() + "' was canceled by the developer");
        }
    }

    public void modifyName(String str) {
        String name = getName();
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, "changing the action name from '" + name + "' to '" + str + "'");
        }
        setName(str);
        if (getName().equals(name)) {
            return;
        }
        this.modifiedName = true;
    }
}
