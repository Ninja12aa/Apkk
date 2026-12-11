package com.onesignal.debug.internal.crash;

import com.facebook.imagepipeline.transcoder.JpegTranscoderUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: OneSignalCrashUploaderWrapper.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.debug.internal.crash.OneSignalCrashUploaderWrapper$start$1", f = "OneSignalCrashUploaderWrapper.kt", i = {}, l = {82, JpegTranscoderUtils.DEFAULT_JPEG_QUALITY}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
final class OneSignalCrashUploaderWrapper$start$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ OneSignalCrashUploaderWrapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OneSignalCrashUploaderWrapper$start$1(OneSignalCrashUploaderWrapper oneSignalCrashUploaderWrapper, Continuation<? super OneSignalCrashUploaderWrapper$start$1> continuation) {
        super(1, continuation);
        this.this$0 = oneSignalCrashUploaderWrapper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new OneSignalCrashUploaderWrapper$start$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((OneSignalCrashUploaderWrapper$start$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0094, code lost:
    
        if (r7.start(r6) == r1) goto L29;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.String r0 = "OneSignal: Crash uploader selecting module="
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r6.label
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L27
            if (r2 == r3) goto L1d
            if (r2 != r4) goto L15
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            goto Lad
        L15:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1d:
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            goto L7d
        L21:
            r7 = move-exception
            goto L97
        L24:
            r7 = move-exception
            goto Lb0
        L27:
            kotlin.ResultKt.throwOnFailure(r7)
            com.onesignal.debug.internal.logging.logger.LoggerModuleSwitch r7 = com.onesignal.debug.internal.logging.logger.LoggerModuleSwitch.INSTANCE     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            com.onesignal.debug.internal.crash.OneSignalCrashUploaderWrapper r2 = r6.this$0     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            com.onesignal.core.internal.application.IApplicationService r2 = com.onesignal.debug.internal.crash.OneSignalCrashUploaderWrapper.access$getApplicationService$p(r2)     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            android.content.Context r2 = r2.getAppContext()     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            boolean r7 = r7.useLoggerModule(r2)     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            if (r7 == 0) goto L3f
            java.lang.String r2 = "logger"
            goto L41
        L3f:
            java.lang.String r2 = "otel"
        L41:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            java.lang.StringBuilder r0 = r5.append(r2)     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            java.lang.String r2 = " (SDK_CUSTOM_LOGGING="
            java.lang.StringBuilder r0 = r0.append(r2)     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            java.lang.StringBuilder r0 = r0.append(r7)     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            r2 = 41
            java.lang.StringBuilder r0 = r0.append(r2)     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            r2 = 0
            com.onesignal.debug.internal.logging.Logging.info$default(r0, r2, r4, r2)     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            com.onesignal.debug.internal.crash.OneSignalCrashUploaderWrapper r0 = r6.this$0     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            java.lang.String r2 = "before-upload"
            com.onesignal.debug.internal.crash.OneSignalCrashUploaderWrapper.access$logCrashDirInventory(r0, r2)     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            if (r7 == 0) goto L85
            com.onesignal.debug.internal.crash.OneSignalCrashUploaderWrapper r7 = r6.this$0     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            com.onesignal.logger.crash.LogCrashUploader r7 = com.onesignal.debug.internal.crash.OneSignalCrashUploaderWrapper.access$getLoggerUploader(r7)     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            r0 = r6
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            r6.label = r3     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            java.lang.Object r7 = r7.start(r0)     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            if (r7 != r1) goto L7d
            goto L96
        L7d:
            com.onesignal.debug.internal.crash.OneSignalCrashUploaderWrapper r7 = r6.this$0     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            java.lang.String r0 = "after-cleanup"
            com.onesignal.debug.internal.crash.OneSignalCrashUploaderWrapper.access$logCrashDirInventory(r7, r0)     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            goto Lad
        L85:
            com.onesignal.debug.internal.crash.OneSignalCrashUploaderWrapper r7 = r6.this$0     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            com.onesignal.otel.crash.OtelCrashUploader r7 = com.onesignal.debug.internal.crash.OneSignalCrashUploaderWrapper.access$getOtelUploader(r7)     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            r0 = r6
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            r6.label = r4     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            java.lang.Object r7 = r7.start(r0)     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L24
            if (r7 != r1) goto Lad
        L96:
            return r1
        L97:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "OneSignal: Crash uploader failed to start: "
            r0.<init>(r1)
            java.lang.String r1 = r7.getMessage()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.onesignal.debug.internal.logging.Logging.warn(r0, r7)
        Lad:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        Lb0:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.debug.internal.crash.OneSignalCrashUploaderWrapper$start$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
