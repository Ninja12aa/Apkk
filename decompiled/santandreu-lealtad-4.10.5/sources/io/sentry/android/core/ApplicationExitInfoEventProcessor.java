package io.sentry.android.core;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.util.DisplayMetrics;
import io.sentry.BackfillingEventProcessor;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.IpAddressUtils;
import io.sentry.ProfileChunk;
import io.sentry.Sentry;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryEvent;
import io.sentry.SentryExceptionFactory;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryStackTraceFactory;
import io.sentry.SpanContext;
import io.sentry.android.core.ContextUtils;
import io.sentry.android.core.anr.AnrCulpritIdentifier;
import io.sentry.android.core.anr.AnrProfile;
import io.sentry.android.core.anr.StackTraceConverter;
import io.sentry.android.core.cache.AndroidEnvelopeCache;
import io.sentry.android.core.internal.util.CpuInfoUtils;
import io.sentry.cache.PersistingOptionsObserver;
import io.sentry.cache.PersistingScopeObserver;
import io.sentry.hints.AbnormalExit;
import io.sentry.hints.Backfillable;
import io.sentry.hints.NativeCrashExit;
import io.sentry.protocol.App;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.Device;
import io.sentry.protocol.Mechanism;
import io.sentry.protocol.OperatingSystem;
import io.sentry.protocol.Request;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryStackFrame;
import io.sentry.protocol.SentryStackTrace;
import io.sentry.protocol.SentryThread;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.User;
import io.sentry.protocol.profiling.SentryProfile;
import io.sentry.util.HintUtils;
import io.sentry.util.SentryRandom;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes4.dex */
public final class ApplicationExitInfoEventProcessor implements BackfillingEventProcessor {
    private final BuildInfoProvider buildInfoProvider;
    private final Context context;
    private final List<HintEnricher> hintEnrichers = Collections.singletonList(new AnrHintEnricher());
    private final SentryAndroidOptions options;
    private final PersistingScopeObserver persistingScopeObserver;
    private final SentryExceptionFactory sentryExceptionFactory;

    private interface HintEnricher {
        void applyPostEnrichment(SentryEvent sentryEvent, Backfillable backfillable, Object obj, OptionsSource optionsSource);

        void applyPreEnrichment(SentryEvent sentryEvent, Backfillable backfillable, Object obj);

        boolean supports(Object obj);
    }

    private enum OptionsSource {
        CURRENT,
        PERSISTED,
        PERSISTED_WITH_CURRENT_FALLBACK,
        NONE
    }

    @Override // io.sentry.EventProcessor
    public SentryTransaction process(SentryTransaction sentryTransaction, Hint hint) {
        return sentryTransaction;
    }

    public ApplicationExitInfoEventProcessor(Context context, SentryAndroidOptions sentryAndroidOptions, BuildInfoProvider buildInfoProvider) {
        this.context = ContextUtils.getApplicationContext(context);
        this.options = sentryAndroidOptions;
        this.buildInfoProvider = buildInfoProvider;
        this.persistingScopeObserver = sentryAndroidOptions.findPersistingScopeObserver();
        this.sentryExceptionFactory = new SentryExceptionFactory(new SentryStackTraceFactory(sentryAndroidOptions));
    }

    private HintEnricher findEnricher(Object obj) {
        for (HintEnricher hintEnricher : this.hintEnrichers) {
            if (hintEnricher.supports(obj)) {
                return hintEnricher;
            }
        }
        return null;
    }

