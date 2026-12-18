package com.dynatrace.android.agent;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.dynatrace.android.agent.crash.PlatformType;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.internal.api.SelfMonitoring;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class CustomSegment implements Segment {
    private final AtomicInteger childEvents;
    private final AtomicInteger droppedEvents;
    protected boolean enabled;
    protected EventType eventType;
    private boolean forwardToGrail;
    protected int lcSeqNum;
    private long mCurrentTagId;
    protected long mEventEndTime;
    protected long mEventStartTime;
    protected boolean mFinalized;
    private String mName;
    protected long mParentTagId;
    private int mType;
    protected String mValue;
    protected CustomSegment parentAction;
    protected CustomSegment rootAction;
    protected int serverId;
    protected Session session;
    static AtomicInteger firstSendOccurred = new AtomicInteger(0);
    public static int NUMBER_OF_ALLOWED_USER_ACTIONS = 100;

    /* JADX INFO: Access modifiers changed from: protected */
    public long getOverrideEndTime() {
        return 0L;
    }

    public CustomSegment(String str, int i, EventType eventType, long j, int i2, long j2, long j3, Session session, int i3, boolean z) {
        this.mEventStartTime = -1L;
        this.mEventEndTime = -1L;
        this.mParentTagId = 0L;
        this.mFinalized = false;
        this.enabled = true;
        this.parentAction = null;
        this.rootAction = null;
        this.droppedEvents = new AtomicInteger(0);
        this.childEvents = new AtomicInteger(1);
        this.mName = "";
        this.session = session;
        this.mType = i;
        this.eventType = eventType;
        this.mEventStartTime = j2;
        this.mEventEndTime = j3;
        this.mParentTagId = j;
        this.mCurrentTagId = 0L;
        this.lcSeqNum = i2;
        this.serverId = i3;
        this.mFinalized = true;
        setName(str);
        if (j == 0) {
            session.updateLastInteractionTime(TimeLineProvider.getSystemTime());
        }
        this.forwardToGrail = z;
    }

    public CustomSegment(String str, int i, EventType eventType, long j, Session session, int i2, boolean z) {
        this.mEventStartTime = -1L;
        this.mEventEndTime = -1L;
        this.mParentTagId = 0L;
        this.mFinalized = false;
        this.enabled = true;
        this.parentAction = null;
        this.rootAction = null;
        this.droppedEvents = new AtomicInteger(0);
        this.childEvents = new AtomicInteger(1);
        this.mName = "";
        this.mCurrentTagId = 0L;
        this.session = session;
        this.mType = i;
        this.eventType = eventType;
        long runningTime = session.getRunningTime();
        this.mEventStartTime = runningTime;
        this.mEventEndTime = runningTime;
        this.mParentTagId = j;
        this.mCurrentTagId = Utility.getNextTagId();
        this.lcSeqNum = Utility.getEventSeqNum();
        this.serverId = i2;
        this.mFinalized = i != 5;
        setName(str);
        if (j == 0) {
            session.updateLastInteractionTime(TimeLineProvider.getSystemTime());
        }
        this.forwardToGrail = z;
    }

    public CustomSegment(String str, int i, Session session, int i2, boolean z) {
        this.mEventStartTime = -1L;
        this.mEventEndTime = -1L;
        this.mParentTagId = 0L;
        this.mFinalized = false;
        this.enabled = true;
        this.parentAction = null;
        this.rootAction = null;
        this.droppedEvents = new AtomicInteger(0);
        this.childEvents = new AtomicInteger(1);
        this.mName = "";
        this.mCurrentTagId = 0L;
        this.mType = i;
        this.mCurrentTagId = Utility.getNextTagId();
        this.session = session;
        this.serverId = i2;
        setName(str);
        this.forwardToGrail = z;
    }

    public void disable() {
        this.enabled = false;
        this.mFinalized = true;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean nameMissing() {
        String str = this.mName;
        return str == null || str.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public long getSessionRunningTime() {
        return this.session.getRunningTime();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void updateEndTime(long j) {
        if (this.mFinalized) {
            return;
        }
        this.mEventEndTime = j;
        this.mFinalized = true;
        if (this.mParentTagId == 0) {
            this.session.updateLastInteractionTime(TimeLineProvider.getSystemTime());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void updateEndTime() {
        long overrideEndTime = getOverrideEndTime();
        if (overrideEndTime > 0) {
            updateEndTime(overrideEndTime);
        } else {
            updateEndTime(getSessionRunningTime());
        }
    }

    public String getName() {
        return this.mName;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setName(String str) {
        if (str == null) {
            this.mName = "";
        } else {
            this.mName = Utility.truncateString(str, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
        }
    }

    public boolean isFinalized() {
        return this.mFinalized;
    }

    public long getTagId() {
        return this.mCurrentTagId;
    }

    public long getParentTagId() {
        return this.mParentTagId;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setParentTagId(long j) {
        this.mParentTagId = j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getType() {
        return this.mType;
    }

    public long getStartTime() {
        return this.mEventStartTime;
    }

    public void setStartTime(long j) {
        this.mEventStartTime = j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public long getEndTime() {
        return this.mEventEndTime;
    }

    public EventType getEventType() {
        return this.eventType;
    }

    public int getLcSeqNum() {
        return this.lcSeqNum;
    }

    public void setLcSeqNum(int i) {
        this.lcSeqNum = i;
    }

    @Override // com.dynatrace.android.agent.Segment
    public StringBuilder createEventData() {
        StringBuilder sb = new StringBuilder();
        sb.append("et=");
        sb.append(this.eventType.getProtocolId());
        switch (AnonymousClass1.$SwitchMap$com$dynatrace$android$agent$EventType[this.eventType.ordinal()]) {
            case 1:
                generateCustomMessage(sb);
                sb.append("&vl=");
                sb.append(Utility.urlEncode(this.mValue));
                break;
            case 2:
                generateCustomMessage(sb);
                appendOptionalValue(sb, "&vl=", Utility.urlEncode(this.mValue));
                break;
            case 3:
                generateCustomMessage(sb);
                sb.append("&vl=");
                sb.append(Utility.urlEncode(this.mValue));
                break;
            case 4:
                generateCustomMessage(sb);
                break;
            case 5:
                generateCustomMessage(sb);
                break;
            case 6:
                generateCustomMessage(sb);
                sb.append("&ev=");
                sb.append(Utility.urlEncode(this.mValue));
                sb.append("&tt=");
                sb.append(PlatformType.CUSTOM.getProtocolValue());
                break;
            case 7:
                sb.append("&na=");
                sb.append(Utility.urlEncode(getName()));
                appendOptionalValue(sb, "&pl=", Utility.urlEncode(this.mValue));
                sb.append("&t0=");
                sb.append(getStartTime());
                break;
        }
        sb.append("&fw=");
        sb.append(this.forwardToGrail ? "1" : "0");
        return sb;
    }

    /* renamed from: com.dynatrace.android.agent.CustomSegment$1, reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dynatrace$android$agent$EventType;

        static {
            int[] iArr = new int[EventType.values().length];
            $SwitchMap$com$dynatrace$android$agent$EventType = iArr;
            try {
                iArr[EventType.VALUE_DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dynatrace$android$agent$EventType[EventType.VALUE_STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dynatrace$android$agent$EventType[EventType.VALUE_INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dynatrace$android$agent$EventType[EventType.NAMED_EVENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dynatrace$android$agent$EventType[EventType.IDENTIFY_USER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dynatrace$android$agent$EventType[EventType.ERROR_INT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dynatrace$android$agent$EventType[EventType.SELF_MONITORING_EVENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private void generateCustomMessage(StringBuilder sb) {
        sb.append("&na=");
        sb.append(Utility.urlEncode(getName()));
        sb.append("&it=");
        sb.append(Utility.getCurrentThreadId());
        sb.append("&pa=");
        sb.append(getParentTagId());
        sb.append("&s0=");
        sb.append(getLcSeqNum());
        sb.append("&t0=");
        sb.append(getStartTime());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void appendOptionalValue(StringBuilder sb, String str, String str2) {
        if (str2 != null) {
            sb.append(str);
            if (str2.isEmpty()) {
                return;
            }
            sb.append(str2);
        }
    }

    public int getServerId() {
        return this.serverId;
    }

    public Session getSession() {
        return this.session;
    }

    private int totalEventsInTree() {
        return this.rootAction.childEvents.get();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void sendSfmForDroppedEventsIfNeeded() {
        if (this.parentAction != null || this.droppedEvents.get() == 0) {
            return;
        }
        SelfMonitoring.reportLogEvent("EventThrottlingActionTreeSizeLimit", String.format(Locale.US, "The root action with id %d has exceeded child limitation of %d, discarded %d child events", Long.valueOf(this.mCurrentTagId), Integer.valueOf(NUMBER_OF_ALLOWED_USER_ACTIONS), Integer.valueOf(this.droppedEvents.get())));
    }

    public boolean isLimitNumberOfAllowedUserEventsExceed() {
        return totalEventsInTree() >= NUMBER_OF_ALLOWED_USER_ACTIONS;
    }

    public int incrementAndGetDroppedEvents() {
        return this.rootAction.droppedEvents.incrementAndGet();
    }

    public void incrementChildEvents() {
        this.rootAction.childEvents.incrementAndGet();
    }
}
