package com.dynatrace.agent.communication;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ResponseProcessorImpl.kt */
/* loaded from: classes.dex */
public final class ResponseProcessorImpl$contextForValidDataRequestResponse$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ResponseProcessorImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResponseProcessorImpl$contextForValidDataRequestResponse$1(ResponseProcessorImpl responseProcessorImpl, Continuation continuation) {
        super(continuation);
        this.this$0 = responseProcessorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object contextForValidDataRequestResponse;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        contextForValidDataRequestResponse = this.this$0.contextForValidDataRequestResponse(null, null, false, this);
        return contextForValidDataRequestResponse;
    }
}