    @Override // io.sentry.EventProcessor
    public SentryEvent process(SentryEvent sentryEvent, Hint hint) {
        Object sentrySdkHint = HintUtils.getSentrySdkHint(hint);
        if (!(sentrySdkHint instanceof Backfillable)) {
            this.options.getLogger().log(SentryLevel.WARNING, "The event is not Backfillable, but has been passed to BackfillingEventProcessor, skipping.", new Object[0]);
            return sentryEvent;
        }
        Backfillable backfillable = (Backfillable) sentrySdkHint;
        HintEnricher findEnricher = findEnricher(sentrySdkHint);
        if (findEnricher != null) {
            findEnricher.applyPreEnrichment(sentryEvent, backfillable, sentrySdkHint);
        }
        mergeOS(sentryEvent);
        setDevice(sentryEvent);
        OptionsSource optionsSource = getOptionsSource(backfillable);
        if (!backfillable.shouldEnrich()) {
            setRelease(sentryEvent, optionsSource);
            setEnvironment(sentryEvent, optionsSource);
            setDist(sentryEvent, optionsSource);
            setAppVersionAndBuild(sentryEvent);
            this.options.getLogger().log(SentryLevel.DEBUG, "The event is Backfillable, but should not be enriched, skipping.", new Object[0]);
            return sentryEvent;
        }
        backfillScope(sentryEvent, optionsSource);
        backfillOptions(sentryEvent, optionsSource);
        setStaticValues(sentryEvent);
        if (findEnricher != null) {
            findEnricher.applyPostEnrichment(sentryEvent, backfillable, sentrySdkHint, optionsSource);
        }
        return sentryEvent;
    }

    private void backfillScope(SentryEvent sentryEvent, OptionsSource optionsSource) {
        setRequest(sentryEvent);
        setUser(sentryEvent);
        setScopeTags(sentryEvent);
        setBreadcrumbs(sentryEvent);
        setExtras(sentryEvent);
        setContexts(sentryEvent);
        setTransaction(sentryEvent);
        setFingerprints(sentryEvent);
        setLevel(sentryEvent);
        setTrace(sentryEvent);
        setReplayId(sentryEvent, optionsSource);
    }

