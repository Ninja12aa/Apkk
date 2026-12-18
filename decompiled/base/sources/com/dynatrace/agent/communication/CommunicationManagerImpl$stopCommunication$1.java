package com.dynatrace.agent.communication;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: CommunicationManagerImpl.kt */
/* loaded from: classes.dex */
final class CommunicationManagerImpl$stopCommunication$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ CommunicationManagerImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunicationManagerImpl$stopCommunication$1(CommunicationManagerImpl communicationManagerImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = communicationManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CommunicationManagerImpl$stopCommunication$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((CommunicationManagerImpl$stopCommunication$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Job job;
        RequestScheduler requestScheduler;
        CommunicationContextTaskScheduler communicationContextTaskScheduler;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            job = this.this$0.connectionStateJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, null, 1, null);
            }
            requestScheduler = this.this$0.dispatchScheduler;
            this.label = 1;
            if (requestScheduler.stopExecution(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        communicationContextTaskScheduler = this.this$0.repetitiveTaskScheduler;
        communicationContextTaskScheduler.stopExecution$com_dynatrace_agent_release();
        return Unit.INSTANCE;
    }
}
