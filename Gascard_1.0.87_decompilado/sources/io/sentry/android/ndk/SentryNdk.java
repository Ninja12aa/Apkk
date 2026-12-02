package io.sentry.android.ndk;

import io.sentry.android.core.BuildConfig;
import io.sentry.android.core.NdkHandlerStrategy;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.ndk.NdkOptions;
import io.sentry.protocol.SdkVersion;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class SentryNdk {
    private static final CountDownLatch loadLibraryLatch = new CountDownLatch(1);

    static {
        new Thread(new E1.c(12), "SentryNdkLoadLibs").start();
    }

    private SentryNdk() {
    }

    public static void close() {
        try {
            if (loadLibraryLatch.await(2000L, TimeUnit.MILLISECONDS)) {
                io.sentry.ndk.SentryNdk.close();
                return;
            }
            throw new IllegalStateException("Timeout waiting for Sentry NDK library to load");
        } catch (InterruptedException e5) {
            throw new IllegalStateException("Thread interrupted while waiting for NDK libs to be loaded", e5);
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, io.sentry.ndk.NativeModuleListLoader] */
    public static void init(SentryAndroidOptions sentryAndroidOptions) {
        SdkVersion sdkVersion = sentryAndroidOptions.getSdkVersion();
        int i6 = e.f9478a;
        if (sdkVersion != null) {
            sdkVersion.addPackage("maven:io.sentry:sentry-android-ndk", BuildConfig.VERSION_NAME);
        }
        try {
            if (loadLibraryLatch.await(2000L, TimeUnit.MILLISECONDS)) {
                String dsn = sentryAndroidOptions.getDsn();
                io.sentry.util.a.s("DSN is required for sentry-ndk", dsn);
                boolean isDebug = sentryAndroidOptions.isDebug();
                String outboxPath = sentryAndroidOptions.getOutboxPath();
                io.sentry.util.a.s("outbox path is required for sentry-ndk", outboxPath);
                NdkOptions ndkOptions = new NdkOptions(dsn, isDebug, outboxPath, sentryAndroidOptions.getRelease(), sentryAndroidOptions.getEnvironment(), sentryAndroidOptions.getDist(), sentryAndroidOptions.getMaxBreadcrumbs(), sentryAndroidOptions.getNativeSdkName());
                int ndkHandlerStrategy = sentryAndroidOptions.getNdkHandlerStrategy();
                if (ndkHandlerStrategy == NdkHandlerStrategy.SENTRY_HANDLER_STRATEGY_DEFAULT.getValue()) {
                    ndkOptions.setNdkHandlerStrategy(io.sentry.ndk.a.SENTRY_HANDLER_STRATEGY_DEFAULT);
                } else if (ndkHandlerStrategy == NdkHandlerStrategy.SENTRY_HANDLER_STRATEGY_CHAIN_AT_START.getValue()) {
                    ndkOptions.setNdkHandlerStrategy(io.sentry.ndk.a.SENTRY_HANDLER_STRATEGY_CHAIN_AT_START);
                }
                Double tracesSampleRate = sentryAndroidOptions.getTracesSampleRate();
                if (tracesSampleRate == null) {
                    ndkOptions.setTracesSampleRate(0.0f);
                } else {
                    ndkOptions.setTracesSampleRate(tracesSampleRate.floatValue());
                }
                ndkOptions.setEnableAppHangTracking(sentryAndroidOptions.isEnableNdkAppHangTracking());
                ndkOptions.setAppHangTimeoutMillis(sentryAndroidOptions.getNdkAppHangTimeoutIntervalMillis());
                io.sentry.ndk.SentryNdk.init(ndkOptions);
                if (sentryAndroidOptions.isEnableScopeSync()) {
                    sentryAndroidOptions.addScopeObserver(new d(sentryAndroidOptions));
                }
                sentryAndroidOptions.setDebugImagesLoader(new a(sentryAndroidOptions, new Object()));
                return;
            }
            throw new IllegalStateException("Timeout waiting for Sentry NDK library to load");
        } catch (InterruptedException e5) {
            throw new IllegalStateException("Thread interrupted while waiting for NDK libs to be loaded", e5);
        }
    }

    public static /* synthetic */ void lambda$static$0() {
        try {
            io.sentry.ndk.SentryNdk.loadNativeLibraries();
        } catch (Throwable unused) {
        }
        loadLibraryLatch.countDown();
    }
}
