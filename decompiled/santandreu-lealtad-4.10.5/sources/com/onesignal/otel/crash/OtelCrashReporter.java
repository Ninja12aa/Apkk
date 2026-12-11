package com.onesignal.otel.crash;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.onesignal.otel.IOtelCrashReporter;
import com.onesignal.otel.IOtelLogger;
import com.onesignal.otel.IOtelOpenTelemetryCrash;
import io.opentelemetry.api.logs.Severity;
import io.sentry.SentryEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OtelCrashReporter.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J.\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0082@¢\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\u0013J\u001e\u0010\u0014\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/onesignal/otel/crash/OtelCrashReporter;", "Lcom/onesignal/otel/IOtelCrashReporter;", "openTelemetry", "Lcom/onesignal/otel/IOtelOpenTelemetryCrash;", SentryEvent.JsonKeys.LOGGER, "Lcom/onesignal/otel/IOtelLogger;", "(Lcom/onesignal/otel/IOtelOpenTelemetryCrash;Lcom/onesignal/otel/IOtelLogger;)V", "save", "", "thread", "Ljava/lang/Thread;", "throwable", "", SDKConstants.PARAM_DEBUG_MESSAGE_SEVERITY, "Lio/opentelemetry/api/logs/Severity;", "fatal", "", "(Ljava/lang/Thread;Ljava/lang/Throwable;Lio/opentelemetry/api/logs/Severity;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveCrash", "(Ljava/lang/Thread;Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveNonFatal", "Companion", "com.onesignal.otel"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class OtelCrashReporter implements IOtelCrashReporter {
    private static final String OTEL_EXCEPTION_MESSAGE = "exception.message";
    private static final String OTEL_EXCEPTION_STACKTRACE = "exception.stacktrace";
    private static final String OTEL_EXCEPTION_THREAD_NAME = "ossdk.exception.thread.name";
    private static final String OTEL_EXCEPTION_TYPE = "exception.type";
    private static final String OTEL_FATAL = "ossdk.crash.fatal";
    private final IOtelLogger logger;
    private final IOtelOpenTelemetryCrash openTelemetry;

    public OtelCrashReporter(IOtelOpenTelemetryCrash openTelemetry, IOtelLogger logger) {
        Intrinsics.checkNotNullParameter(openTelemetry, "openTelemetry");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.openTelemetry = openTelemetry;
        this.logger = logger;
    }

    @Override // com.onesignal.otel.IOtelCrashReporter
    public Object saveCrash(Thread thread, Throwable th, Continuation<? super Unit> continuation) {
        Object save = save(thread, th, Severity.FATAL, true, continuation);
        return save == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? save : Unit.INSTANCE;
    }

    @Override // com.onesignal.otel.IOtelCrashReporter
    public Object saveNonFatal(Thread thread, Throwable th, Continuation<? super Unit> continuation) {
        Object save = save(thread, th, Severity.WARN, false, continuation);
        return save == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? save : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object save(java.lang.Thread r11, java.lang.Throwable r12, io.opentelemetry.api.logs.Severity r13, boolean r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.otel.crash.OtelCrashReporter.save(java.lang.Thread, java.lang.Throwable, io.opentelemetry.api.logs.Severity, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
