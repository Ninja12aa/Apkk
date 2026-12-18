package com.dynatrace.android.agent.events.eventsapi;

/* loaded from: classes.dex */
public class EventWriter {
    public StringBuilder toBeaconString(BizEventSegment bizEventSegment) {
        StringBuilder sb = new StringBuilder();
        sb.append("et=");
        sb.append(bizEventSegment.getEventType().getProtocolId());
        sb.append("&");
        sb.append("pl");
        sb.append("=");
        sb.append(bizEventSegment.getUrlEncodedJsonPayload());
        sb.append("&");
        sb.append("fw");
        sb.append("=");
        sb.append(bizEventSegment.getForwardToGrail() ? "1" : "0");
        return sb;
    }
}
