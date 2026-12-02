package io.sentry.android.core;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.util.Objects;
import java.util.Locale;

/* loaded from: classes2.dex */
final class ManifestMetadataReader {
    static final String ANR_ENABLE = "io.sentry.anr.enable";
    static final String ANR_REPORT_DEBUG = "io.sentry.anr.report-debug";
    static final String ANR_TIMEOUT_INTERVAL_MILLIS = "io.sentry.anr.timeout-interval-millis";
    static final String ATTACH_THREADS = "io.sentry.attach-threads";
    static final String AUTO_INIT = "io.sentry.auto-init";
    static final String AUTO_SESSION_TRACKING_ENABLE = "io.sentry.auto-session-tracking.enable";
    static final String BREADCRUMBS_ACTIVITY_LIFECYCLE_ENABLE = "io.sentry.breadcrumbs.activity-lifecycle";
    static final String BREADCRUMBS_APP_COMPONENTS_ENABLE = "io.sentry.breadcrumbs.app-components";
    static final String BREADCRUMBS_APP_LIFECYCLE_ENABLE = "io.sentry.breadcrumbs.app-lifecycle";
    static final String BREADCRUMBS_SYSTEM_EVENTS_ENABLE = "io.sentry.breadcrumbs.system-events";
    static final String DEBUG = "io.sentry.debug";
    static final String DEBUG_LEVEL = "io.sentry.debug.level";
    static final String DSN = "io.sentry.dsn";
    static final String ENVIRONMENT = "io.sentry.environment";
    static final String NDK_ENABLE = "io.sentry.ndk.enable";
    static final String NDK_SCOPE_SYNC_ENABLE = "io.sentry.ndk.scope-sync.enable";
    static final String RELEASE = "io.sentry.release";
    static final String SAMPLE_RATE = "io.sentry.sample-rate";
    static final String SESSION_TRACKING_ENABLE = "io.sentry.session-tracking.enable";
    static final String SESSION_TRACKING_TIMEOUT_INTERVAL_MILLIS = "io.sentry.session-tracking.timeout-interval-millis";
    static final String TRACES_ACTIVITY_AUTO_FINISH_ENABLE = "io.sentry.traces.activity.auto-finish.enable";
    static final String TRACES_ACTIVITY_ENABLE = "io.sentry.traces.activity.enable";
    static final String TRACES_SAMPLE_RATE = "io.sentry.traces.sample-rate";
    static final String UNCAUGHT_EXCEPTION_HANDLER_ENABLE = "io.sentry.uncaught-exception-handler.enable";

