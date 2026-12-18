package com.dynatrace.android.agent;

import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;

/* loaded from: classes.dex */
public class VisitSegment extends CustomSegment {
    private boolean forwardToGrail;

    protected VisitSegment(Session session, int i, boolean z) {
        super("", 5, EventType.VISIT_END, 0L, session, i, z);
        this.forwardToGrail = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static VisitSegment createVisitSegment(Session session, int i, boolean z) {
        VisitSegment visitSegment = new VisitSegment(session, i, z);
        visitSegment.updateEndTime(session.getRunningTime());
        return visitSegment;
    }

    @Override // com.dynatrace.android.agent.CustomSegment, com.dynatrace.android.agent.Segment
    public StringBuilder createEventData() {
        StringBuilder sb = new StringBuilder();
        sb.append("et=");
        sb.append(this.eventType.getProtocolId());
        sb.append("&it=");
        sb.append(Utility.getCurrentThreadId());
        sb.append("&pa=");
        sb.append(getParentTagId());
        sb.append("&s0=");
        sb.append(getLcSeqNum() + 100);
        sb.append("&t0=");
        sb.append(getStartTime());
        sb.append("&fw=");
        sb.append(this.forwardToGrail ? "1" : "0");
        return sb;
    }
}
