package com.dynatrace.agent.communication;

import com.dynatrace.agent.common.connectivity.NetworkConnectivityChecker;
import com.dynatrace.agent.communication.CommunicationState;
import com.dynatrace.agent.communication.api.AgentState;
import com.dynatrace.agent.communication.api.ServerDataListener;
import com.dynatrace.agent.communication.mapper.DbRecordsToRequestBodyMapperImpl;
import com.dynatrace.agent.communication.network.datasource.ConfigRequest;
import com.dynatrace.agent.communication.network.datasource.DataRequest;
import com.dynatrace.agent.communication.network.datasource.NetworkDataSource;
import com.dynatrace.agent.communication.network.response.ResponseResult;
import com.dynatrace.agent.communication.preprocessing.DispatchableData;
import com.dynatrace.agent.communication.preprocessing.DispatchableDataProvider;
import com.dynatrace.agent.communication.preprocessing.ToDataRequestMapper;
import com.dynatrace.agent.storage.db.EndPointInfo;
import com.dynatrace.agent.storage.preference.ServerConfigurationV4;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.agent.util.Utility;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: CommunicationManagerImpl.kt */
/* loaded from: classes.dex */
public final class CommunicationManagerImpl implements CommunicationManager {
    private Job connectionStateJob;
    private final NetworkConnectivityChecker connectivityChecker;
    private final CoroutineScope coroutineScope;
    private CommunicationState currentCommunicationState;
    private final RequestScheduler dispatchScheduler;
    private final DispatchableDataProvider dispatchableDataProvider;
    private final NetworkDataSource networkDataSource;
    private final CommunicationContextTaskScheduler repetitiveTaskScheduler;
    private final DbRecordsToRequestBodyMapperImpl requestBodyMapper;
    private final ResponseProcessor responseProcessor;
    private final RetryManager retryManager;
    private final ServerDataListener serverDataListener;
    private ServerDataMaintainer serverDataMaintainer;
    private volatile Integer serverId;
    private final ToDataRequestMapper toDataRequestMapper;

