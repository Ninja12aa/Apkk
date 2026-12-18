package com.dynatrace.agent.communication;

import com.dynatrace.agent.communication.api.ServerDataUpdate;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: ResponseProcessorImpl.kt */
/* loaded from: classes.dex */
final class ResponseProcessorImpl$handleDataResponse$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $moreDataPending;
    final /* synthetic */ List $sentData;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ResponseProcessorImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResponseProcessorImpl$handleDataResponse$2(ResponseProcessorImpl responseProcessorImpl, List list, boolean z, Continuation continuation) {
        super(2, continuation);
        this.this$0 = responseProcessorImpl;
        this.$sentData = list;
        this.$moreDataPending = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ResponseProcessorImpl$handleDataResponse$2 responseProcessorImpl$handleDataResponse$2 = new ResponseProcessorImpl$handleDataResponse$2(this.this$0, this.$sentData, this.$moreDataPending, continuation);
        responseProcessorImpl$handleDataResponse$2.L$0 = obj;
        return responseProcessorImpl$handleDataResponse$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ServerDataUpdate serverDataUpdate, Continuation continuation) {
        return ((ResponseProcessorImpl$handleDataResponse$2) create(serverDataUpdate, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object contextForValidDataRequestResponse;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        ServerDataUpdate serverDataUpdate = (ServerDataUpdate) this.L$0;
        ResponseProcessorImpl responseProcessorImpl = this.this$0;
        List list = this.$sentData;
        boolean z = this.$moreDataPending;
        this.label = 1;
        contextForValidDataRequestResponse = responseProcessorImpl.contextForValidDataRequestResponse(serverDataUpdate, list, z, this);
        return contextForValidDataRequestResponse == coroutine_suspended ? coroutine_suspended : contextForValidDataRequestResponse;
    }
}
