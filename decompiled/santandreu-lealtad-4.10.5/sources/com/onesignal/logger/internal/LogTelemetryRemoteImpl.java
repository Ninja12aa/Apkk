package com.onesignal.logger.internal;

import com.onesignal.core.internal.http.impl.HttpClientKt;
import com.onesignal.logger.ILogHttpSender;
import com.onesignal.logger.ILogTelemetryRemote;
import com.onesignal.logger.ILoggerPlatformProvider;
import com.onesignal.logger.LogRecord;
import com.onesignal.logger.LogSeverity;
import com.onesignal.logger.attributes.LogFieldsPerEvent;
import com.onesignal.logger.attributes.LogFieldsTopLevel;
import com.onesignal.logger.otlp.EncodableRecord;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.apache.commons.io.IOUtils;

/* compiled from: LogTelemetryRemoteImpl.kt */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\b\b\u0000\u0018\u0000 12\u00020\u0001:\u00011B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0096@¢\u0006\u0002\u0010\"J\u001c\u0010#\u001a\u00020\u001f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000f0%H\u0082@¢\u0006\u0002\u0010&J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0096@¢\u0006\u0002\u0010+J\u000e\u0010,\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010-J\u001a\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011H\u0082@¢\u0006\u0002\u0010-J\u0016\u0010/\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0082@¢\u0006\u0002\u0010+J\b\u00100\u001a\u00020\u001fH\u0016R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R'\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/onesignal/logger/internal/LogTelemetryRemoteImpl;", "Lcom/onesignal/logger/ILogTelemetryRemote;", "platformProvider", "Lcom/onesignal/logger/ILoggerPlatformProvider;", "httpSender", "Lcom/onesignal/logger/ILogHttpSender;", "topLevelFields", "Lcom/onesignal/logger/attributes/LogFieldsTopLevel;", "perEventFields", "Lcom/onesignal/logger/attributes/LogFieldsPerEvent;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "(Lcom/onesignal/logger/ILoggerPlatformProvider;Lcom/onesignal/logger/ILogHttpSender;Lcom/onesignal/logger/attributes/LogFieldsTopLevel;Lcom/onesignal/logger/attributes/LogFieldsPerEvent;Lkotlinx/coroutines/CoroutineScope;)V", "batchProcessor", "Lcom/onesignal/logger/internal/LogBatchProcessor;", "Lcom/onesignal/logger/otlp/EncodableRecord;", "cachedResourceAttributes", "", "", "endpoint", "getEndpoint", "()Ljava/lang/String;", "endpoint$delegate", "Lkotlin/Lazy;", "headers", "getHeaders", "()Ljava/util/Map;", "headers$delegate", "resourceMutex", "Lkotlinx/coroutines/sync/Mutex;", "emit", "", "record", "Lcom/onesignal/logger/LogRecord;", "(Lcom/onesignal/logger/LogRecord;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exportBatch", "records", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exportEncoded", "", "payload", "", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "forceFlush", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getResourceAttributes", "post", "shutdown", "Companion", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class LogTelemetryRemoteImpl implements ILogTelemetryRemote {
    private static final int MAX_BATCH_SIZE = 100;
    private static final int MAX_QUEUE_SIZE = 100;
    private static final long SCHEDULE_DELAY_MILLIS = 1000;
    private static final long SHUTDOWN_FLUSH_TIMEOUT_MILLIS = 5000;
    private final LogBatchProcessor<EncodableRecord> batchProcessor;
    private Map<String, String> cachedResourceAttributes;

    /* renamed from: endpoint$delegate, reason: from kotlin metadata */
    private final Lazy endpoint;

    /* renamed from: headers$delegate, reason: from kotlin metadata */
    private final Lazy headers;
    private final ILogHttpSender httpSender;
    private final LogFieldsPerEvent perEventFields;
    private final ILoggerPlatformProvider platformProvider;
    private final Mutex resourceMutex;
    private final CoroutineScope scope;
    private final LogFieldsTopLevel topLevelFields;

    public LogTelemetryRemoteImpl(ILoggerPlatformProvider platformProvider, ILogHttpSender httpSender, LogFieldsTopLevel topLevelFields, LogFieldsPerEvent perEventFields, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(platformProvider, "platformProvider");
        Intrinsics.checkNotNullParameter(httpSender, "httpSender");
        Intrinsics.checkNotNullParameter(topLevelFields, "topLevelFields");
        Intrinsics.checkNotNullParameter(perEventFields, "perEventFields");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.platformProvider = platformProvider;
        this.httpSender = httpSender;
        this.topLevelFields = topLevelFields;
        this.perEventFields = perEventFields;
        this.scope = scope;
        this.endpoint = LazyKt.lazy(new Function0<String>() { // from class: com.onesignal.logger.internal.LogTelemetryRemoteImpl$endpoint$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                ILoggerPlatformProvider iLoggerPlatformProvider;
                ILoggerPlatformProvider iLoggerPlatformProvider2;
                LogEndpoint logEndpoint = LogEndpoint.INSTANCE;
                iLoggerPlatformProvider = LogTelemetryRemoteImpl.this.platformProvider;
                String apiBaseUrl = iLoggerPlatformProvider.getApiBaseUrl();
                iLoggerPlatformProvider2 = LogTelemetryRemoteImpl.this.platformProvider;
                return logEndpoint.build(apiBaseUrl, iLoggerPlatformProvider2.getAppIdForHeaders());
            }
        });
        this.headers = LazyKt.lazy(new Function0<Map<String, ? extends String>>() { // from class: com.onesignal.logger.internal.LogTelemetryRemoteImpl$headers$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Map<String, ? extends String> invoke() {
                ILoggerPlatformProvider iLoggerPlatformProvider;
                ILoggerPlatformProvider iLoggerPlatformProvider2;
                StringBuilder sb = new StringBuilder("onesignal/");
                iLoggerPlatformProvider = LogTelemetryRemoteImpl.this.platformProvider;
                StringBuilder append = sb.append(iLoggerPlatformProvider.getSdkBase()).append(IOUtils.DIR_SEPARATOR_UNIX);
                iLoggerPlatformProvider2 = LogTelemetryRemoteImpl.this.platformProvider;
                return MapsKt.mapOf(TuplesKt.to(HttpClientKt.HTTP_SDK_VERSION_HEADER_KEY, append.append(iLoggerPlatformProvider2.getSdkBaseVersion()).toString()));
            }
        });
        this.resourceMutex = MutexKt.Mutex$default(false, 1, null);
        this.batchProcessor = new LogBatchProcessor<>(scope, 100, 100, 1000L, new LogTelemetryRemoteImpl$batchProcessor$1(this));
    }

    public /* synthetic */ LogTelemetryRemoteImpl(ILoggerPlatformProvider iLoggerPlatformProvider, ILogHttpSender iLogHttpSender, LogFieldsTopLevel logFieldsTopLevel, LogFieldsPerEvent logFieldsPerEvent, CoroutineScope coroutineScope, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(iLoggerPlatformProvider, iLogHttpSender, logFieldsTopLevel, logFieldsPerEvent, (i & 16) != 0 ? CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault())) : coroutineScope);
    }

    private final String getEndpoint() {
        return (String) this.endpoint.getValue();
    }

    private final Map<String, String> getHeaders() {
        return (Map) this.headers.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064 A[Catch: all -> 0x0083, TRY_LEAVE, TryCatch #0 {all -> 0x0083, blocks: (B:26:0x0060, B:28:0x0064), top: B:25:0x0060 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getResourceAttributes(kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, java.lang.String>> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.onesignal.logger.internal.LogTelemetryRemoteImpl$getResourceAttributes$1
            if (r0 == 0) goto L14
            r0 = r7
            com.onesignal.logger.internal.LogTelemetryRemoteImpl$getResourceAttributes$1 r0 = (com.onesignal.logger.internal.LogTelemetryRemoteImpl$getResourceAttributes$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.onesignal.logger.internal.LogTelemetryRemoteImpl$getResourceAttributes$1 r0 = new com.onesignal.logger.internal.LogTelemetryRemoteImpl$getResourceAttributes$1
            r0.<init>(r6, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L4d
            if (r2 == r4) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r1 = r0.L$1
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            java.lang.Object r0 = r0.L$0
            com.onesignal.logger.internal.LogTelemetryRemoteImpl r0 = (com.onesignal.logger.internal.LogTelemetryRemoteImpl) r0
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L36
            goto L76
        L36:
            r7 = move-exception
            goto L86
        L38:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L40:
            java.lang.Object r2 = r0.L$1
            kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
            java.lang.Object r4 = r0.L$0
            com.onesignal.logger.internal.LogTelemetryRemoteImpl r4 = (com.onesignal.logger.internal.LogTelemetryRemoteImpl) r4
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r2
            goto L60
        L4d:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.sync.Mutex r7 = r6.resourceMutex
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r2 = r7.lock(r5, r0)
            if (r2 != r1) goto L5f
            goto L72
        L5f:
            r4 = r6
        L60:
            java.util.Map<java.lang.String, java.lang.String> r2 = r4.cachedResourceAttributes     // Catch: java.lang.Throwable -> L83
            if (r2 != 0) goto L7f
            com.onesignal.logger.attributes.LogFieldsTopLevel r2 = r4.topLevelFields     // Catch: java.lang.Throwable -> L83
            r0.L$0 = r4     // Catch: java.lang.Throwable -> L83
            r0.L$1 = r7     // Catch: java.lang.Throwable -> L83
            r0.label = r3     // Catch: java.lang.Throwable -> L83
            java.lang.Object r0 = r2.getAttributes(r0)     // Catch: java.lang.Throwable -> L83
            if (r0 != r1) goto L73
        L72:
            return r1
        L73:
            r1 = r7
            r7 = r0
            r0 = r4
        L76:
            r2 = r7
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Throwable -> L36
            r0.cachedResourceAttributes = r2     // Catch: java.lang.Throwable -> L36
            r2 = r7
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Throwable -> L36
            r7 = r1
        L7f:
            r7.unlock(r5)
            return r2
        L83:
            r0 = move-exception
            r1 = r7
            r7 = r0
        L86:
            r1.unlock(r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.logger.internal.LogTelemetryRemoteImpl.getResourceAttributes(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.onesignal.logger.ILogTelemetry
    public Object emit(LogRecord logRecord, Continuation<? super Unit> continuation) {
        Map plus = MapsKt.plus(this.perEventFields.getAttributes(), logRecord.getAttributes());
        LogBatchProcessor<EncodableRecord> logBatchProcessor = this.batchProcessor;
        LogSeverity severity = logRecord.getSeverity();
        String body = logRecord.getBody();
        Long timestampNanos = logRecord.getTimestampNanos();
        Object enqueue = logBatchProcessor.enqueue(new EncodableRecord(severity, body, plus, timestampNanos != null ? timestampNanos.longValue() : Platform_androidKt.epochNanosNow(), logRecord.getBoolAttributes()), continuation);
        return enqueue == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? enqueue : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0071, code lost:
    
        if (r4.post(r6, r0) != r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object exportBatch(java.util.List<com.onesignal.logger.otlp.EncodableRecord> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.onesignal.logger.internal.LogTelemetryRemoteImpl$exportBatch$1
            if (r0 == 0) goto L14
            r0 = r7
            com.onesignal.logger.internal.LogTelemetryRemoteImpl$exportBatch$1 r0 = (com.onesignal.logger.internal.LogTelemetryRemoteImpl$exportBatch$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.onesignal.logger.internal.LogTelemetryRemoteImpl$exportBatch$1 r0 = new com.onesignal.logger.internal.LogTelemetryRemoteImpl$exportBatch$1
            r0.<init>(r5, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L45
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r7)
            goto L74
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            java.lang.Object r6 = r0.L$2
            com.onesignal.logger.otlp.OtlpLogEncoder r6 = (com.onesignal.logger.otlp.OtlpLogEncoder) r6
            java.lang.Object r2 = r0.L$1
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r4 = r0.L$0
            com.onesignal.logger.internal.LogTelemetryRemoteImpl r4 = (com.onesignal.logger.internal.LogTelemetryRemoteImpl) r4
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5e
        L45:
            kotlin.ResultKt.throwOnFailure(r7)
            com.onesignal.logger.otlp.OtlpLogEncoder r7 = com.onesignal.logger.otlp.OtlpLogEncoder.INSTANCE
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            r0.label = r4
            java.lang.Object r2 = r5.getResourceAttributes(r0)
            if (r2 != r1) goto L59
            goto L73
        L59:
            r4 = r2
            r2 = r6
            r6 = r7
            r7 = r4
            r4 = r5
        L5e:
            java.util.Map r7 = (java.util.Map) r7
            byte[] r6 = r6.encode(r7, r2)
            r7 = 0
            r0.L$0 = r7
            r0.L$1 = r7
            r0.L$2 = r7
            r0.label = r3
            java.lang.Object r6 = r4.post(r6, r0)
            if (r6 != r1) goto L74
        L73:
            return r1
        L74:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.logger.internal.LogTelemetryRemoteImpl.exportBatch(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.onesignal.logger.ILogTelemetryRemote
    public Object exportEncoded(byte[] bArr, Continuation<? super Boolean> continuation) {
        return post(bArr, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object post(byte[] r8, kotlin.coroutines.Continuation<? super java.lang.Boolean> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.onesignal.logger.internal.LogTelemetryRemoteImpl$post$1
            if (r0 == 0) goto L14
            r0 = r9
            com.onesignal.logger.internal.LogTelemetryRemoteImpl$post$1 r0 = (com.onesignal.logger.internal.LogTelemetryRemoteImpl$post$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 - r2
            r0.label = r9
            goto L19
        L14:
            com.onesignal.logger.internal.LogTelemetryRemoteImpl$post$1 r0 = new com.onesignal.logger.internal.LogTelemetryRemoteImpl$post$1
            r0.<init>(r7, r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4f
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            kotlin.ResultKt.throwOnFailure(r9)
            com.onesignal.logger.ILogHttpSender r9 = r7.httpSender
            com.onesignal.logger.LogHttpRequest r2 = new com.onesignal.logger.LogHttpRequest
            java.lang.String r4 = r7.getEndpoint()
            java.util.Map r5 = r7.getHeaders()
            java.lang.String r6 = "application/x-protobuf"
            r2.<init>(r4, r5, r6, r8)
            r0.label = r3
            java.lang.Object r9 = r9.send(r2, r0)
            if (r9 != r1) goto L4f
            return r1
        L4f:
            com.onesignal.logger.LogHttpResponse r9 = (com.onesignal.logger.LogHttpResponse) r9
            boolean r8 = r9.getSuccess()
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.logger.internal.LogTelemetryRemoteImpl.post(byte[], kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.onesignal.logger.ILogTelemetry
    public Object forceFlush(Continuation<? super Unit> continuation) {
        Object flush = this.batchProcessor.flush(continuation);
        return flush == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? flush : Unit.INSTANCE;
    }

    @Override // com.onesignal.logger.ILogTelemetry
    public void shutdown() {
        try {
            BuildersKt__BuildersKt.runBlocking$default(null, new LogTelemetryRemoteImpl$shutdown$1(this, null), 1, null);
        } catch (Exception unused) {
        }
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
    }
}
