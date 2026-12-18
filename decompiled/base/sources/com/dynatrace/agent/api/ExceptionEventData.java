package com.dynatrace.agent.api;

import com.dynatrace.agent.events.EventBuildingContext;
import com.dynatrace.agent.events.EventContent;
import com.dynatrace.agent.events.error.ErrorEvent;
import com.dynatrace.android.agent.util.Utility;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ExceptionEventData {
    private final Map eventProperties = new HashMap();
    private final Throwable throwable;

    public ExceptionEventData(Throwable th) {
        this.throwable = th;
    }

    public ExceptionEventData addEventProperty(String str, String str2) {
        if (str != null) {
            this.eventProperties.put(str, str2);
            return this;
        }
        Utility.devLog("dtxEventGeneration", "Event property with key 'null' is not allowed and thus ignored");
        return this;
    }

    public ExceptionEventData addEventProperty(String str, int i) {
        if (str != null) {
            this.eventProperties.put(str, Integer.valueOf(i));
            return this;
        }
        Utility.devLog("dtxEventGeneration", "Event property with key 'null' is not allowed and thus ignored");
        return this;
    }

    public ExceptionEventData addEventProperty(String str, long j) {
        if (str != null) {
            this.eventProperties.put(str, Long.valueOf(j));
            return this;
        }
        Utility.devLog("dtxEventGeneration", "Event property with key 'null' is not allowed and thus ignored");
        return this;
    }

    public ExceptionEventData addEventProperty(String str, double d) {
        if (str != null) {
            this.eventProperties.put(str, Double.valueOf(d));
            return this;
        }
        Utility.devLog("dtxEventGeneration", "Event property with key 'null' is not allowed and thus ignored");
        return this;
    }

    public ExceptionEventData addEventProperty(String str, boolean z) {
        if (str != null) {
            this.eventProperties.put(str, Boolean.valueOf(z));
            return this;
        }
        Utility.devLog("dtxEventGeneration", "Event property with key 'null' is not allowed and thus ignored");
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public EventContent build() {
        if (this.throwable == null) {
            Utility.devLog("dtxEventGeneration", "Exception event is rejected, throwable cannot be null.");
            return null;
        }
        EventBuildingContext eventBuildingContext = new EventBuildingContext("ExceptionEventData");
        for (Map.Entry entry : this.eventProperties.entrySet()) {
            eventBuildingContext.putSafeProperty((String) entry.getKey(), entry.getValue());
        }
        try {
            JSONObject buildAgentProperties = eventBuildingContext.buildAgentProperties();
            buildAgentProperties.put("characteristics.has_error", true);
            buildAgentProperties.put("characteristics.has_exception", true);
            ErrorEvent.ExceptionInfo parseThrowable = ErrorEvent.parseThrowable(this.throwable);
            if (parseThrowable.getMessage() != null) {
                buildAgentProperties.put("exception.message", parseThrowable.getMessage());
            }
            if (parseThrowable.getClassName() != null) {
                buildAgentProperties.put("exception.type", parseThrowable.getClassName());
            }
            if (parseThrowable.getStacktrace() != null) {
                buildAgentProperties.put("exception.stack_trace", parseThrowable.getStacktrace());
            }
            return new EventContent(eventBuildingContext.getCustomProperties(), buildAgentProperties);
        } catch (JSONException unused) {
            Utility.devLog("dtxEventGeneration", "Exception event cannot be generated.");
            return null;
        }
    }
}
