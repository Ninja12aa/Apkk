package com.onesignal.logger.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: LogTelemetryCrashImpl.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.logger.internal.LogTelemetryCrashImpl", f = "LogTelemetryCrashImpl.kt", i = {0, 0}, l = {29}, m = "emit", n = {"this", "record"}, s = {"L$0", "L$1"})
/* loaded from: classes4.dex */
final class LogTelemetryCrashImpl$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LogTelemetryCrashImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LogTelemetryCrashImpl$emit$1(LogTelemetryCrashImpl logTelemetryCrashImpl, Continuation<? super LogTelemetryCrashImpl$emit$1> continuation) {
        super(continuation);
        this.this$0 = logTelemetryCrashImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
