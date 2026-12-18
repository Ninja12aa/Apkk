package com.dynatrace.agent.communication;

import com.dynatrace.agent.common.connectivity.NetworkConnectivityChecker;
import com.dynatrace.agent.common.connectivity.NetworkState;
import com.dynatrace.agent.communication.CommunicationState;
import com.dynatrace.android.agent.util.Utility;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

/* compiled from: CommunicationManagerImpl.kt */
/* loaded from: classes.dex */
final class CommunicationManagerImpl$start$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ CommunicationManagerImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunicationManagerImpl$start$2(CommunicationManagerImpl communicationManagerImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = communicationManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CommunicationManagerImpl$start$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((CommunicationManagerImpl$start$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NetworkConnectivityChecker networkConnectivityChecker;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            networkConnectivityChecker = this.this$0.connectivityChecker;
            SharedFlow networkState = networkConnectivityChecker.getNetworkState();
            final CommunicationManagerImpl communicationManagerImpl = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.dynatrace.agent.communication.CommunicationManagerImpl$start$2.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(NetworkState networkState2, Continuation continuation) {
                    CommunicationState communicationState;
                    CommunicationState communicationState2;
                    StringBuilder sb = new StringBuilder();
                    sb.append("communication woken up by network state change to ");
                    sb.append(networkState2);
                    sb.append(" while in communication state ");
                    communicationState = CommunicationManagerImpl.this.currentCommunicationState;
                    sb.append(communicationState);
                    Utility.devLog("dtxCommunication", sb.toString());
                    communicationState2 = CommunicationManagerImpl.this.currentCommunicationState;
                    if (Intrinsics.areEqual(communicationState2, CommunicationState.Offline.INSTANCE) && networkState2.isConnected()) {
                        CommunicationManagerImpl.this.scheduleNextCommunicationAttempt$com_dynatrace_agent_release(new CommunicationContext(Duration.Companion.m492getZEROUwyO8pc(), new CommunicationState.ConfigAwaiting(null, 1, null), null, null));
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (networkState.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }
}
