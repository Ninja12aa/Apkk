package com.dynatrace.android.agent.events.eventsapi.format;

/* loaded from: classes.dex */
public class DeviceOrientationFormatter implements Formatter<Integer, String> {
    @Override // com.dynatrace.android.agent.events.eventsapi.format.Formatter
    public String format(Integer num) {
        if (num.intValue() == 1) {
            return "portrait";
        }
        if (num.intValue() == 2) {
            return "landscape";
        }
        return "unsupported";
    }
}
