package com.onesignal.logger.internal;

import com.onesignal.logger.ILogFileStore;
import com.onesignal.logger.ILogTelemetryCrash;
import com.onesignal.logger.attributes.LogFieldsPerEvent;
import com.onesignal.logger.attributes.LogFieldsTopLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LogTelemetryCrashImpl.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000fJ\b\u0010\u0010\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/onesignal/logger/internal/LogTelemetryCrashImpl;", "Lcom/onesignal/logger/ILogTelemetryCrash;", "fileStore", "Lcom/onesignal/logger/ILogFileStore;", "topLevelFields", "Lcom/onesignal/logger/attributes/LogFieldsTopLevel;", "perEventFields", "Lcom/onesignal/logger/attributes/LogFieldsPerEvent;", "(Lcom/onesignal/logger/ILogFileStore;Lcom/onesignal/logger/attributes/LogFieldsTopLevel;Lcom/onesignal/logger/attributes/LogFieldsPerEvent;)V", "emit", "", "record", "Lcom/onesignal/logger/LogRecord;", "(Lcom/onesignal/logger/LogRecord;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "forceFlush", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shutdown", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class LogTelemetryCrashImpl implements ILogTelemetryCrash {
    private final ILogFileStore fileStore;
    private final LogFieldsPerEvent perEventFields;
    private final LogFieldsTopLevel topLevelFields;

    @Override // com.onesignal.logger.ILogTelemetry
    public void shutdown() {
    }

    public LogTelemetryCrashImpl(ILogFileStore fileStore, LogFieldsTopLevel topLevelFields, LogFieldsPerEvent perEventFields) {
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        Intrinsics.checkNotNullParameter(topLevelFields, "topLevelFields");
        Intrinsics.checkNotNullParameter(perEventFields, "perEventFields");
        this.fileStore = fileStore;
        this.topLevelFields = topLevelFields;
        this.perEventFields = perEventFields;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.onesignal.logger.ILogTelemetry
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object emit(com.onesignal.logger.LogRecord r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.onesignal.logger.internal.LogTelemetryCrashImpl$emit$1
            if (r0 == 0) goto L14
            r0 = r12
            com.onesignal.logger.internal.LogTelemetryCrashImpl$emit$1 r0 = (com.onesignal.logger.internal.LogTelemetryCrashImpl$emit$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r12 = r0.label
            int r12 = r12 - r2
            r0.label = r12
            goto L19
        L14:
            com.onesignal.logger.internal.LogTelemetryCrashImpl$emit$1 r0 = new com.onesignal.logger.internal.LogTelemetryCrashImpl$emit$1
            r0.<init>(r10, r12)
        L19:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r11 = r0.L$1
            com.onesignal.logger.LogRecord r11 = (com.onesignal.logger.LogRecord) r11
            java.lang.Object r0 = r0.L$0
            com.onesignal.logger.internal.LogTelemetryCrashImpl r0 = (com.onesignal.logger.internal.LogTelemetryCrashImpl) r0
            kotlin.ResultKt.throwOnFailure(r12)
            goto L4d
        L32:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3a:
            kotlin.ResultKt.throwOnFailure(r12)
            com.onesignal.logger.attributes.LogFieldsTopLevel r12 = r10.topLevelFields
            r0.L$0 = r10
            r0.L$1 = r11
            r0.label = r3
            java.lang.Object r12 = r12.getAttributes(r0)
            if (r12 != r1) goto L4c
            return r1
        L4c:
            r0 = r10
        L4d:
            java.util.Map r12 = (java.util.Map) r12
            com.onesignal.logger.attributes.LogFieldsPerEvent r1 = r0.perEventFields
            java.util.Map r1 = r1.getAttributes()
            java.util.Map r2 = r11.getAttributes()
            java.util.Map r6 = kotlin.collections.MapsKt.plus(r1, r2)
            com.onesignal.logger.otlp.EncodableRecord r3 = new com.onesignal.logger.otlp.EncodableRecord
            com.onesignal.logger.LogSeverity r4 = r11.getSeverity()
            java.lang.String r5 = r11.getBody()
            java.lang.Long r1 = r11.getTimestampNanos()
            if (r1 == 0) goto L72
            long r1 = r1.longValue()
            goto L76
        L72:
            long r1 = com.onesignal.logger.internal.Platform_androidKt.epochNanosNow()
        L76:
            r7 = r1
            java.util.Map r9 = r11.getBoolAttributes()
            r3.<init>(r4, r5, r6, r7, r9)
            com.onesignal.logger.otlp.OtlpLogEncoder r11 = com.onesignal.logger.otlp.OtlpLogEncoder.INSTANCE
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r3)
            byte[] r11 = r11.encode(r12, r1)
            com.onesignal.logger.ILogFileStore r12 = r0.fileStore
            boolean r11 = r12.save(r11)
            if (r11 == 0) goto L93
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L93:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "ILogFileStore.save returned false"
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.logger.internal.LogTelemetryCrashImpl.emit(com.onesignal.logger.LogRecord, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.onesignal.logger.ILogTelemetry
    public Object forceFlush(Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }
}
