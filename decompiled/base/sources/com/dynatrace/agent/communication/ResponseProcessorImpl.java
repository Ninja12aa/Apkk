package com.dynatrace.agent.communication;

import com.dynatrace.agent.common.time.TimeProvider;
import com.dynatrace.agent.communication.CommunicationState;
import com.dynatrace.agent.communication.api.AgentState;
import com.dynatrace.agent.communication.api.ServerDataUpdate;
import com.dynatrace.agent.communication.network.model.RetryInfo;
import com.dynatrace.agent.communication.network.response.ResponseResult;
import com.dynatrace.agent.storage.db.EndPointInfo;
import com.dynatrace.agent.storage.db.EventDatabaseDataSource;
import com.dynatrace.android.agent.util.Utility;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* compiled from: ResponseProcessorImpl.kt */
/* loaded from: classes.dex */
public final class ResponseProcessorImpl implements ResponseProcessor {
    private final EventDatabaseDataSource eventDatabase;
    private long lastConfigurationReceptionTimeMs;
    private final TimeProvider timeProvider;

    public ResponseProcessorImpl(EventDatabaseDataSource eventDatabase, TimeProvider timeProvider) {
        Intrinsics.checkNotNullParameter(eventDatabase, "eventDatabase");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.eventDatabase = eventDatabase;
        this.timeProvider = timeProvider;
    }

    @Override // com.dynatrace.agent.communication.ResponseProcessor
    /* renamed from: ageOfLastConfig-UwyO8pc */
    public long mo167ageOfLastConfigUwyO8pc() {
        Duration.Companion companion = Duration.Companion;
        long millisSinceEpoch = this.timeProvider.millisSinceEpoch();
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        return Duration.m483minusLRDsOJo(DurationKt.toDuration(millisSinceEpoch, durationUnit), DurationKt.toDuration(this.lastConfigurationReceptionTimeMs, durationUnit));
    }

