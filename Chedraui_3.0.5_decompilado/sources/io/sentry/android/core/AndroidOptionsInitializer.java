package io.sentry.android.core;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import io.sentry.ILogger;
import io.sentry.SendCachedEnvelopeFireAndForgetIntegration;
import io.sentry.SendFireAndForgetEnvelopeSender;
import io.sentry.SendFireAndForgetOutboxSender;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.Objects;
import java.io.File;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AndroidOptionsInitializer {
    private AndroidOptionsInitializer() {
    }

    static void init(final SentryAndroidOptions options, final Context context) {
        Objects.requireNonNull(context, "The application context is required.");
        Objects.requireNonNull(options, "The options object is required.");
        init(options, context, new AndroidLogger());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void init(final SentryAndroidOptions options, Context context, final ILogger logger) {
        init(options, context, logger, new BuildInfoProvider());
    }

    static void init(final SentryAndroidOptions options, Context context, final ILogger logger, final IBuildInfoProvider buildInfoProvider) {
        init(options, context, logger, buildInfoProvider, new LoadClass());
    }

    static void init(final SentryAndroidOptions options, Context context, final ILogger logger, final IBuildInfoProvider buildInfoProvider, final ILoadClass loadClass) {
        Objects.requireNonNull(context, "The context is required.");
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        Objects.requireNonNull(options, "The options object is required.");
        Objects.requireNonNull(logger, "The ILogger object is required.");
        options.setLogger(logger);
        ManifestMetadataReader.applyMetadata(context, options);
        initializeCacheDirs(context, options);
        installDefaultIntegrations(context, options, buildInfoProvider, loadClass);
        readDefaultOptionValues(options, context);
        options.addEventProcessor(new DefaultAndroidEventProcessor(context, logger, buildInfoProvider));
        options.addEventProcessor(new PerformanceAndroidEventProcessor(options));
        options.setTransportGate(new AndroidTransportGate(context, options.getLogger()));
    }

    private static void installDefaultIntegrations(final Context context, final SentryOptions options, final IBuildInfoProvider buildInfoProvider, final ILoadClass loadClass) {
        options.addIntegration(new SendCachedEnvelopeFireAndForgetIntegration(new SendFireAndForgetEnvelopeSender(new SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForgetDirPath() { // from class: io.sentry.android.core.-$$Lambda$AndroidOptionsInitializer$OowS8wI0ZzWhYvTQh7Haw8PDMho
            @Override // io.sentry.SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForgetDirPath
            public final String getDirPath() {
                String cacheDirPath;
                cacheDirPath = SentryOptions.this.getCacheDirPath();
                return cacheDirPath;
            }
        })));
        options.addIntegration(new NdkIntegration(loadNdkIfAvailable(options, buildInfoProvider, loadClass)));
        options.addIntegration(EnvelopeFileObserverIntegration.getOutboxFileObserver());
        options.addIntegration(new SendCachedEnvelopeFireAndForgetIntegration(new SendFireAndForgetOutboxSender(new SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForgetDirPath() { // from class: io.sentry.android.core.-$$Lambda$AndroidOptionsInitializer$17R15T6vbivgmNuB1SodDgq9lAQ
            @Override // io.sentry.SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForgetDirPath
            public final String getDirPath() {
                String outboxPath;
                outboxPath = SentryOptions.this.getOutboxPath();
                return outboxPath;
            }
        })));
        options.addIntegration(new AnrIntegration(context));
        options.addIntegration(new AppLifecycleIntegration());
        if (context instanceof Application) {
            options.addIntegration(new ActivityLifecycleIntegration((Application) context, buildInfoProvider));
        } else {
            options.getLogger().log(SentryLevel.WARNING, "ActivityBreadcrumbsIntegration needs an Application class to be installed.", new Object[0]);
        }
        options.addIntegration(new AppComponentsBreadcrumbsIntegration(context));
        options.addIntegration(new SystemEventsBreadcrumbsIntegration(context));
        options.addIntegration(new TempSensorBreadcrumbsIntegration(context));
        options.addIntegration(new PhoneStateBreadcrumbsIntegration(context));
    }

    private static void readDefaultOptionValues(final SentryAndroidOptions options, final Context context) {
        PackageInfo packageInfo = ContextUtils.getPackageInfo(context, options.getLogger());
        if (packageInfo != null) {
            if (options.getRelease() == null) {
                options.setRelease(getSentryReleaseVersion(packageInfo, ContextUtils.getVersionCode(packageInfo)));
            }
            String str = packageInfo.packageName;
            if (str != null && !str.startsWith("android.")) {
                options.addInAppInclude(str);
            }
        }
        if (options.getDistinctId() == null) {
            try {
                options.setDistinctId(Installation.id(context));
            } catch (RuntimeException e) {
                options.getLogger().log(SentryLevel.ERROR, "Could not generate distinct Id.", e);
            }
        }
    }

    private static String getSentryReleaseVersion(final PackageInfo packageInfo, final String versionCode) {
        return packageInfo.packageName + "@" + packageInfo.versionName + "+" + versionCode;
    }

    private static void initializeCacheDirs(final Context context, final SentryOptions options) {
        options.setCacheDirPath(new File(context.getCacheDir(), "sentry").getAbsolutePath());
    }

    private static boolean isNdkAvailable(final IBuildInfoProvider buildInfoProvider) {
        return buildInfoProvider.getSdkInfoVersion() >= 16;
    }

    private static Class<?> loadNdkIfAvailable(final SentryOptions options, final IBuildInfoProvider buildInfoProvider, final ILoadClass loadClass) {
        if (!isNdkAvailable(buildInfoProvider)) {
            return null;
        }
        try {
            return loadClass.loadClass(NdkIntegration.SENTRY_NDK_CLASS_NAME);
        } catch (ClassNotFoundException e) {
            options.getLogger().log(SentryLevel.ERROR, "Failed to load SentryNdk.", e);
            return null;
        } catch (UnsatisfiedLinkError e2) {
            options.getLogger().log(SentryLevel.ERROR, "Failed to load (UnsatisfiedLinkError) SentryNdk.", e2);
            return null;
        } catch (Throwable th) {
            options.getLogger().log(SentryLevel.ERROR, "Failed to initialize SentryNdk.", th);
            return null;
        }
    }
}
