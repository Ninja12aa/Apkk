package com.onesignal.logger.crash;

import com.onesignal.logger.ILogFileStore;
import com.onesignal.logger.ILogTelemetryRemote;
import com.onesignal.logger.ILogger;
import com.onesignal.logger.ILoggerPlatformProvider;
import io.sentry.SentryEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LogCrashUploader.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\fH\u0080@¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\fH\u0082@¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u0010\u001a\u00020\fH\u0082@¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u0011\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/onesignal/logger/crash/LogCrashUploader;", "", "platformProvider", "Lcom/onesignal/logger/ILoggerPlatformProvider;", "remote", "Lcom/onesignal/logger/ILogTelemetryRemote;", "fileStore", "Lcom/onesignal/logger/ILogFileStore;", SentryEvent.JsonKeys.LOGGER, "Lcom/onesignal/logger/ILogger;", "(Lcom/onesignal/logger/ILoggerPlatformProvider;Lcom/onesignal/logger/ILogTelemetryRemote;Lcom/onesignal/logger/ILogFileStore;Lcom/onesignal/logger/ILogger;)V", "internalStart", "", "internalStart$kmp_release", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "purgeUnrecognizedEntries", "sendReports", "start", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class LogCrashUploader {
    private final ILogFileStore fileStore;
    private final ILogger logger;
    private final ILoggerPlatformProvider platformProvider;
    private final ILogTelemetryRemote remote;

    public LogCrashUploader(ILoggerPlatformProvider platformProvider, ILogTelemetryRemote remote, ILogFileStore fileStore, ILogger logger) {
        Intrinsics.checkNotNullParameter(platformProvider, "platformProvider");
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.platformProvider = platformProvider;
        this.remote = remote;
        this.fileStore = fileStore;
        this.logger = logger;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b9, code lost:
    
        if (r2.purgeUnrecognizedEntries(r0) != r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ee, code lost:
    
        if (purgeUnrecognizedEntries(r0) == r1) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object start(kotlin.coroutines.Continuation<? super kotlin.Unit> r10) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.logger.crash.LogCrashUploader.start(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0071, code lost:
    
        if (r2.sendReports(r0) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(r5, r0) != r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object internalStart$kmp_release(kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.onesignal.logger.crash.LogCrashUploader$internalStart$1
            if (r0 == 0) goto L14
            r0 = r8
            com.onesignal.logger.crash.LogCrashUploader$internalStart$1 r0 = (com.onesignal.logger.crash.LogCrashUploader$internalStart$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            com.onesignal.logger.crash.LogCrashUploader$internalStart$1 r0 = new com.onesignal.logger.crash.LogCrashUploader$internalStart$1
            r0.<init>(r7, r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L48
            if (r2 == r5) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            kotlin.ResultKt.throwOnFailure(r8)
            goto L74
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L38:
            java.lang.Object r2 = r0.L$0
            com.onesignal.logger.crash.LogCrashUploader r2 = (com.onesignal.logger.crash.LogCrashUploader) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L68
        L40:
            java.lang.Object r2 = r0.L$0
            com.onesignal.logger.crash.LogCrashUploader r2 = (com.onesignal.logger.crash.LogCrashUploader) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L57
        L48:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.L$0 = r7
            r0.label = r5
            java.lang.Object r8 = r7.sendReports(r0)
            if (r8 != r1) goto L56
            goto L73
        L56:
            r2 = r7
        L57:
            com.onesignal.logger.ILoggerPlatformProvider r8 = r2.platformProvider
            long r5 = r8.getMinFileAgeForReadMillis()
            r0.L$0 = r2
            r0.label = r4
            java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r5, r0)
            if (r8 != r1) goto L68
            goto L73
        L68:
            r8 = 0
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r8 = r2.sendReports(r0)
            if (r8 != r1) goto L74
        L73:
            return r1
        L74:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.logger.crash.LogCrashUploader.internalStart$kmp_release(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object purgeUnrecognizedEntries(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.onesignal.logger.crash.LogCrashUploader$purgeUnrecognizedEntries$1
            if (r0 == 0) goto L14
            r0 = r7
            com.onesignal.logger.crash.LogCrashUploader$purgeUnrecognizedEntries$1 r0 = (com.onesignal.logger.crash.LogCrashUploader$purgeUnrecognizedEntries$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.onesignal.logger.crash.LogCrashUploader$purgeUnrecognizedEntries$1 r0 = new com.onesignal.logger.crash.LogCrashUploader$purgeUnrecognizedEntries$1
            r0.<init>(r6, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r0 = r0.L$0
            com.onesignal.logger.crash.LogCrashUploader r0 = (com.onesignal.logger.crash.LogCrashUploader) r0
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L2e java.util.concurrent.CancellationException -> L99
            goto L4f
        L2e:
            r7 = move-exception
            goto L7e
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            com.onesignal.logger.ILoggerPlatformProvider r7 = r6.platformProvider
            long r4 = r7.getMinFileAgeForReadMillis()
            com.onesignal.logger.ILogFileStore r7 = r6.fileStore     // Catch: java.lang.Exception -> L7c java.util.concurrent.CancellationException -> L99
            r0.L$0 = r6     // Catch: java.lang.Exception -> L7c java.util.concurrent.CancellationException -> L99
            r0.label = r3     // Catch: java.lang.Exception -> L7c java.util.concurrent.CancellationException -> L99
            java.lang.Object r7 = r7.deleteUnrecognizedEntries(r4, r0)     // Catch: java.lang.Exception -> L7c java.util.concurrent.CancellationException -> L99
            if (r7 != r1) goto L4e
            return r1
        L4e:
            r0 = r6
        L4f:
            java.lang.Number r7 = (java.lang.Number) r7     // Catch: java.lang.Exception -> L2e java.util.concurrent.CancellationException -> L99
            int r7 = r7.intValue()     // Catch: java.lang.Exception -> L2e java.util.concurrent.CancellationException -> L99
            if (r7 <= 0) goto L72
            com.onesignal.logger.ILogger r0 = r0.logger
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "LogCrashUploader: purged "
            r1.<init>(r2)
            java.lang.StringBuilder r7 = r1.append(r7)
            java.lang.String r1 = " unrecognized/legacy crash file(s)"
            java.lang.StringBuilder r7 = r7.append(r1)
            java.lang.String r7 = r7.toString()
            r0.info(r7)
            goto L79
        L72:
            com.onesignal.logger.ILogger r7 = r0.logger
            java.lang.String r0 = "LogCrashUploader: no unrecognized/legacy crash files to purge"
            r7.debug(r0)
        L79:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L7c:
            r7 = move-exception
            r0 = r6
        L7e:
            com.onesignal.logger.ILogger r0 = r0.logger
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "LogCrashUploader: failed to purge unrecognized files: "
            r1.<init>(r2)
            java.lang.String r7 = r7.getMessage()
            java.lang.StringBuilder r7 = r1.append(r7)
            java.lang.String r7 = r7.toString()
            r0.error(r7)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L99:
            r7 = move-exception
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.logger.crash.LogCrashUploader.purgeUnrecognizedEntries(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x01a4, code lost:
    
        if (r0.delete(r9, r2) == r3) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x01a4 -> B:12:0x01a7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object sendReports(kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.logger.crash.LogCrashUploader.sendReports(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
