package com.onesignal.logger.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: LogTelemetryRemoteImpl.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.logger.internal.LogTelemetryRemoteImpl", f = "LogTelemetryRemoteImpl.kt", i = {}, l = {91}, m = "post", n = {}, s = {})
/* loaded from: classes4.dex */
final class LogTelemetryRemoteImpl$post$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LogTelemetryRemoteImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LogTelemetryRemoteImpl$post$1(LogTelemetryRemoteImpl logTelemetryRemoteImpl, Continuation<? super LogTelemetryRemoteImpl$post$1> continuation) {
        super(continuation);
        this.this$0 = logTelemetryRemoteImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object post;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        post = this.this$0.post(null, this);
        return post;
    }
}
