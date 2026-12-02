package io.sentry.android.core;

import android.app.Activity;
import io.sentry.Hint;
import io.sentry.Sentry;
import io.sentry.SentryEvent;
import io.sentry.SentryFeedbackOptions;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.Z0;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import io.sentry.k1;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryId;
import io.sentry.time.MonotonicTicker;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class SentryAndroidOptions extends SentryOptions {
    private Double anrProfilingSampleRate;
    private boolean attachScreenshot;
    private boolean attachViewHierarchy;
    private BeforeCaptureCallback beforeScreenshotCaptureCallback;
    private BeforeCaptureCallback beforeViewHierarchyCaptureCallback;
    private SentryFrameMetricsCollector frameMetricsCollector;
    private boolean anrEnabled = true;
    private long anrTimeoutIntervalMillis = 5000;
    private boolean anrReportInDebug = false;
    private boolean enableNdkAppHangTracking = false;
    private long ndkAppHangTimeoutIntervalMillis = 5000;
    private boolean enableActivityLifecycleBreadcrumbs = true;
    private boolean enableAppLifecycleBreadcrumbs = true;
    private boolean enableSystemEventBreadcrumbs = true;
    private boolean enableAppComponentBreadcrumbs = true;
    private boolean enableNetworkEventBreadcrumbs = true;
    private boolean enableAutoActivityLifecycleTracing = true;
    private boolean enableActivityLifecycleTracingAutoFinish = true;
    private IDebugImagesLoader debugImagesLoader = C1135x.f9444M;
    private boolean collectAdditionalContext = true;
    private boolean collectExternalStorageContext = false;
    private long startupCrashFlushTimeoutMillis = 5000;
    private final long startupCrashDurationThresholdMillis = 2000;
    private boolean enableFramesTracking = true;
    private String nativeSdkName = null;
    private boolean enableRootCheck = true;
    private boolean enableNdk = true;
    private NdkHandlerStrategy ndkHandlerStrategy = NdkHandlerStrategy.SENTRY_HANDLER_STRATEGY_DEFAULT;
    private boolean enableScopeSync = true;
    private boolean enableAutoTraceIdGeneration = true;
    private boolean enableSystemEventBreadcrumbsExtras = false;
    private boolean reportHistoricalAnrs = false;
    private boolean reportHistoricalTombstones = false;
    private boolean attachAnrThreadDump = false;
    private boolean attachRawTombstone = false;
    private boolean enablePerformanceV2 = true;
    private boolean enableStandaloneAppStartTracing = false;
    private boolean enableTombstone = false;
    private final SentryScreenshotOptions screenshot = new k1();
    private boolean enableAnrFingerprinting = true;

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static class AndroidUserFeedbackFormHandler implements Z0 {
        @Override // io.sentry.Z0
        public void showForm(SentryId sentryId, SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
            Activity a6 = Q.f8966b.a();
            if (a6 == null) {
                Sentry.getCurrentScopes().getOptions().getLogger().r(SentryLevel.ERROR, "Cannot show user feedback dialog, no activity is available. Make sure to call SentryAndroid.init() in your Application.onCreate() method.", new Object[0]);
            } else {
                new E0(a6, sentryId, optionsConfigurator).show();
            }
        }
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public interface BeforeCaptureCallback {
        boolean execute(SentryEvent sentryEvent, Hint hint, boolean z3);
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [io.sentry.k1, io.sentry.android.core.SentryScreenshotOptions] */
    public SentryAndroidOptions() {
        setSentryClientName("sentry.java.android/8.56.0");
        setSdkVersion(createSdkVersion());
        setAttachServerName(false);
    }

    private SdkVersion createSdkVersion() {
        SdkVersion updateSdkVersion = SdkVersion.updateSdkVersion(getSdkVersion(), BuildConfig.SENTRY_ANDROID_SDK_NAME, BuildConfig.VERSION_NAME);
        updateSdkVersion.addPackage("maven:io.sentry:sentry-android-core", BuildConfig.VERSION_NAME);
        return updateSdkVersion;
    }

    public void enableAllAutoBreadcrumbs(boolean z3) {
        this.enableActivityLifecycleBreadcrumbs = z3;
        this.enableAppComponentBreadcrumbs = z3;
        this.enableSystemEventBreadcrumbs = z3;
        this.enableAppLifecycleBreadcrumbs = z3;
        this.enableNetworkEventBreadcrumbs = z3;
        setEnableUserInteractionBreadcrumbs(z3);
    }

    public Double getAnrProfilingSampleRate() {
        return this.anrProfilingSampleRate;
    }

    public long getAnrTimeoutIntervalMillis() {
        return this.anrTimeoutIntervalMillis;
    }

    public BeforeCaptureCallback getBeforeScreenshotCaptureCallback() {
        return this.beforeScreenshotCaptureCallback;
    }

    public BeforeCaptureCallback getBeforeViewHierarchyCaptureCallback() {
        return this.beforeViewHierarchyCaptureCallback;
    }

    public IDebugImagesLoader getDebugImagesLoader() {
        return this.debugImagesLoader;
    }

    public SentryFrameMetricsCollector getFrameMetricsCollector() {
        return this.frameMetricsCollector;
    }

    @Override // io.sentry.SentryOptions
    public MonotonicTicker getMonotonicTicker() {
        return io.sentry.android.core.internal.time.a.f9214a;
    }

    public String getNativeSdkName() {
        return this.nativeSdkName;
    }

    public long getNdkAppHangTimeoutIntervalMillis() {
        return this.ndkAppHangTimeoutIntervalMillis;
    }

    public int getNdkHandlerStrategy() {
        return this.ndkHandlerStrategy.getValue();
    }

    public SentryScreenshotOptions getScreenshot() {
        return this.screenshot;
    }

    public long getStartupCrashDurationThresholdMillis() {
        return 2000L;
    }

    public long getStartupCrashFlushTimeoutMillis() {
        return this.startupCrashFlushTimeoutMillis;
    }

    public boolean isAnrEnabled() {
        return this.anrEnabled;
    }

    public boolean isAnrProfilingEnabled() {
        Double d6 = this.anrProfilingSampleRate;
        if (d6 != null && d6.doubleValue() > 0.0d) {
            return true;
        }
        return false;
    }

    public boolean isAnrReportInDebug() {
        return this.anrReportInDebug;
    }

    public boolean isAttachAnrThreadDump() {
        return this.attachAnrThreadDump;
    }

    public boolean isAttachRawTombstone() {
        return this.attachRawTombstone;
    }

    public boolean isAttachScreenshot() {
        return this.attachScreenshot;
    }

    public boolean isAttachViewHierarchy() {
        return this.attachViewHierarchy;
    }

    public boolean isCollectAdditionalContext() {
        return this.collectAdditionalContext;
    }

    public boolean isCollectExternalStorageContext() {
        return this.collectExternalStorageContext;
    }

    public boolean isEnableActivityLifecycleBreadcrumbs() {
        return this.enableActivityLifecycleBreadcrumbs;
    }

    public boolean isEnableActivityLifecycleTracingAutoFinish() {
        return this.enableActivityLifecycleTracingAutoFinish;
    }

    public boolean isEnableAnrFingerprinting() {
        return this.enableAnrFingerprinting;
    }

    public boolean isEnableAppComponentBreadcrumbs() {
        return this.enableAppComponentBreadcrumbs;
    }

    public boolean isEnableAppLifecycleBreadcrumbs() {
        return this.enableAppLifecycleBreadcrumbs;
    }

    public boolean isEnableAutoActivityLifecycleTracing() {
        return this.enableAutoActivityLifecycleTracing;
    }

    public boolean isEnableAutoTraceIdGeneration() {
        return this.enableAutoTraceIdGeneration;
    }

    public boolean isEnableFramesTracking() {
        return this.enableFramesTracking;
    }

    public boolean isEnableNdk() {
        return this.enableNdk;
    }

    public boolean isEnableNdkAppHangTracking() {
        return this.enableNdkAppHangTracking;
    }

    public boolean isEnableNetworkEventBreadcrumbs() {
        return this.enableNetworkEventBreadcrumbs;
    }

    public boolean isEnablePerformanceV2() {
        return this.enablePerformanceV2;
    }

    public boolean isEnableRootCheck() {
        return this.enableRootCheck;
    }

    public boolean isEnableScopeSync() {
        return this.enableScopeSync;
    }

    public boolean isEnableStandaloneAppStartTracing() {
        return this.enableStandaloneAppStartTracing;
    }

    public boolean isEnableSystemEventBreadcrumbs() {
        return this.enableSystemEventBreadcrumbs;
    }

    public boolean isEnableSystemEventBreadcrumbsExtras() {
        return this.enableSystemEventBreadcrumbsExtras;
    }

    public boolean isReportHistoricalAnrs() {
        return this.reportHistoricalAnrs;
    }

    public boolean isReportHistoricalTombstones() {
        return this.reportHistoricalTombstones;
    }

    public boolean isTombstoneEnabled() {
        return this.enableTombstone;
    }

    public void setAnrEnabled(boolean z3) {
        this.anrEnabled = z3;
    }

    public void setAnrProfilingSampleRate(Double d6) {
        if (io.sentry.util.a.n(d6, true)) {
            this.anrProfilingSampleRate = d6;
            return;
        }
        throw new IllegalArgumentException("The value " + d6 + " is not valid. Use null to disable or values >= 0.0 and <= 1.0.");
    }

    public void setAnrReportInDebug(boolean z3) {
        this.anrReportInDebug = z3;
    }

    public void setAnrTimeoutIntervalMillis(long j) {
        this.anrTimeoutIntervalMillis = j;
    }

    public void setAttachAnrThreadDump(boolean z3) {
        this.attachAnrThreadDump = z3;
    }

    public void setAttachRawTombstone(boolean z3) {
        this.attachRawTombstone = z3;
    }

    public void setAttachScreenshot(boolean z3) {
        this.attachScreenshot = z3;
    }

    public void setAttachViewHierarchy(boolean z3) {
        this.attachViewHierarchy = z3;
    }

    public void setBeforeScreenshotCaptureCallback(BeforeCaptureCallback beforeCaptureCallback) {
        this.beforeScreenshotCaptureCallback = beforeCaptureCallback;
    }

    public void setBeforeViewHierarchyCaptureCallback(BeforeCaptureCallback beforeCaptureCallback) {
        this.beforeViewHierarchyCaptureCallback = beforeCaptureCallback;
    }

    public void setCollectAdditionalContext(boolean z3) {
        this.collectAdditionalContext = z3;
    }

    public void setCollectExternalStorageContext(boolean z3) {
        this.collectExternalStorageContext = z3;
    }

    public void setDebugImagesLoader(IDebugImagesLoader iDebugImagesLoader) {
        if (iDebugImagesLoader == null) {
            iDebugImagesLoader = C1135x.f9444M;
        }
        this.debugImagesLoader = iDebugImagesLoader;
    }

    public void setEnableActivityLifecycleBreadcrumbs(boolean z3) {
        this.enableActivityLifecycleBreadcrumbs = z3;
    }

    public void setEnableActivityLifecycleTracingAutoFinish(boolean z3) {
        this.enableActivityLifecycleTracingAutoFinish = z3;
    }

    public void setEnableAnrFingerprinting(boolean z3) {
        this.enableAnrFingerprinting = z3;
    }

    public void setEnableAppComponentBreadcrumbs(boolean z3) {
        this.enableAppComponentBreadcrumbs = z3;
    }

    public void setEnableAppLifecycleBreadcrumbs(boolean z3) {
        this.enableAppLifecycleBreadcrumbs = z3;
    }

    public void setEnableAutoActivityLifecycleTracing(boolean z3) {
        this.enableAutoActivityLifecycleTracing = z3;
    }

    public void setEnableAutoTraceIdGeneration(boolean z3) {
        this.enableAutoTraceIdGeneration = z3;
    }

    public void setEnableFramesTracking(boolean z3) {
        this.enableFramesTracking = z3;
    }

    public void setEnableNdk(boolean z3) {
        this.enableNdk = z3;
    }

    public void setEnableNdkAppHangTracking(boolean z3) {
        this.enableNdkAppHangTracking = z3;
    }

    public void setEnableNetworkEventBreadcrumbs(boolean z3) {
        this.enableNetworkEventBreadcrumbs = z3;
    }

    public void setEnablePerformanceV2(boolean z3) {
        this.enablePerformanceV2 = z3;
    }

    public void setEnableRootCheck(boolean z3) {
        this.enableRootCheck = z3;
    }

    public void setEnableScopeSync(boolean z3) {
        this.enableScopeSync = z3;
    }

    public void setEnableStandaloneAppStartTracing(boolean z3) {
        this.enableStandaloneAppStartTracing = z3;
    }

    public void setEnableSystemEventBreadcrumbs(boolean z3) {
        this.enableSystemEventBreadcrumbs = z3;
    }

    public void setEnableSystemEventBreadcrumbsExtras(boolean z3) {
        this.enableSystemEventBreadcrumbsExtras = z3;
    }

    public void setFrameMetricsCollector(SentryFrameMetricsCollector sentryFrameMetricsCollector) {
        this.frameMetricsCollector = sentryFrameMetricsCollector;
    }

    public void setNativeHandlerStrategy(NdkHandlerStrategy ndkHandlerStrategy) {
        this.ndkHandlerStrategy = ndkHandlerStrategy;
    }

    public void setNativeSdkName(String str) {
        this.nativeSdkName = str;
    }

    public void setNdkAppHangTimeoutIntervalMillis(long j) {
        this.ndkAppHangTimeoutIntervalMillis = j;
    }

    public void setReportHistoricalAnrs(boolean z3) {
        this.reportHistoricalAnrs = z3;
    }

    public void setReportHistoricalTombstones(boolean z3) {
        this.reportHistoricalTombstones = z3;
    }

    public void setStartupCrashFlushTimeoutMillis(long j) {
        this.startupCrashFlushTimeoutMillis = j;
    }

    public void setTombstoneEnabled(boolean z3) {
        this.enableTombstone = z3;
    }
}
