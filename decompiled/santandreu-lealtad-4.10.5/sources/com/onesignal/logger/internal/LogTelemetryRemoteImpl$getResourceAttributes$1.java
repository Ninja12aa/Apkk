package com.onesignal.logger.internal;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: LogTelemetryRemoteImpl.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.logger.internal.LogTelemetryRemoteImpl", f = "LogTelemetryRemoteImpl.kt", i = {0, 0, 1, 1}, l = {123, ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT}, m = "getResourceAttributes", n = {"this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes4.dex */
final class LogTelemetryRemoteImpl$getResourceAttributes$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LogTelemetryRemoteImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LogTelemetryRemoteImpl$getResourceAttributes$1(LogTelemetryRemoteImpl logTelemetryRemoteImpl, Continuation<? super LogTelemetryRemoteImpl$getResourceAttributes$1> continuation) {
        super(continuation);
        this.this$0 = logTelemetryRemoteImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object resourceAttributes;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        resourceAttributes = this.this$0.getResourceAttributes(this);
        return resourceAttributes;
    }
}