    private boolean sampleReplay(SentryEvent sentryEvent, OptionsSource optionsSource) {
        Double onErrorSampleRate = this.options.getSessionReplay().getOnErrorSampleRate();
        String str = (String) getLaunchOption(PersistingOptionsObserver.REPLAY_ERROR_SAMPLE_RATE_FILENAME, String.class, onErrorSampleRate == null ? null : onErrorSampleRate.toString(), optionsSource);
        if (str == null) {
            return false;
        }
        try {
            if (Double.parseDouble(str) >= SentryRandom.current().nextDouble()) {
                return true;
            }
            this.options.getLogger().log(SentryLevel.DEBUG, "Not capturing replay for ANR %s due to not being sampled.", sentryEvent.getEventId());
            return false;
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, "Error parsing replay sample rate.", th);
            return false;
        }
    }

    private void setReplayId(SentryEvent sentryEvent, OptionsSource optionsSource) {
        String str = (String) readFromDisk(this.options, PersistingScopeObserver.REPLAY_FILENAME, String.class);
        String cacheDirPath = this.options.getCacheDirPath();
        if (cacheDirPath == null) {
            return;
        }
        if (!new File(cacheDirPath, "replay_" + str).exists()) {
            if (!sampleReplay(sentryEvent, optionsSource)) {
                return;
            }
            File[] listFiles = new File(cacheDirPath).listFiles();
            str = null;
            if (listFiles != null) {
                long j = Long.MIN_VALUE;
                for (File file : listFiles) {
                    if (file.isDirectory() && file.getName().startsWith("replay_") && file.lastModified() > j && file.lastModified() <= sentryEvent.getTimestamp().getTime()) {
                        j = file.lastModified();
                        str = file.getName().substring("replay_".length());
                    }
                }
            }
        }
        if (str == null) {
            return;
        }
        PersistingScopeObserver.store(this.options, str, PersistingScopeObserver.REPLAY_FILENAME);
        sentryEvent.getContexts().put("replay_id", str);
    }

    private void setTrace(SentryEvent sentryEvent) {
        SpanContext spanContext = (SpanContext) readFromDisk(this.options, PersistingScopeObserver.TRACE_FILENAME, SpanContext.class);
        if (sentryEvent.getContexts().getTrace() != null || spanContext == null) {
            return;
        }
        sentryEvent.getContexts().setTrace(spanContext);
    }

    private void setLevel(SentryEvent sentryEvent) {
        SentryLevel sentryLevel = (SentryLevel) readFromDisk(this.options, PersistingScopeObserver.LEVEL_FILENAME, SentryLevel.class);
        if (sentryEvent.getLevel() == null) {
            sentryEvent.setLevel(sentryLevel);
        }
    }

    private void setFingerprints(SentryEvent sentryEvent) {
        List<String> list = (List) readFromDisk(this.options, PersistingScopeObserver.FINGERPRINT_FILENAME, List.class);
        if (sentryEvent.getFingerprints() == null) {
            sentryEvent.setFingerprints(list);
        }
    }

    private void setTransaction(SentryEvent sentryEvent) {
        String str = (String) readFromDisk(this.options, PersistingScopeObserver.TRANSACTION_FILENAME, String.class);
        if (sentryEvent.getTransaction() == null) {
            sentryEvent.setTransaction(str);
        }
    }

    private void setContexts(SentryBaseEvent sentryBaseEvent) {
        Contexts contexts = (Contexts) readFromDisk(this.options, PersistingScopeObserver.CONTEXTS_FILENAME, Contexts.class);
        if (contexts == null) {
            return;
        }
        Contexts contexts2 = sentryBaseEvent.getContexts();
        for (Map.Entry<String, Object> entry : new Contexts(contexts).entrySet()) {
            Object value = entry.getValue();
            if (!"trace".equals(entry.getKey()) || !(value instanceof SpanContext)) {
                if (!contexts2.containsKey(entry.getKey())) {
                    contexts2.put(entry.getKey(), value);
                }
            }
        }
    }

    private void setExtras(SentryBaseEvent sentryBaseEvent) {
        Map map = (Map) readFromDisk(this.options, PersistingScopeObserver.EXTRAS_FILENAME, Map.class);
        if (map == null) {
            return;
        }
        if (sentryBaseEvent.getExtras() == null) {
            sentryBaseEvent.setExtras(new HashMap(map));
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!sentryBaseEvent.getExtras().containsKey(entry.getKey())) {
                sentryBaseEvent.getExtras().put((String) entry.getKey(), entry.getValue());
            }
        }
    }

    private void setBreadcrumbs(SentryBaseEvent sentryBaseEvent) {
        List<Breadcrumb> list;
        List<Breadcrumb> breadcrumbs = sentryBaseEvent.getBreadcrumbs();
        if ((breadcrumbs == null || breadcrumbs.isEmpty()) && (list = (List) readFromDisk(this.options, PersistingScopeObserver.BREADCRUMBS_FILENAME, List.class)) != null) {
            sentryBaseEvent.setBreadcrumbs(list);
        }
    }

    private void setScopeTags(SentryBaseEvent sentryBaseEvent) {
        Map map = (Map) readFromDisk(this.options, "tags.json", Map.class);
        if (map == null) {
            return;
        }
        if (sentryBaseEvent.getTags() == null) {
            sentryBaseEvent.setTags(new HashMap(map));
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!sentryBaseEvent.getTags().containsKey(entry.getKey())) {
                sentryBaseEvent.setTag((String) entry.getKey(), (String) entry.getValue());
            }
        }
    }

    private void setUser(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.getUser() == null) {
            sentryBaseEvent.setUser((User) readFromDisk(this.options, PersistingScopeObserver.USER_FILENAME, User.class));
        }
    }

    private void setRequest(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.getRequest() == null) {
            sentryBaseEvent.setRequest((Request) readFromDisk(this.options, PersistingScopeObserver.REQUEST_FILENAME, Request.class));
        }
    }

    private <T> T readFromDisk(SentryOptions sentryOptions, String str, Class<T> cls) {
        PersistingScopeObserver persistingScopeObserver = this.persistingScopeObserver;
        if (persistingScopeObserver == null) {
            return null;
        }
        return (T) persistingScopeObserver.read(sentryOptions, str, cls);
    }

    private void backfillOptions(SentryEvent sentryEvent, OptionsSource optionsSource) {
        setRelease(sentryEvent, optionsSource);
        setEnvironment(sentryEvent, optionsSource);
        setDist(sentryEvent, optionsSource);
        setDebugMeta(sentryEvent, optionsSource);
        setSdk(sentryEvent, optionsSource);
        setApp(sentryEvent);
        setOptionsTags(sentryEvent, optionsSource);
    }

    private void setApp(SentryBaseEvent sentryBaseEvent) {
        App app = sentryBaseEvent.getContexts().getApp();
        if (app == null) {
            app = new App();
        }
        app.setAppName(ContextUtils.getApplicationName(this.context));
        PackageInfo packageInfo = ContextUtils.getPackageInfo(this.context, this.buildInfoProvider);
        if (packageInfo != null) {
            app.setAppIdentifier(packageInfo.packageName);
        }
        try {
            ContextUtils.SplitApksInfo splitApksInfo = DeviceInfoUtil.getInstance(this.context, this.options).getSplitApksInfo();
            if (splitApksInfo != null) {
                app.setSplitApks(Boolean.valueOf(splitApksInfo.isSplitApks()));
                if (splitApksInfo.getSplitNames() != null) {
                    app.setSplitNames(Arrays.asList(splitApksInfo.getSplitNames()));
                }
            }
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, "Error getting split apks info.", th);
        }
        sentryBaseEvent.getContexts().setApp(app);
        setAppVersionAndBuild(sentryBaseEvent);
    }

    private void setAppVersionAndBuild(SentryBaseEvent sentryBaseEvent) {
        String release = sentryBaseEvent.getRelease();
        if (release != null) {
            try {
                App app = sentryBaseEvent.getContexts().getApp();
                if (app == null) {
                    app = new App();
                }
                String substring = release.substring(release.indexOf(64) + 1, release.indexOf(43));
                String substring2 = release.substring(release.indexOf(43) + 1);
                app.setAppVersion(substring);
                app.setAppBuild(substring2);
                sentryBaseEvent.getContexts().setApp(app);
            } catch (Throwable unused) {
                this.options.getLogger().log(SentryLevel.WARNING, "Failed to parse release from scope cache: %s", release);
            }
        }
    }

    private void setRelease(SentryBaseEvent sentryBaseEvent, OptionsSource optionsSource) {
        if (sentryBaseEvent.getRelease() == null) {
            sentryBaseEvent.setRelease((String) getLaunchOption(PersistingOptionsObserver.RELEASE_FILENAME, String.class, this.options.getRelease(), optionsSource));
        }
    }

    private void setEnvironment(SentryBaseEvent sentryBaseEvent, OptionsSource optionsSource) {
        if (sentryBaseEvent.getEnvironment() == null) {
            sentryBaseEvent.setEnvironment((String) getLaunchOption(PersistingOptionsObserver.ENVIRONMENT_FILENAME, String.class, this.options.getEnvironment(), optionsSource));
        }
    }

    private void setDebugMeta(SentryBaseEvent sentryBaseEvent, OptionsSource optionsSource) {
        DebugMeta debugMeta = sentryBaseEvent.getDebugMeta();
        if (debugMeta == null) {
            debugMeta = new DebugMeta();
        }
        if (debugMeta.getImages() == null) {
            debugMeta.setImages(new ArrayList());
        }
        List<DebugImage> images = debugMeta.getImages();
        if (images != null) {
            String str = (String) getBuildOption(PersistingOptionsObserver.PROGUARD_UUID_FILENAME, String.class, this.options.getProguardUuid(), optionsSource);
            if (str != null) {
                images.add(createProguardDebugImage(str));
            }
            sentryBaseEvent.setDebugMeta(debugMeta);
        }
    }

    private void setDist(SentryBaseEvent sentryBaseEvent, OptionsSource optionsSource) {
        String release;
        if (sentryBaseEvent.getDist() == null) {
            sentryBaseEvent.setDist((String) getLaunchOption(PersistingOptionsObserver.DIST_FILENAME, String.class, this.options.getDist(), optionsSource));
        }
        if (sentryBaseEvent.getDist() != null || (release = sentryBaseEvent.getRelease()) == null) {
            return;
        }
        try {
            sentryBaseEvent.setDist(release.substring(release.indexOf(43) + 1));
        } catch (Throwable unused) {
            this.options.getLogger().log(SentryLevel.WARNING, "Failed to parse release from scope cache: %s", release);
        }
    }

    private <T> T getLaunchOption(String str, Class<T> cls, T t, OptionsSource optionsSource) {
        if (optionsSource != OptionsSource.CURRENT) {
            if (optionsSource == OptionsSource.NONE) {
                return null;
            }
            T t2 = (T) PersistingOptionsObserver.read(this.options, str, cls);
            if (t2 != null || optionsSource == OptionsSource.PERSISTED) {
                return t2;
            }
        }
        return t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> T getBuildOption(String str, Class<T> cls, T t, OptionsSource optionsSource) {
        if (optionsSource == OptionsSource.CURRENT || optionsSource == OptionsSource.PERSISTED_WITH_CURRENT_FALLBACK) {
            return t;
        }
        if (optionsSource == OptionsSource.NONE) {
            return null;
        }
        return (T) PersistingOptionsObserver.read(this.options, str, cls);
    }

    private OptionsSource getOptionsSource(Backfillable backfillable) {
        Long timestamp;
        if (backfillable instanceof AbnormalExit) {
            timestamp = ((AbnormalExit) backfillable).timestamp();
        } else {
            timestamp = backfillable instanceof NativeCrashExit ? ((NativeCrashExit) backfillable).timestamp() : null;
        }
        Long read = PersistingOptionsCacheGenerationObserver.read(this.options);
        PackageInfo packageInfo = ContextUtils.getPackageInfo(this.context, this.buildInfoProvider);
        long j = packageInfo == null ? 0L : packageInfo.lastUpdateTime;
        if (timestamp != null && j > 0 && j <= timestamp.longValue()) {
            if (read != null && read.longValue() == j) {
                return OptionsSource.PERSISTED_WITH_CURRENT_FALLBACK;
            }
            return OptionsSource.CURRENT;
        }
        if (read == null) {
            return OptionsSource.PERSISTED;
        }
        if (timestamp != null && read.longValue() > 0 && read.longValue() <= timestamp.longValue()) {
            return OptionsSource.PERSISTED;
        }
        return OptionsSource.NONE;
    }

    private void setSdk(SentryBaseEvent sentryBaseEvent, OptionsSource optionsSource) {
        if (sentryBaseEvent.getSdk() == null) {
            sentryBaseEvent.setSdk((SdkVersion) getBuildOption(PersistingOptionsObserver.SDK_VERSION_FILENAME, SdkVersion.class, this.options.getSdkVersion(), optionsSource));
        }
    }

    private void setOptionsTags(SentryBaseEvent sentryBaseEvent, OptionsSource optionsSource) {
        Map map = (Map) getLaunchOption("tags.json", Map.class, this.options.getTags(), optionsSource);
        if (map == null) {
            return;
        }
        if (sentryBaseEvent.getTags() == null) {
            sentryBaseEvent.setTags(new HashMap(map));
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!sentryBaseEvent.getTags().containsKey(entry.getKey())) {
                sentryBaseEvent.setTag((String) entry.getKey(), (String) entry.getValue());
            }
        }
    }

    @Override // io.sentry.EventProcessor
    public Long getOrder() {
        return 12000L;
    }

    private void setStaticValues(SentryEvent sentryEvent) {
        mergeUser(sentryEvent);
        setSideLoadedInfo(sentryEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDefaultPlatform(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.getPlatform() == null) {
            sentryBaseEvent.setPlatform("java");
        }
    }

    private void mergeUser(SentryBaseEvent sentryBaseEvent) {
        User user = sentryBaseEvent.getUser();
        if (user == null) {
            user = new User();
            sentryBaseEvent.setUser(user);
        }
        if (user.getId() == null) {
            user.setId(getDeviceId());
        }
        if (user.getIpAddress() == null && this.options.isSendDefaultPii()) {
            user.setIpAddress(IpAddressUtils.DEFAULT_IP_ADDRESS);
        }
    }

    private String getDeviceId() {
        try {
            return Installation.id(this.context);
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, "Error getting installationId.", th);
            return null;
        }
    }

    private void setSideLoadedInfo(SentryBaseEvent sentryBaseEvent) {
        try {
            ContextUtils.SideLoadedInfo sideLoadedInfo = DeviceInfoUtil.getInstance(this.context, this.options).getSideLoadedInfo();
            if (sideLoadedInfo != null) {
                for (Map.Entry<String, String> entry : sideLoadedInfo.asTags().entrySet()) {
                    sentryBaseEvent.setTag(entry.getKey(), entry.getValue());
                }
            }
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, "Error getting side loaded info.", th);
        }
    }

    private void setDevice(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.getContexts().getDevice() == null) {
            sentryBaseEvent.getContexts().setDevice(getDevice());
        }
    }

    private Device getDevice() {
        Device device = new Device();
        device.setManufacturer(Build.MANUFACTURER);
        device.setBrand(Build.BRAND);
        device.setFamily(ContextUtils.getFamily(this.options.getLogger()));
        device.setModel(Build.MODEL);
        device.setModelId(Build.ID);
        device.setArchs(ContextUtils.getArchitectures());
        ActivityManager.MemoryInfo memInfo = ContextUtils.getMemInfo(this.context, this.options.getLogger());
        if (memInfo != null) {
            device.setMemorySize(getMemorySize(memInfo));
        }
        device.setSimulator(this.buildInfoProvider.isEmulator());
        DisplayMetrics displayMetrics = ContextUtils.getDisplayMetrics(this.context, this.options.getLogger());
        if (displayMetrics != null) {
            device.setScreenWidthPixels(Integer.valueOf(displayMetrics.widthPixels));
            device.setScreenHeightPixels(Integer.valueOf(displayMetrics.heightPixels));
            device.setScreenDensity(Float.valueOf(displayMetrics.density));
            device.setScreenDpi(Integer.valueOf(displayMetrics.densityDpi));
        }
        if (device.getId() == null) {
            device.setId(getDeviceId());
        }
        List<Integer> readMaxFrequencies = CpuInfoUtils.getInstance().readMaxFrequencies();
        if (!readMaxFrequencies.isEmpty()) {
            device.setProcessorFrequency(Double.valueOf(((Integer) Collections.max(readMaxFrequencies)).doubleValue()));
            device.setProcessorCount(Integer.valueOf(readMaxFrequencies.size()));
        }
        return device;
    }

    private Long getMemorySize(ActivityManager.MemoryInfo memoryInfo) {
        return Long.valueOf(memoryInfo.totalMem);
    }

    private void mergeOS(SentryBaseEvent sentryBaseEvent) {
        String str;
        OperatingSystem operatingSystem = sentryBaseEvent.getContexts().getOperatingSystem();
        sentryBaseEvent.getContexts().setOperatingSystem(DeviceInfoUtil.getInstance(this.context, this.options).getOperatingSystem());
        if (operatingSystem != null) {
            String name = operatingSystem.getName();
            if (name != null && !name.isEmpty()) {
                str = "os_" + name.trim().toLowerCase(Locale.ROOT);
            } else {
                str = "os_1";
            }
            sentryBaseEvent.getContexts().put(str, operatingSystem);
        }
    }

    private final class AnrHintEnricher implements HintEnricher {
        private AnrHintEnricher() {
        }

        @Override // io.sentry.android.core.ApplicationExitInfoEventProcessor.HintEnricher
        public boolean supports(Object obj) {
            return obj instanceof AbnormalExit;
        }

        private boolean isBackgroundAnr(Object obj) {
            if (obj instanceof AbnormalExit) {
                return "anr_background".equals(((AbnormalExit) obj).mechanism());
            }
            return false;
        }

        @Override // io.sentry.android.core.ApplicationExitInfoEventProcessor.HintEnricher
        public void applyPreEnrichment(SentryEvent sentryEvent, Backfillable backfillable, Object obj) {
            boolean isBackgroundAnr = isBackgroundAnr(obj);
            ApplicationExitInfoEventProcessor.this.setDefaultPlatform(sentryEvent);
            setAnrExceptions(sentryEvent, backfillable, isBackgroundAnr);
        }

        @Override // io.sentry.android.core.ApplicationExitInfoEventProcessor.HintEnricher
        public void applyPostEnrichment(SentryEvent sentryEvent, Backfillable backfillable, Object obj, OptionsSource optionsSource) {
            boolean isBackgroundAnr = isBackgroundAnr(obj);
            if (ApplicationExitInfoEventProcessor.this.options.isAnrProfilingEnabled()) {
                applyAnrProfile(sentryEvent, backfillable, isBackgroundAnr, optionsSource);
            }
            setDefaultAnrFingerprint(sentryEvent, isBackgroundAnr);
            setAppForeground(sentryEvent, !isBackgroundAnr);
        }

        private void setDefaultAnrFingerprint(SentryEvent sentryEvent, boolean z) {
            if (sentryEvent.getFingerprints() != null) {
                return;
            }
            if (ApplicationExitInfoEventProcessor.this.options.isEnableAnrFingerprinting() && hasOnlySystemFrames(sentryEvent)) {
                String[] strArr = new String[2];
                strArr[0] = "system-frames-only-anr";
                strArr[1] = z ? "background-anr" : "foreground-anr";
                sentryEvent.setFingerprints(Arrays.asList(strArr));
                return;
            }
            String[] strArr2 = new String[2];
            strArr2[0] = "{{ default }}";
            strArr2[1] = z ? "background-anr" : "foreground-anr";
            sentryEvent.setFingerprints(Arrays.asList(strArr2));
        }

        private void setAppForeground(SentryBaseEvent sentryBaseEvent, boolean z) {
            App app = sentryBaseEvent.getContexts().getApp();
            if (app == null) {
                app = new App();
                sentryBaseEvent.getContexts().setApp(app);
            }
            if (app.getInForeground() == null) {
                app.setInForeground(Boolean.valueOf(z));
            }
        }

        private SentryThread findMainThread(List<SentryThread> list) {
            if (list == null) {
                return null;
            }
            for (SentryThread sentryThread : list) {
                String name = sentryThread.getName();
                if (name != null && name.equals(SentryThread.JsonKeys.MAIN)) {
                    return sentryThread;
                }
            }
            return null;
        }

        private void setAnrExceptions(SentryEvent sentryEvent, Backfillable backfillable, boolean z) {
            String str;
            if (sentryEvent.getExceptions() != null) {
                return;
            }
            Mechanism mechanism = new Mechanism();
            if (!backfillable.shouldEnrich()) {
                mechanism.setType("HistoricalAppExitInfo");
            } else {
                mechanism.setType("AppExitInfo");
            }
            if (!z) {
                str = AndroidEnvelopeCache.LAST_ANR_MARKER_LABEL;
            } else {
                str = "Background ANR";
            }
            ApplicationNotResponding applicationNotResponding = new ApplicationNotResponding(str, Thread.currentThread());
            SentryThread findMainThread = findMainThread(sentryEvent.getThreads());
            if (findMainThread == null) {
                findMainThread = new SentryThread();
                findMainThread.setStacktrace(new SentryStackTrace());
            }
            sentryEvent.setExceptions(ApplicationExitInfoEventProcessor.this.sentryExceptionFactory.getSentryExceptionsFromThread(findMainThread, mechanism, applicationNotResponding));
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x00d2  */
        /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00bd  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void applyAnrProfile(io.sentry.SentryEvent r10, io.sentry.hints.Backfillable r11, boolean r12, io.sentry.android.core.ApplicationExitInfoEventProcessor.OptionsSource r13) {
            /*
                Method dump skipped, instructions count: 393
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.ApplicationExitInfoEventProcessor.AnrHintEnricher.applyAnrProfile(io.sentry.SentryEvent, io.sentry.hints.Backfillable, boolean, io.sentry.android.core.ApplicationExitInfoEventProcessor$OptionsSource):void");
        }

        private SentryId captureAnrProfile(long j, AnrProfile anrProfile, OptionsSource optionsSource) {
            SentryProfile convert = StackTraceConverter.convert(anrProfile);
            ProfileChunk profileChunk = new ProfileChunk(new SentryId(), new SentryId(), null, new HashMap(0), Double.valueOf(j / 1000.0d), "android", ApplicationExitInfoEventProcessor.this.options);
            profileChunk.setSentryProfile(convert);
            profileChunk.setDebugMeta(createAnrProfileDebugMeta(optionsSource));
            if (SentryId.EMPTY_ID.equals(Sentry.getCurrentScopes().captureProfileChunk(profileChunk))) {
                return null;
            }
            return profileChunk.getProfilerId();
        }

        private boolean hasOnlySystemFrames(SentryEvent sentryEvent) {
            List<SentryStackFrame> frames;
            List<SentryException> exceptions = sentryEvent.getExceptions();
            if (exceptions == null || exceptions.isEmpty()) {
                return false;
            }
            Iterator<SentryException> it = exceptions.iterator();
            while (it.hasNext()) {
                SentryStackTrace stacktrace = it.next().getStacktrace();
                if (stacktrace != null && (frames = stacktrace.getFrames()) != null && !frames.isEmpty()) {
                    for (SentryStackFrame sentryStackFrame : frames) {
                        if (sentryStackFrame.isInApp() != null && sentryStackFrame.isInApp().booleanValue()) {
                            return false;
                        }
                        String module = sentryStackFrame.getModule();
                        if (module != null && !AnrCulpritIdentifier.isSystemFrame(module)) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        private DebugMeta createAnrProfileDebugMeta(OptionsSource optionsSource) {
            ApplicationExitInfoEventProcessor applicationExitInfoEventProcessor = ApplicationExitInfoEventProcessor.this;
            String str = (String) applicationExitInfoEventProcessor.getBuildOption(PersistingOptionsObserver.PROGUARD_UUID_FILENAME, String.class, applicationExitInfoEventProcessor.options.getProguardUuid(), optionsSource);
            if (str == null) {
                return null;
            }
            DebugMeta debugMeta = new DebugMeta();
            debugMeta.setImages(Collections.singletonList(ApplicationExitInfoEventProcessor.createProguardDebugImage(str)));
            return debugMeta;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static DebugImage createProguardDebugImage(String str) {
        DebugImage debugImage = new DebugImage();
        debugImage.setType(DebugImage.PROGUARD);
        debugImage.setUuid(str);
        return debugImage;
    }
}
