package com.dynatrace.android.agent.events.ragetap;

import com.dynatrace.android.agent.util.Utility;

/* loaded from: classes.dex */
public class RageTapEventWriter {
    public StringBuilder toBeaconString(RageTapSegment rageTapSegment) {
        StringBuilder sb = new StringBuilder();
        sb.append("et=");
        sb.append(rageTapSegment.getEventType().getProtocolId());
        if (rageTapSegment.getActivityName() != null) {
            sb.append("&");
            sb.append("na");
            sb.append("=");
            sb.append(Utility.urlEncode(rageTapSegment.getName()));
        }
        sb.append("&");
        sb.append("s0");
        sb.append("=");
        sb.append(rageTapSegment.getLcSeqNum());
        sb.append("&");
        sb.append("t0");
        sb.append("=");
        sb.append(rageTapSegment.getFirstTapDown());
        sb.append("&");
        sb.append("t1");
        sb.append("=");
        sb.append(rageTapSegment.getLastTapUp());
        sb.append("&");
        sb.append("nt");
        sb.append("=");
        sb.append(rageTapSegment.getNumOfTaps());
        sb.append("&");
        sb.append("fw");
        sb.append("=");
        sb.append(rageTapSegment.getForwardToGrail() ? "1" : "0");
        return sb;
    }
}
