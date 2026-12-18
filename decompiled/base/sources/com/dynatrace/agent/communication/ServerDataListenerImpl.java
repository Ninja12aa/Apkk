package com.dynatrace.agent.communication;

import com.dynatrace.agent.OneAgentConfiguration;
import com.dynatrace.agent.communication.api.AgentState;
import com.dynatrace.agent.communication.api.ServerDataListener;
import com.dynatrace.agent.di.SessionInformationProvider;
import com.dynatrace.agent.events.TracestateHeader;
import com.dynatrace.agent.metrics.SessionInformationMetrics;
import com.dynatrace.agent.storage.memory.DynamicConfigDataSource;
import com.dynatrace.agent.storage.preference.ServerConfigurationDataSource;
import com.dynatrace.agent.storage.preference.ServerConfigurationV4;
import com.dynatrace.android.agent.communication.ServerConfigurationListener;
import com.dynatrace.android.agent.conf.ConfigurationPublisher;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ServerDataListenerImpl.kt */
/* loaded from: classes.dex */
public final class ServerDataListenerImpl implements ServerDataListener {
    private final ConfigurationPublisher configurationPublisher;
    private final DynamicConfigDataSource dynamicConfigDataSource;
    private final ServerConfigurationListener legacyServerConfigurationListener;
    private final OneAgentConfiguration oneAgentConfiguration;
    private final ServerConfigurationDataSource serverConfigurationDataSource;
    private final SessionInformationProvider sessionInformationProvider;

