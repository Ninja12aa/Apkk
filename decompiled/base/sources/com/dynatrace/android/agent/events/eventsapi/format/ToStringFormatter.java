package com.dynatrace.android.agent.events.eventsapi.format;

/* loaded from: classes.dex */
public class ToStringFormatter implements Formatter {
    @Override // com.dynatrace.android.agent.events.eventsapi.format.Formatter
    public String format(Object obj) {
        if (obj == null) {
            return null;
        }
        return String.valueOf(obj);
    }
}
