package com.dynatrace.agent.communication;

import com.dynatrace.agent.communication.api.AgentState;
import com.dynatrace.agent.storage.preference.ServerConfigurationV4;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LocalServerData.kt */
/* loaded from: classes.dex */
public final class LocalServerData {
    private final ServerConfigurationV4 config;
    private final ServerConfiguration configV3;
    private final AgentState state;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalServerData)) {
            return false;
        }
        LocalServerData localServerData = (LocalServerData) obj;
        return Intrinsics.areEqual(this.state, localServerData.state) && Intrinsics.areEqual(this.config, localServerData.config) && Intrinsics.areEqual(this.configV3, localServerData.configV3);
    }

    public int hashCode() {
        return (((this.state.hashCode() * 31) + this.config.hashCode()) * 31) + this.configV3.hashCode();
    }

    public String toString() {
        return "LocalServerData(state=" + this.state + ", config=" + this.config + ", configV3=" + this.configV3 + ')';
    }

    public LocalServerData(AgentState state, ServerConfigurationV4 config, ServerConfiguration configV3) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(configV3, "configV3");
        this.state = state;
        this.config = config;
        this.configV3 = configV3;
    }

    public final AgentState getState() {
        return this.state;
    }

    public final ServerConfigurationV4 getConfig() {
        return this.config;
    }

    public final ServerConfiguration getConfigV3() {
        return this.configV3;
    }
}
