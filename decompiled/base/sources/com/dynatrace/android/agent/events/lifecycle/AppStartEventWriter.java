package com.dynatrace.android.agent.events.lifecycle;

import com.dynatrace.android.agent.measurement.MeasurementPoint;
import com.dynatrace.android.agent.util.Utility;

/* loaded from: classes.dex */
public class AppStartEventWriter {
    public StringBuilder toBeaconString(AppStartSegment appStartSegment) {
        MeasurementPoint startPoint = appStartSegment.getStartPoint();
        MeasurementPoint endPoint = appStartSegment.getEndPoint();
        StringBuilder sb = new StringBuilder();
        sb.append("et=");
        sb.append(appStartSegment.getEventType().getProtocolId());
        if (appStartSegment.getActivityName() != null) {
            sb.append("&");
            sb.append("na");
            sb.append("=");
            sb.append(Utility.urlEncode(appStartSegment.getName()));
        }
        sb.append("&");
        sb.append("it");
        sb.append("=");
        sb.append(Utility.getCurrentThreadId());
        sb.append("&");
        sb.append("ca");
        sb.append("=");
        sb.append(appStartSegment.getTagId());
        sb.append("&");
        sb.append("pa");
        sb.append("=");
        sb.append(appStartSegment.getParentTagId());
        sb.append("&");
        sb.append("s0");
        sb.append("=");
        sb.append(startPoint.getSequenceNumber());
        sb.append("&");
        sb.append("t0");
        sb.append("=");
        sb.append(startPoint.getTimestamp());
        sb.append("&");
        sb.append("s1");
        sb.append("=");
        sb.append(endPoint.getSequenceNumber());
        sb.append("&");
        sb.append("t1");
        sb.append("=");
        sb.append(endPoint.getTimestamp());
        sb.append("&");
        sb.append("fw");
        sb.append("=");
        sb.append(appStartSegment.getForwardToGrail() ? "1" : "0");
        return sb;
    }
}
