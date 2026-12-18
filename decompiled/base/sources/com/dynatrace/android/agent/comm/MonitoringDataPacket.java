package com.dynatrace.android.agent.comm;

import java.util.List;

/* loaded from: classes.dex */
public class MonitoringDataPacket {
    public String basicData;
    public List events;

    public MonitoringDataPacket(String str, List<String> list) {
        this.basicData = str;
        this.events = list;
    }

    public String generatePayload() {
        StringBuilder sb = new StringBuilder(this.basicData);
        for (String str : this.events) {
            sb.append("&");
            sb.append(str);
        }
        return sb.toString();
    }
}
