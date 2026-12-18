package com.dynatrace.agent;

import com.dynatrace.agent.common.connectivity.LocalBuild;
import com.dynatrace.agent.communication.CommunicationManager;
import com.dynatrace.agent.di.SessionInformationProvider;
import com.dynatrace.agent.events.TracestateHeader;
import com.dynatrace.agent.exitreason.ExitReasonProcessor;
import com.dynatrace.agent.metrics.MetricsRepository;
import com.dynatrace.agent.metrics.SessionInformationMetrics;
import com.dynatrace.agent.storage.db.EndPointInfo;
import com.dynatrace.agent.storage.db.EventDatabaseDataSource;
import com.dynatrace.agent.storage.preference.EndPointInfoDataSource;
import com.dynatrace.agent.storage.preference.ServerConfigurationDataSource;
import com.dynatrace.agent.storage.preference.ServerConfigurationV4;
import com.dynatrace.android.agent.conf.ConfigurationPublisher;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.agent.util.Utility;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OneAgentStartupImpl.kt */
/* loaded from: classes.dex */
final class OneAgentStartupImpl$start$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ServerConfiguration $serverConfigurationV3;
    Object L$0;
    int label;
    final /* synthetic */ OneAgentStartupImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneAgentStartupImpl$start$1(OneAgentStartupImpl oneAgentStartupImpl, ServerConfiguration serverConfiguration, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oneAgentStartupImpl;
        this.$serverConfigurationV3 = serverConfiguration;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OneAgentStartupImpl$start$1(this.this$0, this.$serverConfigurationV3, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((OneAgentStartupImpl$start$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x012d, code lost:
    
        if (r1.start(r7, r3, r6) == r0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x010f, code lost:
    
        if (r7.setEndPointInfo(r1, r6) == r0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00f9, code lost:
    
        if (r7.clearPreferences(r6) == r0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00e9, code lost:
    
        if (r7.resetServerConfiguration(r6) == r0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c4, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7, r1.getUrl()) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d8, code lost:
    
        if (r7.deleteAll(r6) == r0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x006c, code lost:
    
        if (r7 == r0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x005b, code lost:
    
        if (r7.preloadServerConfiguration(r6) == r0) goto L43;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0008. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:10:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0180  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MetricsRepository metricsRepository;
        ServerConfigurationDataSource serverConfigurationDataSource;
        EndPointInfoDataSource endPointInfoDataSource;
        EndPointInfo endPointInfo;
        EndPointInfo endPointInfo2;
        EventDatabaseDataSource eventDatabaseDataSource;
        EndPointInfo endPointInfo3;
        ServerConfigurationDataSource serverConfigurationDataSource2;
        EndPointInfoDataSource endPointInfoDataSource2;
        EndPointInfoDataSource endPointInfoDataSource3;
        EndPointInfo endPointInfo4;
        ServerConfigurationDataSource serverConfigurationDataSource3;
        ServerConfigurationV4 serverConfiguration;
        CommunicationManager communicationManager;
        ExitReasonProcessor exitReasonProcessor;
        ServerConfigurationV4 serverConfigurationV4;
        SessionInformationProvider sessionInformationProvider;
        SessionInformationMetrics collectSessionInfo;
        OneAgentConfiguration oneAgentConfiguration;
        ConfigurationPublisher configurationPublisher;
        OneAgentConfiguration oneAgentConfiguration2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                metricsRepository = this.this$0.metricsRepository;
                metricsRepository.runPeriodicMetricsUpdate$com_dynatrace_agent_release();
                serverConfigurationDataSource = this.this$0.serverConfigurationDataSource;
                this.label = 1;
                break;
            case 1:
                ResultKt.throwOnFailure(obj);
                endPointInfoDataSource = this.this$0.endPointInfoDataSource;
                this.label = 2;
                obj = endPointInfoDataSource.getEndPointInfo(this);
                break;
            case 2:
                ResultKt.throwOnFailure(obj);
                EndPointInfo endPointInfo5 = (EndPointInfo) obj;
                StringBuilder sb = new StringBuilder();
                sb.append("start OneAgent, serverConfiguration: ");
                sb.append(this.$serverConfigurationV3);
                sb.append(", localEndPoint: ");
                sb.append(endPointInfo5);
                sb.append(", activeEndPoint: ");
                endPointInfo = this.this$0.activeEndPoint;
                sb.append(endPointInfo);
                Utility.devLog("dtxStartStop", sb.toString());
                String applicationId = endPointInfo5.getApplicationId();
                endPointInfo2 = this.this$0.activeEndPoint;
                if (Intrinsics.areEqual(applicationId, endPointInfo2.getApplicationId())) {
                    String url = endPointInfo5.getUrl();
                    endPointInfo3 = this.this$0.activeEndPoint;
                    break;
                }
                Utility.devLog("dtxStartStop", "start OneAgent, clear data because of different endpoint");
                eventDatabaseDataSource = this.this$0.eventDatabaseDataSource;
                this.label = 3;
                break;
            case 3:
                ResultKt.throwOnFailure(obj);
                serverConfigurationDataSource2 = this.this$0.serverConfigurationDataSource;
                this.label = 4;
                break;
            case 4:
                ResultKt.throwOnFailure(obj);
                endPointInfoDataSource2 = this.this$0.endPointInfoDataSource;
                this.label = 5;
                break;
            case 5:
                ResultKt.throwOnFailure(obj);
                endPointInfoDataSource3 = this.this$0.endPointInfoDataSource;
                endPointInfo4 = this.this$0.activeEndPoint;
                this.label = 6;
                break;
            case 6:
                ResultKt.throwOnFailure(obj);
                serverConfigurationDataSource3 = this.this$0.serverConfigurationDataSource;
                serverConfiguration = serverConfigurationDataSource3.getServerConfiguration();
                communicationManager = this.this$0.communicationManager;
                ServerConfiguration serverConfiguration2 = this.$serverConfigurationV3;
                this.L$0 = serverConfiguration;
                this.label = 7;
                break;
            case 7:
                ServerConfigurationV4 serverConfigurationV42 = (ServerConfigurationV4) this.L$0;
                ResultKt.throwOnFailure(obj);
                serverConfiguration = serverConfigurationV42;
                LocalBuild localBuild = LocalBuild.INSTANCE;
                if (localBuild.getVersionSdk() < 30) {
                    Utility.devLog("dtxStartStop", "ANR and native crash reporting deactivated for API level " + localBuild.getVersionSdk());
                    sessionInformationProvider = this.this$0.sessionInformationProvider;
                    collectSessionInfo = sessionInformationProvider.collectSessionInfo();
                    if (Intrinsics.areEqual(collectSessionInfo, SessionInformationMetrics.NO_SESSION)) {
                    }
                    return Unit.INSTANCE;
                }
                exitReasonProcessor = this.this$0.exitReasonProcessor;
                this.L$0 = serverConfiguration;
                this.label = 8;
                if (exitReasonProcessor.process(this) != coroutine_suspended) {
                    serverConfigurationV4 = serverConfiguration;
                    serverConfiguration = serverConfigurationV4;
                    sessionInformationProvider = this.this$0.sessionInformationProvider;
                    collectSessionInfo = sessionInformationProvider.collectSessionInfo();
                    if (Intrinsics.areEqual(collectSessionInfo, SessionInformationMetrics.NO_SESSION)) {
                        Utility.devLog("dtxStartStop", "no session available, cannot inform configuration subscribers");
                    } else {
                        TracestateHeader tracestateHeader = TracestateHeader.INSTANCE;
                        String tracestateKeyPrefix = serverConfiguration.getTracestateKeyPrefix();
                        String instanceId = collectSessionInfo.getInstanceId();
                        String sessionId = collectSessionInfo.getSessionId();
                        oneAgentConfiguration = this.this$0.oneAgentConfiguration;
                        tracestateHeader.setTracestateContext(tracestateKeyPrefix, instanceId, sessionId, oneAgentConfiguration.getApplicationId());
                        configurationPublisher = this.this$0.configurationPublisher;
                        Pair pair = TuplesKt.to(ConfigurationPublisher.ConfigChange.IS_TOUCHES_ENABLED, Boxing.boxBoolean(serverConfiguration.isTouchUserInteractionEnabled()));
                        Pair pair2 = TuplesKt.to(ConfigurationPublisher.ConfigChange.TRACESTATE_KEY_PREFIX, serverConfiguration.getTracestateKeyPrefix());
                        Pair pair3 = TuplesKt.to(ConfigurationPublisher.ConfigChange.INSTANCE_ID, collectSessionInfo.getInstanceId());
                        Pair pair4 = TuplesKt.to(ConfigurationPublisher.ConfigChange.SESSION_ID, collectSessionInfo.getSessionId());
                        ConfigurationPublisher.ConfigChange configChange = ConfigurationPublisher.ConfigChange.APPLICATION_ID;
                        oneAgentConfiguration2 = this.this$0.oneAgentConfiguration;
                        configurationPublisher.notify(MapsKt.mapOf(pair, pair2, pair3, pair4, TuplesKt.to(configChange, oneAgentConfiguration2.getApplicationId())));
                    }
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            case 8:
                serverConfigurationV4 = (ServerConfigurationV4) this.L$0;
                ResultKt.throwOnFailure(obj);
                serverConfiguration = serverConfigurationV4;
                sessionInformationProvider = this.this$0.sessionInformationProvider;
                collectSessionInfo = sessionInformationProvider.collectSessionInfo();
                if (Intrinsics.areEqual(collectSessionInfo, SessionInformationMetrics.NO_SESSION)) {
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