    private ManifestMetadataReader() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void applyMetadata(final Context context, final SentryAndroidOptions options) {
        String readString;
        Objects.requireNonNull(context, "The application context is required.");
        Objects.requireNonNull(options, "The options object is required.");
        try {
            Bundle metadata = getMetadata(context);
            ILogger logger = options.getLogger();
            if (metadata != null) {
                options.setDebug(Boolean.valueOf(readBool(metadata, logger, DEBUG, options.isDebug())));
                if (options.isDebug() && (readString = readString(metadata, logger, DEBUG_LEVEL, options.getDiagnosticLevel().name().toLowerCase(Locale.ROOT))) != null) {
                    options.setDiagnosticLevel(SentryLevel.valueOf(readString.toUpperCase(Locale.ROOT)));
                }
                options.setAnrEnabled(readBool(metadata, logger, ANR_ENABLE, options.isAnrEnabled()));
                options.setEnableAutoSessionTracking(readBool(metadata, logger, AUTO_SESSION_TRACKING_ENABLE, readBool(metadata, logger, SESSION_TRACKING_ENABLE, options.isEnableAutoSessionTracking())));
                if (options.getSampleRate() == null) {
                    Double readDouble = readDouble(metadata, logger, SAMPLE_RATE);
                    if (readDouble.doubleValue() != -1.0d) {
                        options.setSampleRate(readDouble);
                    }
                }
                options.setAnrReportInDebug(readBool(metadata, logger, ANR_REPORT_DEBUG, options.isAnrReportInDebug()));
                options.setAnrTimeoutIntervalMillis(readLong(metadata, logger, ANR_TIMEOUT_INTERVAL_MILLIS, options.getAnrTimeoutIntervalMillis()));
                String readString2 = readString(metadata, logger, DSN, options.getDsn());
                if (readString2 == null) {
                    options.getLogger().log(SentryLevel.FATAL, "DSN is required. Use empty string to disable SDK.", new Object[0]);
                } else if (readString2.isEmpty()) {
                    options.getLogger().log(SentryLevel.DEBUG, "DSN is empty, disabling sentry-android", new Object[0]);
                }
                options.setDsn(readString2);
                options.setEnableNdk(readBool(metadata, logger, NDK_ENABLE, options.isEnableNdk()));
                options.setEnableScopeSync(readBool(metadata, logger, NDK_SCOPE_SYNC_ENABLE, options.isEnableScopeSync()));
                options.setRelease(readString(metadata, logger, RELEASE, options.getRelease()));
                options.setEnvironment(readString(metadata, logger, ENVIRONMENT, options.getEnvironment()));
                options.setSessionTrackingIntervalMillis(readLong(metadata, logger, SESSION_TRACKING_TIMEOUT_INTERVAL_MILLIS, options.getSessionTrackingIntervalMillis()));
                options.setEnableActivityLifecycleBreadcrumbs(readBool(metadata, logger, BREADCRUMBS_ACTIVITY_LIFECYCLE_ENABLE, options.isEnableActivityLifecycleBreadcrumbs()));
                options.setEnableAppLifecycleBreadcrumbs(readBool(metadata, logger, BREADCRUMBS_APP_LIFECYCLE_ENABLE, options.isEnableAppComponentBreadcrumbs()));
                options.setEnableSystemEventBreadcrumbs(readBool(metadata, logger, BREADCRUMBS_SYSTEM_EVENTS_ENABLE, options.isEnableSystemEventBreadcrumbs()));
                options.setEnableAppComponentBreadcrumbs(readBool(metadata, logger, BREADCRUMBS_APP_COMPONENTS_ENABLE, options.isEnableAppComponentBreadcrumbs()));
                options.setEnableUncaughtExceptionHandler(Boolean.valueOf(readBool(metadata, logger, UNCAUGHT_EXCEPTION_HANDLER_ENABLE, options.isEnableUncaughtExceptionHandler())));
                options.setAttachThreads(readBool(metadata, logger, ATTACH_THREADS, options.isAttachThreads()));
                if (options.getTracesSampleRate() == null) {
                    Double readDouble2 = readDouble(metadata, logger, TRACES_SAMPLE_RATE);
                    if (readDouble2.doubleValue() != -1.0d) {
                        options.setTracesSampleRate(readDouble2);
                    }
                }
                options.setEnableAutoActivityLifecycleTracing(readBool(metadata, logger, TRACES_ACTIVITY_ENABLE, options.isEnableAutoActivityLifecycleTracing()));
                options.setEnableActivityLifecycleTracingAutoFinish(readBool(metadata, logger, TRACES_ACTIVITY_AUTO_FINISH_ENABLE, options.isEnableActivityLifecycleTracingAutoFinish()));
            }
            options.getLogger().log(SentryLevel.INFO, "Retrieving configuration from AndroidManifest.xml", new Object[0]);
        } catch (Exception e) {
            options.getLogger().log(SentryLevel.ERROR, "Failed to read configuration from android manifest metadata.", e);
        }
    }

    private static boolean readBool(final Bundle metadata, final ILogger logger, final String key, final boolean defaultValue) {
        boolean z = metadata.getBoolean(key, defaultValue);
        logger.log(SentryLevel.DEBUG, "%s read: %s", key, Boolean.valueOf(z));
        return z;
    }

    private static String readString(final Bundle metadata, final ILogger logger, final String key, final String defaultValue) {
        String string = metadata.getString(key, defaultValue);
        logger.log(SentryLevel.DEBUG, "%s read: %s", key, string);
        return string;
    }

    private static Double readDouble(final Bundle metadata, final ILogger logger, final String key) {
        Double valueOf = Double.valueOf(Float.valueOf(metadata.getFloat(key, -1.0f)).doubleValue());
        logger.log(SentryLevel.DEBUG, "%s read: %s", key, valueOf);
        return valueOf;
    }

    private static long readLong(final Bundle metadata, final ILogger logger, final String key, final long defaultValue) {
        long j = metadata.getInt(key, (int) defaultValue);
        logger.log(SentryLevel.DEBUG, "%s read: %s", key, Long.valueOf(j));
        return j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isAutoInit(final Context context, final ILogger logger) {
        Objects.requireNonNull(context, "The application context is required.");
        try {
            Bundle metadata = getMetadata(context);
            r0 = metadata != null ? readBool(metadata, logger, AUTO_INIT, true) : true;
            logger.log(SentryLevel.INFO, "Retrieving auto-init from AndroidManifest.xml", new Object[0]);
        } catch (Exception e) {
            logger.log(SentryLevel.ERROR, "Failed to read auto-init from android manifest metadata.", e);
        }
        return r0;
    }

    private static Bundle getMetadata(final Context context) throws PackageManager.NameNotFoundException {
        return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
    }
}
