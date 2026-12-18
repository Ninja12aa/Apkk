package com.dynatrace.agent.communication.api;

import com.dynatrace.agent.storage.preference.ServerConfigurationV4;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import kotlin.coroutines.Continuation;

/* compiled from: ServerDataListener.kt */
/* loaded from: classes.dex */
public interface ServerDataListener {
    Object onConfigurationUpdate(AgentState agentState, ServerConfigurationV4 serverConfigurationV4, Continuation continuation);

    Object onConfigurationV3Update(ServerConfiguration serverConfiguration, Continuation continuation);
}
