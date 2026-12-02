package io.sentry.android.core;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import io.sentry.C1100a0;
import io.sentry.C1142b0;
import io.sentry.C1157h0;
import io.sentry.C1160j;
import io.sentry.C1168n;
import io.sentry.C1173p0;
import io.sentry.C1174q;
import io.sentry.C1182u0;
import io.sentry.CompositePerformanceCollector;
import io.sentry.ILogger;
import io.sentry.Integration;
import io.sentry.ReplayController;
import io.sentry.SentryLevel;
import io.sentry.android.core.EnvelopeFileObserverIntegration;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.anr.AnrProfilingIntegration;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import io.sentry.android.distribution.DistributionIntegration;
import io.sentry.android.fragment.FragmentLifecycleIntegration;
import io.sentry.android.replay.C1139b;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.timber.SentryTimberIntegration;
import io.sentry.cache.PersistingScopeObserver;
import io.sentry.compose.gestures.ComposeGestureTargetLocator;
import io.sentry.compose.viewhierarchy.ComposeViewHierarchyExporter;
import io.sentry.protocol.SentryId;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.util.LazyEvaluator;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.android.core.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1130s {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v22, types: [java.lang.Object, io.sentry.IPerformanceCollector] */
    /* JADX WARN: Type inference failed for: r12v23, types: [io.sentry.android.core.j, java.lang.Object, io.sentry.IPerformanceCollector] */
    public static void a(SentryAndroidOptions sentryAndroidOptions, Context context, Q q6, io.sentry.util.g gVar, n.H0 h0, boolean z3) {
        if (sentryAndroidOptions.getCacheDirPath() != null && (sentryAndroidOptions.getEnvelopeDiskCache() instanceof io.sentry.transport.g)) {
            sentryAndroidOptions.setEnvelopeDiskCache(new io.sentry.android.core.cache.b(sentryAndroidOptions));
        }
        if (sentryAndroidOptions.getConnectionStatusProvider() instanceof C1100a0) {
            sentryAndroidOptions.setConnectionStatusProvider(new io.sentry.android.core.internal.util.c(context, sentryAndroidOptions, q6, sentryAndroidOptions.getMonotonicTicker()));
        }
        if (sentryAndroidOptions.getCacheDirPath() != null) {
            sentryAndroidOptions.addScopeObserver(new PersistingScopeObserver(sentryAndroidOptions));
            sentryAndroidOptions.addOptionsObserver(new io.sentry.cache.d(sentryAndroidOptions));
            PackageInfo f2 = P.f(context, q6);
            if (f2 != null) {
                long j = f2.lastUpdateTime;
                if (j > 0) {
                    sentryAndroidOptions.addOptionsObserver(new u0(sentryAndroidOptions, j));
                }
            }
        }
        sentryAndroidOptions.addEventProcessor(new C1160j(sentryAndroidOptions));
        sentryAndroidOptions.addEventProcessor(new T(context, q6, sentryAndroidOptions));
        sentryAndroidOptions.addEventProcessor(new t0(sentryAndroidOptions, h0));
        sentryAndroidOptions.addEventProcessor(new ScreenshotEventProcessor(sentryAndroidOptions, q6, z3));
        sentryAndroidOptions.addEventProcessor(new ViewHierarchyEventProcessor(sentryAndroidOptions));
        sentryAndroidOptions.addEventProcessor(new M(context, q6, sentryAndroidOptions));
        if (sentryAndroidOptions.getTransportGate() instanceof io.sentry.transport.i) {
            sentryAndroidOptions.setTransportGate(new A(sentryAndroidOptions));
        }
        io.sentry.android.core.performance.g c6 = io.sentry.android.core.performance.g.c();
        sentryAndroidOptions.setAppStartExtender(c6.f9392q0);
        if (sentryAndroidOptions.getModulesLoader() instanceof io.sentry.internal.modules.d) {
            sentryAndroidOptions.setModulesLoader(new io.sentry.internal.modules.e(context, sentryAndroidOptions));
        }
        if (sentryAndroidOptions.getDebugMetaLoader() instanceof io.sentry.internal.debugmeta.a) {
            sentryAndroidOptions.setDebugMetaLoader(new V0.a(context, sentryAndroidOptions.getLogger()));
        }
        if (sentryAndroidOptions.getVersionDetector() instanceof C1182u0) {
            sentryAndroidOptions.setVersionDetector(new C1174q(sentryAndroidOptions));
        }
        LazyEvaluator lazyEvaluator = new LazyEvaluator(new C1129q(gVar, sentryAndroidOptions));
        boolean k6 = io.sentry.util.g.k("androidx.compose.ui.node.Owner", sentryAndroidOptions);
        if (sentryAndroidOptions.getGestureTargetLocators().isEmpty()) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(new io.sentry.android.core.internal.gestures.a(lazyEvaluator));
            if (k6 && io.sentry.util.g.k("io.sentry.compose.gestures.ComposeGestureTargetLocator", sentryAndroidOptions)) {
                arrayList.add(new ComposeGestureTargetLocator(sentryAndroidOptions.getLogger()));
            }
            sentryAndroidOptions.setGestureTargetLocators(arrayList);
        }
        if (sentryAndroidOptions.getViewHierarchyExporters().isEmpty() && k6 && io.sentry.util.g.k("io.sentry.compose.viewhierarchy.ComposeViewHierarchyExporter", sentryAndroidOptions)) {
            ArrayList arrayList2 = new ArrayList(1);
            arrayList2.add(new ComposeViewHierarchyExporter(sentryAndroidOptions.getLogger()));
            sentryAndroidOptions.setViewHierarchyExporters(arrayList2);
        }
        if (sentryAndroidOptions.getThreadChecker() instanceof io.sentry.util.thread.a) {
            sentryAndroidOptions.setThreadChecker(io.sentry.android.core.internal.util.e.f9264a);
        }
        if (sentryAndroidOptions.getSocketTagger() instanceof C1173p0) {
            sentryAndroidOptions.setSocketTagger(C1135x.f9443L);
        }
        if (sentryAndroidOptions.getPerformanceCollectors().isEmpty()) {
            sentryAndroidOptions.addPerformanceCollector(new Object());
            ILogger logger = sentryAndroidOptions.getLogger();
            ?? obj = new Object();
            obj.f9297a = 0L;
            obj.f9298b = 0L;
            obj.f9299c = 1L;
            obj.f9300d = false;
            io.sentry.util.a.s("Logger is required.", logger);
            sentryAndroidOptions.addPerformanceCollector(obj);
            if (sentryAndroidOptions.isEnablePerformanceV2()) {
                SentryFrameMetricsCollector frameMetricsCollector = sentryAndroidOptions.getFrameMetricsCollector();
                io.sentry.util.a.s("options.getFrameMetricsCollector is required", frameMetricsCollector);
                sentryAndroidOptions.addPerformanceCollector(new G0(sentryAndroidOptions, frameMetricsCollector));
            }
        }
        if (sentryAndroidOptions.getCompositePerformanceCollector() instanceof io.sentry.Z) {
            sentryAndroidOptions.setCompositePerformanceCollector(new C1168n(sentryAndroidOptions));
        }
        if (z3 && (sentryAndroidOptions.getReplayController().getBreadcrumbConverter() instanceof C1157h0)) {
            ReplayController replayController = sentryAndroidOptions.getReplayController();
            io.sentry.android.replay.d dVar = new io.sentry.android.replay.d();
            sentryAndroidOptions.setBeforeBreadcrumb(new C1139b(dVar, sentryAndroidOptions.getBeforeBreadcrumb()));
            replayController.setBreadcrumbConverter(dVar);
        }
        AutoClosableReentrantLock autoClosableReentrantLock = io.sentry.android.core.performance.g.t0;
        autoClosableReentrantLock.a();
        try {
            C1136y c1136y = c6.f9378b0;
            C1118i c1118i = c6.f9379c0;
            c6.f9378b0 = null;
            c6.f9379c0 = null;
            autoClosableReentrantLock.close();
            CompositePerformanceCollector compositePerformanceCollector = sentryAndroidOptions.getCompositePerformanceCollector();
            io.sentry.Y y2 = io.sentry.Y.f8805Q;
            if (!sentryAndroidOptions.isProfilingEnabled() && sentryAndroidOptions.getProfilesSampleRate() == null) {
                sentryAndroidOptions.setTransactionProfiler(y2);
                if (c1136y != null) {
                    c1136y.close();
                }
                if (c1118i != null) {
                    sentryAndroidOptions.setContinuousProfiler(c1118i);
                    SentryId sentryId = c1118i.h0;
                    if (c1118i.f9138b0 && !sentryId.equals(SentryId.EMPTY_ID)) {
                        compositePerformanceCollector.c(sentryId.toString());
                        return;
                    }
                    return;
                }
                SentryFrameMetricsCollector frameMetricsCollector2 = sentryAndroidOptions.getFrameMetricsCollector();
                io.sentry.util.a.s("options.getFrameMetricsCollector is required", frameMetricsCollector2);
                if (Build.VERSION.SDK_INT >= 35) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    sentryAndroidOptions.setContinuousProfiler(new o0(sentryAndroidOptions.getLogger(), frameMetricsCollector2, new C1129q(sentryAndroidOptions, 0), new r(context, sentryAndroidOptions)));
                    io.sentry.util.a.a("PerfettoContinuousProfiling");
                    return;
                }
                if (sentryAndroidOptions.isEnableLegacyProfiling()) {
                    sentryAndroidOptions.setContinuousProfiler(new C1118i(q6, frameMetricsCollector2, sentryAndroidOptions.getLogger(), sentryAndroidOptions.getProfilingTracesDirPath(), sentryAndroidOptions.getProfilingTracesHz(), new C1129q(sentryAndroidOptions, 1)));
                    return;
                } else {
                    sentryAndroidOptions.getLogger().r(SentryLevel.WARNING, "enableLegacyProfiling is disabled and device is below API 35. No profiling data will be collected.", new Object[0]);
                    return;
                }
            }
            sentryAndroidOptions.setContinuousProfiler(C1142b0.f9792H);
            if (!sentryAndroidOptions.isEnableLegacyProfiling()) {
                sentryAndroidOptions.getLogger().r(SentryLevel.WARNING, "Transaction-based profiling (profilesSampleRate/profilesSampler) is disabled because enableLegacyProfiling is false. Transaction-based profiling always uses the legacy profiler and is not supported by Perfetto. No profiling data will be collected. Use profileSessionSampleRate for continuous profiling instead.", new Object[0]);
                sentryAndroidOptions.setTransactionProfiler(y2);
                if (c1136y != null) {
                    c1136y.close();
                }
                if (c1118i != null) {
                    c1118i.close(true);
                    return;
                }
                return;
            }
            if (c1118i != null) {
                c1118i.close(true);
            }
            if (c1136y != null) {
                sentryAndroidOptions.setTransactionProfiler(c1136y);
                return;
            }
            SentryFrameMetricsCollector frameMetricsCollector3 = sentryAndroidOptions.getFrameMetricsCollector();
            io.sentry.util.a.s("options.getFrameMetricsCollector is required", frameMetricsCollector3);
            sentryAndroidOptions.setTransactionProfiler(new C1136y(context, q6, frameMetricsCollector3, sentryAndroidOptions.getLogger(), sentryAndroidOptions.getProfilingTracesDirPath(), sentryAndroidOptions.isProfilingEnabled(), sentryAndroidOptions.getProfilingTracesHz(), new C1129q(sentryAndroidOptions, 4)));
        } finally {
        }
    }

    public static void b(Context context, SentryAndroidOptions sentryAndroidOptions, Q q6, io.sentry.util.g gVar, n.H0 h0, boolean z3, boolean z4, boolean z6, boolean z7) {
        Integration anrIntegration;
        LazyEvaluator lazyEvaluator = new LazyEvaluator(new C1129q(sentryAndroidOptions, 2));
        sentryAndroidOptions.addIntegration(new SendCachedEnvelopeIntegration(new C1174q(new C1129q(sentryAndroidOptions, 3)), lazyEvaluator));
        sentryAndroidOptions.addIntegration(new NdkIntegration(io.sentry.util.g.o(sentryAndroidOptions.getLogger(), "io.sentry.android.ndk.SentryNdk", true)));
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 31) {
            sentryAndroidOptions.addIntegration(new TombstoneIntegration(context));
        }
        sentryAndroidOptions.addIntegration(new EnvelopeFileObserverIntegration.OutboxEnvelopeFileObserverIntegration(0));
        sentryAndroidOptions.addIntegration(new SendCachedEnvelopeIntegration(new io.flutter.plugin.editing.a(3, new C1129q(sentryAndroidOptions, 3)), lazyEvaluator));
        sentryAndroidOptions.addIntegration(new AppLifecycleIntegration());
        if (i6 >= 30) {
            anrIntegration = new AnrV2Integration(context);
        } else {
            anrIntegration = new AnrIntegration(context);
        }
        sentryAndroidOptions.addIntegration(anrIntegration);
        sentryAndroidOptions.addIntegration(new AnrProfilingIntegration());
        if (context instanceof Application) {
            Application application = (Application) context;
            sentryAndroidOptions.addIntegration(new ActivityLifecycleIntegration(application, q6, h0));
            sentryAndroidOptions.addIntegration(new ActivityBreadcrumbsIntegration(application));
            sentryAndroidOptions.addIntegration(new UserInteractionIntegration(application));
            sentryAndroidOptions.addIntegration(new FeedbackShakeIntegration(application));
            if (z3) {
                sentryAndroidOptions.addIntegration(new FragmentLifecycleIntegration(application, true, true));
            }
        } else {
            sentryAndroidOptions.getLogger().r(SentryLevel.WARNING, "ActivityLifecycle, FragmentLifecycle and UserInteraction Integrations need an Application class to be installed.", new Object[0]);
        }
        if (z4) {
            sentryAndroidOptions.addIntegration(new SentryTimberIntegration());
        }
        sentryAndroidOptions.addIntegration(new AppComponentsBreadcrumbsIntegration(context));
        sentryAndroidOptions.addIntegration(new SystemEventsBreadcrumbsIntegration(context));
        sentryAndroidOptions.addIntegration(new NetworkBreadcrumbsIntegration(context, q6));
        if (z6) {
            ReplayIntegration replayIntegration = new ReplayIntegration(context, io.sentry.transport.d.f10359H);
            sentryAndroidOptions.addIntegration(replayIntegration);
            sentryAndroidOptions.setReplayController(replayIntegration);
        }
        if (z7) {
            DistributionIntegration distributionIntegration = new DistributionIntegration(context);
            sentryAndroidOptions.setDistributionController(distributionIntegration);
            sentryAndroidOptions.addIntegration(distributionIntegration);
        }
        sentryAndroidOptions.getFeedbackOptions().f8688w = new SentryAndroidOptions.AndroidUserFeedbackFormHandler();
    }
}
