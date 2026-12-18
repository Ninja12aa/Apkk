package com.dynatrace.agent.communication;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ResponseProcessorImpl.kt */
/* loaded from: classes.dex */
public final class ResponseProcessorImpl$obtainDisabledContext$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ResponseProcessorImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResponseProcessorImpl$obtainDisabledContext$1(ResponseProcessorImpl responseProcessorImpl, Continuation continuation) {
        super(continuation);
        this.this$0 = responseProcessorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m169obtainDisabledContextbz6L7rs;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        m169obtainDisabledContextbz6L7rs = this.this$0.m169obtainDisabledContextbz6L7rs(0L, null, null, null, null, this);
        return m169obtainDisabledContextbz6L7rs;
    }
}
