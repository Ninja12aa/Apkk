package com.onesignal.logger.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: LogBatchProcessor.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.logger.internal.LogBatchProcessor", f = "LogBatchProcessor.kt", i = {0, 0, 0}, l = {95}, m = "enqueue", n = {"this", "record", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes4.dex */
final class LogBatchProcessor$enqueue$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LogBatchProcessor<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LogBatchProcessor$enqueue$1(LogBatchProcessor<T> logBatchProcessor, Continuation<? super LogBatchProcessor$enqueue$1> continuation) {
        super(continuation);
        this.this$0 = logBatchProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.enqueue(null, this);
    }
}
