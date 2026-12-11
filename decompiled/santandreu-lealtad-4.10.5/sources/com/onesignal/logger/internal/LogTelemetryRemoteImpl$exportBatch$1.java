package com.onesignal.logger.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: LogTelemetryRemoteImpl.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.logger.internal.LogTelemetryRemoteImpl", f = "LogTelemetryRemoteImpl.kt", i = {0, 0}, l = {83, 84}, m = "exportBatch", n = {"this", "records"}, s = {"L$0", "L$1"})
/* loaded from: classes4.dex */
final class LogTelemetryRemoteImpl$exportBatch$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LogTelemetryRemoteImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LogTelemetryRemoteImpl$exportBatch$1(LogTelemetryRemoteImpl logTelemetryRemoteImpl, Continuation<? super LogTelemetryRemoteImpl$exportBatch$1> continuation) {
        super(continuation);
        this.this$0 = logTelemetryRemoteImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object exportBatch;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        exportBatch = this.this$0.exportBatch(null, this);
        return exportBatch;
    }
}
