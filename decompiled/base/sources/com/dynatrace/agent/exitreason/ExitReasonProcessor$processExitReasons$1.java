package com.dynatrace.agent.exitreason;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ExitReasonProcessor.kt */
/* loaded from: classes.dex */
public final class ExitReasonProcessor$processExitReasons$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ExitReasonProcessor this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExitReasonProcessor$processExitReasons$1(ExitReasonProcessor exitReasonProcessor, Continuation continuation) {
        super(continuation);
        this.this$0 = exitReasonProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object processExitReasons;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        processExitReasons = this.this$0.processExitReasons(null, null, this);
        return processExitReasons;
    }
}
