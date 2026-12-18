package com.dynatrace.agent.communication;

import com.dynatrace.agent.communication.api.ServerDataUpdate;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: ResponseProcessorImpl.kt */
/* loaded from: classes.dex */
final class ResponseProcessorImpl$handleConfigResponse$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ResponseProcessorImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResponseProcessorImpl$handleConfigResponse$2(ResponseProcessorImpl responseProcessorImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = responseProcessorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ResponseProcessorImpl$handleConfigResponse$2 responseProcessorImpl$handleConfigResponse$2 = new ResponseProcessorImpl$handleConfigResponse$2(this.this$0, continuation);
        responseProcessorImpl$handleConfigResponse$2.L$0 = obj;
        return responseProcessorImpl$handleConfigResponse$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ServerDataUpdate serverDataUpdate, Continuation continuation) {
        return ((ResponseProcessorImpl$handleConfigResponse$2) create(serverDataUpdate, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CommunicationContext contextForValidConfigRequestResponse;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            contextForValidConfigRequestResponse = this.this$0.contextForValidConfigRequestResponse((ServerDataUpdate) this.L$0);
            return contextForValidConfigRequestResponse;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
