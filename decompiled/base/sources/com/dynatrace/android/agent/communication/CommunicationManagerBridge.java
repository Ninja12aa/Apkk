package com.dynatrace.android.agent.communication;

import com.dynatrace.android.agent.conf.ServerConfiguration;

/* loaded from: classes.dex */
public interface CommunicationManagerBridge {
    void updateConfigurationInOneAgent(ServerConfiguration serverConfiguration);

    void updateServerId(int i);
}
