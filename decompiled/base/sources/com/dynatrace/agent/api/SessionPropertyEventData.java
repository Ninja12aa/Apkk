package com.dynatrace.agent.api;

import com.dynatrace.agent.events.EventBuildingContext;
import com.dynatrace.agent.events.EventContent;
import com.dynatrace.android.agent.util.Utility;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class SessionPropertyEventData {
    private final Map sessionProperties = new HashMap();

    public SessionPropertyEventData addSessionProperty(String str, String str2) {
        if (str != null) {
            this.sessionProperties.put(str, str2);
            return this;
        }
        Utility.devLog("dtxEventGeneration", "Event property with key 'null' is not allowed and thus ignored");
        return this;
    }

    public SessionPropertyEventData addSessionProperty(String str, int i) {
        if (str != null) {
            this.sessionProperties.put(str, Integer.valueOf(i));
            return this;
        }
        Utility.devLog("dtxEventGeneration", "Event property with key 'null' is not allowed and thus ignored");
        return this;
    }

    public SessionPropertyEventData addSessionProperty(String str, long j) {
        if (str != null) {
            this.sessionProperties.put(str, Long.valueOf(j));
            return this;
        }
        Utility.devLog("dtxEventGeneration", "Event property with key 'null' is not allowed and thus ignored");
        return this;
    }

    public SessionPropertyEventData addSessionProperty(String str, double d) {
        if (str != null) {
            this.sessionProperties.put(str, Double.valueOf(d));
            return this;
        }
        Utility.devLog("dtxEventGeneration", "Event property with key 'null' is not allowed and thus ignored");
        return this;
    }

    public SessionPropertyEventData addSessionProperty(String str, boolean z) {
        if (str != null) {
            this.sessionProperties.put(str, Boolean.valueOf(z));
            return this;
        }
        Utility.devLog("dtxEventGeneration", "Event property with key 'null' is not allowed and thus ignored");
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public EventContent build() {
        EventBuildingContext eventBuildingContext = new EventBuildingContext("session_properties.", "SessionPropertyEventData");
        for (Map.Entry entry : this.sessionProperties.entrySet()) {
            eventBuildingContext.putSafeProperty((String) entry.getKey(), entry.getValue());
        }
        try {
            return new EventContent(eventBuildingContext.getCustomProperties(), eventBuildingContext.buildAgentProperties());
        } catch (JSONException unused) {
            Utility.devLog("dtxEventGeneration", "SessionPropertyEvent cannot be generated.");
            return null;
        }
    }
}
