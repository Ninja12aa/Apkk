package com.onesignal.logger.crash;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: LogCrashUploader.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.logger.crash.LogCrashUploader", f = "LogCrashUploader.kt", i = {1}, l = {36, 47, 49, 49}, m = "start", n = {"this"}, s = {"L$0"})
/* loaded from: classes4.dex */
final class LogCrashUploader$start$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LogCrashUploader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LogCrashUploader$start$1(LogCrashUploader logCrashUploader, Continuation<? super LogCrashUploader$start$1> continuation) {
        super(continuation);
        this.this$0 = logCrashUploader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.start(this);
    }
}
