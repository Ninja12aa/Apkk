package com.onesignal.otel;

import com.onesignal.otel.attributes.OtelFieldsPerEvent;
import com.onesignal.otel.attributes.OtelFieldsTopLevel;
import io.opentelemetry.api.logs.LogRecordBuilder;
import io.opentelemetry.sdk.OpenTelemetrySdk;
import io.opentelemetry.sdk.common.CompletableResultCode;
import io.sentry.protocol.SentryStackFrame;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OneSignalOpenTelemetry.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b \u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\rJ\u000e\u0010\u0010\u001a\u00020\nH\u0084@¢\u0006\u0002\u0010\rJ\u001c\u0010\u0011\u001a\u00020\n2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u0013H$J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/onesignal/otel/OneSignalOpenTelemetryBase;", "Lcom/onesignal/otel/IOtelOpenTelemetry;", "osTopLevelFields", "Lcom/onesignal/otel/attributes/OtelFieldsTopLevel;", "osPerEventFields", "Lcom/onesignal/otel/attributes/OtelFieldsPerEvent;", "(Lcom/onesignal/otel/attributes/OtelFieldsTopLevel;Lcom/onesignal/otel/attributes/OtelFieldsPerEvent;)V", SentryStackFrame.JsonKeys.LOCK, "", "sdkCachedValue", "Lio/opentelemetry/sdk/OpenTelemetrySdk;", "forceFlush", "Lio/opentelemetry/sdk/common/CompletableResultCode;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLogger", "Lio/opentelemetry/api/logs/LogRecordBuilder;", "getSdk", "getSdkInstance", "attributes", "", "", "shutdown", "", "Companion", "com.onesignal.otel"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class OneSignalOpenTelemetryBase implements IOtelOpenTelemetry {
    private static final long FORCE_FLUSH_TIMEOUT_SECONDS = 10;
    private final Object lock;
    private final OtelFieldsPerEvent osPerEventFields;
    private final OtelFieldsTopLevel osTopLevelFields;
    private OpenTelemetrySdk sdkCachedValue;

    @Override // com.onesignal.otel.IOtelOpenTelemetry
    public Object forceFlush(Continuation<? super CompletableResultCode> continuation) {
        return forceFlush$suspendImpl(this, continuation);
    }

    @Override // com.onesignal.otel.IOtelOpenTelemetry
    public Object getLogger(Continuation<? super LogRecordBuilder> continuation) {
        return getLogger$suspendImpl(this, continuation);
    }

    protected abstract OpenTelemetrySdk getSdkInstance(Map<String, String> attributes);

    public OneSignalOpenTelemetryBase(OtelFieldsTopLevel osTopLevelFields, OtelFieldsPerEvent osPerEventFields) {
        Intrinsics.checkNotNullParameter(osTopLevelFields, "osTopLevelFields");
        Intrinsics.checkNotNullParameter(osPerEventFields, "osPerEventFields");
        this.osTopLevelFields = osTopLevelFields;
        this.osPerEventFields = osPerEventFields;
        this.lock = new Object();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final java.lang.Object getSdk(kotlin.coroutines.Continuation<? super io.opentelemetry.sdk.OpenTelemetrySdk> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.onesignal.otel.OneSignalOpenTelemetryBase$getSdk$1
            if (r0 == 0) goto L14
            r0 = r5
            com.onesignal.otel.OneSignalOpenTelemetryBase$getSdk$1 r0 = (com.onesignal.otel.OneSignalOpenTelemetryBase$getSdk$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.onesignal.otel.OneSignalOpenTelemetryBase$getSdk$1 r0 = new com.onesignal.otel.OneSignalOpenTelemetryBase$getSdk$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            com.onesignal.otel.OneSignalOpenTelemetryBase r0 = (com.onesignal.otel.OneSignalOpenTelemetryBase) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L47
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            com.onesignal.otel.attributes.OtelFieldsTopLevel r5 = r4.osTopLevelFields
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r5.getAttributes(r0)
            if (r5 != r1) goto L46
            return r1
        L46:
            r0 = r4
        L47:
            java.util.Map r5 = (java.util.Map) r5
            java.lang.Object r1 = r0.lock
            monitor-enter(r1)
            io.opentelemetry.sdk.OpenTelemetrySdk r2 = r0.sdkCachedValue     // Catch: java.lang.Throwable -> L5a
            if (r2 == 0) goto L52
            monitor-exit(r1)
            return r2
        L52:
            io.opentelemetry.sdk.OpenTelemetrySdk r5 = r0.getSdkInstance(r5)     // Catch: java.lang.Throwable -> L5a
            r0.sdkCachedValue = r5     // Catch: java.lang.Throwable -> L5a
            monitor-exit(r1)
            return r5
        L5a:
            r5 = move-exception
            monitor-exit(r1)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.otel.OneSignalOpenTelemetryBase.getSdk(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0046, code lost:
    
        if (r7 == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0086 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ java.lang.Object forceFlush$suspendImpl(com.onesignal.otel.OneSignalOpenTelemetryBase r6, kotlin.coroutines.Continuation<? super io.opentelemetry.sdk.common.CompletableResultCode> r7) {
        /*
            boolean r0 = r7 instanceof com.onesignal.otel.OneSignalOpenTelemetryBase$forceFlush$1
            if (r0 == 0) goto L14
            r0 = r7
            com.onesignal.otel.OneSignalOpenTelemetryBase$forceFlush$1 r0 = (com.onesignal.otel.OneSignalOpenTelemetryBase$forceFlush$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.onesignal.otel.OneSignalOpenTelemetryBase$forceFlush$1 r0 = new com.onesignal.otel.OneSignalOpenTelemetryBase$forceFlush$1
            r0.<init>(r6, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r6 = r0.L$0
            io.opentelemetry.sdk.logs.SdkLoggerProvider r6 = (io.opentelemetry.sdk.logs.SdkLoggerProvider) r6
            kotlin.ResultKt.throwOnFailure(r7)
            return r7
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L49
        L3d:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.label = r4
            java.lang.Object r7 = r6.getSdk(r0)
            if (r7 != r1) goto L49
            goto L85
        L49:
            io.opentelemetry.sdk.OpenTelemetrySdk r7 = (io.opentelemetry.sdk.OpenTelemetrySdk) r7
            io.opentelemetry.sdk.logs.SdkLoggerProvider r6 = r7.getSdkLoggerProvider()
            r0.L$0 = r6
            r0.label = r3
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            kotlin.coroutines.SafeContinuation r7 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r0)
            r7.<init>(r2)
            r2 = r7
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.Result$Companion r3 = kotlin.Result.INSTANCE
            io.opentelemetry.sdk.common.CompletableResultCode r6 = r6.forceFlush()
            r3 = 10
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.SECONDS
            io.opentelemetry.sdk.common.CompletableResultCode r6 = r6.join(r3, r5)
            java.lang.Object r6 = kotlin.Result.m1873constructorimpl(r6)
            r2.resumeWith(r6)
            java.lang.Object r6 = r7.getOrThrow()
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r6 != r7) goto L83
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)
        L83:
            if (r6 != r1) goto L86
        L85:
            return r1
        L86:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.otel.OneSignalOpenTelemetryBase.forceFlush$suspendImpl(com.onesignal.otel.OneSignalOpenTelemetryBase, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.onesignal.otel.IOtelOpenTelemetry
    public void shutdown() {
        synchronized (this.lock) {
            try {
                OpenTelemetrySdk openTelemetrySdk = this.sdkCachedValue;
                if (openTelemetrySdk != null) {
                    openTelemetrySdk.shutdown();
                }
            } catch (Throwable unused) {
            }
            this.sdkCachedValue = null;
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ java.lang.Object getLogger$suspendImpl(com.onesignal.otel.OneSignalOpenTelemetryBase r4, kotlin.coroutines.Continuation<? super io.opentelemetry.api.logs.LogRecordBuilder> r5) {
        /*
            boolean r0 = r5 instanceof com.onesignal.otel.OneSignalOpenTelemetryBase$getLogger$1
            if (r0 == 0) goto L14
            r0 = r5
            com.onesignal.otel.OneSignalOpenTelemetryBase$getLogger$1 r0 = (com.onesignal.otel.OneSignalOpenTelemetryBase$getLogger$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.onesignal.otel.OneSignalOpenTelemetryBase$getLogger$1 r0 = new com.onesignal.otel.OneSignalOpenTelemetryBase$getLogger$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            com.onesignal.otel.OneSignalOpenTelemetryBase r4 = (com.onesignal.otel.OneSignalOpenTelemetryBase) r4
            kotlin.ResultKt.throwOnFailure(r5)
            goto L44
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r4.getSdk(r0)
            if (r5 != r1) goto L44
            return r1
        L44:
            io.opentelemetry.sdk.OpenTelemetrySdk r5 = (io.opentelemetry.sdk.OpenTelemetrySdk) r5
            io.opentelemetry.sdk.logs.SdkLoggerProvider r5 = r5.getSdkLoggerProvider()
            java.lang.String r0 = "loggerBuilder"
            io.opentelemetry.api.logs.LoggerBuilder r5 = r5.loggerBuilder(r0)
            io.opentelemetry.api.logs.Logger r5 = r5.build()
            io.opentelemetry.api.logs.LogRecordBuilder r5 = r5.logRecordBuilder()
            java.lang.String r0 = "logRecordBuilder(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            com.onesignal.otel.attributes.OtelFieldsPerEvent r4 = r4.osPerEventFields
            java.util.Map r4 = r4.getAttributes()
            io.opentelemetry.api.logs.LogRecordBuilder r4 = com.onesignal.otel.OneSignalOpenTelemetryKt.setAllAttributes(r5, r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.otel.OneSignalOpenTelemetryBase.getLogger$suspendImpl(com.onesignal.otel.OneSignalOpenTelemetryBase, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
