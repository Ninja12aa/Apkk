package com.dynatrace.agent.events;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: EventDataCommons.kt */
/* loaded from: classes.dex */
public final class EventContent {
    private final JSONObject agentProperties;
    private final JSONObject customProperties;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EventContent)) {
            return false;
        }
        EventContent eventContent = (EventContent) obj;
        return Intrinsics.areEqual(this.customProperties, eventContent.customProperties) && Intrinsics.areEqual(this.agentProperties, eventContent.agentProperties);
    }

    public int hashCode() {
        return (this.customProperties.hashCode() * 31) + this.agentProperties.hashCode();
    }

    public String toString() {
        return "EventContent(customProperties=" + this.customProperties + ", agentProperties=" + this.agentProperties + ')';
    }

    public EventContent(JSONObject customProperties, JSONObject agentProperties) {
        Intrinsics.checkNotNullParameter(customProperties, "customProperties");
        Intrinsics.checkNotNullParameter(agentProperties, "agentProperties");
        this.customProperties = customProperties;
        this.agentProperties = agentProperties;
    }

    public final JSONObject getCustomProperties() {
        return this.customProperties;
    }

    public final JSONObject getAgentProperties() {
        return this.agentProperties;
    }
}
