package com.onesignal.logger;

import com.onesignal.logger.attributes.LogFieldsPerEvent;
import com.onesignal.logger.attributes.LogFieldsTopLevel;
import com.onesignal.logger.crash.LogCrashReporter;
import com.onesignal.logger.crash.LogCrashUploader;
import com.onesignal.logger.internal.LogTelemetryCrashImpl;
import com.onesignal.logger.internal.LogTelemetryRemoteImpl;
import io.sentry.SentryEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LoggerFactory.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rJ&\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014¨\u0006\u0015"}, d2 = {"Lcom/onesignal/logger/LoggerFactory;", "", "()V", "createCrashLocalTelemetry", "Lcom/onesignal/logger/ILogTelemetryCrash;", "platformProvider", "Lcom/onesignal/logger/ILoggerPlatformProvider;", "fileStore", "Lcom/onesignal/logger/ILogFileStore;", "createCrashReporter", "Lcom/onesignal/logger/ILogCrashReporter;", "crashTelemetry", SentryEvent.JsonKeys.LOGGER, "Lcom/onesignal/logger/ILogger;", "createCrashUploader", "Lcom/onesignal/logger/crash/LogCrashUploader;", "remote", "Lcom/onesignal/logger/ILogTelemetryRemote;", "createRemoteTelemetry", "httpSender", "Lcom/onesignal/logger/ILogHttpSender;", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class LoggerFactory {
    public static final LoggerFactory INSTANCE = new LoggerFactory();

    private LoggerFactory() {
    }

    public final ILogTelemetryRemote createRemoteTelemetry(ILoggerPlatformProvider platformProvider, ILogHttpSender httpSender) {
        Intrinsics.checkNotNullParameter(platformProvider, "platformProvider");
        Intrinsics.checkNotNullParameter(httpSender, "httpSender");
        return new LogTelemetryRemoteImpl(platformProvider, httpSender, new LogFieldsTopLevel(platformProvider), new LogFieldsPerEvent(platformProvider), null, 16, null);
    }

    public final ILogTelemetryCrash createCrashLocalTelemetry(ILoggerPlatformProvider platformProvider, ILogFileStore fileStore) {
        Intrinsics.checkNotNullParameter(platformProvider, "platformProvider");
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        return new LogTelemetryCrashImpl(fileStore, new LogFieldsTopLevel(platformProvider), new LogFieldsPerEvent(platformProvider));
    }

    public final ILogCrashReporter createCrashReporter(ILogTelemetryCrash crashTelemetry, ILogger logger) {
        Intrinsics.checkNotNullParameter(crashTelemetry, "crashTelemetry");
        Intrinsics.checkNotNullParameter(logger, "logger");
        return new LogCrashReporter(crashTelemetry, logger);
    }

    public final LogCrashUploader createCrashUploader(ILoggerPlatformProvider platformProvider, ILogTelemetryRemote remote, ILogFileStore fileStore, ILogger logger) {
        Intrinsics.checkNotNullParameter(platformProvider, "platformProvider");
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        Intrinsics.checkNotNullParameter(logger, "logger");
        return new LogCrashUploader(platformProvider, remote, fileStore, logger);
    }
}
