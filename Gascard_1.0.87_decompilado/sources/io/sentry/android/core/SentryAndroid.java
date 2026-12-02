package io.sentry.android.core;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Process;
import android.os.SystemClock;
import android.os.Trace;
import io.sentry.ILogger;
import io.sentry.IScope;
import io.sentry.IScopes;
import io.sentry.Integration;
import io.sentry.ScopeType;
import io.sentry.Sentry;
import io.sentry.SentryLevel;
import io.sentry.SentryOpenTelemetryMode;
import io.sentry.SentryOptions;
import io.sentry.Session;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import io.sentry.android.core.performance.TimeSpan;
import io.sentry.android.fragment.FragmentLifecycleIntegration;
import io.sentry.android.timber.SentryTimberIntegration;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.util.LazyEvaluator;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class SentryAndroid {
    private static final String FRAGMENT_CLASS_NAME = "androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks";
    static final String SENTRY_DISTRIBUTION_INTEGRATION_CLASS_NAME = "io.sentry.android.distribution.DistributionIntegration";
    static final String SENTRY_FRAGMENT_INTEGRATION_CLASS_NAME = "io.sentry.android.fragment.FragmentLifecycleIntegration";
    static final String SENTRY_REPLAY_INTEGRATION_CLASS_NAME = "io.sentry.android.replay.ReplayIntegration";
    static final String SENTRY_TIMBER_INTEGRATION_CLASS_NAME = "io.sentry.android.timber.SentryTimberIntegration";
    private static final String TIMBER_CLASS_NAME = "timber.log.Timber";
    private static final long sdkInitMillis = SystemClock.uptimeMillis();
    protected static final AutoClosableReentrantLock staticLock = new Object();

    private SentryAndroid() {
    }

    private static void deduplicateIntegrations(SentryOptions sentryOptions, boolean z3, boolean z4) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Integration integration : sentryOptions.getIntegrations()) {
            if (z3 && (integration instanceof FragmentLifecycleIntegration)) {
                arrayList2.add(integration);
            }
            if (z4 && (integration instanceof SentryTimberIntegration)) {
                arrayList.add(integration);
            }
            if (integration instanceof SystemEventsBreadcrumbsIntegration) {
                arrayList3.add(integration);
            }
        }
        if (arrayList2.size() > 1) {
            for (int i6 = 0; i6 < arrayList2.size() - 1; i6++) {
                sentryOptions.getIntegrations().remove((Integration) arrayList2.get(i6));
            }
        }
        if (arrayList.size() > 1) {
            for (int i7 = 0; i7 < arrayList.size() - 1; i7++) {
                sentryOptions.getIntegrations().remove((Integration) arrayList.get(i7));
            }
        }
        if (arrayList3.size() > 1) {
            for (int i8 = 0; i8 < arrayList3.size() - 1; i8++) {
                sentryOptions.getIntegrations().remove((Integration) arrayList3.get(i8));
            }
        }
    }

    public static void init(Context context) {
        init(context, new C1135x(3));
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, n.H0] */
    /* JADX WARN: Type inference failed for: r4v1, types: [io.sentry.util.g, java.lang.Object] */
    public static void lambda$init$1(ILogger iLogger, Context context, Sentry.OptionsConfiguration optionsConfiguration, SentryAndroidOptions sentryAndroidOptions) {
        boolean z3;
        boolean z4;
        boolean k6 = io.sentry.util.g.k(TIMBER_CLASS_NAME, sentryAndroidOptions);
        if (io.sentry.util.g.k(FRAGMENT_CLASS_NAME, sentryAndroidOptions) && io.sentry.util.g.k(SENTRY_FRAGMENT_INTEGRATION_CLASS_NAME, sentryAndroidOptions)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (k6 && io.sentry.util.g.k(SENTRY_TIMBER_INTEGRATION_CLASS_NAME, sentryAndroidOptions)) {
            z4 = true;
        } else {
            z4 = false;
        }
        boolean k7 = io.sentry.util.g.k(SENTRY_REPLAY_INTEGRATION_CLASS_NAME, sentryAndroidOptions);
        boolean k8 = io.sentry.util.g.k(SENTRY_DISTRIBUTION_INTEGRATION_CLASS_NAME, sentryAndroidOptions);
        Q q6 = new Q(iLogger);
        ?? obj = new Object();
        Q q7 = new Q();
        ?? obj2 = new Object();
        obj2.f11849M = new ConcurrentHashMap();
        obj2.f11850Q = new WeakHashMap();
        obj2.f11852Y = new Object();
        obj2.f11853Z = new LazyEvaluator(new Z((io.sentry.util.g) obj, sentryAndroidOptions.getLogger()));
        obj2.f11847H = new LazyEvaluator(new f3.p(19));
        obj2.f11848L = sentryAndroidOptions;
        obj2.f11851X = q7;
        io.sentry.util.a.s("The context is required.", context);
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        sentryAndroidOptions.setLogger(iLogger);
        sentryAndroidOptions.setFatalLogger(new C1135x(2));
        sentryAndroidOptions.setDefaultScopeType(ScopeType.CURRENT);
        sentryAndroidOptions.setOpenTelemetryMode(SentryOpenTelemetryMode.OFF);
        sentryAndroidOptions.setDateProvider(new w0());
        sentryAndroidOptions.getLogs().setLoggerBatchProcessorFactory(new C1135x(4));
        sentryAndroidOptions.getMetrics().setMetricsBatchProcessorFactory(new C1135x(5));
        sentryAndroidOptions.setFlushTimeoutMillis(4000L);
        sentryAndroidOptions.setFrameMetricsCollector(new SentryFrameMetricsCollector(applicationContext, iLogger, q6));
        AbstractC1115g0.a(applicationContext, q6, sentryAndroidOptions);
        sentryAndroidOptions.setCacheDirPath(new File(applicationContext.getCacheDir(), "sentry").getAbsolutePath());
        io.sentry.android.core.anr.e.f9078a.set(true);
        PackageInfo f2 = P.f(applicationContext, q6);
        if (f2 != null) {
            if (sentryAndroidOptions.getRelease() == null) {
                sentryAndroidOptions.setRelease(f2.packageName + "@" + f2.versionName + "+" + P.g(f2, q6));
            }
            String str = f2.packageName;
            if (str != null && !str.startsWith("android.")) {
                sentryAndroidOptions.addInAppInclude(str);
            }
        }
        if (sentryAndroidOptions.getDistinctId() == null) {
            try {
                sentryAndroidOptions.setDistinctId(AbstractC1105b0.a(applicationContext));
            } catch (RuntimeException e5) {
                sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Could not generate distinct Id.", e5);
            }
        }
        J j = J.f8932X;
        if (j.f8934L == null) {
            AutoClosableReentrantLock autoClosableReentrantLock = j.f8933H;
            autoClosableReentrantLock.a();
            try {
                j.c(sentryAndroidOptions.getLogger());
                autoClosableReentrantLock.close();
            } finally {
            }
        }
        sentryAndroidOptions.activate();
        AbstractC1130s.b(context, sentryAndroidOptions, q6, obj, obj2, z3, z4, k7, k8);
        boolean z6 = z4;
        boolean z7 = z3;
        try {
            optionsConfiguration.configure(sentryAndroidOptions);
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Error in the 'OptionsConfiguration.configure' callback.", th);
        }
        io.sentry.android.core.performance.g c6 = io.sentry.android.core.performance.g.c();
        if (sentryAndroidOptions.isEnablePerformanceV2()) {
            TimeSpan timeSpan = c6.f9373Q;
            if (timeSpan.f9356M == 0) {
                timeSpan.g(Process.getStartUptimeMillis());
            }
        }
        if (context.getApplicationContext() instanceof Application) {
            c6.f((Application) context.getApplicationContext());
        }
        TimeSpan timeSpan2 = c6.f9374X;
        if (timeSpan2.f9356M == 0) {
            timeSpan2.g(sdkInitMillis);
        }
        AbstractC1130s.a(sentryAndroidOptions, context, q6, obj, obj2, k7);
        deduplicateIntegrations(sentryAndroidOptions, z7, z6);
    }

    public static void lambda$init$2(AtomicBoolean atomicBoolean, IScope iScope) {
        Session session = iScope.getSession();
        if (session != null && session.f8709H != null) {
            atomicBoolean.set(true);
        }
    }

    public static void init(Context context, ILogger iLogger) {
        init(context, iLogger, new p0(1));
    }

    public static void init(Context context, Sentry.OptionsConfiguration<SentryAndroidOptions> optionsConfiguration) {
        init(context, new C1135x(3), optionsConfiguration);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [io.sentry.OptionsContainer, java.lang.Object] */
    public static void init(Context context, ILogger iLogger, Sentry.OptionsConfiguration<SentryAndroidOptions> optionsConfiguration) {
        Trace.beginSection("SentryAndroid.init");
        try {
            try {
                try {
                    AutoClosableReentrantLock autoClosableReentrantLock = staticLock;
                    autoClosableReentrantLock.a();
                    try {
                        Sentry.init(new Object(), new C1110e(iLogger, context, optionsConfiguration), true);
                        IScopes currentScopes = Sentry.getCurrentScopes();
                        if (P.h()) {
                            if (currentScopes.getOptions().isEnableAutoSessionTracking()) {
                                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                                currentScopes.configureScope(new Z(3, atomicBoolean));
                                if (!atomicBoolean.get()) {
                                    currentScopes.startSession();
                                }
                            }
                            currentScopes.getOptions().getReplayController().onAppForegrounded(true);
                        }
                        autoClosableReentrantLock.close();
                    } catch (Throwable th) {
                        try {
                            autoClosableReentrantLock.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (IllegalAccessException e5) {
                    iLogger.E(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", e5);
                    throw new RuntimeException("Failed to initialize Sentry's SDK", e5);
                } catch (InstantiationException e6) {
                    iLogger.E(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", e6);
                    throw new RuntimeException("Failed to initialize Sentry's SDK", e6);
                }
            } catch (NoSuchMethodException e7) {
                iLogger.E(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", e7);
                throw new RuntimeException("Failed to initialize Sentry's SDK", e7);
            } catch (InvocationTargetException e8) {
                iLogger.E(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", e8);
                throw new RuntimeException("Failed to initialize Sentry's SDK", e8);
            }
        } finally {
            Trace.endSection();
        }
    }

    public static /* synthetic */ void lambda$init$0(SentryAndroidOptions sentryAndroidOptions) {
    }
}