    public CommunicationManagerImpl(NetworkDataSource networkDataSource, DispatchableDataProvider dispatchableDataProvider, ResponseProcessor responseProcessor, ServerDataListener serverDataListener, CoroutineScope coroutineScope, NetworkConnectivityChecker connectivityChecker) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        Intrinsics.checkNotNullParameter(dispatchableDataProvider, "dispatchableDataProvider");
        Intrinsics.checkNotNullParameter(responseProcessor, "responseProcessor");
        Intrinsics.checkNotNullParameter(serverDataListener, "serverDataListener");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(connectivityChecker, "connectivityChecker");
        this.networkDataSource = networkDataSource;
        this.dispatchableDataProvider = dispatchableDataProvider;
        this.responseProcessor = responseProcessor;
        this.serverDataListener = serverDataListener;
        this.coroutineScope = coroutineScope;
        this.connectivityChecker = connectivityChecker;
        this.dispatchScheduler = new RequestScheduler(coroutineScope);
        this.repetitiveTaskScheduler = new CommunicationContextTaskScheduler(coroutineScope, 0L, 2, null);
        RetryManager retryManager = new RetryManager();
        this.retryManager = retryManager;
        DbRecordsToRequestBodyMapperImpl dbRecordsToRequestBodyMapperImpl = new DbRecordsToRequestBodyMapperImpl(1);
        this.requestBodyMapper = dbRecordsToRequestBodyMapperImpl;
        this.toDataRequestMapper = new ToDataRequestMapper(dbRecordsToRequestBodyMapperImpl, retryManager);
        this.currentCommunicationState = CommunicationState.Off.INSTANCE;
    }

    @Override // com.dynatrace.agent.communication.CommunicationManager
    public Integer getServerId() {
        return this.serverId;
    }

    @Override // com.dynatrace.agent.communication.CommunicationManager
    public void setServerId(Integer num) {
        this.serverId = num;
    }

    @Override // com.dynatrace.agent.communication.CommunicationManager
    public Object start(ServerConfigurationV4 serverConfigurationV4, ServerConfiguration serverConfiguration, Continuation continuation) {
        Job launch$default;
        LocalServerData localServerData = new LocalServerData(AgentState.Disabled.INSTANCE, serverConfigurationV4, serverConfiguration);
        Utility.devLog("dtxCommunication", "launching BPv4 communication with initial " + localServerData);
        this.serverDataMaintainer = new ServerDataMaintainer(localServerData, this.serverDataListener);
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new CommunicationManagerImpl$start$2(this, null), 3, null);
        this.connectionStateJob = launch$default;
        scheduleNextCommunicationAttempt$com_dynatrace_agent_release(new CommunicationContext(Duration.Companion.m492getZEROUwyO8pc(), new CommunicationState.ConfigAwaiting(CommunicationState.ConnectionStatus.READY), null, null));
        return Unit.INSTANCE;
    }

    @Override // com.dynatrace.agent.communication.CommunicationManager
    public void updateV3Config(ServerConfiguration config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.serverDataMaintainer != null) {
            BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new CommunicationManagerImpl$updateV3Config$1(this, config, null), 3, null);
        }
    }

    @Override // com.dynatrace.agent.communication.CommunicationManager
    public void flush() {
        CommunicationState communicationState = this.currentCommunicationState;
        if ((communicationState instanceof CommunicationState.Waiting) && ((CommunicationState.Waiting) communicationState).getConnectionStatus() != CommunicationState.ConnectionStatus.PAUSE_AFTER_TOO_MANY_REQUESTS) {
            Utility.devLog("dtxCommunication", "flush invoked");
            scheduleNextCommunicationAttempt$com_dynatrace_agent_release(new CommunicationContext(Duration.Companion.m492getZEROUwyO8pc(), communicationState, null, null));
        } else {
            Utility.devLog("dtxCommunication", "flush rejected because of state: " + communicationState);
        }
    }

    public final void scheduleNextCommunicationAttempt$com_dynatrace_agent_release(CommunicationContext communicationContext) {
        Intrinsics.checkNotNullParameter(communicationContext, "communicationContext");
        Utility.devLog("dtxCommunication", "heartbeat: next communication attempt scheduled with " + communicationContext);
        this.currentCommunicationState = communicationContext.getCommState();
        this.repetitiveTaskScheduler.scheduleTask$com_dynatrace_agent_release(communicationContext.getCommState(), new CommunicationManagerImpl$scheduleNextCommunicationAttempt$1(this, null));
        if (communicationContext.getCommState() instanceof CommunicationState.Off) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new CommunicationManagerImpl$scheduleNextCommunicationAttempt$2(this, communicationContext, null), 3, null);
    }

    @Override // com.dynatrace.agent.communication.CommunicationManager
    public void stopCommunication() {
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new CommunicationManagerImpl$stopCommunication$1(this, null), 3, null);
        this.currentCommunicationState = CommunicationState.Off.INSTANCE;
        Utility.devLog("dtxCommunication", "terminated agent communication");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0094 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object obtainConfiguration(Continuation continuation) {
        CommunicationManagerImpl$obtainConfiguration$1 communicationManagerImpl$obtainConfiguration$1;
        int i;
        EndPointInfo activeEndpoint;
        CommunicationManagerImpl communicationManagerImpl;
        ResponseProcessor responseProcessor;
        if (continuation instanceof CommunicationManagerImpl$obtainConfiguration$1) {
            communicationManagerImpl$obtainConfiguration$1 = (CommunicationManagerImpl$obtainConfiguration$1) continuation;
            int i2 = communicationManagerImpl$obtainConfiguration$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                communicationManagerImpl$obtainConfiguration$1.label = i2 - Integer.MIN_VALUE;
                Object obj = communicationManagerImpl$obtainConfiguration$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = communicationManagerImpl$obtainConfiguration$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    activeEndpoint = this.dispatchableDataProvider.getActiveEndpoint();
                    ResponseProcessor responseProcessor2 = this.responseProcessor;
                    NetworkDataSource networkDataSource = this.networkDataSource;
                    ServerDataMaintainer serverDataMaintainer = this.serverDataMaintainer;
                    if (serverDataMaintainer == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("serverDataMaintainer");
                        serverDataMaintainer = null;
                    }
                    ConfigRequest configRequest = new ConfigRequest(activeEndpoint, serverDataMaintainer.localServerData$com_dynatrace_agent_release(), this.retryManager.get(activeEndpoint), getServerId());
                    communicationManagerImpl$obtainConfiguration$1.L$0 = this;
                    communicationManagerImpl$obtainConfiguration$1.L$1 = activeEndpoint;
                    communicationManagerImpl$obtainConfiguration$1.L$2 = responseProcessor2;
                    communicationManagerImpl$obtainConfiguration$1.label = 1;
                    Object executeConfigRequest = networkDataSource.executeConfigRequest(configRequest, communicationManagerImpl$obtainConfiguration$1);
                    if (executeConfigRequest != coroutine_suspended) {
                        communicationManagerImpl = this;
                        responseProcessor = responseProcessor2;
                        obj = executeConfigRequest;
                    }
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                responseProcessor = (ResponseProcessor) communicationManagerImpl$obtainConfiguration$1.L$2;
                activeEndpoint = (EndPointInfo) communicationManagerImpl$obtainConfiguration$1.L$1;
                communicationManagerImpl = (CommunicationManagerImpl) communicationManagerImpl$obtainConfiguration$1.L$0;
                ResultKt.throwOnFailure(obj);
                RetryManager retryManager = communicationManagerImpl.retryManager;
                communicationManagerImpl$obtainConfiguration$1.L$0 = null;
                communicationManagerImpl$obtainConfiguration$1.L$1 = null;
                communicationManagerImpl$obtainConfiguration$1.L$2 = null;
                communicationManagerImpl$obtainConfiguration$1.label = 2;
                Object handleConfigResponse = responseProcessor.handleConfigResponse((ResponseResult) obj, activeEndpoint, retryManager, communicationManagerImpl$obtainConfiguration$1);
                return handleConfigResponse != coroutine_suspended ? coroutine_suspended : handleConfigResponse;
            }
        }
        communicationManagerImpl$obtainConfiguration$1 = new CommunicationManagerImpl$obtainConfiguration$1(this, continuation);
        Object obj2 = communicationManagerImpl$obtainConfiguration$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = communicationManagerImpl$obtainConfiguration$1.label;
        if (i != 0) {
        }
        RetryManager retryManager2 = communicationManagerImpl.retryManager;
        communicationManagerImpl$obtainConfiguration$1.L$0 = null;
        communicationManagerImpl$obtainConfiguration$1.L$1 = null;
        communicationManagerImpl$obtainConfiguration$1.L$2 = null;
        communicationManagerImpl$obtainConfiguration$1.label = 2;
        Object handleConfigResponse2 = responseProcessor.handleConfigResponse((ResponseResult) obj2, activeEndpoint, retryManager2, communicationManagerImpl$obtainConfiguration$1);
        if (handleConfigResponse2 != coroutine_suspended2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0087, code lost:
    
        if (r1 == r0) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object dispatchData(Continuation continuation) {
        CommunicationManagerImpl$dispatchData$1 communicationManagerImpl$dispatchData$1;
        int i;
        LocalServerData localServerData$com_dynatrace_agent_release;
        Object selectData;
        DispatchableData dispatchableData;
        DataRequest dataRequest;
        DispatchableData dispatchableData2;
        boolean z;
        CommunicationManagerImpl communicationManagerImpl;
        if (continuation instanceof CommunicationManagerImpl$dispatchData$1) {
            communicationManagerImpl$dispatchData$1 = (CommunicationManagerImpl$dispatchData$1) continuation;
            int i2 = communicationManagerImpl$dispatchData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                communicationManagerImpl$dispatchData$1.label = i2 - Integer.MIN_VALUE;
                CommunicationManagerImpl$dispatchData$1 communicationManagerImpl$dispatchData$12 = communicationManagerImpl$dispatchData$1;
                Object obj = communicationManagerImpl$dispatchData$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = communicationManagerImpl$dispatchData$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ServerDataMaintainer serverDataMaintainer = this.serverDataMaintainer;
                    if (serverDataMaintainer == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("serverDataMaintainer");
                        serverDataMaintainer = null;
                    }
                    localServerData$com_dynatrace_agent_release = serverDataMaintainer.localServerData$com_dynatrace_agent_release();
                    communicationManagerImpl$dispatchData$12.L$0 = this;
                    communicationManagerImpl$dispatchData$12.L$1 = localServerData$com_dynatrace_agent_release;
                    communicationManagerImpl$dispatchData$12.label = 1;
                    selectData = this.dispatchableDataProvider.selectData(localServerData$com_dynatrace_agent_release.getConfig().getMaxBeaconSizeKib() * 1024, communicationManagerImpl$dispatchData$12);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        boolean z2 = communicationManagerImpl$dispatchData$12.Z$0;
                        dataRequest = (DataRequest) communicationManagerImpl$dispatchData$12.L$2;
                        dispatchableData2 = (DispatchableData) communicationManagerImpl$dispatchData$12.L$1;
                        communicationManagerImpl = (CommunicationManagerImpl) communicationManagerImpl$dispatchData$12.L$0;
                        ResultKt.throwOnFailure(obj);
                        z = z2;
                        DataRequest dataRequest2 = dataRequest;
                        ResponseProcessor responseProcessor = communicationManagerImpl.responseProcessor;
                        EndPointInfo endPointInfo = dataRequest2.getEndPointInfo();
                        List data = dispatchableData2.getData();
                        RetryManager retryManager = communicationManagerImpl.retryManager;
                        communicationManagerImpl$dispatchData$12.L$0 = null;
                        communicationManagerImpl$dispatchData$12.L$1 = null;
                        communicationManagerImpl$dispatchData$12.L$2 = null;
                        communicationManagerImpl$dispatchData$12.label = 3;
                        Object handleDataResponse = responseProcessor.handleDataResponse((ResponseResult) obj, endPointInfo, data, retryManager, z, communicationManagerImpl$dispatchData$12);
                        return handleDataResponse != coroutine_suspended ? coroutine_suspended : handleDataResponse;
                    }
                    LocalServerData localServerData = (LocalServerData) communicationManagerImpl$dispatchData$12.L$1;
                    CommunicationManagerImpl communicationManagerImpl2 = (CommunicationManagerImpl) communicationManagerImpl$dispatchData$12.L$0;
                    ResultKt.throwOnFailure(obj);
                    localServerData$com_dynatrace_agent_release = localServerData;
                    this = communicationManagerImpl2;
                    selectData = obj;
                }
                Pair pair = (Pair) selectData;
                dispatchableData = (DispatchableData) pair.component1();
                boolean booleanValue = ((Boolean) pair.component2()).booleanValue();
                if (dispatchableData == null) {
                    DataRequest from = this.toDataRequestMapper.from(dispatchableData, localServerData$com_dynatrace_agent_release, this.getServerId());
                    NetworkDataSource networkDataSource = this.networkDataSource;
                    communicationManagerImpl$dispatchData$12.L$0 = this;
                    communicationManagerImpl$dispatchData$12.L$1 = dispatchableData;
                    communicationManagerImpl$dispatchData$12.L$2 = from;
                    communicationManagerImpl$dispatchData$12.Z$0 = booleanValue;
                    communicationManagerImpl$dispatchData$12.label = 2;
                    Object executeDataRequest = networkDataSource.executeDataRequest(from, communicationManagerImpl$dispatchData$12);
                    if (executeDataRequest != coroutine_suspended) {
                        dataRequest = from;
                        obj = executeDataRequest;
                        dispatchableData2 = dispatchableData;
                        z = booleanValue;
                        communicationManagerImpl = this;
                        DataRequest dataRequest22 = dataRequest;
                        ResponseProcessor responseProcessor2 = communicationManagerImpl.responseProcessor;
                        EndPointInfo endPointInfo2 = dataRequest22.getEndPointInfo();
                        List data2 = dispatchableData2.getData();
                        RetryManager retryManager2 = communicationManagerImpl.retryManager;
                        communicationManagerImpl$dispatchData$12.L$0 = null;
                        communicationManagerImpl$dispatchData$12.L$1 = null;
                        communicationManagerImpl$dispatchData$12.L$2 = null;
                        communicationManagerImpl$dispatchData$12.label = 3;
                        Object handleDataResponse2 = responseProcessor2.handleDataResponse((ResponseResult) obj, endPointInfo2, data2, retryManager2, z, communicationManagerImpl$dispatchData$12);
                        if (handleDataResponse2 != coroutine_suspended) {
                        }
                    }
                }
                long mo167ageOfLastConfigUwyO8pc = this.responseProcessor.mo167ageOfLastConfigUwyO8pc();
                Duration.Companion companion = Duration.Companion;
                if (Duration.m459compareToLRDsOJo(mo167ageOfLastConfigUwyO8pc, DurationKt.toDuration(2, DurationUnit.HOURS)) >= 0) {
                    Utility.devLog("dtxCommunication", "request new config after 2hr timeout");
                    return new CommunicationContext(Duration.Companion.m492getZEROUwyO8pc(), new CommunicationState.ConfigAwaiting(null, 1, null), null, null);
                }
                return new CommunicationContext(CommunicationManagerImplKt.getDEFAULT_SCHEDULING_TIME(), new CommunicationState.Waiting(null, 1, null), null, null);
            }
        }
        communicationManagerImpl$dispatchData$1 = new CommunicationManagerImpl$dispatchData$1(this, continuation);
        CommunicationManagerImpl$dispatchData$1 communicationManagerImpl$dispatchData$122 = communicationManagerImpl$dispatchData$1;
        Object obj2 = communicationManagerImpl$dispatchData$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = communicationManagerImpl$dispatchData$122.label;
        if (i != 0) {
        }
        Pair pair2 = (Pair) selectData;
        dispatchableData = (DispatchableData) pair2.component1();
        boolean booleanValue2 = ((Boolean) pair2.component2()).booleanValue();
        if (dispatchableData == null) {
        }
    }
}
