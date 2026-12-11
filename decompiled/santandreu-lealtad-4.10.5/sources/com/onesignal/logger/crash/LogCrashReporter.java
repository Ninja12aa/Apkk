package com.onesignal.logger.crash;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.android.gms.measurement.AppMeasurement;
import com.onesignal.logger.CrashData;
import com.onesignal.logger.ILogCrashReporter;
import com.onesignal.logger.ILogTelemetryCrash;
import com.onesignal.logger.ILogger;
import com.onesignal.logger.LogRecord;
import com.onesignal.logger.LogSeverity;
import io.sentry.SentryEvent;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* compiled from: LogCrashReporter.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/onesignal/logger/crash/LogCrashReporter;", "Lcom/onesignal/logger/ILogCrashReporter;", "crashTelemetry", "Lcom/onesignal/logger/ILogTelemetryCrash;", SentryEvent.JsonKeys.LOGGER, "Lcom/onesignal/logger/ILogger;", "(Lcom/onesignal/logger/ILogTelemetryCrash;Lcom/onesignal/logger/ILogger;)V", "save", "", AppMeasurement.CRASH_ORIGIN, "Lcom/onesignal/logger/CrashData;", SDKConstants.PARAM_DEBUG_MESSAGE_SEVERITY, "Lcom/onesignal/logger/LogSeverity;", "fatal", "", "saveCrash", "saveNonFatal", "Companion", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class LogCrashReporter implements ILogCrashReporter {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String OSSDK_CRASH_FATAL = "ossdk.crash.fatal";
    private final ILogTelemetryCrash crashTelemetry;
    private final ILogger logger;

    public LogCrashReporter(ILogTelemetryCrash crashTelemetry, ILogger logger) {
        Intrinsics.checkNotNullParameter(crashTelemetry, "crashTelemetry");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.crashTelemetry = crashTelemetry;
        this.logger = logger;
    }

    @Override // com.onesignal.logger.ILogCrashReporter
    public void saveCrash(CrashData crash) {
        Intrinsics.checkNotNullParameter(crash, "crash");
        save(crash, LogSeverity.FATAL, true);
    }

    @Override // com.onesignal.logger.ILogCrashReporter
    public void saveNonFatal(CrashData crash) {
        Intrinsics.checkNotNullParameter(crash, "crash");
        save(crash, LogSeverity.WARN, false);
    }

    private final void save(CrashData crash, LogSeverity severity, boolean fatal) {
        String str = fatal ? "crash report" : "non-fatal report";
        this.logger.info("LogCrashReporter: saving " + str + " for " + crash.getExceptionType());
        String exceptionMessage = crash.getExceptionMessage();
        if (StringsKt.isBlank(exceptionMessage)) {
            exceptionMessage = crash.getExceptionType();
        }
        try {
            BuildersKt__BuildersKt.runBlocking$default(null, new LogCrashReporter$save$1(this, new LogRecord(severity, exceptionMessage, MapsKt.mapOf(TuplesKt.to("exception.message", crash.getExceptionMessage()), TuplesKt.to("exception.stacktrace", crash.getStacktrace()), TuplesKt.to("exception.type", crash.getExceptionType()), TuplesKt.to("ossdk.exception.thread.name", crash.getThreadName())), MapsKt.mapOf(TuplesKt.to(OSSDK_CRASH_FATAL, Boolean.valueOf(fatal))), null, 16, null), null), 1, null);
            this.logger.info("LogCrashReporter: " + str + " saved and flushed");
        } catch (Exception e) {
            this.logger.error("LogCrashReporter: failed to save " + str + ": " + e.getMessage());
            throw e;
        }
    }

    /* compiled from: LogCrashReporter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/onesignal/logger/crash/LogCrashReporter$Companion;", "", "()V", "OSSDK_CRASH_FATAL", "", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
