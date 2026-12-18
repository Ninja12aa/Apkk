package com.dynatrace.agent.api;

import com.dynatrace.agent.events.EventBuildingContext;
import com.dynatrace.agent.events.EventContent;
import com.dynatrace.android.agent.util.Utility;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class EventData {
    private long duration = 0;
    private boolean customDuration = false;
    private final Map eventProperties = new HashMap();

    public EventData withDuration(long j) {
        this.duration = j;
        this.customDuration = true;
        return this;
    }

    public EventData addEventProperty(String str, String str2) {
        if (str != null) {
            this.eventProperties.put(str, str2);
            return this;
        }
        Utility.devLog("dtxEventGeneration", "Event property with key 'null' is not allowed and thus ignored");
        return this;
    }

    public EventData addEventProperty(String str, int i) {
        if (str != null) {
            this.eventProperties.put(str, Integer.valueOf(i));
            return this;
        }
        Utility.devLog("dtxEventGeneration", "Event property with key 'null' is not allowed and thus ignored");
        return this;
    }

    public EventData addEventProperty(String str, long j) {
        if (str != null) {
            this.eventProperties.put(str, Long.valueOf(j));
            return this;
        }
        Utility.devLog("dtxEventGeneration", "Event property with key 'null' is not allowed and thus ignored");
        return this;
    }

    public EventData addEventProperty(String str, double d) {
        if (str != null) {
            this.eventProperties.put(str, Double.valueOf(d));
            return this;
        }
        Utility.devLog("dtxEventGeneration", "Event property with key 'null' is not allowed and thus ignored");
        return this;
    }

    public EventData addEventProperty(String str, boolean z) {
        if (str != null) {
            this.eventProperties.put(str, Boolean.valueOf(z));
            return this;
        }
        Utility.devLog("dtxEventGeneration", "Event property with key 'null' is not allowed and thus ignored");
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public EventContent build() {
        EventBuildingContext eventBuildingContext = new EventBuildingContext("EventData");
        for (Map.Entry entry : this.eventProperties.entrySet()) {
            eventBuildingContext.putSafeProperty((String) entry.getKey(), entry.getValue());
        }
        try {
            if (this.customDuration) {
                eventBuildingContext.putDuration(this.duration);
            }
            return new EventContent(eventBuildingContext.getCustomProperties(), eventBuildingContext.buildAgentProperties());
        } catch (JSONException unused) {
            Utility.devLog("dtxEventGeneration", "Event cannot be generated.");
            return null;
        }
    }
}
