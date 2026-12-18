package com.dynatrace.agent.communication.network.response;

import com.dynatrace.agent.communication.api.AgentState;
import com.dynatrace.agent.storage.preference.ServerConfigurationV4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ServerConfigurationManagerV4.kt */
/* loaded from: classes.dex */
public final class ParsedResponse {
    private final ServerConfigurationV4 configuration;
    private final AgentState state;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParsedResponse)) {
            return false;
        }
        ParsedResponse parsedResponse = (ParsedResponse) obj;
        return Intrinsics.areEqual(this.state, parsedResponse.state) && Intrinsics.areEqual(this.configuration, parsedResponse.configuration);
    }

    public int hashCode() {
        int hashCode = this.state.hashCode() * 31;
        ServerConfigurationV4 serverConfigurationV4 = this.configuration;
        return hashCode + (serverConfigurationV4 == null ? 0 : serverConfigurationV4.hashCode());
    }

    public String toString() {
        return "ParsedResponse(state=" + this.state + ", configuration=" + this.configuration + ')';
    }

    public ParsedResponse(AgentState state, ServerConfigurationV4 serverConfigurationV4) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.state = state;
        this.configuration = serverConfigurationV4;
    }

    public final ServerConfigurationV4 getConfiguration() {
        return this.configuration;
    }

    public final AgentState getState() {
        return this.state;
    }
}
