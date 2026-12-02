package io.sentry;

import io.sentry.SentryFeedbackOptions;
import io.sentry.android.core.BuildConfig;
import io.sentry.backpressure.IBackpressureMonitor;
import io.sentry.cache.IEnvelopeCache;
import io.sentry.cache.PersistingScopeObserver;
import io.sentry.clientreport.DiscardReason;
import io.sentry.clientreport.IClientReportRecorder;
import io.sentry.internal.debugmeta.IDebugMetaLoader;
import io.sentry.internal.modules.IModulesLoader;
import io.sentry.logger.ILoggerBatchProcessorFactory;
import io.sentry.metrics.IMetricsBatchProcessorFactory;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.time.EpochClock;
import io.sentry.time.MonotonicTicker;
import io.sentry.transport.ITransportGate;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.util.LazyEvaluator;
import io.sentry.util.thread.IThreadChecker;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.math.BigInteger;
import java.net.Proxy;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class SentryOptions {
    static final SentryLevel DEFAULT_DIAGNOSTIC_LEVEL = SentryLevel.DEBUG;
    private static final String DEFAULT_ENVIRONMENT = "production";
    public static final String DEFAULT_PROPAGATION_TARGETS = ".*";
    public static final long MAX_EVENT_SIZE_BYTES = 1048576;
    private IAppStartExtender appStartExtender;
    private boolean attachServerName;
    private boolean attachStacktrace;
    private boolean attachThreads;
    private IBackpressureMonitor backpressureMonitor;
    private BeforeBreadcrumbCallback beforeBreadcrumb;
    private BeforeEnvelopeCallback beforeEnvelopeCallback;
    private BeforeSendCallback beforeSend;
    private BeforeSendCallback beforeSendFeedback;
    private BeforeSendReplayCallback beforeSendReplay;
    private BeforeSendTransactionCallback beforeSendTransaction;
    private final Set<String> bundleIds;
    private String cacheDirPath;
    private boolean captureOpenTelemetryEvents;
    IClientReportRecorder clientReportRecorder;
    private CompositePerformanceCollector compositePerformanceCollector;
    private IConnectionStatusProvider connectionStatusProvider;
    private int connectionTimeoutMillis;
    private final List<String> contextTags;
    private IContinuousProfiler continuousProfiler;
    private Cron cron;
    private final LazyEvaluator dateProvider;
    private long deadlineTimeout;
    private boolean debug;
    private IDebugMetaLoader debugMetaLoader;
    private ScopeType defaultScopeType;
    private final List<String> defaultTracePropagationTargets;
    private SentryLevel diagnosticLevel;
    private String dist;
    private String distinctId;
    private DistributionOptions distribution;
    private IDistributionApi distributionController;
    private String dsn;
    private String dsnHash;
    private boolean enableAppStartProfiling;
    private boolean enableAutoSessionTracking;
    private boolean enableBackpressureHandling;
    private boolean enableCacheTracing;
    private boolean enableDatabaseTransactionTracing;
    private boolean enableDeduplication;
    private boolean enableEventSizeLimiting;
    private boolean enableExternalConfiguration;
    private boolean enableLegacyProfiling;
    private boolean enablePrettySerializationOutput;
    private boolean enableQueueTracing;
    private boolean enableScopePersistence;
    private boolean enableScreenTracking;
    private boolean enableShutdownHook;
    private boolean enableSpotlight;
    private boolean enableTimeToFullDisplayTracing;
    private boolean enableUncaughtExceptionHandler;
    private boolean enableUserInteractionBreadcrumbs;
    private boolean enableUserInteractionTracing;
    private boolean enabled;
    private IEnvelopeCache envelopeDiskCache;
    private final LazyEvaluator envelopeReader;
    private String environment;
    private final List<EventProcessor> eventProcessors;
    private ISentryExecutorService executorService;
    private final ExperimentalOptions experimental;
    private ILogger fatalLogger;
    private SentryFeedbackOptions feedbackOptions;
    private long flushTimeoutMillis;
    private boolean forceInit;
    private FullyDisplayedReporter fullyDisplayedReporter;
    private final List<io.sentry.android.core.internal.gestures.a> gestureTargetLocators;
    private Boolean globalHubMode;
    private Long idleTimeout;
    private List<C1191z> ignoredCheckIns;
    private List<C1191z> ignoredErrors;
    private final Set<Class<? extends Throwable>> ignoredExceptionsForType;
    private List<C1191z> ignoredSpanOrigins;
    private List<C1191z> ignoredTransactions;
    private final List<String> inAppExcludes;
    private final List<String> inAppIncludes;
    private InitPriority initPriority;
    private Instrumenter instrumenter;
    private final List<Integration> integrations;
    private volatile TracesSampler internalTracesSampler;
    protected final AutoClosableReentrantLock lock;
    private ILogger logger;
    private Logs logs;
    private long maxAttachmentSize;
    private int maxBreadcrumbs;
    private int maxCacheItems;
    private int maxDepth;
    private int maxFeatureFlags;
    private int maxQueueSize;
    private RequestSize maxRequestBodySize;
    private int maxSpans;
    private long maxTraceFileSize;
    private Metrics metrics;
    private IModulesLoader modulesLoader;
    private final List<IScopeObserver> observers;
    private OnDiscardCallback onDiscard;
    private OnOversizedEventCallback onOversizedEvent;
    private SentryOpenTelemetryMode openTelemetryMode;
    private final List<IOptionsObserver> optionsObservers;
    private String orgId;
    private final LazyEvaluator parsedDsn;
    private final List<IPerformanceCollector> performanceCollectors;
    private boolean printUncaughtStackTrace;
    private ProfileLifecycle profileLifecycle;
    private Double profileSessionSampleRate;
    private IProfileConverter profilerConverter;
    private Double profilesSampleRate;
    private ProfilesSamplerCallback profilesSampler;
    private String profilingTracesDirPath;
    private int profilingTracesHz;
    private String proguardUuid;
    private boolean propagateTraceparent;
    private Proxy proxy;
    private int readTimeoutMillis;
    private String release;
    private ReplayController replayController;
    private Double sampleRate;
    private IScopesStorageFactory scopesStorageFactory;
    private SdkVersion sdkVersion;
    private boolean sendClientReports;
    private boolean sendDefaultPii;
    private boolean sendModules;
    private String sentryClientName;
    private final LazyEvaluator serializer;
    private String serverName;
    private long sessionFlushTimeoutMillis;
    private SentryReplayOptions sessionReplay;
    private long sessionTrackingIntervalMillis;
    private long shutdownTimeoutMillis;
    private ISocketTagger socketTagger;
    private ISpanFactory spanFactory;
    private String spotlightConnectionUrl;
    private final AtomicBoolean spotlightIntegrationLoaded;
    private SSLSocketFactory sslSocketFactory;
    private boolean startProfilerOnAppStart;
    private boolean strictTraceContinuation;
    private final Map<String, String> tags;
    private IThreadChecker threadChecker;
    private ISentryExecutorService timerExecutorService;
    private boolean traceOptionsRequests;
    private List<String> tracePropagationTargets;
    private boolean traceSampling;
    private Double tracesSampleRate;
    private TracesSamplerCallback tracesSampler;
    private ITransactionProfiler transactionProfiler;
    private ITransportFactory transportFactory;
    private ITransportGate transportGate;
    private IVersionDetector versionDetector;
    private final List<Object> viewHierarchyExporters;

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public interface BeforeBreadcrumbCallback {
        Breadcrumb execute(Breadcrumb breadcrumb, Hint hint);
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public interface BeforeEnvelopeCallback {
        void execute(SentryEnvelope sentryEnvelope, Hint hint);
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public interface BeforeSendCallback {
        SentryEvent execute(SentryEvent sentryEvent, Hint hint);
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public interface BeforeSendReplayCallback {
        SentryReplayEvent execute(SentryReplayEvent sentryReplayEvent, Hint hint);
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public interface BeforeSendTransactionCallback {
        SentryTransaction execute(SentryTransaction sentryTransaction, Hint hint);
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class Cron {
        private Long defaultCheckinMargin;
        private Long defaultFailureIssueThreshold;
        private Long defaultMaxRuntime;
        private Long defaultRecoveryThreshold;
        private String defaultTimezone;

        public Long getDefaultCheckinMargin() {
            return this.defaultCheckinMargin;
        }

        public Long getDefaultFailureIssueThreshold() {
            return this.defaultFailureIssueThreshold;
        }

        public Long getDefaultMaxRuntime() {
            return this.defaultMaxRuntime;
        }

        public Long getDefaultRecoveryThreshold() {
            return this.defaultRecoveryThreshold;
        }

        public String getDefaultTimezone() {
            return this.defaultTimezone;
        }

        public void setDefaultCheckinMargin(Long l4) {
            this.defaultCheckinMargin = l4;
        }

        public void setDefaultFailureIssueThreshold(Long l4) {
            this.defaultFailureIssueThreshold = l4;
        }

        public void setDefaultMaxRuntime(Long l4) {
            this.defaultMaxRuntime = l4;
        }

        public void setDefaultRecoveryThreshold(Long l4) {
            this.defaultRecoveryThreshold = l4;
        }

        public void setDefaultTimezone(String str) {
            this.defaultTimezone = str;
        }
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class DistributionOptions {
        public String orgAuthToken = "";
        public String orgSlug = "";
        public String projectSlug = "";
        public String sentryBaseUrl = "https://sentry.io";
        public String buildConfiguration = null;
        public List<String> installGroupsOverride = null;
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class Logs {
        private BeforeSendLogCallback beforeSend;
        private boolean enable = false;
        private ILoggerBatchProcessorFactory loggerBatchProcessorFactory = new Object();

        /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
        /* loaded from: classes.dex */
        public interface BeforeSendLogCallback {
            SentryLogEvent execute(SentryLogEvent sentryLogEvent);
        }

        public BeforeSendLogCallback getBeforeSend() {
            return this.beforeSend;
        }

        public ILoggerBatchProcessorFactory getLoggerBatchProcessorFactory() {
            return this.loggerBatchProcessorFactory;
        }

        public boolean isEnabled() {
            return this.enable;
        }

        public void setBeforeSend(BeforeSendLogCallback beforeSendLogCallback) {
            this.beforeSend = beforeSendLogCallback;
        }

        public void setEnabled(boolean z3) {
            this.enable = z3;
        }

        public void setLoggerBatchProcessorFactory(ILoggerBatchProcessorFactory iLoggerBatchProcessorFactory) {
            this.loggerBatchProcessorFactory = iLoggerBatchProcessorFactory;
        }
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class Metrics {
        private BeforeSendMetricCallback beforeSend;
        private boolean enable = true;
        private IMetricsBatchProcessorFactory metricsBatchProcessorFactory = new Object();

        /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
        /* loaded from: classes.dex */
        public interface BeforeSendMetricCallback {
            SentryMetricsEvent execute(SentryMetricsEvent sentryMetricsEvent, Hint hint);
        }

        public BeforeSendMetricCallback getBeforeSend() {
            return this.beforeSend;
        }

        public IMetricsBatchProcessorFactory getMetricsBatchProcessorFactory() {
            return this.metricsBatchProcessorFactory;
        }

        public boolean isEnabled() {
            return this.enable;
        }

        public void setBeforeSend(BeforeSendMetricCallback beforeSendMetricCallback) {
            this.beforeSend = beforeSendMetricCallback;
        }

        public void setEnabled(boolean z3) {
            this.enable = z3;
        }

        public void setMetricsBatchProcessorFactory(IMetricsBatchProcessorFactory iMetricsBatchProcessorFactory) {
            this.metricsBatchProcessorFactory = iMetricsBatchProcessorFactory;
        }
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public interface OnDiscardCallback {
        void execute(DiscardReason discardReason, DataCategory dataCategory, Long l4);
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public interface OnOversizedEventCallback {
        SentryEvent execute(SentryEvent sentryEvent, Hint hint);
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public interface ProfilesSamplerCallback {
        Double sample(SamplingContext samplingContext);
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class Proxy {
        private String host;
        private String pass;
        private String port;
        private Proxy.Type type;
        private String user;

        public Proxy() {
            this(null, null, null, null, null);
        }

        public String getHost() {
            return this.host;
        }

        public String getPass() {
            return this.pass;
        }

        public String getPort() {
            return this.port;
        }

        public Proxy.Type getType() {
            return this.type;
        }

        public String getUser() {
            return this.user;
        }

        public void setHost(String str) {
            this.host = str;
        }

        public void setPass(String str) {
            this.pass = str;
        }

        public void setPort(String str) {
            this.port = str;
        }

        public void setType(Proxy.Type type) {
            this.type = type;
        }

        public void setUser(String str) {
            this.user = str;
        }

        public Proxy(String str, String str2) {
            this(str, str2, null, null, null);
        }

        public Proxy(String str, String str2, Proxy.Type type) {
            this(str, str2, type, null, null);
        }

        public Proxy(String str, String str2, String str3, String str4) {
            this(str, str2, null, str3, str4);
        }

        public Proxy(String str, String str2, Proxy.Type type, String str3, String str4) {
            this.host = str;
            this.port = str2;
            this.type = type;
            this.user = str3;
            this.pass = str4;
        }
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public enum RequestSize {
        NONE,
        SMALL,
        MEDIUM,
        ALWAYS
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public interface TracesSamplerCallback {
        Double sample(SamplingContext samplingContext);
    }

    public SentryOptions() {
        this(false);
    }

    private void addPackageInfo() {
        C1149d1.d().b("maven:io.sentry:sentry", BuildConfig.VERSION_NAME);
    }

    private SdkVersion createSdkVersion() {
        SdkVersion sdkVersion = new SdkVersion("sentry.java", BuildConfig.VERSION_NAME);
        sdkVersion.setVersion(BuildConfig.VERSION_NAME);
        return sdkVersion;
    }

    public static SentryOptions empty() {
        return new SentryOptions(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Dsn lambda$new$0() {
        return new Dsn(this.dsn);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ISerializer lambda$new$1() {
        return new U(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ IEnvelopeReader lambda$new$2() {
        return new C1185w((ISerializer) this.serializer.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ SentryDateProvider lambda$new$3() {
        return new L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$4(SentryId sentryId, SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
        this.logger.r(SentryLevel.WARNING, "showForm() can only be called in Android.", new Object[0]);
    }

    public void activate() {
        if (this.executorService instanceof C1169n0) {
            this.executorService = new Y0(this);
        }
        if (this.timerExecutorService instanceof C1169n0) {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            this.timerExecutorService = new Y0(this, 0);
        }
        if (this.spotlightIntegrationLoaded.compareAndSet(false, true)) {
            try {
                this.integrations.add((Integration) Class.forName("io.sentry.spotlight.SpotlightIntegration").getConstructor(null).newInstance(null));
            } catch (Throwable unused) {
            }
        }
    }

    public void addBundleId(String str) {
        if (str != null) {
            String trim = str.trim();
            if (!trim.isEmpty()) {
                this.bundleIds.add(trim);
            }
        }
    }

    public void addContextTag(String str) {
        this.contextTags.add(str);
    }

    public void addEventProcessor(EventProcessor eventProcessor) {
        this.eventProcessors.add(eventProcessor);
    }

    public void addIgnoredCheckIn(String str) {
        if (this.ignoredCheckIns == null) {
            this.ignoredCheckIns = new ArrayList();
        }
        this.ignoredCheckIns.add(new C1191z(str));
    }

    public void addIgnoredError(String str) {
        if (this.ignoredErrors == null) {
            this.ignoredErrors = new ArrayList();
        }
        this.ignoredErrors.add(new C1191z(str));
    }

    public void addIgnoredExceptionForType(Class<? extends Throwable> cls) {
        this.ignoredExceptionsForType.add(cls);
    }

    public void addIgnoredSpanOrigin(String str) {
        if (this.ignoredSpanOrigins == null) {
            this.ignoredSpanOrigins = new ArrayList();
        }
        this.ignoredSpanOrigins.add(new C1191z(str));
    }

    public void addIgnoredTransaction(String str) {
        if (this.ignoredTransactions == null) {
            this.ignoredTransactions = new ArrayList();
        }
        this.ignoredTransactions.add(new C1191z(str));
    }

    public void addInAppExclude(String str) {
        this.inAppExcludes.add(str);
    }

    public void addInAppInclude(String str) {
        this.inAppIncludes.add(str);
    }

    public void addIntegration(Integration integration) {
        this.integrations.add(integration);
    }

    public void addOptionsObserver(IOptionsObserver iOptionsObserver) {
        this.optionsObservers.add(iOptionsObserver);
    }

    public void addPerformanceCollector(IPerformanceCollector iPerformanceCollector) {
        this.performanceCollectors.add(iPerformanceCollector);
    }

    public void addScopeObserver(IScopeObserver iScopeObserver) {
        this.observers.add(iScopeObserver);
    }

    public boolean containsIgnoredExceptionForType(Throwable th) {
        return this.ignoredExceptionsForType.contains(th.getClass());
    }

    public PersistingScopeObserver findPersistingScopeObserver() {
        for (IScopeObserver iScopeObserver : this.observers) {
            if (iScopeObserver instanceof PersistingScopeObserver) {
                return (PersistingScopeObserver) iScopeObserver;
            }
        }
        return null;
    }

    public IAppStartExtender getAppStartExtender() {
        return this.appStartExtender;
    }

    public IBackpressureMonitor getBackpressureMonitor() {
        return this.backpressureMonitor;
    }

    public BeforeBreadcrumbCallback getBeforeBreadcrumb() {
        return this.beforeBreadcrumb;
    }

    public BeforeEnvelopeCallback getBeforeEnvelopeCallback() {
        return this.beforeEnvelopeCallback;
    }

    public BeforeSendCallback getBeforeSend() {
        return this.beforeSend;
    }

    public BeforeSendCallback getBeforeSendFeedback() {
        return this.beforeSendFeedback;
    }

    public BeforeSendReplayCallback getBeforeSendReplay() {
        return this.beforeSendReplay;
    }

    public BeforeSendTransactionCallback getBeforeSendTransaction() {
        return this.beforeSendTransaction;
    }

    public Set<String> getBundleIds() {
        return this.bundleIds;
    }

    public String getCacheDirPath() {
        String str = this.cacheDirPath;
        if (str != null && !str.isEmpty()) {
            if (this.dsnHash != null) {
                return new File(this.cacheDirPath, this.dsnHash).getAbsolutePath();
            }
            return this.cacheDirPath;
        }
        return null;
    }

    public String getCacheDirPathWithoutDsn() {
        String str = this.cacheDirPath;
        if (str != null && !str.isEmpty()) {
            return this.cacheDirPath;
        }
        return null;
    }

    public IClientReportRecorder getClientReportRecorder() {
        return this.clientReportRecorder;
    }

    public CompositePerformanceCollector getCompositePerformanceCollector() {
        return this.compositePerformanceCollector;
    }

    public IConnectionStatusProvider getConnectionStatusProvider() {
        return this.connectionStatusProvider;
    }

    public int getConnectionTimeoutMillis() {
        return this.connectionTimeoutMillis;
    }

    public List<String> getContextTags() {
        return this.contextTags;
    }

    public IContinuousProfiler getContinuousProfiler() {
        return this.continuousProfiler;
    }

    public Cron getCron() {
        return this.cron;
    }

    public SentryDateProvider getDateProvider() {
        return (SentryDateProvider) this.dateProvider.a();
    }

    public long getDeadlineTimeout() {
        return this.deadlineTimeout;
    }

    public IDebugMetaLoader getDebugMetaLoader() {
        return this.debugMetaLoader;
    }

    public ScopeType getDefaultScopeType() {
        return this.defaultScopeType;
    }

    public SentryLevel getDiagnosticLevel() {
        return this.diagnosticLevel;
    }

    public String getDist() {
        return this.dist;
    }

    public String getDistinctId() {
        return this.distinctId;
    }

    public DistributionOptions getDistribution() {
        return this.distribution;
    }

    public IDistributionApi getDistributionController() {
        return this.distributionController;
    }

    public String getDsn() {
        return this.dsn;
    }

    public String getEffectiveOrgId() {
        String str = this.orgId;
        if (str != null) {
            String trim = str.trim();
            if (!trim.isEmpty()) {
                return trim;
            }
        }
        try {
            return retrieveParsedDsn().f8503d;
        } catch (Throwable unused) {
            return null;
        }
    }

    public IEnvelopeCache getEnvelopeDiskCache() {
        return this.envelopeDiskCache;
    }

    public IEnvelopeReader getEnvelopeReader() {
        return (IEnvelopeReader) this.envelopeReader.a();
    }

    public String getEnvironment() {
        String str = this.environment;
        if (str != null) {
            return str;
        }
        return DEFAULT_ENVIRONMENT;
    }

    public EpochClock getEpochClock() {
        return io.sentry.time.b.f10338a;
    }

    public List<EventProcessor> getEventProcessors() {
        return this.eventProcessors;
    }

    public ISentryExecutorService getExecutorService() {
        return this.executorService;
    }

    public ExperimentalOptions getExperimental() {
        return this.experimental;
    }

    public ILogger getFatalLogger() {
        return this.fatalLogger;
    }

    public SentryFeedbackOptions getFeedbackOptions() {
        return this.feedbackOptions;
    }

    public long getFlushTimeoutMillis() {
        return this.flushTimeoutMillis;
    }

    public FullyDisplayedReporter getFullyDisplayedReporter() {
        return this.fullyDisplayedReporter;
    }

    public List<io.sentry.android.core.internal.gestures.a> getGestureTargetLocators() {
        return this.gestureTargetLocators;
    }

    public Long getIdleTimeout() {
        return this.idleTimeout;
    }

    public List<C1191z> getIgnoredCheckIns() {
        return this.ignoredCheckIns;
    }

    public List<C1191z> getIgnoredErrors() {
        return this.ignoredErrors;
    }

    public Set<Class<? extends Throwable>> getIgnoredExceptionsForType() {
        return this.ignoredExceptionsForType;
    }

    public List<C1191z> getIgnoredSpanOrigins() {
        return this.ignoredSpanOrigins;
    }

    public List<C1191z> getIgnoredTransactions() {
        return this.ignoredTransactions;
    }

    public List<String> getInAppExcludes() {
        return this.inAppExcludes;
    }

    public List<String> getInAppIncludes() {
        return this.inAppIncludes;
    }

    public InitPriority getInitPriority() {
        return this.initPriority;
    }

    public Instrumenter getInstrumenter() {
        return this.instrumenter;
    }

    public List<Integration> getIntegrations() {
        return this.integrations;
    }

    public TracesSampler getInternalTracesSampler() {
        if (this.internalTracesSampler == null) {
            AutoClosableReentrantLock autoClosableReentrantLock = this.lock;
            autoClosableReentrantLock.a();
            try {
                if (this.internalTracesSampler == null) {
                    this.internalTracesSampler = new TracesSampler(this);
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
        }
        return this.internalTracesSampler;
    }

    public ILogger getLogger() {
        return this.logger;
    }

    public Logs getLogs() {
        return this.logs;
    }

    public long getMaxAttachmentSize() {
        return this.maxAttachmentSize;
    }

    public int getMaxBreadcrumbs() {
        return this.maxBreadcrumbs;
    }

    public int getMaxCacheItems() {
        return this.maxCacheItems;
    }

    public int getMaxDepth() {
        return this.maxDepth;
    }

    public int getMaxFeatureFlags() {
        return this.maxFeatureFlags;
    }

    public int getMaxQueueSize() {
        return this.maxQueueSize;
    }

    public RequestSize getMaxRequestBodySize() {
        return this.maxRequestBodySize;
    }

    public int getMaxSpans() {
        return this.maxSpans;
    }

    public long getMaxTraceFileSize() {
        return this.maxTraceFileSize;
    }

    public Metrics getMetrics() {
        return this.metrics;
    }

    public IModulesLoader getModulesLoader() {
        return this.modulesLoader;
    }

    public MonotonicTicker getMonotonicTicker() {
        return io.sentry.time.a.f10337a;
    }

    public OnDiscardCallback getOnDiscard() {
        return this.onDiscard;
    }

    public OnOversizedEventCallback getOnOversizedEvent() {
        return this.onOversizedEvent;
    }

    public SentryOpenTelemetryMode getOpenTelemetryMode() {
        return this.openTelemetryMode;
    }

    public List<IOptionsObserver> getOptionsObservers() {
        return this.optionsObservers;
    }

    public String getOrgId() {
        return this.orgId;
    }

    public String getOutboxPath() {
        String cacheDirPath = getCacheDirPath();
        if (cacheDirPath == null) {
            return null;
        }
        return new File(cacheDirPath, "outbox").getAbsolutePath();
    }

    public List<IPerformanceCollector> getPerformanceCollectors() {
        return this.performanceCollectors;
    }

    public ProfileLifecycle getProfileLifecycle() {
        return this.profileLifecycle;
    }

    public Double getProfileSessionSampleRate() {
        return this.profileSessionSampleRate;
    }

    public IProfileConverter getProfilerConverter() {
        return this.profilerConverter;
    }

    public Double getProfilesSampleRate() {
        return this.profilesSampleRate;
    }

    public ProfilesSamplerCallback getProfilesSampler() {
        return this.profilesSampler;
    }

    public String getProfilingTracesDirPath() {
        String str = this.profilingTracesDirPath;
        if (str != null && !str.isEmpty()) {
            if (this.dsnHash != null) {
                return new File(this.profilingTracesDirPath, this.dsnHash).getAbsolutePath();
            }
            return this.profilingTracesDirPath;
        }
        String cacheDirPath = getCacheDirPath();
        if (cacheDirPath == null) {
            return null;
        }
        return new File(cacheDirPath, "profiling_traces").getAbsolutePath();
    }

    public int getProfilingTracesHz() {
        return this.profilingTracesHz;
    }

    public String getProguardUuid() {
        return this.proguardUuid;
    }

    public Proxy getProxy() {
        return this.proxy;
    }

    public int getReadTimeoutMillis() {
        return this.readTimeoutMillis;
    }

    public String getRelease() {
        return this.release;
    }

    public ReplayController getReplayController() {
        return this.replayController;
    }

    public Double getSampleRate() {
        return this.sampleRate;
    }

    public List<IScopeObserver> getScopeObservers() {
        return this.observers;
    }

    public IScopesStorageFactory getScopesStorageFactory() {
        return this.scopesStorageFactory;
    }

    public SdkVersion getSdkVersion() {
        return this.sdkVersion;
    }

    public String getSentryClientName() {
        return this.sentryClientName;
    }

    public ISerializer getSerializer() {
        return (ISerializer) this.serializer.a();
    }

    public String getServerName() {
        return this.serverName;
    }

    public long getSessionFlushTimeoutMillis() {
        return this.sessionFlushTimeoutMillis;
    }

    public SentryReplayOptions getSessionReplay() {
        return this.sessionReplay;
    }

    public long getSessionTrackingIntervalMillis() {
        return this.sessionTrackingIntervalMillis;
    }

    public long getShutdownTimeoutMillis() {
        return this.shutdownTimeoutMillis;
    }

    public ISocketTagger getSocketTagger() {
        return this.socketTagger;
    }

    public ISpanFactory getSpanFactory() {
        return this.spanFactory;
    }

    public String getSpotlightConnectionUrl() {
        return this.spotlightConnectionUrl;
    }

    public SSLSocketFactory getSslSocketFactory() {
        return this.sslSocketFactory;
    }

    public Map<String, String> getTags() {
        return this.tags;
    }

    public IThreadChecker getThreadChecker() {
        return this.threadChecker;
    }

    public ISentryExecutorService getTimerExecutorService() {
        return this.timerExecutorService;
    }

    public List<String> getTracePropagationTargets() {
        List<String> list = this.tracePropagationTargets;
        if (list == null) {
            return this.defaultTracePropagationTargets;
        }
        return list;
    }

    public Double getTracesSampleRate() {
        return this.tracesSampleRate;
    }

    public TracesSamplerCallback getTracesSampler() {
        return this.tracesSampler;
    }

    public ITransactionProfiler getTransactionProfiler() {
        return this.transactionProfiler;
    }

    public ITransportFactory getTransportFactory() {
        return this.transportFactory;
    }

    public ITransportGate getTransportGate() {
        return this.transportGate;
    }

    public IVersionDetector getVersionDetector() {
        return this.versionDetector;
    }

    public final List<Object> getViewHierarchyExporters() {
        return this.viewHierarchyExporters;
    }

    public boolean isAttachServerName() {
        return this.attachServerName;
    }

    public boolean isAttachStacktrace() {
        return this.attachStacktrace;
    }

    public boolean isAttachThreads() {
        return this.attachThreads;
    }

    public boolean isCaptureOpenTelemetryEvents() {
        return this.captureOpenTelemetryEvents;
    }

    public boolean isContinuousProfilingEnabled() {
        Double d6;
        if (this.profilesSampleRate == null && this.profilesSampler == null && (d6 = this.profileSessionSampleRate) != null && d6.doubleValue() > 0.0d) {
            return true;
        }
        return false;
    }

    public boolean isDebug() {
        return this.debug;
    }

    public boolean isEnableAppStartProfiling() {
        if ((isProfilingEnabled() || isContinuousProfilingEnabled()) && this.enableAppStartProfiling) {
            return true;
        }
        return false;
    }

    public boolean isEnableAutoSessionTracking() {
        return this.enableAutoSessionTracking;
    }

    public boolean isEnableBackpressureHandling() {
        return this.enableBackpressureHandling;
    }

    public boolean isEnableCacheTracing() {
        return this.enableCacheTracing;
    }

    public boolean isEnableDatabaseTransactionTracing() {
        return this.enableDatabaseTransactionTracing;
    }

    public boolean isEnableDeduplication() {
        return this.enableDeduplication;
    }

    public boolean isEnableEventSizeLimiting() {
        return this.enableEventSizeLimiting;
    }

    public boolean isEnableExternalConfiguration() {
        return this.enableExternalConfiguration;
    }

    public boolean isEnableLegacyProfiling() {
        return this.enableLegacyProfiling;
    }

    public boolean isEnablePrettySerializationOutput() {
        return this.enablePrettySerializationOutput;
    }

    public boolean isEnableQueueTracing() {
        return this.enableQueueTracing;
    }

    public boolean isEnableScopePersistence() {
        return this.enableScopePersistence;
    }

    public boolean isEnableScreenTracking() {
        return this.enableScreenTracking;
    }

    public boolean isEnableShutdownHook() {
        return this.enableShutdownHook;
    }

    public boolean isEnableSpotlight() {
        return this.enableSpotlight;
    }

    public boolean isEnableTimeToFullDisplayTracing() {
        return this.enableTimeToFullDisplayTracing;
    }

    public boolean isEnableUncaughtExceptionHandler() {
        return this.enableUncaughtExceptionHandler;
    }

    public boolean isEnableUserInteractionBreadcrumbs() {
        return this.enableUserInteractionBreadcrumbs;
    }

    public boolean isEnableUserInteractionTracing() {
        return this.enableUserInteractionTracing;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean isForceInit() {
        return this.forceInit;
    }

    public Boolean isGlobalHubMode() {
        return this.globalHubMode;
    }

    public boolean isPrintUncaughtStackTrace() {
        return this.printUncaughtStackTrace;
    }

    public boolean isProfilingEnabled() {
        Double d6 = this.profilesSampleRate;
        if ((d6 != null && d6.doubleValue() > 0.0d) || this.profilesSampler != null) {
            return true;
        }
        return false;
    }

    public boolean isPropagateTraceparent() {
        return this.propagateTraceparent;
    }

    public boolean isSendClientReports() {
        return this.sendClientReports;
    }

    public boolean isSendDefaultPii() {
        return this.sendDefaultPii;
    }

    public boolean isSendModules() {
        return this.sendModules;
    }

    public boolean isStartProfilerOnAppStart() {
        return this.startProfilerOnAppStart;
    }

    public boolean isStrictTraceContinuation() {
        return this.strictTraceContinuation;
    }

    public boolean isTraceOptionsRequests() {
        return this.traceOptionsRequests;
    }

    public boolean isTraceSampling() {
        return this.traceSampling;
    }

    public boolean isTracingEnabled() {
        if (getTracesSampleRate() == null && getTracesSampler() == null) {
            return false;
        }
        return true;
    }

    public void loadLazyFields() {
        getSerializer();
        retrieveParsedDsn();
        getEnvelopeReader();
        getDateProvider();
    }

    public void merge(ExternalOptions externalOptions) {
        String str = externalOptions.f8528a;
        if (str != null) {
            setDsn(str);
        }
        String str2 = externalOptions.f8529b;
        if (str2 != null) {
            setEnvironment(str2);
        }
        String str3 = externalOptions.f8530c;
        if (str3 != null) {
            setRelease(str3);
        }
        String str4 = externalOptions.f8531d;
        if (str4 != null) {
            setDist(str4);
        }
        String str5 = externalOptions.f8532e;
        if (str5 != null) {
            setServerName(str5);
        }
        Proxy proxy = externalOptions.f8540n;
        if (proxy != null) {
            setProxy(proxy);
        }
        Boolean bool = externalOptions.f8533f;
        if (bool != null) {
            setEnableUncaughtExceptionHandler(bool.booleanValue());
        }
        Boolean bool2 = externalOptions.f8551y;
        if (bool2 != null) {
            setPrintUncaughtStackTrace(bool2.booleanValue());
        }
        Double d6 = externalOptions.f8536i;
        if (d6 != null) {
            setSampleRate(d6);
        }
        Double d7 = externalOptions.j;
        if (d7 != null) {
            setTracesSampleRate(d7);
        }
        Double d8 = externalOptions.f8537k;
        if (d8 != null) {
            setProfilesSampleRate(d8);
        }
        Boolean bool3 = externalOptions.f8534g;
        if (bool3 != null) {
            setDebug(bool3.booleanValue());
        }
        Boolean bool4 = externalOptions.f8535h;
        if (bool4 != null) {
            setEnableDeduplication(bool4.booleanValue());
        }
        Boolean bool5 = externalOptions.f8552z;
        if (bool5 != null) {
            setSendClientReports(bool5.booleanValue());
        }
        Boolean bool6 = externalOptions.f8520Q;
        if (bool6 != null) {
            setForceInit(bool6.booleanValue());
        }
        for (Map.Entry entry : new HashMap(externalOptions.f8539m).entrySet()) {
            this.tags.put((String) entry.getKey(), (String) entry.getValue());
        }
        Iterator it = new ArrayList(externalOptions.f8542p).iterator();
        while (it.hasNext()) {
            addInAppInclude((String) it.next());
        }
        Iterator it2 = new ArrayList(externalOptions.f8541o).iterator();
        while (it2.hasNext()) {
            addInAppExclude((String) it2.next());
        }
        Iterator it3 = new HashSet(externalOptions.f8549w).iterator();
        while (it3.hasNext()) {
            addIgnoredExceptionForType((Class) it3.next());
        }
        if (externalOptions.f8543q != null) {
            setTracePropagationTargets(new ArrayList(externalOptions.f8543q));
        }
        Iterator it4 = new ArrayList(externalOptions.f8544r).iterator();
        while (it4.hasNext()) {
            addContextTag((String) it4.next());
        }
        String str6 = externalOptions.f8545s;
        if (str6 != null) {
            setProguardUuid(str6);
        }
        Long l4 = externalOptions.f8546t;
        if (l4 != null) {
            setIdleTimeout(l4);
        }
        Long l6 = externalOptions.f8547u;
        if (l6 != null) {
            setShutdownTimeoutMillis(l6.longValue());
        }
        Long l7 = externalOptions.f8548v;
        if (l7 != null) {
            setSessionFlushTimeoutMillis(l7.longValue());
        }
        Iterator it5 = externalOptions.f8504A.iterator();
        while (it5.hasNext()) {
            addBundleId((String) it5.next());
        }
        Boolean bool7 = externalOptions.f8505B;
        if (bool7 != null) {
            setEnabled(bool7.booleanValue());
        }
        Boolean bool8 = externalOptions.f8506C;
        if (bool8 != null) {
            setEnablePrettySerializationOutput(bool8.booleanValue());
        }
        Boolean bool9 = externalOptions.f8513J;
        if (bool9 != null) {
            setSendModules(bool9.booleanValue());
        }
        if (externalOptions.f8511H != null) {
            setIgnoredCheckIns(new ArrayList(externalOptions.f8511H));
        }
        if (externalOptions.f8512I != null) {
            setIgnoredTransactions(new ArrayList(externalOptions.f8512I));
        }
        if (externalOptions.f8550x != null) {
            setIgnoredErrors(new ArrayList(externalOptions.f8550x));
        }
        Boolean bool10 = externalOptions.f8515L;
        if (bool10 != null) {
            setEnableBackpressureHandling(bool10.booleanValue());
        }
        Boolean bool11 = externalOptions.f8516M;
        if (bool11 != null) {
            setEnableDatabaseTransactionTracing(bool11.booleanValue());
        }
        Boolean bool12 = externalOptions.f8517N;
        if (bool12 != null) {
            setEnableCacheTracing(bool12.booleanValue());
        }
        Boolean bool13 = externalOptions.f8518O;
        if (bool13 != null) {
            setEnableQueueTracing(bool13.booleanValue());
        }
        RequestSize requestSize = externalOptions.f8538l;
        if (requestSize != null) {
            setMaxRequestBodySize(requestSize);
        }
        Boolean bool14 = externalOptions.f8514K;
        if (bool14 != null) {
            setSendDefaultPii(bool14.booleanValue());
        }
        Boolean bool15 = externalOptions.f8521R;
        if (bool15 != null) {
            setCaptureOpenTelemetryEvents(bool15.booleanValue());
        }
        Boolean bool16 = externalOptions.f8507D;
        if (bool16 != null) {
            setEnableSpotlight(bool16.booleanValue());
        }
        String str7 = externalOptions.f8510G;
        if (str7 != null) {
            setSpotlightConnectionUrl(str7);
        }
        Boolean bool17 = externalOptions.f8519P;
        if (bool17 != null) {
            setGlobalHubMode(bool17);
        }
        if (externalOptions.f8527X != null) {
            if (getCron() == null) {
                setCron(externalOptions.f8527X);
            } else {
                if (externalOptions.f8527X.getDefaultCheckinMargin() != null) {
                    getCron().setDefaultCheckinMargin(externalOptions.f8527X.getDefaultCheckinMargin());
                }
                if (externalOptions.f8527X.getDefaultMaxRuntime() != null) {
                    getCron().setDefaultMaxRuntime(externalOptions.f8527X.getDefaultMaxRuntime());
                }
                if (externalOptions.f8527X.getDefaultTimezone() != null) {
                    getCron().setDefaultTimezone(externalOptions.f8527X.getDefaultTimezone());
                }
                if (externalOptions.f8527X.getDefaultFailureIssueThreshold() != null) {
                    getCron().setDefaultFailureIssueThreshold(externalOptions.f8527X.getDefaultFailureIssueThreshold());
                }
                if (externalOptions.f8527X.getDefaultRecoveryThreshold() != null) {
                    getCron().setDefaultRecoveryThreshold(externalOptions.f8527X.getDefaultRecoveryThreshold());
                }
            }
        }
        if (externalOptions.f8508E != null) {
            getLogs().setEnabled(externalOptions.f8508E.booleanValue());
        }
        if (externalOptions.f8509F != null) {
            getMetrics().setEnabled(externalOptions.f8509F.booleanValue());
        }
        Double d9 = externalOptions.f8522S;
        if (d9 != null) {
            setProfileSessionSampleRate(d9);
        }
        String str8 = externalOptions.f8523T;
        if (str8 != null) {
            setProfilingTracesDirPath(str8);
        }
        ProfileLifecycle profileLifecycle = externalOptions.f8524U;
        if (profileLifecycle != null) {
            setProfileLifecycle(profileLifecycle);
        }
        Boolean bool18 = externalOptions.f8525V;
        if (bool18 != null) {
            setStrictTraceContinuation(bool18.booleanValue());
        }
        String str9 = externalOptions.f8526W;
        if (str9 != null) {
            setOrgId(str9);
        }
    }

    public Dsn retrieveParsedDsn() {
        return (Dsn) this.parsedDsn.a();
    }

    public void setAppStartExtender(IAppStartExtender iAppStartExtender) {
        if (iAppStartExtender == null) {
            iAppStartExtender = Y.f8802H;
        }
        this.appStartExtender = iAppStartExtender;
    }

    public void setAttachServerName(boolean z3) {
        this.attachServerName = z3;
    }

    public void setAttachStacktrace(boolean z3) {
        this.attachStacktrace = z3;
    }

    public void setAttachThreads(boolean z3) {
        this.attachThreads = z3;
    }

    public void setBackpressureMonitor(IBackpressureMonitor iBackpressureMonitor) {
        this.backpressureMonitor = iBackpressureMonitor;
    }

    public void setBeforeBreadcrumb(BeforeBreadcrumbCallback beforeBreadcrumbCallback) {
        this.beforeBreadcrumb = beforeBreadcrumbCallback;
    }

    public void setBeforeEnvelopeCallback(BeforeEnvelopeCallback beforeEnvelopeCallback) {
        this.beforeEnvelopeCallback = beforeEnvelopeCallback;
    }

    public void setBeforeSend(BeforeSendCallback beforeSendCallback) {
        this.beforeSend = beforeSendCallback;
    }

    public void setBeforeSendFeedback(BeforeSendCallback beforeSendCallback) {
        this.beforeSendFeedback = beforeSendCallback;
    }

    public void setBeforeSendReplay(BeforeSendReplayCallback beforeSendReplayCallback) {
        this.beforeSendReplay = beforeSendReplayCallback;
    }

    public void setBeforeSendTransaction(BeforeSendTransactionCallback beforeSendTransactionCallback) {
        this.beforeSendTransaction = beforeSendTransactionCallback;
    }

    public void setCacheDirPath(String str) {
        this.cacheDirPath = str;
    }

    public void setCaptureOpenTelemetryEvents(boolean z3) {
        this.captureOpenTelemetryEvents = z3;
    }

    public void setCompositePerformanceCollector(CompositePerformanceCollector compositePerformanceCollector) {
        this.compositePerformanceCollector = compositePerformanceCollector;
    }

    public void setConnectionStatusProvider(IConnectionStatusProvider iConnectionStatusProvider) {
        this.connectionStatusProvider = iConnectionStatusProvider;
    }

    public void setConnectionTimeoutMillis(int i6) {
        this.connectionTimeoutMillis = i6;
    }

    public void setContinuousProfiler(IContinuousProfiler iContinuousProfiler) {
        if (this.continuousProfiler == C1142b0.f9792H && iContinuousProfiler != null) {
            this.continuousProfiler = iContinuousProfiler;
        }
    }

    public void setCron(Cron cron) {
        this.cron = cron;
    }

    public void setDateProvider(SentryDateProvider sentryDateProvider) {
        this.dateProvider.b(sentryDateProvider);
    }

    public void setDeadlineTimeout(long j) {
        this.deadlineTimeout = j;
    }

    public void setDebug(boolean z3) {
        this.debug = z3;
    }

    public void setDebugMetaLoader(IDebugMetaLoader iDebugMetaLoader) {
        if (iDebugMetaLoader == null) {
            iDebugMetaLoader = io.sentry.internal.debugmeta.a.f9931H;
        }
        this.debugMetaLoader = iDebugMetaLoader;
    }

    public void setDefaultScopeType(ScopeType scopeType) {
        this.defaultScopeType = scopeType;
    }

    public void setDiagnosticLevel(SentryLevel sentryLevel) {
        if (sentryLevel == null) {
            sentryLevel = DEFAULT_DIAGNOSTIC_LEVEL;
        }
        this.diagnosticLevel = sentryLevel;
    }

    public void setDist(String str) {
        this.dist = str;
    }

    public void setDistinctId(String str) {
        this.distinctId = str;
    }

    public void setDistribution(DistributionOptions distributionOptions) {
        if (distributionOptions == null) {
            distributionOptions = new DistributionOptions();
        }
        this.distribution = distributionOptions;
    }

    public void setDistributionController(IDistributionApi iDistributionApi) {
        if (iDistributionApi == null) {
            iDistributionApi = Y.f8803L;
        }
        this.distributionController = iDistributionApi;
    }

    public void setDsn(String str) {
        String str2;
        String str3 = null;
        if (str != null) {
            str2 = str.trim();
        } else {
            str2 = null;
        }
        this.dsn = str2;
        LazyEvaluator lazyEvaluator = this.parsedDsn;
        AutoClosableReentrantLock autoClosableReentrantLock = lazyEvaluator.f10394c;
        autoClosableReentrantLock.a();
        try {
            lazyEvaluator.f10392a = null;
            autoClosableReentrantLock.close();
            String str4 = this.dsn;
            ILogger iLogger = this.logger;
            Charset charset = io.sentry.util.p.f10414a;
            if (str4 != null && !str4.isEmpty()) {
                try {
                    str3 = new BigInteger(1, MessageDigest.getInstance("SHA-1").digest(str4.getBytes(io.sentry.util.p.f10414a))).toString(16);
                } catch (NoSuchAlgorithmException e5) {
                    iLogger.E(SentryLevel.INFO, "SHA-1 isn't available to calculate the hash.", e5);
                } catch (Throwable th) {
                    iLogger.r(SentryLevel.INFO, "string: %s could not calculate its hash", th, str4);
                }
            }
            this.dsnHash = str3;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public void setEnableAppStartProfiling(boolean z3) {
        this.enableAppStartProfiling = z3;
    }

    public void setEnableAutoSessionTracking(boolean z3) {
        this.enableAutoSessionTracking = z3;
    }

    public void setEnableBackpressureHandling(boolean z3) {
        this.enableBackpressureHandling = z3;
    }

    public void setEnableCacheTracing(boolean z3) {
        this.enableCacheTracing = z3;
    }

    public void setEnableDatabaseTransactionTracing(boolean z3) {
        this.enableDatabaseTransactionTracing = z3;
    }

    public void setEnableDeduplication(boolean z3) {
        this.enableDeduplication = z3;
    }

    public void setEnableEventSizeLimiting(boolean z3) {
        this.enableEventSizeLimiting = z3;
    }

    public void setEnableExternalConfiguration(boolean z3) {
        this.enableExternalConfiguration = z3;
    }

    public void setEnableLegacyProfiling(boolean z3) {
        this.enableLegacyProfiling = z3;
    }

    public void setEnablePrettySerializationOutput(boolean z3) {
        this.enablePrettySerializationOutput = z3;
    }

    public void setEnableQueueTracing(boolean z3) {
        this.enableQueueTracing = z3;
    }

    public void setEnableScopePersistence(boolean z3) {
        this.enableScopePersistence = z3;
    }

    public void setEnableScreenTracking(boolean z3) {
        this.enableScreenTracking = z3;
    }

    public void setEnableShutdownHook(boolean z3) {
        this.enableShutdownHook = z3;
    }

    public void setEnableSpotlight(boolean z3) {
        this.enableSpotlight = z3;
    }

    public void setEnableTimeToFullDisplayTracing(boolean z3) {
        this.enableTimeToFullDisplayTracing = z3;
    }

    public void setEnableUncaughtExceptionHandler(boolean z3) {
        this.enableUncaughtExceptionHandler = z3;
    }

    public void setEnableUserInteractionBreadcrumbs(boolean z3) {
        this.enableUserInteractionBreadcrumbs = z3;
    }

    public void setEnableUserInteractionTracing(boolean z3) {
        this.enableUserInteractionTracing = z3;
    }

    public void setEnabled(boolean z3) {
        this.enabled = z3;
    }

    public void setEnvelopeDiskCache(IEnvelopeCache iEnvelopeCache) {
        if (iEnvelopeCache == null) {
            iEnvelopeCache = io.sentry.transport.g.f10365H;
        }
        this.envelopeDiskCache = iEnvelopeCache;
    }

    public void setEnvelopeReader(IEnvelopeReader iEnvelopeReader) {
        LazyEvaluator lazyEvaluator = this.envelopeReader;
        if (iEnvelopeReader == null) {
            iEnvelopeReader = C1145c0.f9800a;
        }
        lazyEvaluator.b(iEnvelopeReader);
    }

    public void setEnvironment(String str) {
        this.environment = str;
    }

    public void setExecutorService(ISentryExecutorService iSentryExecutorService) {
        if (iSentryExecutorService != null) {
            this.executorService = iSentryExecutorService;
        }
    }

    public void setFatalLogger(ILogger iLogger) {
        if (iLogger == null) {
            iLogger = C1153f0.f9885H;
        }
        this.fatalLogger = iLogger;
    }

    public void setFeedbackOptions(SentryFeedbackOptions sentryFeedbackOptions) {
        this.feedbackOptions = sentryFeedbackOptions;
    }

    public void setFlushTimeoutMillis(long j) {
        this.flushTimeoutMillis = j;
    }

    public void setForceInit(boolean z3) {
        this.forceInit = z3;
    }

    public void setFullyDisplayedReporter(FullyDisplayedReporter fullyDisplayedReporter) {
        this.fullyDisplayedReporter = fullyDisplayedReporter;
    }

    public void setGestureTargetLocators(List<io.sentry.android.core.internal.gestures.a> list) {
        this.gestureTargetLocators.clear();
        this.gestureTargetLocators.addAll(list);
    }

    public void setGlobalHubMode(Boolean bool) {
        this.globalHubMode = bool;
    }

    public void setIdleTimeout(Long l4) {
        this.idleTimeout = l4;
    }

    public void setIgnoredCheckIns(List<String> list) {
        if (list == null) {
            this.ignoredCheckIns = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (!str.isEmpty()) {
                arrayList.add(new C1191z(str));
            }
        }
        this.ignoredCheckIns = arrayList;
    }

    public void setIgnoredErrors(List<String> list) {
        if (list == null) {
            this.ignoredErrors = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str != null && !str.isEmpty()) {
                arrayList.add(new C1191z(str));
            }
        }
        this.ignoredErrors = arrayList;
    }

    public void setIgnoredSpanOrigins(List<String> list) {
        if (list == null) {
            this.ignoredSpanOrigins = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str != null && !str.isEmpty()) {
                arrayList.add(new C1191z(str));
            }
        }
        this.ignoredSpanOrigins = arrayList;
    }

    public void setIgnoredTransactions(List<String> list) {
        if (list == null) {
            this.ignoredTransactions = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str != null && !str.isEmpty()) {
                arrayList.add(new C1191z(str));
            }
        }
        this.ignoredTransactions = arrayList;
    }

    public void setInitPriority(InitPriority initPriority) {
        this.initPriority = initPriority;
    }

    @Deprecated
    public void setInstrumenter(Instrumenter instrumenter) {
        this.instrumenter = instrumenter;
    }

    public void setLogger(ILogger iLogger) {
        ILogger aVar;
        if (iLogger == null) {
            aVar = C1153f0.f9885H;
        } else {
            aVar = new V0.a(this, 22, iLogger);
        }
        this.logger = aVar;
    }

    public void setLogs(Logs logs) {
        this.logs = logs;
    }

    public void setMaxAttachmentSize(long j) {
        this.maxAttachmentSize = j;
    }

    public void setMaxBreadcrumbs(int i6) {
        this.maxBreadcrumbs = i6;
    }

    public void setMaxCacheItems(int i6) {
        this.maxCacheItems = i6;
    }

    public void setMaxDepth(int i6) {
        this.maxDepth = i6;
    }

    public void setMaxFeatureFlags(int i6) {
        this.maxFeatureFlags = i6;
    }

    public void setMaxQueueSize(int i6) {
        if (i6 > 0) {
            this.maxQueueSize = i6;
        }
    }

    public void setMaxRequestBodySize(RequestSize requestSize) {
        this.maxRequestBodySize = requestSize;
    }

    public void setMaxSpans(int i6) {
        this.maxSpans = i6;
    }

    public void setMaxTraceFileSize(long j) {
        this.maxTraceFileSize = j;
    }

    public void setMetrics(Metrics metrics) {
        this.metrics = metrics;
    }

    public void setModulesLoader(IModulesLoader iModulesLoader) {
        if (iModulesLoader == null) {
            iModulesLoader = io.sentry.internal.modules.d.f9950a;
        }
        this.modulesLoader = iModulesLoader;
    }

    public void setOnDiscard(OnDiscardCallback onDiscardCallback) {
        this.onDiscard = onDiscardCallback;
    }

    public void setOnOversizedEvent(OnOversizedEventCallback onOversizedEventCallback) {
        this.onOversizedEvent = onOversizedEventCallback;
    }

    public void setOpenTelemetryMode(SentryOpenTelemetryMode sentryOpenTelemetryMode) {
        this.openTelemetryMode = sentryOpenTelemetryMode;
    }

    public void setOrgId(String str) {
        this.orgId = str;
    }

    public void setPrintUncaughtStackTrace(boolean z3) {
        this.printUncaughtStackTrace = z3;
    }

    public void setProfileLifecycle(ProfileLifecycle profileLifecycle) {
        this.profileLifecycle = profileLifecycle;
        if (profileLifecycle == ProfileLifecycle.TRACE && !isTracingEnabled()) {
            this.logger.r(SentryLevel.WARNING, "Profiling lifecycle is set to TRACE but tracing is disabled. Profiling will not be started automatically.", new Object[0]);
        }
    }

    public void setProfileSessionSampleRate(Double d6) {
        if (io.sentry.util.a.n(d6, true)) {
            this.profileSessionSampleRate = d6;
            return;
        }
        throw new IllegalArgumentException("The value " + d6 + " is not valid. Use values between 0.0 and 1.0.");
    }

    public void setProfilerConverter(IProfileConverter iProfileConverter) {
        this.profilerConverter = iProfileConverter;
    }

    public void setProfilesSampleRate(Double d6) {
        if (io.sentry.util.a.n(d6, true)) {
            this.profilesSampleRate = d6;
            return;
        }
        throw new IllegalArgumentException("The value " + d6 + " is not valid. Use null to disable or values between 0.0 and 1.0.");
    }

    public void setProfilesSampler(ProfilesSamplerCallback profilesSamplerCallback) {
        this.profilesSampler = profilesSamplerCallback;
    }

    public void setProfilingTracesDirPath(String str) {
        this.profilingTracesDirPath = str;
    }

    public void setProfilingTracesHz(int i6) {
        this.profilingTracesHz = i6;
    }

    public void setProguardUuid(String str) {
        this.proguardUuid = str;
    }

    public void setPropagateTraceparent(boolean z3) {
        this.propagateTraceparent = z3;
    }

    public void setProxy(Proxy proxy) {
        this.proxy = proxy;
    }

    public void setReadTimeoutMillis(int i6) {
        this.readTimeoutMillis = i6;
    }

    public void setRelease(String str) {
        this.release = str;
    }

    public void setReplayController(ReplayController replayController) {
        if (replayController == null) {
            replayController = Y.f8804M;
        }
        this.replayController = replayController;
    }

    public void setSampleRate(Double d6) {
        if (io.sentry.util.a.n(d6, true)) {
            this.sampleRate = d6;
            return;
        }
        throw new IllegalArgumentException("The value " + d6 + " is not valid. Use null to disable or values >= 0.0 and <= 1.0.");
    }

    public void setScopesStorageFactory(IScopesStorageFactory iScopesStorageFactory) {
        this.scopesStorageFactory = iScopesStorageFactory;
    }

    public void setSdkVersion(SdkVersion sdkVersion) {
        SdkVersion sdkVersion2 = getSessionReplay().getSdkVersion();
        SdkVersion sdkVersion3 = this.sdkVersion;
        if (sdkVersion3 != null && sdkVersion2 != null && sdkVersion3.equals(sdkVersion2)) {
            getSessionReplay().setSdkVersion(sdkVersion);
        }
        this.sdkVersion = sdkVersion;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [io.sentry.clientreport.IClientReportRecorder, java.lang.Object] */
    public void setSendClientReports(boolean z3) {
        this.sendClientReports = z3;
        if (z3) {
            this.clientReportRecorder = new io.sentry.clientreport.d(this);
        } else {
            this.clientReportRecorder = new Object();
        }
    }

    public void setSendDefaultPii(boolean z3) {
        this.sendDefaultPii = z3;
    }

    public void setSendModules(boolean z3) {
        this.sendModules = z3;
    }

    public void setSentryClientName(String str) {
        this.sentryClientName = str;
    }

    public void setSerializer(ISerializer iSerializer) {
        LazyEvaluator lazyEvaluator = this.serializer;
        if (iSerializer == null) {
            iSerializer = C1171o0.f9987a;
        }
        lazyEvaluator.b(iSerializer);
    }

    public void setServerName(String str) {
        this.serverName = str;
    }

    public void setSessionFlushTimeoutMillis(long j) {
        this.sessionFlushTimeoutMillis = j;
    }

    public void setSessionReplay(SentryReplayOptions sentryReplayOptions) {
        this.sessionReplay = sentryReplayOptions;
    }

    public void setSessionTrackingIntervalMillis(long j) {
        this.sessionTrackingIntervalMillis = j;
    }

    public void setShutdownTimeoutMillis(long j) {
        this.shutdownTimeoutMillis = j;
    }

    public void setSocketTagger(ISocketTagger iSocketTagger) {
        if (iSocketTagger == null) {
            iSocketTagger = C1173p0.f9991H;
        }
        this.socketTagger = iSocketTagger;
    }

    public void setSpanFactory(ISpanFactory iSpanFactory) {
        this.spanFactory = iSpanFactory;
    }

    public void setSpotlightConnectionUrl(String str) {
        this.spotlightConnectionUrl = str;
    }

    public void setSslSocketFactory(SSLSocketFactory sSLSocketFactory) {
        this.sslSocketFactory = sSLSocketFactory;
    }

    public void setStartProfilerOnAppStart(boolean z3) {
        this.startProfilerOnAppStart = z3;
    }

    public void setStrictTraceContinuation(boolean z3) {
        this.strictTraceContinuation = z3;
    }

    public void setTag(String str, String str2) {
        if (str == null) {
            return;
        }
        if (str2 == null) {
            this.tags.remove(str);
        } else {
            this.tags.put(str, str2);
        }
    }

    public void setThreadChecker(IThreadChecker iThreadChecker) {
        this.threadChecker = iThreadChecker;
    }

    public void setTimerExecutorService(ISentryExecutorService iSentryExecutorService) {
        if (iSentryExecutorService != null) {
            this.timerExecutorService = iSentryExecutorService;
        }
    }

    public void setTraceOptionsRequests(boolean z3) {
        this.traceOptionsRequests = z3;
    }

    public void setTracePropagationTargets(List<String> list) {
        if (list == null) {
            this.tracePropagationTargets = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (!str.isEmpty()) {
                arrayList.add(str);
            }
        }
        this.tracePropagationTargets = arrayList;
    }

    @Deprecated
    public void setTraceSampling(boolean z3) {
        this.traceSampling = z3;
    }

    public void setTracesSampleRate(Double d6) {
        if (io.sentry.util.a.n(d6, true)) {
            this.tracesSampleRate = d6;
            return;
        }
        throw new IllegalArgumentException("The value " + d6 + " is not valid. Use null to disable or values between 0.0 and 1.0.");
    }

    public void setTracesSampler(TracesSamplerCallback tracesSamplerCallback) {
        this.tracesSampler = tracesSamplerCallback;
    }

    public void setTransactionProfiler(ITransactionProfiler iTransactionProfiler) {
        if (this.transactionProfiler == Y.f8805Q && iTransactionProfiler != null) {
            this.transactionProfiler = iTransactionProfiler;
        }
    }

    public void setTransportFactory(ITransportFactory iTransportFactory) {
        if (iTransportFactory == null) {
            iTransportFactory = C1180t0.f10336H;
        }
        this.transportFactory = iTransportFactory;
    }

    public void setTransportGate(ITransportGate iTransportGate) {
        if (iTransportGate == null) {
            iTransportGate = io.sentry.transport.i.f10367a;
        }
        this.transportGate = iTransportGate;
    }

    public void setVersionDetector(IVersionDetector iVersionDetector) {
        this.versionDetector = iVersionDetector;
    }

    public void setViewHierarchyExporters(List<Object> list) {
        this.viewHierarchyExporters.clear();
        this.viewHierarchyExporters.addAll(list);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x029a  */
    /* JADX WARN: Type inference failed for: r4v2, types: [io.sentry.ExperimentalOptions, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [io.sentry.SentryFeedbackOptions, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v31, types: [io.sentry.IConnectionStatusProvider, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v39, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [io.sentry.util.g, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private SentryOptions(boolean z3) {
        ISpanFactory c1176r0;
        Class o6;
        Object newInstance;
        this.eventProcessors = new CopyOnWriteArrayList();
        this.ignoredExceptionsForType = new CopyOnWriteArraySet();
        this.ignoredErrors = null;
        this.integrations = new CopyOnWriteArrayList();
        this.bundleIds = new CopyOnWriteArraySet();
        this.parsedDsn = new LazyEvaluator(new o1(this, 0));
        this.shutdownTimeoutMillis = 2000L;
        this.flushTimeoutMillis = 15000L;
        this.sessionFlushTimeoutMillis = 15000L;
        C1153f0 c1153f0 = C1153f0.f9885H;
        this.logger = c1153f0;
        this.fatalLogger = c1153f0;
        this.diagnosticLevel = DEFAULT_DIAGNOSTIC_LEVEL;
        this.serializer = new LazyEvaluator(new o1(this, 1));
        this.envelopeReader = new LazyEvaluator(new o1(this, 2));
        this.maxDepth = 100;
        this.maxCacheItems = 30;
        this.maxQueueSize = 30;
        this.maxBreadcrumbs = 100;
        this.maxFeatureFlags = 100;
        this.inAppExcludes = new CopyOnWriteArrayList();
        this.inAppIncludes = new CopyOnWriteArrayList();
        this.transportFactory = C1180t0.f10336H;
        this.transportGate = io.sentry.transport.i.f10367a;
        this.attachStacktrace = true;
        this.enableAutoSessionTracking = true;
        this.sessionTrackingIntervalMillis = 30000L;
        this.attachServerName = true;
        this.enableUncaughtExceptionHandler = true;
        this.printUncaughtStackTrace = false;
        C1169n0 c1169n0 = C1169n0.f9983a;
        this.executorService = c1169n0;
        this.timerExecutorService = c1169n0;
        this.spotlightIntegrationLoaded = new AtomicBoolean(false);
        this.connectionTimeoutMillis = 30000;
        this.readTimeoutMillis = 30000;
        this.envelopeDiskCache = io.sentry.transport.g.f10365H;
        this.sendDefaultPii = false;
        this.observers = new CopyOnWriteArrayList();
        this.optionsObservers = new CopyOnWriteArrayList();
        this.tags = new ConcurrentHashMap();
        this.maxAttachmentSize = 20971520L;
        this.enableDeduplication = true;
        this.enableEventSizeLimiting = false;
        this.maxSpans = 1000;
        this.enableShutdownHook = true;
        this.maxRequestBodySize = RequestSize.NONE;
        this.traceSampling = true;
        this.maxTraceFileSize = 5242880L;
        this.transactionProfiler = Y.f8805Q;
        this.continuousProfiler = C1142b0.f9792H;
        this.profilerConverter = C1155g0.f9911a;
        this.tracePropagationTargets = null;
        this.defaultTracePropagationTargets = Collections.singletonList(DEFAULT_PROPAGATION_TARGETS);
        this.propagateTraceparent = false;
        this.strictTraceContinuation = false;
        this.idleTimeout = 3000L;
        this.contextTags = new CopyOnWriteArrayList();
        this.sendClientReports = true;
        this.clientReportRecorder = new io.sentry.clientreport.d(this);
        this.modulesLoader = io.sentry.internal.modules.d.f9950a;
        this.debugMetaLoader = io.sentry.internal.debugmeta.a.f9931H;
        this.enableUserInteractionTracing = false;
        this.enableUserInteractionBreadcrumbs = true;
        this.instrumenter = Instrumenter.SENTRY;
        this.gestureTargetLocators = new ArrayList();
        this.viewHierarchyExporters = new ArrayList();
        this.threadChecker = io.sentry.util.thread.a.f10420a;
        this.traceOptionsRequests = true;
        this.enableDatabaseTransactionTracing = false;
        this.enableCacheTracing = false;
        this.enableQueueTracing = false;
        this.dateProvider = new LazyEvaluator(new f3.p(17));
        this.performanceCollectors = new ArrayList();
        this.compositePerformanceCollector = Z.f8809a;
        this.enableTimeToFullDisplayTracing = false;
        this.fullyDisplayedReporter = FullyDisplayedReporter.f8553b;
        this.appStartExtender = Y.f8802H;
        this.connectionStatusProvider = new Object();
        this.enabled = true;
        this.enablePrettySerializationOutput = true;
        this.sendModules = true;
        this.enableSpotlight = false;
        this.enableScopePersistence = true;
        this.ignoredCheckIns = null;
        this.ignoredSpanOrigins = null;
        this.ignoredTransactions = null;
        this.backpressureMonitor = io.sentry.backpressure.b.f9799H;
        this.enableBackpressureHandling = true;
        this.enableAppStartProfiling = false;
        this.spanFactory = C1176r0.f10246b;
        this.profilingTracesHz = 101;
        this.cron = null;
        this.replayController = Y.f8804M;
        this.distributionController = Y.f8803L;
        this.enableScreenTracking = true;
        this.defaultScopeType = ScopeType.ISOLATION;
        this.initPriority = InitPriority.MEDIUM;
        this.forceInit = false;
        this.globalHubMode = null;
        this.lock = new Object();
        this.openTelemetryMode = SentryOpenTelemetryMode.AUTO;
        this.captureOpenTelemetryEvents = false;
        this.versionDetector = C1182u0.f10379H;
        this.profileLifecycle = ProfileLifecycle.MANUAL;
        this.startProfilerOnAppStart = false;
        this.enableLegacyProfiling = true;
        this.deadlineTimeout = 30000L;
        this.logs = new Logs();
        this.metrics = new Metrics();
        this.socketTagger = C1173p0.f9991H;
        this.distribution = new DistributionOptions();
        SdkVersion createSdkVersion = createSdkVersion();
        this.experimental = new Object();
        this.sessionReplay = new SentryReplayOptions(z3, createSdkVersion);
        o1 o1Var = new o1(this, 3);
        InterfaceC1101a1 interfaceC1101a1 = new InterfaceC1101a1() { // from class: io.sentry.SentryOptions.1
            public void disableOnShake() {
                SentryOptions.this.logger.r(SentryLevel.WARNING, "Shake to report is only supported on Android.", new Object[0]);
            }

            public void enableOnShake() {
                SentryOptions.this.logger.r(SentryLevel.WARNING, "Shake to report is only supported on Android.", new Object[0]);
            }

            @Override // io.sentry.InterfaceC1101a1
            public boolean isOnShakeEnabled() {
                return false;
            }
        };
        ?? obj = new Object();
        ?? obj2 = new Object();
        obj2.f8667a = false;
        obj2.f8668b = true;
        obj2.f8669c = false;
        obj2.f8670d = true;
        obj2.f8671e = true;
        obj2.f8672f = true;
        obj2.f8673g = false;
        obj2.f8674h = true;
        obj2.f8675i = "Report a Bug";
        obj2.j = "Send Bug Report";
        obj2.f8676k = "Cancel";
        obj2.f8677l = "Name";
        obj2.f8678m = "Your Name";
        obj2.f8679n = "Email";
        obj2.f8680o = "your.email@example.org";
        obj2.f8681p = " (Required)";
        obj2.f8682q = "Description";
        obj2.f8683r = "What's the bug? What did you expect?";
        obj2.f8684s = "Thank you for your report!";
        obj2.f8685t = "Add a screenshot";
        obj2.f8686u = "Remove screenshot";
        obj2.f8687v = "Screenshot is too large";
        obj2.f8688w = o1Var;
        obj2.f8689x = interfaceC1101a1;
        obj2.f8690y = obj;
        this.feedbackOptions = obj2;
        if (z3) {
            return;
        }
        if (!io.sentry.util.j.f10405a && io.sentry.util.g.i("io.sentry.opentelemetry.OtelSpanFactory", c1153f0) && (o6 = io.sentry.util.g.o(c1153f0, "io.sentry.opentelemetry.OtelSpanFactory", true)) != null) {
            try {
                newInstance = o6.getDeclaredConstructor(null).newInstance(null);
            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
            }
            if (newInstance instanceof ISpanFactory) {
                c1176r0 = (ISpanFactory) newInstance;
                setSpanFactory(c1176r0);
                this.integrations.add(new UncaughtExceptionHandlerIntegration());
                this.integrations.add(new ShutdownHookIntegration());
                this.eventProcessors.add(new V(this));
                this.eventProcessors.add(new C1160j(this));
                if (!io.sentry.util.j.f10405a) {
                    this.eventProcessors.add(new p1());
                }
                setSentryClientName("sentry.java/8.56.0");
                setSdkVersion(createSdkVersion);
                addPackageInfo();
            }
        }
        c1176r0 = new C1176r0(1);
        setSpanFactory(c1176r0);
        this.integrations.add(new UncaughtExceptionHandlerIntegration());
        this.integrations.add(new ShutdownHookIntegration());
        this.eventProcessors.add(new V(this));
        this.eventProcessors.add(new C1160j(this));
        if (!io.sentry.util.j.f10405a) {
        }
        setSentryClientName("sentry.java/8.56.0");
        setSdkVersion(createSdkVersion);
        addPackageInfo();
    }
}
