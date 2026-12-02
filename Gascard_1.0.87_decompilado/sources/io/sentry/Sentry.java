package io.sentry;

import B.C0006d;
import B0.RunnableC0053p;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryFeedbackOptions;
import io.sentry.SentryOptions;
import io.sentry.cache.IEnvelopeCache;
import io.sentry.cache.PersistingScopeObserver;
import io.sentry.internal.modules.IModulesLoader;
import io.sentry.logger.ILoggerApi;
import io.sentry.metrics.IMetricsApi;
import io.sentry.protocol.Feedback;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import io.sentry.util.AutoClosableReentrantLock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.ServiceLoader;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Sentry {
    public static final String APP_START_PROFILING_CONFIG_FILE_NAME = "app_start_profiling_config";
    private static final boolean GLOBAL_HUB_DEFAULT_MODE = false;
    private static volatile IScopesStorage scopesStorage = C1165l0.f9964a;
    private static volatile IScopes rootScopes = C1161j0.f9956b;
    private static final IScope globalScope = new Scope(SentryOptions.empty());
    private static volatile boolean globalHubMode = false;
    private static final Charset UTF_8 = Charset.forName("UTF-8");
    private static final long classCreationTimestamp = System.currentTimeMillis();
    private static final AutoClosableReentrantLock lock = new Object();

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public interface OptionsConfiguration<T extends SentryOptions> {
        void configure(T t6);
    }

    private Sentry() {
    }

    public static void addBreadcrumb(Breadcrumb breadcrumb, Hint hint) {
        getCurrentScopes().addBreadcrumb(breadcrumb, hint);
    }

    public static void addFeatureFlag(String str, Boolean bool) {
        getCurrentScopes().addFeatureFlag(str, bool);
    }

    private static <T extends SentryOptions> void applyOptionsConfiguration(OptionsConfiguration<T> optionsConfiguration, T t6) {
        try {
            optionsConfiguration.configure(t6);
        } catch (Throwable th) {
            t6.getLogger().E(SentryLevel.ERROR, "Error in the 'OptionsConfiguration.configure' callback.", th);
        }
    }

    public static void bindClient(ISentryClient iSentryClient) {
        getCurrentScopes().bindClient(iSentryClient);
    }

    public static SentryId captureCheckIn(CheckIn checkIn) {
        return getCurrentScopes().captureCheckIn(checkIn);
    }

    public static SentryId captureEvent(SentryEvent sentryEvent) {
        return getCurrentScopes().captureEvent(sentryEvent);
    }

    public static SentryId captureException(Throwable th) {
        return getCurrentScopes().captureException(th);
    }

    @Deprecated
    public static SentryId captureFeedback(Feedback feedback) {
        return feedback().c(feedback);
    }

    public static SentryId captureMessage(String str) {
        return getCurrentScopes().captureMessage(str);
    }

    @Deprecated
    public static void captureUserFeedback(UserFeedback userFeedback) {
        getCurrentScopes().captureUserFeedback(userFeedback);
    }

    public static void clearBreadcrumbs() {
        getCurrentScopes().clearBreadcrumbs();
    }

    public static void close() {
        AutoClosableReentrantLock autoClosableReentrantLock = lock;
        autoClosableReentrantLock.a();
        try {
            IScopes currentScopes = getCurrentScopes();
            rootScopes = C1161j0.f9956b;
            getScopesStorage().close();
            currentScopes.close(false);
            autoClosableReentrantLock.close();
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void configureScope(ScopeCallback scopeCallback) {
        configureScope(null, scopeCallback);
    }

    public static TransactionContext continueTrace(String str, List<String> list) {
        return getCurrentScopes().continueTrace(str, list);
    }

    public static IDistributionApi distribution() {
        return getCurrentScopes().getScope().getOptions().getDistributionController();
    }

    public static void endSession() {
        getCurrentScopes().endSession();
    }

    public static void extendAppStart() {
        getCurrentScopes().getOptions().getAppStartExtender().c();
    }

    public static IFeedbackApi feedback() {
        return getCurrentScopes().feedback();
    }

    private static void finalizePreviousSession(SentryOptions sentryOptions, IScopes iScopes) {
        try {
            sentryOptions.getExecutorService().submit(new RunnableC1188x0(iScopes, sentryOptions));
        } catch (Throwable th) {
            sentryOptions.getLogger().E(SentryLevel.DEBUG, "Failed to finalize previous session.", th);
        }
    }

    public static void finishExtendedAppStart() {
        getCurrentScopes().getOptions().getAppStartExtender().e();
    }

    public static void flush(long j) {
        getCurrentScopes().flush(j);
    }

    public static IScopes forkedCurrentScope(String str) {
        return getCurrentScopes().forkedCurrentScope(str);
    }

    public static IScopes forkedRootScopes(String str) {
        if (globalHubMode) {
            return rootScopes;
        }
        return rootScopes.forkedScopes(str);
    }

    public static IScopes forkedScopes(String str) {
        return getCurrentScopes().forkedScopes(str);
    }

    public static BaggageHeader getBaggage() {
        return getCurrentScopes().getBaggage();
    }

    @Deprecated
    public static IHub getCurrentHub() {
        return new D(getCurrentScopes());
    }

    public static IScopes getCurrentScopes() {
        return getCurrentScopes(true);
    }

    public static ISpan getExtendedAppStartSpan() {
        return getCurrentScopes().getOptions().getAppStartExtender().g();
    }

    public static IScope getGlobalScope() {
        return globalScope;
    }

    public static SentryId getLastEventId() {
        return getCurrentScopes().getLastEventId();
    }

    private static IScopesStorage getScopesStorage() {
        return scopesStorage;
    }

    public static ISpan getSpan() {
        if (globalHubMode && io.sentry.util.j.f10405a) {
            return getCurrentScopes().getTransaction();
        }
        return getCurrentScopes().getSpan();
    }

    public static SentryTraceHeader getTraceparent() {
        return getCurrentScopes().getTraceparent();
    }

    private static void handleAppStartProfilingConfig(SentryOptions sentryOptions, ISentryExecutorService iSentryExecutorService) {
        try {
            iSentryExecutorService.submit(new J0(sentryOptions, 0));
        } catch (Throwable th) {
            sentryOptions.getLogger().E(SentryLevel.ERROR, "Failed to call the executor. App start profiling config will not be changed. Did you call Sentry.close()?", th);
        }
    }

    public static void init() {
        init((OptionsConfiguration<SentryOptions>) new f3.p(15), false);
    }

    private static void initConfigurations(SentryOptions sentryOptions) {
        IEnvelopeCache cVar;
        ILogger logger = sentryOptions.getLogger();
        SentryLevel sentryLevel = SentryLevel.INFO;
        logger.r(sentryLevel, "Initializing SDK with DSN: '%s'", sentryOptions.getDsn());
        if (sentryOptions.getOutboxPath() == null) {
            logger.r(sentryLevel, "No outbox dir path is defined in options.", new Object[0]);
        }
        if (sentryOptions.getCacheDirPath() != null && (sentryOptions.getEnvelopeDiskCache() instanceof io.sentry.transport.g)) {
            int i6 = io.sentry.cache.c.f9816d0;
            String cacheDirPath = sentryOptions.getCacheDirPath();
            int maxCacheItems = sentryOptions.getMaxCacheItems();
            if (cacheDirPath == null) {
                sentryOptions.getLogger().r(SentryLevel.WARNING, "cacheDirPath is null, returning NoOpEnvelopeCache", new Object[0]);
                cVar = io.sentry.transport.g.f10365H;
            } else {
                cVar = new io.sentry.cache.c(sentryOptions, cacheDirPath, maxCacheItems);
            }
            sentryOptions.setEnvelopeDiskCache(cVar);
        }
        String profilingTracesDirPath = sentryOptions.getProfilingTracesDirPath();
        if ((sentryOptions.isProfilingEnabled() || sentryOptions.isContinuousProfilingEnabled()) && profilingTracesDirPath != null) {
            File file = new File(profilingTracesDirPath);
            file.mkdirs();
            try {
                sentryOptions.getExecutorService().submit(new androidx.lifecycle.G(7, file));
            } catch (RejectedExecutionException e5) {
                sentryOptions.getLogger().E(SentryLevel.ERROR, "Failed to call the executor. Old profiles will not be deleted. Did you call Sentry.close()?", e5);
            }
        }
        IModulesLoader modulesLoader = sentryOptions.getModulesLoader();
        if (!sentryOptions.isSendModules()) {
            sentryOptions.setModulesLoader(io.sentry.internal.modules.d.f9950a);
        } else if (modulesLoader instanceof io.sentry.internal.modules.d) {
            sentryOptions.setModulesLoader(new io.sentry.internal.modules.e(Arrays.asList(new io.sentry.internal.modules.b(sentryOptions.getLogger()), new io.sentry.internal.modules.e(sentryOptions.getLogger())), sentryOptions.getLogger()));
        }
        if (sentryOptions.getDebugMetaLoader() instanceof io.sentry.internal.debugmeta.a) {
            sentryOptions.setDebugMetaLoader(new io.sentry.internal.debugmeta.b(sentryOptions.getLogger()));
        }
        List<Properties> o6 = sentryOptions.getDebugMetaLoader().o();
        if (o6 != null) {
            if (sentryOptions.getBundleIds().isEmpty()) {
                Iterator it = o6.iterator();
                while (it.hasNext()) {
                    String property = ((Properties) it.next()).getProperty("io.sentry.bundle-ids");
                    sentryOptions.getLogger().r(SentryLevel.DEBUG, "Bundle IDs found: %s", property);
                    if (property != null) {
                        for (String str : property.split(",", -1)) {
                            sentryOptions.addBundleId(str);
                        }
                    }
                }
            }
            if (sentryOptions.getProguardUuid() == null) {
                Iterator it2 = o6.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    String property2 = ((Properties) it2.next()).getProperty("io.sentry.ProguardUuids");
                    if (property2 != null) {
                        sentryOptions.getLogger().r(SentryLevel.DEBUG, "Proguard UUID found: %s", property2);
                        sentryOptions.setProguardUuid(property2);
                        break;
                    }
                }
            }
            Iterator it3 = o6.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Properties properties = (Properties) it3.next();
                String property3 = properties.getProperty("io.sentry.build-tool");
                if (property3 != null) {
                    String property4 = properties.getProperty("io.sentry.build-tool-version");
                    if (property4 == null) {
                        property4 = "unknown";
                    }
                    sentryOptions.getLogger().r(SentryLevel.DEBUG, "Build tool found: %s, version %s", property3, property4);
                    C1149d1.d().b(property3, property4);
                }
            }
            for (Properties properties2 : o6) {
                String property5 = properties2.getProperty("io.sentry.distribution.org-slug");
                String property6 = properties2.getProperty("io.sentry.distribution.project-slug");
                String property7 = properties2.getProperty("io.sentry.distribution.auth-token");
                String property8 = properties2.getProperty("io.sentry.distribution.build-configuration");
                String property9 = properties2.getProperty("io.sentry.distribution.install-groups-override");
                if (property5 != null || property6 != null || property7 != null || property8 != null || property9 != null) {
                    SentryOptions.DistributionOptions distribution = sentryOptions.getDistribution();
                    if (property5 != null && !property5.isEmpty() && distribution.orgSlug.isEmpty()) {
                        sentryOptions.getLogger().r(SentryLevel.DEBUG, "Distribution org slug found: %s", property5);
                        distribution.orgSlug = property5;
                    }
                    if (property6 != null && !property6.isEmpty() && distribution.projectSlug.isEmpty()) {
                        sentryOptions.getLogger().r(SentryLevel.DEBUG, "Distribution project slug found: %s", property6);
                        distribution.projectSlug = property6;
                    }
                    if (property7 != null && !property7.isEmpty() && distribution.orgAuthToken.isEmpty()) {
                        sentryOptions.getLogger().r(SentryLevel.DEBUG, "Distribution org auth token found", new Object[0]);
                        distribution.orgAuthToken = property7;
                    }
                    if (property8 != null && !property8.isEmpty() && distribution.buildConfiguration == null) {
                        sentryOptions.getLogger().r(SentryLevel.DEBUG, "Distribution build configuration found: %s", property8);
                        distribution.buildConfiguration = property8;
                    }
                    if (property9 != null && !property9.isEmpty() && distribution.installGroupsOverride == null) {
                        String[] split = property9.split(",", -1);
                        ArrayList arrayList = new ArrayList();
                        for (String str2 : split) {
                            String trim = str2.trim();
                            if (!trim.isEmpty()) {
                                arrayList.add(trim);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            sentryOptions.getLogger().r(SentryLevel.DEBUG, "Distribution install groups override found: %s", arrayList);
                            distribution.installGroupsOverride = arrayList;
                        }
                    }
                }
            }
        }
        if (sentryOptions.getThreadChecker() instanceof io.sentry.util.thread.a) {
            sentryOptions.setThreadChecker(io.sentry.util.thread.b.f10422b);
        }
        if (sentryOptions.getPerformanceCollectors().isEmpty()) {
            sentryOptions.addPerformanceCollector(new H());
        }
        if (sentryOptions.isEnableBackpressureHandling() && !io.sentry.util.j.f10405a) {
            if (sentryOptions.getBackpressureMonitor() instanceof io.sentry.backpressure.b) {
                sentryOptions.setBackpressureMonitor(new io.sentry.backpressure.a(sentryOptions, ScopesAdapter.getInstance()));
            }
            sentryOptions.getBackpressureMonitor().start();
        }
        initJvmContinuousProfiling(sentryOptions);
        sentryOptions.getLogger().r(SentryLevel.INFO, "Continuous profiler is enabled %s mode: %s", Boolean.valueOf(sentryOptions.isContinuousProfilingEnabled()), sentryOptions.getProfileLifecycle());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, io.sentry.ILogger] */
    private static void initFatalLogger(SentryOptions sentryOptions) {
        if (sentryOptions.getFatalLogger() instanceof C1153f0) {
            sentryOptions.setFatalLogger(new Object());
        }
    }

    private static void initForOpenTelemetryMaybe(SentryOptions sentryOptions) {
        List list;
        boolean z3 = io.sentry.util.j.f10405a;
        if (!z3) {
            if (SentryOpenTelemetryMode.AUTO.equals(sentryOptions.getOpenTelemetryMode())) {
                C1153f0 c1153f0 = C1153f0.f9885H;
                if (io.sentry.util.g.i("io.sentry.opentelemetry.agent.AgentMarker", c1153f0)) {
                    sentryOptions.getLogger().r(SentryLevel.DEBUG, "openTelemetryMode has been inferred from AUTO to AGENT", new Object[0]);
                    sentryOptions.setOpenTelemetryMode(SentryOpenTelemetryMode.AGENT);
                } else if (io.sentry.util.g.i("io.sentry.opentelemetry.agent.AgentlessMarker", c1153f0)) {
                    sentryOptions.getLogger().r(SentryLevel.DEBUG, "openTelemetryMode has been inferred from AUTO to AGENTLESS", new Object[0]);
                    sentryOptions.setOpenTelemetryMode(SentryOpenTelemetryMode.AGENTLESS);
                } else if (io.sentry.util.g.i("io.sentry.opentelemetry.agent.AgentlessSpringMarker", c1153f0)) {
                    sentryOptions.getLogger().r(SentryLevel.DEBUG, "openTelemetryMode has been inferred from AUTO to AGENTLESS_SPRING", new Object[0]);
                    sentryOptions.setOpenTelemetryMode(SentryOpenTelemetryMode.AGENTLESS_SPRING);
                }
            }
        }
        SentryOpenTelemetryMode sentryOpenTelemetryMode = SentryOpenTelemetryMode.OFF;
        if (sentryOpenTelemetryMode == sentryOptions.getOpenTelemetryMode()) {
            sentryOptions.setSpanFactory(new C1176r0(1));
        }
        initScopesStorage(sentryOptions);
        if (!z3) {
            SentryOpenTelemetryMode openTelemetryMode = sentryOptions.getOpenTelemetryMode();
            if (sentryOpenTelemetryMode.equals(openTelemetryMode)) {
                list = Collections.EMPTY_LIST;
            } else {
                ConcurrentHashMap concurrentHashMap = io.sentry.util.o.f10413a;
                ArrayList arrayList = new ArrayList();
                SentryOpenTelemetryMode sentryOpenTelemetryMode2 = SentryOpenTelemetryMode.AGENT;
                if (sentryOpenTelemetryMode2 == openTelemetryMode || SentryOpenTelemetryMode.AGENTLESS_SPRING == openTelemetryMode) {
                    arrayList.add("auto.http.spring_jakarta.webmvc");
                    arrayList.add("auto.http.spring.webmvc");
                    arrayList.add("auto.http.spring7.webmvc");
                    arrayList.add("auto.spring_jakarta.webflux");
                    arrayList.add("auto.spring.webflux");
                    arrayList.add("auto.spring7.webflux");
                    arrayList.add("auto.db.jdbc");
                    arrayList.add("auto.http.spring_jakarta.webclient");
                    arrayList.add("auto.http.spring.webclient");
                    arrayList.add("auto.http.spring7.webclient");
                    arrayList.add("auto.http.spring_jakarta.restclient");
                    arrayList.add("auto.http.spring.restclient");
                    arrayList.add("auto.http.spring7.restclient");
                    arrayList.add("auto.http.spring_jakarta.resttemplate");
                    arrayList.add("auto.http.spring.resttemplate");
                    arrayList.add("auto.http.spring7.resttemplate");
                    arrayList.add("auto.http.openfeign");
                    arrayList.add("auto.http.ktor-client");
                    arrayList.add("auto.queue.spring_jakarta.kafka.producer");
                    arrayList.add("auto.queue.spring_jakarta.kafka.consumer");
                    arrayList.add("auto.queue.kafka.producer");
                    arrayList.add("auto.queue.kafka.consumer");
                }
                if (sentryOpenTelemetryMode2 == openTelemetryMode) {
                    arrayList.add("auto.graphql.graphql");
                    arrayList.add("auto.graphql.graphql22");
                }
                list = arrayList;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                sentryOptions.addIgnoredSpanOrigin((String) it.next());
            }
        }
    }

    private static void initJvmContinuousProfiling(SentryOptions sentryOptions) {
        ILogger logger;
        Object obj;
        Object obj2 = null;
        if (!io.sentry.util.j.f10405a && sentryOptions.isContinuousProfilingEnabled() && (sentryOptions.getContinuousProfiler() instanceof C1142b0)) {
            try {
                io.sentry.util.a.j(sentryOptions);
                logger = sentryOptions.getLogger();
                sentryOptions.getProfilingTracesHz();
                sentryOptions.getExecutorService();
                try {
                    Iterator it = ServiceLoader.load(io.sentry.profiling.a.class).iterator();
                    if (it.hasNext()) {
                        obj = it.next();
                    } else {
                        obj = null;
                    }
                } catch (Throwable th) {
                    logger.E(SentryLevel.ERROR, "Failed to load continuous profiler provider, using NoOpContinuousProfiler", th);
                }
            } catch (Exception e5) {
                sentryOptions.getLogger().E(SentryLevel.ERROR, "Failed to create default profiling traces directory", e5);
            }
            if (obj == null) {
                logger.r(SentryLevel.DEBUG, "No continuous profiler provider found, using NoOpContinuousProfiler", new Object[0]);
                sentryOptions.getLogger().r(SentryLevel.WARNING, "Could not load profiler, profiling will be disabled. If you are using Spring or Spring Boot with the OTEL Agent profiler init will be retried.", new Object[0]);
                sentryOptions.getContinuousProfiler();
            } else {
                throw new ClassCastException();
            }
        } else {
            sentryOptions.getContinuousProfiler();
        }
        if (!io.sentry.util.j.f10405a && sentryOptions.isContinuousProfilingEnabled() && (sentryOptions.getProfilerConverter() instanceof C1155g0)) {
            ILogger logger2 = ScopesAdapter.getInstance().getGlobalScope().getOptions().getLogger();
            try {
                Iterator it2 = ServiceLoader.load(io.sentry.profiling.b.class).iterator();
                if (it2.hasNext()) {
                    obj2 = it2.next();
                }
            } catch (Throwable th2) {
                logger2.E(SentryLevel.ERROR, "Failed to load profile converter provider, using NoOpProfileConverter", th2);
            }
            if (obj2 == null) {
                logger2.r(SentryLevel.DEBUG, "No profile converter provider found, using NoOpProfileConverter", new Object[0]);
                sentryOptions.getLogger().r(SentryLevel.WARNING, "Could not load profile converter. If you are using Spring or Spring Boot with the OTEL Agent, profile converter init will be retried.", new Object[0]);
                sentryOptions.getProfilerConverter();
                return;
            }
            throw new ClassCastException();
        }
        sentryOptions.getProfilerConverter();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, io.sentry.ILogger] */
    private static void initLogger(SentryOptions sentryOptions) {
        if (sentryOptions.isDebug() && (sentryOptions.getLogger() instanceof C1153f0)) {
            sentryOptions.setLogger(new Object());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v4, types: [io.sentry.IScopesStorage] */
    /* JADX WARN: Type inference failed for: r2v9, types: [io.sentry.IScopesStorage, java.lang.Object] */
    private static void initScopesStorage(SentryOptions sentryOptions) {
        ?? r22;
        Class o6;
        Object newInstance;
        getScopesStorage().close();
        if (sentryOptions.getScopesStorageFactory() != null) {
            scopesStorage = sentryOptions.getScopesStorageFactory().a();
            scopesStorage.getClass();
            return;
        }
        if (SentryOpenTelemetryMode.OFF == sentryOptions.getOpenTelemetryMode()) {
            scopesStorage = new Object();
            return;
        }
        C1153f0 c1153f0 = C1153f0.f9885H;
        if (!io.sentry.util.j.f10405a && io.sentry.util.g.i("io.sentry.opentelemetry.OtelContextScopesStorage", c1153f0) && (o6 = io.sentry.util.g.o(c1153f0, "io.sentry.opentelemetry.OtelContextScopesStorage", true)) != null) {
            try {
                newInstance = o6.getDeclaredConstructor(null).newInstance(null);
            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
            }
            if (newInstance instanceof IScopesStorage) {
                r22 = (IScopesStorage) newInstance;
                scopesStorage = r22;
            }
        }
        r22 = new Object();
        scopesStorage = r22;
    }

    public static Boolean isCrashedLastRun() {
        return getCurrentScopes().isCrashedLastRun();
    }

    public static boolean isEnabled() {
        return getCurrentScopes().isEnabled();
    }

    public static boolean isHealthy() {
        return getCurrentScopes().isHealthy();
    }

    public static void lambda$handleAppStartProfilingConfig$3(SentryOptions sentryOptions) {
        TracesSamplingDecision tracesSamplingDecision;
        String cacheDirPathWithoutDsn = sentryOptions.getCacheDirPathWithoutDsn();
        if (cacheDirPathWithoutDsn != null) {
            File file = new File(cacheDirPathWithoutDsn);
            File file2 = new File(file, APP_START_PROFILING_CONFIG_FILE_NAME);
            try {
                io.sentry.util.a.g(file2);
                if (sentryOptions.isEnableAppStartProfiling() || sentryOptions.isStartProfilerOnAppStart()) {
                    if (!sentryOptions.isStartProfilerOnAppStart() && !sentryOptions.isTracingEnabled()) {
                        sentryOptions.getLogger().r(SentryLevel.INFO, "Tracing is disabled and app start profiling will not start.", new Object[0]);
                        return;
                    }
                    if (!io.sentry.util.a.e(file)) {
                        sentryOptions.getLogger().r(SentryLevel.ERROR, "Failed to create cache dir %s", cacheDirPathWithoutDsn);
                        return;
                    }
                    if (file2.createNewFile()) {
                        if (sentryOptions.isEnableAppStartProfiling()) {
                            tracesSamplingDecision = sampleAppStartProfiling(sentryOptions);
                        } else {
                            tracesSamplingDecision = new TracesSamplingDecision(Boolean.FALSE, null);
                        }
                        K0 k02 = new K0(sentryOptions, tracesSamplingDecision);
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        try {
                            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, UTF_8));
                            try {
                                sentryOptions.getSerializer().b(k02, bufferedWriter);
                                bufferedWriter.close();
                                fileOutputStream.close();
                            } finally {
                            }
                        } catch (Throwable th) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                }
            } catch (Throwable th3) {
                sentryOptions.getLogger().E(SentryLevel.ERROR, "Unable to create app start profiling config file. ", th3);
            }
        }
    }

    public static /* synthetic */ void lambda$initConfigurations$5(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.lastModified() < classCreationTimestamp - TimeUnit.MINUTES.toMillis(5L)) {
                    io.sentry.util.a.g(file2);
                }
            }
        }
    }

    public static void lambda$notifyOptionsObservers$4(SentryOptions sentryOptions) {
        for (IOptionsObserver iOptionsObserver : sentryOptions.getOptionsObservers()) {
            iOptionsObserver.e(sentryOptions.getRelease());
            iOptionsObserver.c(sentryOptions.getProguardUuid());
            iOptionsObserver.d(sentryOptions.getSdkVersion());
            iOptionsObserver.f(sentryOptions.getDist());
            iOptionsObserver.b(sentryOptions.getEnvironment());
            iOptionsObserver.a(sentryOptions.getTags());
            iOptionsObserver.g(sentryOptions.getSessionReplay().getOnErrorSampleRate());
        }
        PersistingScopeObserver findPersistingScopeObserver = sentryOptions.findPersistingScopeObserver();
        if (findPersistingScopeObserver != null) {
            try {
                io.sentry.cache.tape.e eVar = (io.sentry.cache.tape.e) findPersistingScopeObserver.f9806b.a();
                eVar.clear();
                eVar.S();
            } catch (IOException e5) {
                findPersistingScopeObserver.f9805a.getLogger().E(SentryLevel.ERROR, "Failed to clear breadcrumbs from file queue", e5);
            }
            findPersistingScopeObserver.i("user.json");
            findPersistingScopeObserver.i("level.json");
            findPersistingScopeObserver.i("request.json");
            findPersistingScopeObserver.i("fingerprint.json");
            findPersistingScopeObserver.i("contexts.json");
            findPersistingScopeObserver.i("extras.json");
            findPersistingScopeObserver.i("tags.json");
            findPersistingScopeObserver.i("trace.json");
            findPersistingScopeObserver.i("transaction.json");
        }
    }

    public static ILoggerApi logger() {
        return getCurrentScopes().logger();
    }

    public static IMetricsApi metrics() {
        return getCurrentScopes().metrics();
    }

    private static void movePreviousSession(SentryOptions sentryOptions) {
        try {
            sentryOptions.getExecutorService().submit(new RunnableC0053p(15, sentryOptions));
        } catch (Throwable th) {
            sentryOptions.getLogger().E(SentryLevel.DEBUG, "Failed to move previous session.", th);
        }
    }

    private static void notifyOptionsObservers(SentryOptions sentryOptions) {
        try {
            sentryOptions.getExecutorService().submit(new J0(sentryOptions, 1));
        } catch (Throwable th) {
            sentryOptions.getLogger().E(SentryLevel.DEBUG, "Failed to notify options observers.", th);
        }
    }

    @Deprecated
    public static void popScope() {
        if (!globalHubMode) {
            getCurrentScopes().popScope();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x039b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x013a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x012a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x011a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x018a A[LOOP:0: B:38:0x0184->B:40:0x018a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01d8 A[LOOP:1: B:48:0x01d2->B:50:0x01d8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01f4 A[LOOP:2: B:53:0x01ee->B:55:0x01f4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0255 A[LOOP:4: B:80:0x024f->B:82:0x0255, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0279 A[LOOP:5: B:85:0x0273->B:87:0x0279, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02ef  */
    /* JADX WARN: Type inference failed for: r3v2, types: [io.sentry.Y, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean preInitConfigurations(SentryOptions sentryOptions) {
        Properties properties;
        Properties f2;
        io.sentry.config.b bVar;
        String property;
        Double valueOf;
        String property2;
        Double valueOf2;
        String property3;
        Double valueOf3;
        String property4;
        String property5;
        String property6;
        Iterator it;
        Iterator it2;
        List<String> list;
        Iterator it3;
        Iterator it4;
        String property7;
        List list2;
        String property8;
        List list3;
        String property9;
        List list4;
        Long c6;
        Long c7;
        String property10;
        Long c8;
        Long c9;
        String property11;
        String property12;
        InputStream resourceAsStream;
        Properties f6;
        Properties f7;
        if (sentryOptions.isEnableExternalConfiguration()) {
            ?? obj = new Object();
            ArrayList arrayList = new ArrayList();
            arrayList.add(new io.sentry.config.e("sentry.", System.getProperties()));
            arrayList.add(new Object());
            String property13 = System.getProperty("sentry.properties.file");
            if (property13 != null && (f7 = new C0006d(property13, (Y) obj, true).f()) != null) {
                arrayList.add(new io.sentry.config.e(f7));
            }
            String str = System.getenv("SENTRY_PROPERTIES_FILE");
            if (str != null && (f6 = new C0006d(str, (Y) obj, true).f()) != null) {
                arrayList.add(new io.sentry.config.e(f6));
            }
            Double d6 = null;
            try {
                resourceAsStream = io.sentry.util.a.d(io.sentry.config.a.class.getClassLoader()).getResourceAsStream("sentry.properties");
            } catch (IOException e5) {
                obj.C(SentryLevel.ERROR, e5, "Failed to load Sentry configuration from classpath resource: %s", "sentry.properties");
            }
            if (resourceAsStream != null) {
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(resourceAsStream);
                    try {
                        properties = new Properties();
                        properties.load(bufferedInputStream);
                        bufferedInputStream.close();
                        resourceAsStream.close();
                        if (properties != null) {
                            arrayList.add(new io.sentry.config.e(properties));
                        }
                        f2 = new C0006d("sentry.properties", (Y) obj, false).f();
                        if (f2 != null) {
                            arrayList.add(new io.sentry.config.e(f2));
                        }
                        bVar = new io.sentry.config.b(arrayList);
                        ILogger logger = sentryOptions.getLogger();
                        ExternalOptions externalOptions = new ExternalOptions();
                        externalOptions.f8528a = bVar.getProperty("dsn");
                        externalOptions.f8529b = bVar.getProperty(SentryBaseEvent.JsonKeys.ENVIRONMENT);
                        externalOptions.f8530c = bVar.getProperty("release");
                        externalOptions.f8531d = bVar.getProperty(SentryBaseEvent.JsonKeys.DIST);
                        externalOptions.f8532e = bVar.getProperty("servername");
                        externalOptions.f8533f = bVar.b("uncaught.handler.enabled");
                        externalOptions.f8551y = bVar.b("uncaught.handler.print-stacktrace");
                        property = bVar.getProperty("sample-rate");
                        if (property != null) {
                            try {
                                valueOf = Double.valueOf(property);
                            } catch (NumberFormatException unused) {
                            }
                            externalOptions.f8536i = valueOf;
                            property2 = bVar.getProperty("traces-sample-rate");
                            if (property2 != null) {
                                try {
                                    valueOf2 = Double.valueOf(property2);
                                } catch (NumberFormatException unused2) {
                                }
                                externalOptions.j = valueOf2;
                                property3 = bVar.getProperty("profiles-sample-rate");
                                if (property3 != null) {
                                    try {
                                        valueOf3 = Double.valueOf(property3);
                                    } catch (NumberFormatException unused3) {
                                    }
                                    externalOptions.f8537k = valueOf3;
                                    externalOptions.f8534g = bVar.b("debug");
                                    externalOptions.f8535h = bVar.b("enable-deduplication");
                                    externalOptions.f8552z = bVar.b("send-client-reports");
                                    externalOptions.f8520Q = bVar.b("force-init");
                                    property4 = bVar.getProperty("max-request-body-size");
                                    if (property4 != null) {
                                        externalOptions.f8538l = SentryOptions.RequestSize.valueOf(property4.toUpperCase(Locale.ROOT));
                                    }
                                    for (Map.Entry entry : ((ConcurrentHashMap) bVar.a()).entrySet()) {
                                        externalOptions.f8539m.put((String) entry.getKey(), (String) entry.getValue());
                                    }
                                    property5 = bVar.getProperty("proxy.host");
                                    String property14 = bVar.getProperty("proxy.user");
                                    String property15 = bVar.getProperty("proxy.pass");
                                    property6 = bVar.getProperty("proxy.port");
                                    if (property6 == null) {
                                        property6 = "80";
                                    }
                                    if (property5 != null) {
                                        externalOptions.f8540n = new SentryOptions.Proxy(property5, property6, property14, property15);
                                    }
                                    it = bVar.d("in-app-includes").iterator();
                                    while (it.hasNext()) {
                                        externalOptions.f8542p.add((String) it.next());
                                    }
                                    it2 = bVar.d("in-app-excludes").iterator();
                                    while (it2.hasNext()) {
                                        externalOptions.f8541o.add((String) it2.next());
                                    }
                                    if (bVar.getProperty("trace-propagation-targets") != null) {
                                        list = bVar.d("trace-propagation-targets");
                                    } else {
                                        list = null;
                                    }
                                    if (list == null && bVar.getProperty("tracing-origins") != null) {
                                        list = bVar.d("tracing-origins");
                                    }
                                    if (list != null) {
                                        for (String str2 : list) {
                                            if (externalOptions.f8543q == null) {
                                                externalOptions.f8543q = new CopyOnWriteArrayList();
                                            }
                                            if (!str2.isEmpty()) {
                                                externalOptions.f8543q.add(str2);
                                            }
                                        }
                                    }
                                    it3 = bVar.d("context-tags").iterator();
                                    while (it3.hasNext()) {
                                        externalOptions.f8544r.add((String) it3.next());
                                    }
                                    externalOptions.f8545s = bVar.getProperty("proguard-uuid");
                                    it4 = bVar.d("bundle-ids").iterator();
                                    while (it4.hasNext()) {
                                        externalOptions.f8504A.add((String) it4.next());
                                    }
                                    externalOptions.f8546t = bVar.c("idle-timeout");
                                    externalOptions.f8547u = bVar.c("shutdown-timeout-millis");
                                    externalOptions.f8548v = bVar.c("session-flush-timeout-millis");
                                    property7 = bVar.getProperty("ignored-errors");
                                    if (property7 != null) {
                                        list2 = Arrays.asList(property7.split(","));
                                    } else {
                                        list2 = null;
                                    }
                                    externalOptions.f8550x = list2;
                                    externalOptions.f8505B = bVar.b("enabled");
                                    externalOptions.f8506C = bVar.b("enable-pretty-serialization-output");
                                    externalOptions.f8513J = bVar.b("send-modules");
                                    externalOptions.f8514K = bVar.b("send-default-pii");
                                    property8 = bVar.getProperty("ignored-checkins");
                                    if (property8 != null) {
                                        list3 = Arrays.asList(property8.split(","));
                                    } else {
                                        list3 = null;
                                    }
                                    externalOptions.f8511H = list3;
                                    property9 = bVar.getProperty("ignored-transactions");
                                    if (property9 != null) {
                                        list4 = Arrays.asList(property9.split(","));
                                    } else {
                                        list4 = null;
                                    }
                                    externalOptions.f8512I = list4;
                                    externalOptions.f8515L = bVar.b("enable-backpressure-handling");
                                    externalOptions.f8516M = bVar.b("enable-database-transaction-tracing");
                                    externalOptions.f8517N = bVar.b("enable-cache-tracing");
                                    externalOptions.f8518O = bVar.b("enable-queue-tracing");
                                    externalOptions.f8519P = bVar.b("global-hub-mode");
                                    externalOptions.f8521R = bVar.b("capture-open-telemetry-events");
                                    externalOptions.f8508E = bVar.b("logs.enabled");
                                    externalOptions.f8509F = bVar.b("metrics.enabled");
                                    for (String str3 : bVar.d("ignored-exceptions-for-type")) {
                                        try {
                                            Class<?> cls = Class.forName(str3);
                                            if (Throwable.class.isAssignableFrom(cls)) {
                                                externalOptions.f8549w.add(cls);
                                            } else {
                                                logger.r(SentryLevel.WARNING, "Skipping setting %s as ignored-exception-for-type. Reason: %s does not extend Throwable", str3, str3);
                                            }
                                        } catch (ClassNotFoundException unused4) {
                                            logger.r(SentryLevel.WARNING, "Skipping setting %s as ignored-exception-for-type. Reason: %s class is not found", str3, str3);
                                        }
                                    }
                                    c6 = bVar.c("cron.default-checkin-margin");
                                    c7 = bVar.c("cron.default-max-runtime");
                                    property10 = bVar.getProperty("cron.default-timezone");
                                    c8 = bVar.c("cron.default-failure-issue-threshold");
                                    c9 = bVar.c("cron.default-recovery-threshold");
                                    if (c6 == null || c7 != null || property10 != null || c8 != null || c9 != null) {
                                        SentryOptions.Cron cron = new SentryOptions.Cron();
                                        cron.setDefaultCheckinMargin(c6);
                                        cron.setDefaultMaxRuntime(c7);
                                        cron.setDefaultTimezone(property10);
                                        cron.setDefaultFailureIssueThreshold(c8);
                                        cron.setDefaultRecoveryThreshold(c9);
                                        externalOptions.f8527X = cron;
                                    }
                                    externalOptions.f8525V = bVar.b("enable-strict-trace-continuation");
                                    externalOptions.f8526W = bVar.getProperty("org-id");
                                    externalOptions.f8507D = bVar.b("enable-spotlight");
                                    externalOptions.f8510G = bVar.getProperty("spotlight-connection-url");
                                    property11 = bVar.getProperty("profile-session-sample-rate");
                                    if (property11 != null) {
                                        try {
                                            d6 = Double.valueOf(property11);
                                        } catch (NumberFormatException unused5) {
                                        }
                                    }
                                    externalOptions.f8522S = d6;
                                    externalOptions.f8523T = bVar.getProperty("profiling-traces-dir-path");
                                    property12 = bVar.getProperty("profile-lifecycle");
                                    if (property12 != null && !property12.isEmpty()) {
                                        externalOptions.f8524U = ProfileLifecycle.valueOf(property12.toUpperCase());
                                    }
                                    sentryOptions.merge(externalOptions);
                                }
                                valueOf3 = null;
                                externalOptions.f8537k = valueOf3;
                                externalOptions.f8534g = bVar.b("debug");
                                externalOptions.f8535h = bVar.b("enable-deduplication");
                                externalOptions.f8552z = bVar.b("send-client-reports");
                                externalOptions.f8520Q = bVar.b("force-init");
                                property4 = bVar.getProperty("max-request-body-size");
                                if (property4 != null) {
                                }
                                while (r5.hasNext()) {
                                }
                                property5 = bVar.getProperty("proxy.host");
                                String property142 = bVar.getProperty("proxy.user");
                                String property152 = bVar.getProperty("proxy.pass");
                                property6 = bVar.getProperty("proxy.port");
                                if (property6 == null) {
                                }
                                if (property5 != null) {
                                }
                                it = bVar.d("in-app-includes").iterator();
                                while (it.hasNext()) {
                                }
                                it2 = bVar.d("in-app-excludes").iterator();
                                while (it2.hasNext()) {
                                }
                                if (bVar.getProperty("trace-propagation-targets") != null) {
                                }
                                if (list == null) {
                                    list = bVar.d("tracing-origins");
                                }
                                if (list != null) {
                                }
                                it3 = bVar.d("context-tags").iterator();
                                while (it3.hasNext()) {
                                }
                                externalOptions.f8545s = bVar.getProperty("proguard-uuid");
                                it4 = bVar.d("bundle-ids").iterator();
                                while (it4.hasNext()) {
                                }
                                externalOptions.f8546t = bVar.c("idle-timeout");
                                externalOptions.f8547u = bVar.c("shutdown-timeout-millis");
                                externalOptions.f8548v = bVar.c("session-flush-timeout-millis");
                                property7 = bVar.getProperty("ignored-errors");
                                if (property7 != null) {
                                }
                                externalOptions.f8550x = list2;
                                externalOptions.f8505B = bVar.b("enabled");
                                externalOptions.f8506C = bVar.b("enable-pretty-serialization-output");
                                externalOptions.f8513J = bVar.b("send-modules");
                                externalOptions.f8514K = bVar.b("send-default-pii");
                                property8 = bVar.getProperty("ignored-checkins");
                                if (property8 != null) {
                                }
                                externalOptions.f8511H = list3;
                                property9 = bVar.getProperty("ignored-transactions");
                                if (property9 != null) {
                                }
                                externalOptions.f8512I = list4;
                                externalOptions.f8515L = bVar.b("enable-backpressure-handling");
                                externalOptions.f8516M = bVar.b("enable-database-transaction-tracing");
                                externalOptions.f8517N = bVar.b("enable-cache-tracing");
                                externalOptions.f8518O = bVar.b("enable-queue-tracing");
                                externalOptions.f8519P = bVar.b("global-hub-mode");
                                externalOptions.f8521R = bVar.b("capture-open-telemetry-events");
                                externalOptions.f8508E = bVar.b("logs.enabled");
                                externalOptions.f8509F = bVar.b("metrics.enabled");
                                while (r5.hasNext()) {
                                }
                                c6 = bVar.c("cron.default-checkin-margin");
                                c7 = bVar.c("cron.default-max-runtime");
                                property10 = bVar.getProperty("cron.default-timezone");
                                c8 = bVar.c("cron.default-failure-issue-threshold");
                                c9 = bVar.c("cron.default-recovery-threshold");
                                if (c6 == null) {
                                }
                                SentryOptions.Cron cron2 = new SentryOptions.Cron();
                                cron2.setDefaultCheckinMargin(c6);
                                cron2.setDefaultMaxRuntime(c7);
                                cron2.setDefaultTimezone(property10);
                                cron2.setDefaultFailureIssueThreshold(c8);
                                cron2.setDefaultRecoveryThreshold(c9);
                                externalOptions.f8527X = cron2;
                                externalOptions.f8525V = bVar.b("enable-strict-trace-continuation");
                                externalOptions.f8526W = bVar.getProperty("org-id");
                                externalOptions.f8507D = bVar.b("enable-spotlight");
                                externalOptions.f8510G = bVar.getProperty("spotlight-connection-url");
                                property11 = bVar.getProperty("profile-session-sample-rate");
                                if (property11 != null) {
                                }
                                externalOptions.f8522S = d6;
                                externalOptions.f8523T = bVar.getProperty("profiling-traces-dir-path");
                                property12 = bVar.getProperty("profile-lifecycle");
                                if (property12 != null) {
                                    externalOptions.f8524U = ProfileLifecycle.valueOf(property12.toUpperCase());
                                }
                                sentryOptions.merge(externalOptions);
                            }
                            valueOf2 = null;
                            externalOptions.j = valueOf2;
                            property3 = bVar.getProperty("profiles-sample-rate");
                            if (property3 != null) {
                            }
                            valueOf3 = null;
                            externalOptions.f8537k = valueOf3;
                            externalOptions.f8534g = bVar.b("debug");
                            externalOptions.f8535h = bVar.b("enable-deduplication");
                            externalOptions.f8552z = bVar.b("send-client-reports");
                            externalOptions.f8520Q = bVar.b("force-init");
                            property4 = bVar.getProperty("max-request-body-size");
                            if (property4 != null) {
                            }
                            while (r5.hasNext()) {
                            }
                            property5 = bVar.getProperty("proxy.host");
                            String property1422 = bVar.getProperty("proxy.user");
                            String property1522 = bVar.getProperty("proxy.pass");
                            property6 = bVar.getProperty("proxy.port");
                            if (property6 == null) {
                            }
                            if (property5 != null) {
                            }
                            it = bVar.d("in-app-includes").iterator();
                            while (it.hasNext()) {
                            }
                            it2 = bVar.d("in-app-excludes").iterator();
                            while (it2.hasNext()) {
                            }
                            if (bVar.getProperty("trace-propagation-targets") != null) {
                            }
                            if (list == null) {
                            }
                            if (list != null) {
                            }
                            it3 = bVar.d("context-tags").iterator();
                            while (it3.hasNext()) {
                            }
                            externalOptions.f8545s = bVar.getProperty("proguard-uuid");
                            it4 = bVar.d("bundle-ids").iterator();
                            while (it4.hasNext()) {
                            }
                            externalOptions.f8546t = bVar.c("idle-timeout");
                            externalOptions.f8547u = bVar.c("shutdown-timeout-millis");
                            externalOptions.f8548v = bVar.c("session-flush-timeout-millis");
                            property7 = bVar.getProperty("ignored-errors");
                            if (property7 != null) {
                            }
                            externalOptions.f8550x = list2;
                            externalOptions.f8505B = bVar.b("enabled");
                            externalOptions.f8506C = bVar.b("enable-pretty-serialization-output");
                            externalOptions.f8513J = bVar.b("send-modules");
                            externalOptions.f8514K = bVar.b("send-default-pii");
                            property8 = bVar.getProperty("ignored-checkins");
                            if (property8 != null) {
                            }
                            externalOptions.f8511H = list3;
                            property9 = bVar.getProperty("ignored-transactions");
                            if (property9 != null) {
                            }
                            externalOptions.f8512I = list4;
                            externalOptions.f8515L = bVar.b("enable-backpressure-handling");
                            externalOptions.f8516M = bVar.b("enable-database-transaction-tracing");
                            externalOptions.f8517N = bVar.b("enable-cache-tracing");
                            externalOptions.f8518O = bVar.b("enable-queue-tracing");
                            externalOptions.f8519P = bVar.b("global-hub-mode");
                            externalOptions.f8521R = bVar.b("capture-open-telemetry-events");
                            externalOptions.f8508E = bVar.b("logs.enabled");
                            externalOptions.f8509F = bVar.b("metrics.enabled");
                            while (r5.hasNext()) {
                            }
                            c6 = bVar.c("cron.default-checkin-margin");
                            c7 = bVar.c("cron.default-max-runtime");
                            property10 = bVar.getProperty("cron.default-timezone");
                            c8 = bVar.c("cron.default-failure-issue-threshold");
                            c9 = bVar.c("cron.default-recovery-threshold");
                            if (c6 == null) {
                            }
                            SentryOptions.Cron cron22 = new SentryOptions.Cron();
                            cron22.setDefaultCheckinMargin(c6);
                            cron22.setDefaultMaxRuntime(c7);
                            cron22.setDefaultTimezone(property10);
                            cron22.setDefaultFailureIssueThreshold(c8);
                            cron22.setDefaultRecoveryThreshold(c9);
                            externalOptions.f8527X = cron22;
                            externalOptions.f8525V = bVar.b("enable-strict-trace-continuation");
                            externalOptions.f8526W = bVar.getProperty("org-id");
                            externalOptions.f8507D = bVar.b("enable-spotlight");
                            externalOptions.f8510G = bVar.getProperty("spotlight-connection-url");
                            property11 = bVar.getProperty("profile-session-sample-rate");
                            if (property11 != null) {
                            }
                            externalOptions.f8522S = d6;
                            externalOptions.f8523T = bVar.getProperty("profiling-traces-dir-path");
                            property12 = bVar.getProperty("profile-lifecycle");
                            if (property12 != null) {
                            }
                            sentryOptions.merge(externalOptions);
                        }
                        valueOf = null;
                        externalOptions.f8536i = valueOf;
                        property2 = bVar.getProperty("traces-sample-rate");
                        if (property2 != null) {
                        }
                        valueOf2 = null;
                        externalOptions.j = valueOf2;
                        property3 = bVar.getProperty("profiles-sample-rate");
                        if (property3 != null) {
                        }
                        valueOf3 = null;
                        externalOptions.f8537k = valueOf3;
                        externalOptions.f8534g = bVar.b("debug");
                        externalOptions.f8535h = bVar.b("enable-deduplication");
                        externalOptions.f8552z = bVar.b("send-client-reports");
                        externalOptions.f8520Q = bVar.b("force-init");
                        property4 = bVar.getProperty("max-request-body-size");
                        if (property4 != null) {
                        }
                        while (r5.hasNext()) {
                        }
                        property5 = bVar.getProperty("proxy.host");
                        String property14222 = bVar.getProperty("proxy.user");
                        String property15222 = bVar.getProperty("proxy.pass");
                        property6 = bVar.getProperty("proxy.port");
                        if (property6 == null) {
                        }
                        if (property5 != null) {
                        }
                        it = bVar.d("in-app-includes").iterator();
                        while (it.hasNext()) {
                        }
                        it2 = bVar.d("in-app-excludes").iterator();
                        while (it2.hasNext()) {
                        }
                        if (bVar.getProperty("trace-propagation-targets") != null) {
                        }
                        if (list == null) {
                        }
                        if (list != null) {
                        }
                        it3 = bVar.d("context-tags").iterator();
                        while (it3.hasNext()) {
                        }
                        externalOptions.f8545s = bVar.getProperty("proguard-uuid");
                        it4 = bVar.d("bundle-ids").iterator();
                        while (it4.hasNext()) {
                        }
                        externalOptions.f8546t = bVar.c("idle-timeout");
                        externalOptions.f8547u = bVar.c("shutdown-timeout-millis");
                        externalOptions.f8548v = bVar.c("session-flush-timeout-millis");
                        property7 = bVar.getProperty("ignored-errors");
                        if (property7 != null) {
                        }
                        externalOptions.f8550x = list2;
                        externalOptions.f8505B = bVar.b("enabled");
                        externalOptions.f8506C = bVar.b("enable-pretty-serialization-output");
                        externalOptions.f8513J = bVar.b("send-modules");
                        externalOptions.f8514K = bVar.b("send-default-pii");
                        property8 = bVar.getProperty("ignored-checkins");
                        if (property8 != null) {
                        }
                        externalOptions.f8511H = list3;
                        property9 = bVar.getProperty("ignored-transactions");
                        if (property9 != null) {
                        }
                        externalOptions.f8512I = list4;
                        externalOptions.f8515L = bVar.b("enable-backpressure-handling");
                        externalOptions.f8516M = bVar.b("enable-database-transaction-tracing");
                        externalOptions.f8517N = bVar.b("enable-cache-tracing");
                        externalOptions.f8518O = bVar.b("enable-queue-tracing");
                        externalOptions.f8519P = bVar.b("global-hub-mode");
                        externalOptions.f8521R = bVar.b("capture-open-telemetry-events");
                        externalOptions.f8508E = bVar.b("logs.enabled");
                        externalOptions.f8509F = bVar.b("metrics.enabled");
                        while (r5.hasNext()) {
                        }
                        c6 = bVar.c("cron.default-checkin-margin");
                        c7 = bVar.c("cron.default-max-runtime");
                        property10 = bVar.getProperty("cron.default-timezone");
                        c8 = bVar.c("cron.default-failure-issue-threshold");
                        c9 = bVar.c("cron.default-recovery-threshold");
                        if (c6 == null) {
                        }
                        SentryOptions.Cron cron222 = new SentryOptions.Cron();
                        cron222.setDefaultCheckinMargin(c6);
                        cron222.setDefaultMaxRuntime(c7);
                        cron222.setDefaultTimezone(property10);
                        cron222.setDefaultFailureIssueThreshold(c8);
                        cron222.setDefaultRecoveryThreshold(c9);
                        externalOptions.f8527X = cron222;
                        externalOptions.f8525V = bVar.b("enable-strict-trace-continuation");
                        externalOptions.f8526W = bVar.getProperty("org-id");
                        externalOptions.f8507D = bVar.b("enable-spotlight");
                        externalOptions.f8510G = bVar.getProperty("spotlight-connection-url");
                        property11 = bVar.getProperty("profile-session-sample-rate");
                        if (property11 != null) {
                        }
                        externalOptions.f8522S = d6;
                        externalOptions.f8523T = bVar.getProperty("profiling-traces-dir-path");
                        property12 = bVar.getProperty("profile-lifecycle");
                        if (property12 != null) {
                        }
                        sentryOptions.merge(externalOptions);
                    } finally {
                    }
                } catch (Throwable th) {
                    try {
                        resourceAsStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } else {
                if (resourceAsStream != null) {
                    resourceAsStream.close();
                }
                properties = null;
                if (properties != null) {
                }
                f2 = new C0006d("sentry.properties", (Y) obj, false).f();
                if (f2 != null) {
                }
                bVar = new io.sentry.config.b(arrayList);
                ILogger logger2 = sentryOptions.getLogger();
                ExternalOptions externalOptions2 = new ExternalOptions();
                externalOptions2.f8528a = bVar.getProperty("dsn");
                externalOptions2.f8529b = bVar.getProperty(SentryBaseEvent.JsonKeys.ENVIRONMENT);
                externalOptions2.f8530c = bVar.getProperty("release");
                externalOptions2.f8531d = bVar.getProperty(SentryBaseEvent.JsonKeys.DIST);
                externalOptions2.f8532e = bVar.getProperty("servername");
                externalOptions2.f8533f = bVar.b("uncaught.handler.enabled");
                externalOptions2.f8551y = bVar.b("uncaught.handler.print-stacktrace");
                property = bVar.getProperty("sample-rate");
                if (property != null) {
                }
                valueOf = null;
                externalOptions2.f8536i = valueOf;
                property2 = bVar.getProperty("traces-sample-rate");
                if (property2 != null) {
                }
                valueOf2 = null;
                externalOptions2.j = valueOf2;
                property3 = bVar.getProperty("profiles-sample-rate");
                if (property3 != null) {
                }
                valueOf3 = null;
                externalOptions2.f8537k = valueOf3;
                externalOptions2.f8534g = bVar.b("debug");
                externalOptions2.f8535h = bVar.b("enable-deduplication");
                externalOptions2.f8552z = bVar.b("send-client-reports");
                externalOptions2.f8520Q = bVar.b("force-init");
                property4 = bVar.getProperty("max-request-body-size");
                if (property4 != null) {
                }
                while (r5.hasNext()) {
                }
                property5 = bVar.getProperty("proxy.host");
                String property142222 = bVar.getProperty("proxy.user");
                String property152222 = bVar.getProperty("proxy.pass");
                property6 = bVar.getProperty("proxy.port");
                if (property6 == null) {
                }
                if (property5 != null) {
                }
                it = bVar.d("in-app-includes").iterator();
                while (it.hasNext()) {
                }
                it2 = bVar.d("in-app-excludes").iterator();
                while (it2.hasNext()) {
                }
                if (bVar.getProperty("trace-propagation-targets") != null) {
                }
                if (list == null) {
                }
                if (list != null) {
                }
                it3 = bVar.d("context-tags").iterator();
                while (it3.hasNext()) {
                }
                externalOptions2.f8545s = bVar.getProperty("proguard-uuid");
                it4 = bVar.d("bundle-ids").iterator();
                while (it4.hasNext()) {
                }
                externalOptions2.f8546t = bVar.c("idle-timeout");
                externalOptions2.f8547u = bVar.c("shutdown-timeout-millis");
                externalOptions2.f8548v = bVar.c("session-flush-timeout-millis");
                property7 = bVar.getProperty("ignored-errors");
                if (property7 != null) {
                }
                externalOptions2.f8550x = list2;
                externalOptions2.f8505B = bVar.b("enabled");
                externalOptions2.f8506C = bVar.b("enable-pretty-serialization-output");
                externalOptions2.f8513J = bVar.b("send-modules");
                externalOptions2.f8514K = bVar.b("send-default-pii");
                property8 = bVar.getProperty("ignored-checkins");
                if (property8 != null) {
                }
                externalOptions2.f8511H = list3;
                property9 = bVar.getProperty("ignored-transactions");
                if (property9 != null) {
                }
                externalOptions2.f8512I = list4;
                externalOptions2.f8515L = bVar.b("enable-backpressure-handling");
                externalOptions2.f8516M = bVar.b("enable-database-transaction-tracing");
                externalOptions2.f8517N = bVar.b("enable-cache-tracing");
                externalOptions2.f8518O = bVar.b("enable-queue-tracing");
                externalOptions2.f8519P = bVar.b("global-hub-mode");
                externalOptions2.f8521R = bVar.b("capture-open-telemetry-events");
                externalOptions2.f8508E = bVar.b("logs.enabled");
                externalOptions2.f8509F = bVar.b("metrics.enabled");
                while (r5.hasNext()) {
                }
                c6 = bVar.c("cron.default-checkin-margin");
                c7 = bVar.c("cron.default-max-runtime");
                property10 = bVar.getProperty("cron.default-timezone");
                c8 = bVar.c("cron.default-failure-issue-threshold");
                c9 = bVar.c("cron.default-recovery-threshold");
                if (c6 == null) {
                }
                SentryOptions.Cron cron2222 = new SentryOptions.Cron();
                cron2222.setDefaultCheckinMargin(c6);
                cron2222.setDefaultMaxRuntime(c7);
                cron2222.setDefaultTimezone(property10);
                cron2222.setDefaultFailureIssueThreshold(c8);
                cron2222.setDefaultRecoveryThreshold(c9);
                externalOptions2.f8527X = cron2222;
                externalOptions2.f8525V = bVar.b("enable-strict-trace-continuation");
                externalOptions2.f8526W = bVar.getProperty("org-id");
                externalOptions2.f8507D = bVar.b("enable-spotlight");
                externalOptions2.f8510G = bVar.getProperty("spotlight-connection-url");
                property11 = bVar.getProperty("profile-session-sample-rate");
                if (property11 != null) {
                }
                externalOptions2.f8522S = d6;
                externalOptions2.f8523T = bVar.getProperty("profiling-traces-dir-path");
                property12 = bVar.getProperty("profile-lifecycle");
                if (property12 != null) {
                }
                sentryOptions.merge(externalOptions2);
            }
        }
        String dsn = sentryOptions.getDsn();
        if (sentryOptions.isEnabled() && (dsn == null || !dsn.isEmpty())) {
            if (dsn != null) {
                sentryOptions.retrieveParsedDsn();
                return true;
            }
            throw new IllegalArgumentException("DSN is required. Use empty string or set enabled to false in SentryOptions to disable SDK.");
        }
        close();
        return false;
    }

    public static ISentryLifecycleToken pushIsolationScope() {
        if (!globalHubMode) {
            return getCurrentScopes().pushIsolationScope();
        }
        return C1163k0.f9961H;
    }

    public static ISentryLifecycleToken pushScope() {
        if (!globalHubMode) {
            return getCurrentScopes().pushScope();
        }
        return C1163k0.f9961H;
    }

    public static void removeAttribute(String str) {
        getCurrentScopes().removeAttribute(str);
    }

    public static void removeExtra(String str) {
        getCurrentScopes().removeExtra(str);
    }

    public static void removeTag(String str) {
        getCurrentScopes().removeTag(str);
    }

    public static IReplayApi replay() {
        return getCurrentScopes().getScope().getOptions().getReplayController();
    }

    public static void reportFullyDisplayed() {
        getCurrentScopes().reportFullyDisplayed();
    }

    private static TracesSamplingDecision sampleAppStartProfiling(SentryOptions sentryOptions) {
        return sentryOptions.getInternalTracesSampler().a(new SamplingContext(new TransactionContext("app.launch", "profile"), Double.valueOf(io.sentry.util.n.a().c())));
    }

    public static void setAttribute(String str, Object obj) {
        getCurrentScopes().setAttribute(str, obj);
    }

    public static void setAttributes(SentryAttributes sentryAttributes) {
        getCurrentScopes().setAttributes(sentryAttributes);
    }

    @Deprecated
    public static ISentryLifecycleToken setCurrentHub(IHub iHub) {
        return setCurrentScopes(iHub);
    }

    public static ISentryLifecycleToken setCurrentScopes(IScopes iScopes) {
        return getScopesStorage().a(iScopes);
    }

    public static void setExtra(String str, String str2) {
        getCurrentScopes().setExtra(str, str2);
    }

    public static void setFingerprint(List<String> list) {
        getCurrentScopes().setFingerprint(list);
    }

    public static void setLevel(SentryLevel sentryLevel) {
        getCurrentScopes().setLevel(sentryLevel);
    }

    public static void setTag(String str, String str2) {
        getCurrentScopes().setTag(str, str2);
    }

    public static void setTransaction(String str) {
        getCurrentScopes().setTransaction(str);
    }

    public static void setUser(User user) {
        getCurrentScopes().setUser(user);
    }

    @Deprecated
    public static void showUserFeedbackDialog() {
        feedback().a();
    }

    public static void startProfiler() {
        getCurrentScopes().startProfiler();
    }

    public static void startSession() {
        getCurrentScopes().startSession();
    }

    public static ITransaction startTransaction(String str, String str2) {
        return getCurrentScopes().startTransaction(str, str2);
    }

    public static void stopProfiler() {
        getCurrentScopes().stopProfiler();
    }

    public static void withIsolationScope(ScopeCallback scopeCallback) {
        getCurrentScopes().withIsolationScope(scopeCallback);
    }

    public static void withScope(ScopeCallback scopeCallback) {
        getCurrentScopes().withScope(scopeCallback);
    }

    public static void addBreadcrumb(Breadcrumb breadcrumb) {
        getCurrentScopes().addBreadcrumb(breadcrumb);
    }

    public static SentryId captureEvent(SentryEvent sentryEvent, ScopeCallback scopeCallback) {
        return getCurrentScopes().captureEvent(sentryEvent, scopeCallback);
    }

    public static SentryId captureException(Throwable th, ScopeCallback scopeCallback) {
        return getCurrentScopes().captureException(th, scopeCallback);
    }

    @Deprecated
    public static SentryId captureFeedback(Feedback feedback, Hint hint) {
        return feedback().e(feedback, hint);
    }

    public static SentryId captureMessage(String str, ScopeCallback scopeCallback) {
        return getCurrentScopes().captureMessage(str, scopeCallback);
    }

    public static void configureScope(ScopeType scopeType, ScopeCallback scopeCallback) {
        getCurrentScopes().configureScope(scopeType, scopeCallback);
    }

    public static IScopes getCurrentScopes(boolean z3) {
        IScopes iScopes = rootScopes;
        IScopes iScopes2 = getScopesStorage().get();
        if (globalHubMode) {
            return (iScopes2 == null || iScopes2.isNoOp() || !iScopes.isAncestorOf(iScopes2)) ? iScopes : iScopes2;
        }
        if (iScopes2 != null && !iScopes2.isNoOp()) {
            return iScopes2;
        }
        if (!z3) {
            return C1161j0.f9956b;
        }
        IScopes forkedScopes = iScopes.forkedScopes("getCurrentScopes");
        getScopesStorage().a(forkedScopes);
        return forkedScopes;
    }

    public static void init(String str) {
        init(new O3.n(str, 17));
    }

    public static void setAttribute(SentryAttribute sentryAttribute) {
        getCurrentScopes().setAttribute(sentryAttribute);
    }

    @Deprecated
    public static void showUserFeedbackDialog(SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
        feedback().b(optionsConfigurator);
    }

    public static ITransaction startTransaction(String str, String str2, TransactionOptions transactionOptions) {
        return getCurrentScopes().startTransaction(str, str2, transactionOptions);
    }

    public static void addBreadcrumb(String str) {
        getCurrentScopes().addBreadcrumb(str);
    }

    public static SentryId captureEvent(SentryEvent sentryEvent, Hint hint) {
        return getCurrentScopes().captureEvent(sentryEvent, hint);
    }

    public static SentryId captureException(Throwable th, Hint hint) {
        return getCurrentScopes().captureException(th, hint);
    }

    @Deprecated
    public static SentryId captureFeedback(Feedback feedback, Hint hint, ScopeCallback scopeCallback) {
        return feedback().d(feedback, hint, scopeCallback);
    }

    public static SentryId captureMessage(String str, SentryLevel sentryLevel) {
        return getCurrentScopes().captureMessage(str, sentryLevel);
    }

    public static <T extends SentryOptions> void init(OptionsContainer optionsContainer, OptionsConfiguration<T> optionsConfiguration) {
        init(optionsContainer, optionsConfiguration, false);
    }

    @Deprecated
    public static void showUserFeedbackDialog(SentryId sentryId, SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
        feedback().f(sentryId, optionsConfigurator);
    }

    public static ITransaction startTransaction(String str, String str2, String str3, TransactionOptions transactionOptions) {
        ITransaction startTransaction = getCurrentScopes().startTransaction(str, str2, transactionOptions);
        startTransaction.e(str3);
        return startTransaction;
    }

    public static void addBreadcrumb(String str, String str2) {
        getCurrentScopes().addBreadcrumb(str, str2);
    }

    public static SentryId captureEvent(SentryEvent sentryEvent, Hint hint, ScopeCallback scopeCallback) {
        return getCurrentScopes().captureEvent(sentryEvent, hint, scopeCallback);
    }

    public static SentryId captureException(Throwable th, Hint hint, ScopeCallback scopeCallback) {
        return getCurrentScopes().captureException(th, hint, scopeCallback);
    }

    public static SentryId captureMessage(String str, SentryLevel sentryLevel, ScopeCallback scopeCallback) {
        return getCurrentScopes().captureMessage(str, sentryLevel, scopeCallback);
    }

    public static <T extends SentryOptions> void init(OptionsContainer optionsContainer, OptionsConfiguration<T> optionsConfiguration, boolean z3) {
        SentryOptions sentryOptions = (SentryOptions) optionsContainer.a();
        applyOptionsConfiguration(optionsConfiguration, sentryOptions);
        init(sentryOptions, z3);
    }

    public static ITransaction startTransaction(TransactionContext transactionContext) {
        return getCurrentScopes().startTransaction(transactionContext);
    }

    public static ITransaction startTransaction(TransactionContext transactionContext, TransactionOptions transactionOptions) {
        return getCurrentScopes().startTransaction(transactionContext, transactionOptions);
    }

    public static void init(OptionsConfiguration<SentryOptions> optionsConfiguration) {
        init(optionsConfiguration, false);
    }

    public static void init(OptionsConfiguration<SentryOptions> optionsConfiguration, boolean z3) {
        SentryOptions sentryOptions = new SentryOptions();
        applyOptionsConfiguration(optionsConfiguration, sentryOptions);
        init(sentryOptions, z3);
    }

    public static void init(SentryOptions sentryOptions) {
        init(sentryOptions, false);
    }

    private static void init(SentryOptions sentryOptions, boolean z3) {
        AutoClosableReentrantLock autoClosableReentrantLock = lock;
        autoClosableReentrantLock.a();
        try {
            if (!sentryOptions.getClass().getName().equals("io.sentry.android.core.SentryAndroidOptions") && io.sentry.util.j.f10405a) {
                throw new IllegalArgumentException("You are running Android. Please, use SentryAndroid.init. ".concat(sentryOptions.getClass().getName()));
            }
            if (!preInitConfigurations(sentryOptions)) {
                autoClosableReentrantLock.close();
                return;
            }
            Boolean isGlobalHubMode = sentryOptions.isGlobalHubMode();
            if (isGlobalHubMode != null) {
                z3 = isGlobalHubMode.booleanValue();
            }
            sentryOptions.getLogger().r(SentryLevel.INFO, "GlobalHubMode: '%s'", String.valueOf(z3));
            globalHubMode = z3;
            initFatalLogger(sentryOptions);
            IScope iScope = globalScope;
            if (io.sentry.util.a.v(iScope.getOptions(), sentryOptions, isEnabled())) {
                if (isEnabled()) {
                    sentryOptions.getLogger().r(SentryLevel.WARNING, "Sentry has been already initialized. Previous configuration will be overwritten.", new Object[0]);
                }
                sentryOptions.activate();
                getCurrentScopes().close(true);
                iScope.replaceOptions(sentryOptions);
                rootScopes = new H0(new Scope(sentryOptions), new Scope(sentryOptions), iScope, null);
                initLogger(sentryOptions);
                initForOpenTelemetryMaybe(sentryOptions);
                getScopesStorage().a(rootScopes);
                initConfigurations(sentryOptions);
                iScope.bindClient(new N0(sentryOptions));
                if (sentryOptions.getExecutorService().isClosed()) {
                    sentryOptions.setExecutorService(new Y0(sentryOptions));
                }
                if (sentryOptions.getTimerExecutorService().isClosed()) {
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    sentryOptions.setTimerExecutorService(new Y0(sentryOptions, 0));
                }
                try {
                    sentryOptions.getExecutorService().submit(new J0(sentryOptions, 2));
                } catch (RejectedExecutionException e5) {
                    sentryOptions.getLogger().E(SentryLevel.DEBUG, "Failed to call the executor. Lazy fields will not be loaded. Did you call Sentry.close()?", e5);
                }
                movePreviousSession(sentryOptions);
                for (Integration integration : sentryOptions.getIntegrations()) {
                    try {
                        integration.register(ScopesAdapter.getInstance(), sentryOptions);
                    } catch (Throwable th) {
                        sentryOptions.getLogger().E(SentryLevel.WARNING, "Failed to register the integration " + integration.getClass().getName(), th);
                    }
                }
                notifyOptionsObservers(sentryOptions);
                finalizePreviousSession(sentryOptions, ScopesAdapter.getInstance());
                handleAppStartProfilingConfig(sentryOptions, sentryOptions.getExecutorService());
                ILogger logger = sentryOptions.getLogger();
                SentryLevel sentryLevel = SentryLevel.DEBUG;
                logger.r(sentryLevel, "Using openTelemetryMode %s", sentryOptions.getOpenTelemetryMode());
                sentryOptions.getLogger().r(sentryLevel, "Using span factory %s", sentryOptions.getSpanFactory().getClass().getName());
                sentryOptions.getLogger().r(sentryLevel, "Using scopes storage %s", scopesStorage.getClass().getName());
            } else {
                sentryOptions.getLogger().r(SentryLevel.WARNING, "This init call has been ignored due to priority being too low.", new Object[0]);
            }
            autoClosableReentrantLock.close();
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }
}