    public ServerDataListenerImpl(ServerConfigurationListener legacyServerConfigurationListener, ServerConfigurationDataSource serverConfigurationDataSource, DynamicConfigDataSource dynamicConfigDataSource, ConfigurationPublisher configurationPublisher, SessionInformationProvider sessionInformationProvider, OneAgentConfiguration oneAgentConfiguration) {
        Intrinsics.checkNotNullParameter(legacyServerConfigurationListener, "legacyServerConfigurationListener");
        Intrinsics.checkNotNullParameter(serverConfigurationDataSource, "serverConfigurationDataSource");
        Intrinsics.checkNotNullParameter(dynamicConfigDataSource, "dynamicConfigDataSource");
        Intrinsics.checkNotNullParameter(configurationPublisher, "configurationPublisher");
        Intrinsics.checkNotNullParameter(sessionInformationProvider, "sessionInformationProvider");
        Intrinsics.checkNotNullParameter(oneAgentConfiguration, "oneAgentConfiguration");
        this.legacyServerConfigurationListener = legacyServerConfigurationListener;
        this.serverConfigurationDataSource = serverConfigurationDataSource;
        this.dynamicConfigDataSource = dynamicConfigDataSource;
        this.configurationPublisher = configurationPublisher;
        this.sessionInformationProvider = sessionInformationProvider;
        this.oneAgentConfiguration = oneAgentConfiguration;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.dynatrace.agent.communication.api.ServerDataListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object onConfigurationUpdate(AgentState agentState, ServerConfigurationV4 serverConfigurationV4, Continuation continuation) {
        ServerDataListenerImpl$onConfigurationUpdate$1 serverDataListenerImpl$onConfigurationUpdate$1;
        int i;
        SessionInformationMetrics collectSessionInfo;
        if (continuation instanceof ServerDataListenerImpl$onConfigurationUpdate$1) {
            serverDataListenerImpl$onConfigurationUpdate$1 = (ServerDataListenerImpl$onConfigurationUpdate$1) continuation;
            int i2 = serverDataListenerImpl$onConfigurationUpdate$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                serverDataListenerImpl$onConfigurationUpdate$1.label = i2 - Integer.MIN_VALUE;
                Object obj = serverDataListenerImpl$onConfigurationUpdate$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = serverDataListenerImpl$onConfigurationUpdate$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    collectSessionInfo = this.sessionInformationProvider.collectSessionInfo();
                    TracestateHeader.INSTANCE.setTracestateContext(serverConfigurationV4.getTracestateKeyPrefix(), collectSessionInfo.getInstanceId(), collectSessionInfo.getSessionId(), this.oneAgentConfiguration.getApplicationId());
                    this.legacyServerConfigurationListener.onAgentStateChanged(agentState);
                    this.dynamicConfigDataSource.setAgentState(agentState);
                    ServerConfigurationDataSource serverConfigurationDataSource = this.serverConfigurationDataSource;
                    serverDataListenerImpl$onConfigurationUpdate$1.L$0 = this;
                    serverDataListenerImpl$onConfigurationUpdate$1.L$1 = serverConfigurationV4;
                    serverDataListenerImpl$onConfigurationUpdate$1.L$2 = collectSessionInfo;
                    serverDataListenerImpl$onConfigurationUpdate$1.label = 1;
                    if (serverConfigurationDataSource.setServerConfiguration(serverConfigurationV4, serverDataListenerImpl$onConfigurationUpdate$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    SessionInformationMetrics sessionInformationMetrics = (SessionInformationMetrics) serverDataListenerImpl$onConfigurationUpdate$1.L$2;
                    serverConfigurationV4 = (ServerConfigurationV4) serverDataListenerImpl$onConfigurationUpdate$1.L$1;
                    ServerDataListenerImpl serverDataListenerImpl = (ServerDataListenerImpl) serverDataListenerImpl$onConfigurationUpdate$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    collectSessionInfo = sessionInformationMetrics;
                    this = serverDataListenerImpl;
                }
                this.configurationPublisher.notify(MapsKt.mapOf(TuplesKt.to(ConfigurationPublisher.ConfigChange.IS_TOUCHES_ENABLED, Boxing.boxBoolean(serverConfigurationV4.isTouchUserInteractionEnabled())), TuplesKt.to(ConfigurationPublisher.ConfigChange.TRACESTATE_KEY_PREFIX, serverConfigurationV4.getTracestateKeyPrefix()), TuplesKt.to(ConfigurationPublisher.ConfigChange.INSTANCE_ID, collectSessionInfo.getInstanceId()), TuplesKt.to(ConfigurationPublisher.ConfigChange.SESSION_ID, collectSessionInfo.getSessionId()), TuplesKt.to(ConfigurationPublisher.ConfigChange.APPLICATION_ID, this.oneAgentConfiguration.getApplicationId())));
                return Unit.INSTANCE;
            }
        }
        serverDataListenerImpl$onConfigurationUpdate$1 = new ServerDataListenerImpl$onConfigurationUpdate$1(this, continuation);
        Object obj2 = serverDataListenerImpl$onConfigurationUpdate$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = serverDataListenerImpl$onConfigurationUpdate$1.label;
        if (i != 0) {
        }
        this.configurationPublisher.notify(MapsKt.mapOf(TuplesKt.to(ConfigurationPublisher.ConfigChange.IS_TOUCHES_ENABLED, Boxing.boxBoolean(serverConfigurationV4.isTouchUserInteractionEnabled())), TuplesKt.to(ConfigurationPublisher.ConfigChange.TRACESTATE_KEY_PREFIX, serverConfigurationV4.getTracestateKeyPrefix()), TuplesKt.to(ConfigurationPublisher.ConfigChange.INSTANCE_ID, collectSessionInfo.getInstanceId()), TuplesKt.to(ConfigurationPublisher.ConfigChange.SESSION_ID, collectSessionInfo.getSessionId()), TuplesKt.to(ConfigurationPublisher.ConfigChange.APPLICATION_ID, this.oneAgentConfiguration.getApplicationId())));
        return Unit.INSTANCE;
    }

    @Override // com.dynatrace.agent.communication.api.ServerDataListener
    public Object onConfigurationV3Update(ServerConfiguration serverConfiguration, Continuation continuation) {
        this.legacyServerConfigurationListener.onServerConfigurationChanged(serverConfiguration);
        return Unit.INSTANCE;
    }
}