    @Override // com.dynatrace.agent.communication.ResponseProcessor
    public Object handleConfigResponse(ResponseResult responseResult, EndPointInfo endPointInfo, RetryManager retryManager, Continuation continuation) {
        if (responseResult instanceof ResponseResult.Retry) {
            return obtainContextForError((ResponseResult.Retry) responseResult, endPointInfo, retryManager, new CommunicationState.ConfigAwaiting(CommunicationState.ConnectionStatus.RETRYING), continuation);
        }
        if (responseResult instanceof ResponseResult.TooManyRequests) {
            return m170obtainDisabledContextbz6L7rs$default(this, ((ResponseResult.TooManyRequests) responseResult).m171getDelayUwyO8pc(), new CommunicationState.ConfigAwaiting(CommunicationState.ConnectionStatus.PAUSE_AFTER_TOO_MANY_REQUESTS), endPointInfo, retryManager, null, continuation, 16, null);
        }
        if (responseResult instanceof ResponseResult.Success) {
            return obtainContextForSuccess((ResponseResult.Success) responseResult, endPointInfo, retryManager, new ResponseProcessorImpl$handleConfigResponse$2(this, null), continuation);
        }
        if (responseResult instanceof ResponseResult.UnexpectedError) {
            return m170obtainDisabledContextbz6L7rs$default(this, 0L, null, endPointInfo, retryManager, null, continuation, 19, null);
        }
        if (!(responseResult instanceof ResponseResult.RetryExecution)) {
            throw new NoWhenBranchMatchedException();
        }
        return obtainContextForNoConnectivity(retryManager, endPointInfo, (ResponseResult.RetryExecution) responseResult, new CommunicationState.ConfigAwaiting(CommunicationState.ConnectionStatus.RETRYING));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CommunicationContext contextForValidConfigRequestResponse(ServerDataUpdate serverDataUpdate) {
        if (!Intrinsics.areEqual(serverDataUpdate.getState(), AgentState.Disabled.INSTANCE)) {
            return new CommunicationContext(Duration.Companion.m492getZEROUwyO8pc(), new CommunicationState.Waiting(null, 1, null), serverDataUpdate, null);
        }
        Utility.devLog("dtxCommunication", "response handling: disable agent due to AgentState in config response");
        return new CommunicationContext(RetryManagerKt.getDISABLE_AGENT_TIME(), CommunicationState.Inactive.INSTANCE, serverDataUpdate, null);
    }

    @Override // com.dynatrace.agent.communication.ResponseProcessor
    public Object handleDataResponse(ResponseResult responseResult, EndPointInfo endPointInfo, List list, RetryManager retryManager, boolean z, Continuation continuation) {
        if (responseResult instanceof ResponseResult.Retry) {
            return obtainContextForError((ResponseResult.Retry) responseResult, endPointInfo, retryManager, new CommunicationState.Waiting(CommunicationState.ConnectionStatus.RETRYING), continuation);
        }
        if (responseResult instanceof ResponseResult.TooManyRequests) {
            return m170obtainDisabledContextbz6L7rs$default(this, ((ResponseResult.TooManyRequests) responseResult).m171getDelayUwyO8pc(), new CommunicationState.ConfigAwaiting(CommunicationState.ConnectionStatus.PAUSE_AFTER_TOO_MANY_REQUESTS), endPointInfo, retryManager, null, continuation, 16, null);
        }
        if (responseResult instanceof ResponseResult.Success) {
            return obtainContextForSuccess((ResponseResult.Success) responseResult, endPointInfo, retryManager, new ResponseProcessorImpl$handleDataResponse$2(this, list, z, null), continuation);
        }
        if (responseResult instanceof ResponseResult.UnexpectedError) {
            return m170obtainDisabledContextbz6L7rs$default(this, 0L, null, endPointInfo, retryManager, null, continuation, 19, null);
        }
        if (!(responseResult instanceof ResponseResult.RetryExecution)) {
            throw new NoWhenBranchMatchedException();
        }
        return obtainContextForNoConnectivity(retryManager, endPointInfo, (ResponseResult.RetryExecution) responseResult, new CommunicationState.Waiting(CommunicationState.ConnectionStatus.RETRYING));
    }

    private final CommunicationContext obtainContextForNoConnectivity(RetryManager retryManager, EndPointInfo endPointInfo, ResponseResult.RetryExecution retryExecution, CommunicationState communicationState) {
        RetryInfo incrementedRetryInfo = retryManager.getIncrementedRetryInfo(endPointInfo, retryExecution.getRetryReason());
        long associatedRetryTime = RetryManagerKt.getAssociatedRetryTime(incrementedRetryInfo);
        if (RetryManagerKt.isMaxRetryAttempt(incrementedRetryInfo)) {
            retryManager.clearRetryState(endPointInfo);
            return new CommunicationContext(associatedRetryTime, CommunicationState.Offline.INSTANCE, null, null);
        }
        return new CommunicationContext(associatedRetryTime, communicationState, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object contextForValidDataRequestResponse(ServerDataUpdate serverDataUpdate, List list, boolean z, Continuation continuation) {
        ResponseProcessorImpl$contextForValidDataRequestResponse$1 responseProcessorImpl$contextForValidDataRequestResponse$1;
        int i;
        ServerDataUpdate serverDataUpdate2;
        if (continuation instanceof ResponseProcessorImpl$contextForValidDataRequestResponse$1) {
            responseProcessorImpl$contextForValidDataRequestResponse$1 = (ResponseProcessorImpl$contextForValidDataRequestResponse$1) continuation;
            int i2 = responseProcessorImpl$contextForValidDataRequestResponse$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                responseProcessorImpl$contextForValidDataRequestResponse$1.label = i2 - Integer.MIN_VALUE;
                Object obj = responseProcessorImpl$contextForValidDataRequestResponse$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = responseProcessorImpl$contextForValidDataRequestResponse$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    EventDatabaseDataSource eventDatabaseDataSource = this.eventDatabase;
                    responseProcessorImpl$contextForValidDataRequestResponse$1.L$0 = serverDataUpdate;
                    responseProcessorImpl$contextForValidDataRequestResponse$1.Z$0 = z;
                    responseProcessorImpl$contextForValidDataRequestResponse$1.label = 1;
                    if (eventDatabaseDataSource.delete(list, responseProcessorImpl$contextForValidDataRequestResponse$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = responseProcessorImpl$contextForValidDataRequestResponse$1.Z$0;
                    serverDataUpdate = (ServerDataUpdate) responseProcessorImpl$contextForValidDataRequestResponse$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                serverDataUpdate2 = serverDataUpdate;
                if (!Intrinsics.areEqual(serverDataUpdate2.getState(), AgentState.Disabled.INSTANCE)) {
                    Utility.devLog("dtxCommunication", "response handling: disable agent due to AgentState in data response");
                    return new CommunicationContext(RetryManagerKt.getDISABLE_AGENT_TIME(), CommunicationState.Inactive.INSTANCE, serverDataUpdate2, null);
                }
                if (z) {
                    return new CommunicationContext(Duration.Companion.m492getZEROUwyO8pc(), CommunicationState.PendingData.INSTANCE, serverDataUpdate2, null);
                }
                return new CommunicationContext(CommunicationManagerImplKt.getDEFAULT_SCHEDULING_TIME(), new CommunicationState.Waiting(null, 1, null), serverDataUpdate2, null);
            }
        }
        responseProcessorImpl$contextForValidDataRequestResponse$1 = new ResponseProcessorImpl$contextForValidDataRequestResponse$1(this, continuation);
        Object obj2 = responseProcessorImpl$contextForValidDataRequestResponse$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = responseProcessorImpl$contextForValidDataRequestResponse$1.label;
        if (i != 0) {
        }
        serverDataUpdate2 = serverDataUpdate;
        if (!Intrinsics.areEqual(serverDataUpdate2.getState(), AgentState.Disabled.INSTANCE)) {
        }
    }

    private final Object obtainContextForError(ResponseResult.Retry retry, EndPointInfo endPointInfo, RetryManager retryManager, CommunicationState communicationState, Continuation continuation) {
        ServerDataUpdate serverDataUpdate = retry.getServerDataUpdate();
        AgentState state = serverDataUpdate != null ? serverDataUpdate.getState() : null;
        AgentState.Disabled disabled = AgentState.Disabled.INSTANCE;
        if (Intrinsics.areEqual(state, disabled)) {
            Utility.devLog("dtxCommunication", "response handling: disable agent due to AgentState in " + retry);
            return m170obtainDisabledContextbz6L7rs$default(this, 0L, null, endPointInfo, retryManager, retry.getServerDataUpdate(), continuation, 3, null);
        }
        RetryInfo incrementedRetryInfo = retryManager.getIncrementedRetryInfo(endPointInfo, retry.getRetryReason());
        if (RetryManagerKt.isMaxRetryAttempt(incrementedRetryInfo)) {
            Utility.devLog("dtxCommunication", "response handling: disable agent due to max retry attempts reached");
            return m170obtainDisabledContextbz6L7rs$default(this, RetryManagerKt.getAssociatedRetryTime(incrementedRetryInfo), null, endPointInfo, retryManager, retry.getServerDataUpdate() != null ? ServerDataUpdate.copy$default(retry.getServerDataUpdate(), disabled, null, null, 6, null) : null, continuation, 2, null);
        }
        return new CommunicationContext(RetryManagerKt.getAssociatedRetryTime(incrementedRetryInfo), communicationState, retry.getServerDataUpdate(), null);
    }

    private final Object obtainContextForSuccess(ResponseResult.Success success, EndPointInfo endPointInfo, RetryManager retryManager, Function2 function2, Continuation continuation) {
        retryManager.clearRetryState(endPointInfo);
        this.lastConfigurationReceptionTimeMs = this.timeProvider.millisSinceEpoch();
        Utility.devLog("dtxCommunication", "response handling: updated last config reception time: " + this.lastConfigurationReceptionTimeMs);
        return function2.invoke(success.getServerDataUpdate(), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: obtainDisabledContext-bz6L7rs, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m169obtainDisabledContextbz6L7rs(long j, CommunicationState communicationState, EndPointInfo endPointInfo, RetryManager retryManager, ServerDataUpdate serverDataUpdate, Continuation continuation) {
        ResponseProcessorImpl$obtainDisabledContext$1 responseProcessorImpl$obtainDisabledContext$1;
        int i;
        if (continuation instanceof ResponseProcessorImpl$obtainDisabledContext$1) {
            responseProcessorImpl$obtainDisabledContext$1 = (ResponseProcessorImpl$obtainDisabledContext$1) continuation;
            int i2 = responseProcessorImpl$obtainDisabledContext$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                responseProcessorImpl$obtainDisabledContext$1.label = i2 - Integer.MIN_VALUE;
                Object obj = responseProcessorImpl$obtainDisabledContext$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = responseProcessorImpl$obtainDisabledContext$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    EventDatabaseDataSource eventDatabaseDataSource = this.eventDatabase;
                    responseProcessorImpl$obtainDisabledContext$1.L$0 = communicationState;
                    responseProcessorImpl$obtainDisabledContext$1.L$1 = endPointInfo;
                    responseProcessorImpl$obtainDisabledContext$1.L$2 = retryManager;
                    responseProcessorImpl$obtainDisabledContext$1.L$3 = serverDataUpdate;
                    responseProcessorImpl$obtainDisabledContext$1.J$0 = j;
                    responseProcessorImpl$obtainDisabledContext$1.label = 1;
                    if (eventDatabaseDataSource.deleteAll(responseProcessorImpl$obtainDisabledContext$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j = responseProcessorImpl$obtainDisabledContext$1.J$0;
                    serverDataUpdate = (ServerDataUpdate) responseProcessorImpl$obtainDisabledContext$1.L$3;
                    retryManager = (RetryManager) responseProcessorImpl$obtainDisabledContext$1.L$2;
                    endPointInfo = (EndPointInfo) responseProcessorImpl$obtainDisabledContext$1.L$1;
                    communicationState = (CommunicationState) responseProcessorImpl$obtainDisabledContext$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                EndPointInfo endPointInfo2 = endPointInfo;
                CommunicationState communicationState2 = communicationState;
                long j2 = j;
                retryManager.clearRetryState(endPointInfo2);
                return new CommunicationContext(j2, communicationState2, serverDataUpdate, null);
            }
        }
        responseProcessorImpl$obtainDisabledContext$1 = new ResponseProcessorImpl$obtainDisabledContext$1(this, continuation);
        Object obj2 = responseProcessorImpl$obtainDisabledContext$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = responseProcessorImpl$obtainDisabledContext$1.label;
        if (i != 0) {
        }
        EndPointInfo endPointInfo22 = endPointInfo;
        CommunicationState communicationState22 = communicationState;
        long j22 = j;
        retryManager.clearRetryState(endPointInfo22);
        return new CommunicationContext(j22, communicationState22, serverDataUpdate, null);
    }

    /* renamed from: obtainDisabledContext-bz6L7rs$default, reason: not valid java name */
    static /* synthetic */ Object m170obtainDisabledContextbz6L7rs$default(ResponseProcessorImpl responseProcessorImpl, long j, CommunicationState communicationState, EndPointInfo endPointInfo, RetryManager retryManager, ServerDataUpdate serverDataUpdate, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            j = RetryManagerKt.getDISABLE_AGENT_TIME();
        }
        long j2 = j;
        if ((i & 2) != 0) {
            communicationState = CommunicationState.Inactive.INSTANCE;
        }
        return responseProcessorImpl.m169obtainDisabledContextbz6L7rs(j2, communicationState, endPointInfo, retryManager, (i & 16) != 0 ? new ServerDataUpdate(AgentState.Disabled.INSTANCE, null, null) : serverDataUpdate, continuation);
    }
}
