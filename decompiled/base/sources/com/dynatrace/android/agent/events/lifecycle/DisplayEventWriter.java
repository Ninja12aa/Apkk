package com.dynatrace.android.agent.events.lifecycle;

import com.dynatrace.android.agent.measurement.MeasurementPoint;
import com.dynatrace.android.agent.util.Utility;

/* loaded from: classes.dex */
public class DisplayEventWriter {
    public StringBuilder toBeaconString(DisplaySegment displaySegment) {
        MeasurementPoint actionCreationPoint = displaySegment.getActionCreationPoint();
        MeasurementPoint createEvent = displaySegment.getCreateEvent();
        MeasurementPoint startEvent = displaySegment.getStartEvent();
        MeasurementPoint resumeEvent = displaySegment.getResumeEvent();
        MeasurementPoint endpoint = displaySegment.getEndpoint();
        StringBuilder sb = new StringBuilder();
        sb.append("et=");
        sb.append(displaySegment.getEventType().getProtocolId());
        sb.append("&");
        sb.append("na");
        sb.append("=");
        sb.append(Utility.urlEncode(displaySegment.getName()));
        sb.append("&");
        sb.append("it");
        sb.append("=");
        sb.append(Utility.getCurrentThreadId());
        sb.append("&");
        sb.append("ca");
        sb.append("=");
        sb.append(displaySegment.getTagId());
        sb.append("&");
        sb.append("pa");
        sb.append("=");
        sb.append(displaySegment.getParentTagId());
        sb.append("&");
        sb.append("s0");
        sb.append("=");
        sb.append(actionCreationPoint.getSequenceNumber());
        sb.append("&");
        sb.append("t0");
        sb.append("=");
        sb.append(actionCreationPoint.getTimestamp());
        if (createEvent != null) {
            sb.append("&");
            sb.append("s1");
            sb.append("=");
            sb.append(createEvent.getSequenceNumber());
            sb.append("&");
            sb.append("t1");
            sb.append("=");
            sb.append(createEvent.getTimestamp());
        }
        if (startEvent != null) {
            sb.append("&");
            sb.append("s2");
            sb.append("=");
            sb.append(startEvent.getSequenceNumber());
            sb.append("&");
            sb.append("t2");
            sb.append("=");
            sb.append(startEvent.getTimestamp());
        }
        if (resumeEvent != null) {
            sb.append("&");
            sb.append("s3");
            sb.append("=");
            sb.append(resumeEvent.getSequenceNumber());
            sb.append("&");
            sb.append("t3");
            sb.append("=");
            sb.append(resumeEvent.getTimestamp());
        }
        if (endpoint != null) {
            sb.append("&");
            sb.append("s4");
            sb.append("=");
            sb.append(endpoint.getSequenceNumber());
            sb.append("&");
            sb.append("t4");
            sb.append("=");
            sb.append(endpoint.getTimestamp());
        }
        sb.append("&");
        sb.append("fw");
        sb.append("=");
        sb.append(displaySegment.getForwardToGrail() ? "1" : "0");
        return sb;
    }
}
