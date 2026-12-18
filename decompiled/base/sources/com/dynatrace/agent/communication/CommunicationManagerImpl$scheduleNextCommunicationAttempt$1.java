package com.dynatrace.agent.communication;

import com.dynatrace.agent.communication.preprocessing.DispatchableDataProvider;
import com.dynatrace.android.agent.util.Utility;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CommunicationManagerImpl.kt */
/* loaded from: classes.dex */
public final class CommunicationManagerImpl$scheduleNextCommunicationAttempt$1 extends SuspendLambda implements Function1 {
    int label;
    final /* synthetic */ CommunicationManagerImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunicationManagerImpl$scheduleNextCommunicationAttempt$1(CommunicationManagerImpl communicationManagerImpl, Continuation continuation) {
        super(1, continuation);
        this.this$0 = communicationManagerImpl;
    }

    public final Continuation create(Continuation continuation) {
        return new CommunicationManagerImpl$scheduleNextCommunicationAttempt$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((CommunicationManagerImpl$scheduleNextCommunicationAttempt$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DispatchableDataProvider dispatchableDataProvider;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Utility.devLog("dtxCommunication", "DB is sanitized during Offline mode");
            dispatchableDataProvider = this.this$0.dispatchableDataProvider;
            this.label = 1;
            if (dispatchableDataProvider.sanitizeDataSource(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
