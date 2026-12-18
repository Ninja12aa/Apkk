package com.dynatrace.android.agent.events.eventsapi;

import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class CopyAttributeFilter implements AttributeFilter {
    private final Pattern overridable_dt_keys = Pattern.compile("dt\\.agent\\..*");

    @Override // com.dynatrace.android.agent.events.eventsapi.AttributeFilter
    public boolean keepAttribute(String str) {
        if (str.startsWith("dt.")) {
            return this.overridable_dt_keys.matcher(str).matches();
        }
        return !str.equals("dt");
    }
}
