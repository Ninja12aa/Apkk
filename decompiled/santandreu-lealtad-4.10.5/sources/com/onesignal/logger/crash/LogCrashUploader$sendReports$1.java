package com.onesignal.logger.crash;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: LogCrashUploader.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.logger.crash.LogCrashUploader", f = "LogCrashUploader.kt", i = {0, 1, 1, 1, 1, 2, 2, 2}, l = {90, 107, 117}, m = "sendReports", n = {"this", "this", "reports", "report", "sent", "this", "reports", "sent"}, s = {"L$0", "L$0", "L$1", "L$3", "I$0", "L$0", "L$1", "I$0"})
/* loaded from: classes4.dex */
final class LogCrashUploader$sendReports$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LogCrashUploader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LogCrashUploader$sendReports$1(LogCrashUploader logCrashUploader, Continuation<? super LogCrashUploader$sendReports$1> continuation) {
        super(continuation);
        this.this$0 = logCrashUploader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object sendReports;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        sendReports = this.this$0.sendReports(this);
        return sendReports;
    }
}
