package com.dynatrace.agent.communication;

import com.dynatrace.android.agent.communication.CommunicationManagerBridge;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.agent.util.Utility;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CommunicationManagerBridgeImpl.kt */
/* loaded from: classes.dex */
public final class CommunicationManagerBridgeImpl implements CommunicationManagerBridge {
    private final CommunicationManager communicationManager;

    public CommunicationManagerBridgeImpl(CommunicationManager communicationManager) {
        Intrinsics.checkNotNullParameter(communicationManager, "communicationManager");
        this.communicationManager = communicationManager;
    }

    @Override // com.dynatrace.android.agent.communication.CommunicationManagerBridge
    public void updateConfigurationInOneAgent(ServerConfiguration serverConfigurationV3) {
        Intrinsics.checkNotNullParameter(serverConfigurationV3, "serverConfigurationV3");
        this.communicationManager.updateV3Config(serverConfigurationV3);
    }

    @Override // com.dynatrace.android.agent.communication.CommunicationManagerBridge
    public void updateServerId(int i) {
        this.communicationManager.setServerId(Integer.valueOf(i));
        Utility.devLog("dtxCommunication", "received external server id update to: " + i);
    }
}
