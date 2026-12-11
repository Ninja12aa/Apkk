package io.sentry.react;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.util.SparseIntArray;
import androidx.core.app.FrameMetricsAggregator;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.media3.common.MimeTypes;
import androidx.media3.datasource.cache.CacheDataSink;
import com.brentvatne.exoplayer.ReactExoplayerView;
import com.facebook.hermes.instrumentation.HermesSamplingProfiler;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import io.sentry.ILogger;
import io.sentry.IScope;
import io.sentry.ISentryExecutorService;
import io.sentry.ObjectReader;
import io.sentry.ProfilingTraceData;
import io.sentry.ScopeCallback;
import io.sentry.ScopesAdapter;
import io.sentry.Sentry;
import io.sentry.SentryAttributes;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryDateProvider;
import io.sentry.SentryExecutorService;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.Session;
import io.sentry.android.core.AndroidProfiler;
import io.sentry.android.core.BuildInfoProvider;
import io.sentry.android.core.InternalSentrySdk;
import io.sentry.android.core.SentryAndroidDateProvider;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.SentryFramesDelayResult;
import io.sentry.android.core.SentryShakeDetector;
import io.sentry.android.core.ViewHierarchyEventProcessor;
import io.sentry.android.core.internal.debugmeta.AssetsDebugMetaLoader;
import io.sentry.android.core.internal.util.ScreenshotUtils;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import io.sentry.android.core.performance.AppStartMetrics;
import io.sentry.profilemeasurements.ProfileMeasurement;
import io.sentry.profilemeasurements.ProfileMeasurementValue;
import io.sentry.protocol.OperatingSystem;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import io.sentry.protocol.ViewHierarchy;
import io.sentry.util.DebugMetaPropertiesApplier;
import io.sentry.util.FileUtils;
import io.sentry.util.JsonSerializationUtils;
import io.sentry.util.LazyEvaluator;
import io.sentry.util.LoadClass;
import io.sentry.util.MapObjectReader;
import io.sentry.vendor.Base64;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
public class RNSentryModuleImpl {
    private static final int FROZEN_FRAME_THRESHOLD = 700;
    public static final String NAME = "RNSentry";
    private static final String ON_SHAKE_EVENT = "rn_sentry_on_shake";
    private static final int SCREENSHOT_TIMEOUT_SECONDS = 2;
    private static final int SLOW_FRAME_THRESHOLD = 16;
    private static final Charset UTF_8;
    private static final BuildInfoProvider buildInfo;
    static long lastStartTimestampMs = 0;
    private static final ILogger logger;
    private static final String modulesPath = "modules.json";
    private static final RNSentryLogger rnLogger;
    private boolean androidXAvailable;
    private final PackageInfo packageInfo;
    private final ReactApplicationContext reactApplicationContext;
    private SentryShakeDetector shakeDetector;
    private FrameMetricsAggregator frameMetricsAggregator = null;
    SentryFrameMetricsCollector frameMetricsCollector = null;
    private String frameMetricsListenerId = null;
    private int profilingTracesHz = 101;
    private final AtomicReference<AndroidProfiler> androidProfiler = new AtomicReference<>();
    private final AtomicBoolean isProfiling = new AtomicBoolean(false);
    private boolean isProguardDebugMetaLoaded = false;
    private String proguardUuid = null;
    private String cacheDirPath = null;
    private ISentryExecutorService executorService = null;
    private long maxTraceFileSize = CacheDataSink.DEFAULT_FRAGMENT_SIZE;
    private final Runnable emitNewFrameEvent = createEmitNewFrameEvent();
    private final SentryDateProvider dateProvider = new SentryAndroidDateProvider();
    private final LoadClass loadClass = new LoadClass();

    static /* synthetic */ void lambda$enableNativeFramesTracking$14(long j, long j2, long j3, long j4, boolean z, boolean z2, float f) {
    }

    public void pauseAppHangTracking() {
    }

    public void removeListeners(double d) {
    }

    public void resumeAppHangTracking() {
    }

    static {
        RNSentryLogger rNSentryLogger = new RNSentryLogger();
        rnLogger = rNSentryLogger;
        logger = rNSentryLogger;
        buildInfo = new BuildInfoProvider(rNSentryLogger);
        UTF_8 = Charset.forName("UTF-8");
        lastStartTimestampMs = -1L;
    }

    public RNSentryModuleImpl(ReactApplicationContext reactApplicationContext) {
        this.packageInfo = getPackageInfo(reactApplicationContext);
        this.reactApplicationContext = reactApplicationContext;
    }

    private ReactApplicationContext getReactApplicationContext() {
        return this.reactApplicationContext;
    }

    private Activity getCurrentActivity() {
        return this.reactApplicationContext.getCurrentActivity();
    }

    private Runnable createEmitNewFrameEvent() {
        return new Runnable() { // from class: io.sentry.react.RNSentryModuleImpl$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                RNSentryModuleImpl.this.lambda$createEmitNewFrameEvent$0();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createEmitNewFrameEvent$0() {
        RNSentryTimeToDisplay.putTimeToInitialDisplayForActiveSpan(Double.valueOf(this.dateProvider.now().nanoTimestamp() / 1.0E9d));
    }

    private void initFragmentInitialFrameTracking() {
        FragmentManager supportFragmentManager;
        RNSentryReactFragmentLifecycleTracer rNSentryReactFragmentLifecycleTracer = new RNSentryReactFragmentLifecycleTracer(buildInfo, this.emitNewFrameEvent, logger);
        FragmentActivity fragmentActivity = (FragmentActivity) getCurrentActivity();
        if (fragmentActivity == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null) {
            return;
        }
        supportFragmentManager.registerFragmentLifecycleCallbacks(rNSentryReactFragmentLifecycleTracer, true);
    }

    public void initNativeReactNavigationNewFrameTracking(Promise promise) {
        initFragmentInitialFrameTracking();
    }

    public void initNativeSdk(ReadableMap readableMap, Promise promise) {
        rnLogger.setReactContext(this.reactApplicationContext);
        try {
            RNSentryStart.startWithOptions(getApplicationContext(), readableMap, getCurrentActivity(), new Sentry.OptionsConfiguration() { // from class: io.sentry.react.RNSentryModuleImpl$$ExternalSyntheticLambda12
                @Override // io.sentry.Sentry.OptionsConfiguration
                public final void configure(SentryOptions sentryOptions) {
                    ((SentryAndroidOptions) sentryOptions).setLogger(RNSentryModuleImpl.rnLogger);
                }
            }, logger);
            try {
                RNSentryTurboModulePerfTracker.setEnabled(readableMap.hasKey("enableTurboModuleTracking") && readableMap.getType("enableTurboModuleTracking") == ReadableType.Boolean && readableMap.getBoolean("enableTurboModuleTracking"));
            } catch (Throwable th) {
                logger.log(SentryLevel.WARNING, "Failed to toggle TurboModule perf tracking: " + th.getMessage(), new Object[0]);
            }
            promise.resolve(true);
        } catch (Throwable th2) {
            logger.log(SentryLevel.ERROR, "Failed to initialize Sentry Android SDK", th2);
            promise.reject("SentryReactNative", th2.getMessage(), th2);
        }
    }

    protected Context getApplicationContext() {
        Context applicationContext = getReactApplicationContext().getApplicationContext();
        if (applicationContext != null) {
            return applicationContext;
        }
        logger.log(SentryLevel.ERROR, "ApplicationContext is null, using ReactApplicationContext fallback.", new Object[0]);
        return getReactApplicationContext();
    }

    public void crash() {
        throw new RuntimeException("TEST - Sentry Client Crash (only works in release mode)");
    }

    public void addListener(String str) {
        logger.log(SentryLevel.ERROR, "addListener of NativeEventEmitter can't be used on Android!", new Object[0]);
    }

    private void startShakeDetection() {
        if (this.shakeDetector != null) {
            return;
        }
        try {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            SentryShakeDetector sentryShakeDetector = new SentryShakeDetector(logger);
            this.shakeDetector = sentryShakeDetector;
            sentryShakeDetector.start(reactApplicationContext, new SentryShakeDetector.Listener() { // from class: io.sentry.react.RNSentryModuleImpl$$ExternalSyntheticLambda9
                @Override // io.sentry.android.core.SentryShakeDetector.Listener
                public final void onShake() {
                    RNSentryModuleImpl.this.lambda$startShakeDetection$2();
                }
            });
        } catch (Throwable th) {
            logger.log(SentryLevel.WARNING, "Failed to start shake detection.", th);
            this.shakeDetector = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startShakeDetection$2() {
        try {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            if (reactApplicationContext.hasActiveReactInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) reactApplicationContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(ON_SHAKE_EVENT, null);
            }
        } catch (Throwable th) {
            logger.log(SentryLevel.WARNING, "Failed to emit shake event.", th);
        }
    }

    private void stopShakeDetection() {
        try {
            SentryShakeDetector sentryShakeDetector = this.shakeDetector;
            if (sentryShakeDetector != null) {
                sentryShakeDetector.stop();
                this.shakeDetector = null;
            }
        } catch (Throwable th) {
            logger.log(SentryLevel.WARNING, "Failed to stop shake detection.", th);
            this.shakeDetector = null;
        }
    }

    public void enableShakeDetection() {
        startShakeDetection();
    }

    public void disableShakeDetection() {
        stopShakeDetection();
    }

    public void fetchModules(Promise promise) {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(getReactApplicationContext().getResources().getAssets().open(modulesPath));
            try {
                byte[] bArr = new byte[bufferedInputStream.available()];
                bufferedInputStream.read(bArr);
                bufferedInputStream.close();
                promise.resolve(new String(bArr, UTF_8));
                bufferedInputStream.close();
            } catch (Throwable th) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException unused) {
            promise.resolve(null);
        } catch (Throwable unused2) {
            logger.log(SentryLevel.WARNING, "Fetching JS Modules failed.", new Object[0]);
            promise.resolve(null);
        }
    }

    public void fetchNativeRelease(Promise promise) {
        WritableMap createMap = Arguments.createMap();
        createMap.putString("id", this.packageInfo.packageName);
        createMap.putString("version", this.packageInfo.versionName);
        createMap.putString("build", String.valueOf(this.packageInfo.versionCode));
        promise.resolve(createMap);
    }

    public void fetchNativeAppStart(Promise promise) {
        fetchNativeAppStart(promise, AppStartMetrics.getInstance(), InternalSentrySdk.getAppStartMeasurement(), logger);
    }

    protected void fetchNativeAppStart(Promise promise, AppStartMetrics appStartMetrics, Map<String, Object> map, ILogger iLogger) {
        if (!appStartMetrics.isAppLaunchedInForeground()) {
            iLogger.log(SentryLevel.WARNING, "Invalid app start data: app not launched in foreground.", new Object[0]);
            promise.resolve(null);
            return;
        }
        WritableMap writableMap = (WritableMap) RNSentryMapConverter.convertToWritable(map);
        long startTimestampMs = appStartMetrics.getAppStartTimeSpan().getStartTimestampMs();
        long j = lastStartTimestampMs;
        boolean z = j > 0 && j == startTimestampMs;
        writableMap.putBoolean("has_fetched", z);
        if (lastStartTimestampMs < 0) {
            iLogger.log(SentryLevel.DEBUG, "App Start data reported to the RN layer for the first time.", new Object[0]);
        } else if (z) {
            iLogger.log(SentryLevel.DEBUG, "App Start data already fetched from native before.", new Object[0]);
        } else {
            iLogger.log(SentryLevel.DEBUG, "App Start data updated, reporting to the RN layer again.", new Object[0]);
        }
        lastStartTimestampMs = startTimestampMs;
        appStartMetrics.onAppStartSpansSent();
        promise.resolve(writableMap);
    }

    public void fetchNativeFrames(Promise promise) {
        int i;
        int i2;
        int i3;
        SparseIntArray sparseIntArray;
        if (!isFrameMetricsAggregatorAvailable()) {
            promise.resolve(null);
            return;
        }
        try {
            SparseIntArray[] metrics = this.frameMetricsAggregator.getMetrics();
            if (metrics == null || (sparseIntArray = metrics[0]) == null) {
                i = 0;
                i2 = 0;
                i3 = 0;
            } else {
                i = 0;
                i2 = 0;
                i3 = 0;
                for (int i4 = 0; i4 < sparseIntArray.size(); i4++) {
                    int keyAt = sparseIntArray.keyAt(i4);
                    int valueAt = sparseIntArray.valueAt(i4);
                    i += valueAt;
                    if (keyAt > 700) {
                        i3 += valueAt;
                    } else if (keyAt > 16) {
                        i2 += valueAt;
                    }
                }
            }
            WritableMap createMap = Arguments.createMap();
            createMap.putInt("totalFrames", i);
            createMap.putInt("slowFrames", i2);
            createMap.putInt("frozenFrames", i3);
            promise.resolve(createMap);
        } catch (Throwable unused) {
            logger.log(SentryLevel.WARNING, "Error fetching native frames.", new Object[0]);
            promise.resolve(null);
        }
    }

    public void fetchNativeFramesDelay(double d, double d2, Promise promise) {
        try {
            long nanoTime = System.nanoTime();
            double currentTimeMillis = System.currentTimeMillis() / 1000.0d;
            double d3 = currentTimeMillis - d;
            double d4 = currentTimeMillis - d2;
            if (d3 >= ReactExoplayerView.DEFAULT_MIN_BUFFER_MEMORY_RESERVE && d4 >= ReactExoplayerView.DEFAULT_MIN_BUFFER_MEMORY_RESERVE) {
                long j = (long) (d3 * 1.0E9d);
                if (j <= nanoTime) {
                    long j2 = (long) (d4 * 1.0E9d);
                    if (j2 <= nanoTime) {
                        long j3 = nanoTime - j;
                        long j4 = nanoTime - j2;
                        SentryFrameMetricsCollector sentryFrameMetricsCollector = this.frameMetricsCollector;
                        if (sentryFrameMetricsCollector == null) {
                            promise.resolve(null);
                            return;
                        }
                        SentryFramesDelayResult framesDelay = sentryFrameMetricsCollector.getFramesDelay(j3, j4);
                        if (framesDelay != null && framesDelay.getDelaySeconds() >= ReactExoplayerView.DEFAULT_MIN_BUFFER_MEMORY_RESERVE) {
                            promise.resolve(Double.valueOf(framesDelay.getDelaySeconds()));
                            return;
                        } else {
                            promise.resolve(null);
                            return;
                        }
                    }
                }
            }
            promise.resolve(null);
        } catch (Throwable unused) {
            logger.log(SentryLevel.WARNING, "Error fetching native frames delay.", new Object[0]);
            promise.resolve(null);
        }
    }

    public void captureReplay(boolean z, Promise promise) {
        Sentry.getCurrentScopes().getOptions().getReplayController().captureReplay(Boolean.valueOf(z));
        promise.resolve(getCurrentReplayId());
    }

    public String getCurrentReplayId() {
        SentryId replayId;
        IScope currentScope = InternalSentrySdk.getCurrentScope();
        if (currentScope == null || (replayId = currentScope.getReplayId()) == SentryId.EMPTY_ID) {
            return null;
        }
        return replayId.toString();
    }

    public void captureEnvelope(String str, ReadableMap readableMap, Promise promise) {
        boolean z;
        byte[] decode = Base64.decode(str, 0);
        try {
        } catch (Throwable unused) {
            logger.log(SentryLevel.ERROR, "Error while capturing envelope", new Object[0]);
            promise.resolve(false);
        }
        if (readableMap.hasKey("hardCrashed") && readableMap.getBoolean("hardCrashed")) {
            z = false;
            InternalSentrySdk.captureEnvelope(decode, z);
            promise.resolve(true);
        }
        z = true;
        InternalSentrySdk.captureEnvelope(decode, z);
        promise.resolve(true);
    }

    public void captureScreenshot(Promise promise) {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            logger.log(SentryLevel.WARNING, "CurrentActivity is null, can't capture screenshot.", new Object[0]);
            promise.resolve(null);
            return;
        }
        byte[] takeScreenshotOnUiThread = takeScreenshotOnUiThread(currentActivity);
        if (takeScreenshotOnUiThread == null || takeScreenshotOnUiThread.length == 0) {
            logger.log(SentryLevel.WARNING, "Screenshot is null, screen was not captured.", new Object[0]);
            promise.resolve(null);
            return;
        }
        WritableNativeArray writableNativeArray = new WritableNativeArray();
        for (byte b : takeScreenshotOnUiThread) {
            writableNativeArray.pushInt(b);
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("contentType", MimeTypes.IMAGE_PNG);
        writableNativeMap.putArray("data", writableNativeArray);
        writableNativeMap.putString("filename", "screenshot.png");
        WritableNativeArray writableNativeArray2 = new WritableNativeArray();
        writableNativeArray2.pushMap(writableNativeMap);
        promise.resolve(writableNativeArray2);
    }

    private static byte[] takeScreenshotOnUiThread(final Activity activity) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final byte[][] bArr = {new byte[0]};
        Runnable runnable = new Runnable() { // from class: io.sentry.react.RNSentryModuleImpl$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                RNSentryModuleImpl.lambda$takeScreenshotOnUiThread$3(bArr, activity, countDownLatch);
            }
        };
        if (UiThreadUtil.isOnUiThread()) {
            runnable.run();
        } else {
            UiThreadUtil.runOnUiThread(runnable);
        }
        try {
            countDownLatch.await(2L, TimeUnit.SECONDS);
            return bArr[0];
        } catch (InterruptedException unused) {
            logger.log(SentryLevel.ERROR, "Screenshot process was interrupted.", new Object[0]);
            return new byte[0];
        }
    }

    static /* synthetic */ void lambda$takeScreenshotOnUiThread$3(byte[][] bArr, Activity activity, CountDownLatch countDownLatch) {
        bArr[0] = ScreenshotUtils.takeScreenshot(activity, logger, buildInfo);
        countDownLatch.countDown();
    }

    public void fetchViewHierarchy(Promise promise) {
        Activity currentActivity = getCurrentActivity();
        ILogger iLogger = logger;
        ViewHierarchy snapshotViewHierarchy = ViewHierarchyEventProcessor.snapshotViewHierarchy(currentActivity, iLogger);
        if (snapshotViewHierarchy == null) {
            iLogger.log(SentryLevel.ERROR, "Could not get ViewHierarchy.", new Object[0]);
            promise.resolve(null);
            return;
        }
        byte[] bytesFrom = JsonSerializationUtils.bytesFrom(ScopesAdapter.getInstance().getOptions().getSerializer(), iLogger, snapshotViewHierarchy);
        if (bytesFrom == null) {
            iLogger.log(SentryLevel.ERROR, "Could not serialize ViewHierarchy.", new Object[0]);
            promise.resolve(null);
        } else {
            if (bytesFrom.length < 1) {
                iLogger.log(SentryLevel.ERROR, "Got empty bytes array after serializing ViewHierarchy.", new Object[0]);
                promise.resolve(null);
                return;
            }
            WritableNativeArray writableNativeArray = new WritableNativeArray();
            for (byte b : bytesFrom) {
                writableNativeArray.pushInt(b);
            }
            promise.resolve(writableNativeArray);
        }
    }

    private static PackageInfo getPackageInfo(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            logger.log(SentryLevel.WARNING, "Error getting package info.", new Object[0]);
            return null;
        }
    }

    public void setUser(final ReadableMap readableMap, final ReadableMap readableMap2) {
        Sentry.configureScope(new ScopeCallback() { // from class: io.sentry.react.RNSentryModuleImpl$$ExternalSyntheticLambda0
            @Override // io.sentry.ScopeCallback
            public final void run(IScope iScope) {
                RNSentryModuleImpl.lambda$setUser$4(ReadableMap.this, readableMap2, iScope);
            }
        });
    }

    static /* synthetic */ void lambda$setUser$4(ReadableMap readableMap, ReadableMap readableMap2, IScope iScope) {
        Map hashMap;
        if (readableMap == null && readableMap2 == null) {
            iScope.setUser(null);
            return;
        }
        try {
            if (readableMap != null) {
                hashMap = RNSentryBreadcrumb.toDeepHashMap(readableMap);
            } else {
                hashMap = new HashMap();
            }
            User deserialize = new User.Deserializer().deserialize((ObjectReader) new MapObjectReader(hashMap), logger);
            if (readableMap2 != null) {
                HashMap hashMap2 = new HashMap();
                ReadableMapKeySetIterator keySetIterator = readableMap2.keySetIterator();
                while (keySetIterator.hasNextKey()) {
                    String nextKey = keySetIterator.nextKey();
                    String string = readableMap2.getString(nextKey);
                    if (string != null) {
                        hashMap2.put(nextKey, string);
                    }
                }
                deserialize.setData(hashMap2);
            }
            iScope.setUser(deserialize);
        } catch (Exception e) {
            logger.log(SentryLevel.ERROR, "Failed to deserialize user from map.", e);
            iScope.setUser(null);
        }
    }

    public void addBreadcrumb(final ReadableMap readableMap) {
        Sentry.configureScope(new ScopeCallback() { // from class: io.sentry.react.RNSentryModuleImpl$$ExternalSyntheticLambda6
            @Override // io.sentry.ScopeCallback
            public final void run(IScope iScope) {
                RNSentryModuleImpl.lambda$addBreadcrumb$5(ReadableMap.this, iScope);
            }
        });
    }

    static /* synthetic */ void lambda$addBreadcrumb$5(ReadableMap readableMap, IScope iScope) {
        iScope.addBreadcrumb(RNSentryBreadcrumb.fromMap(readableMap, logger));
        String currentScreenFrom = RNSentryBreadcrumb.getCurrentScreenFrom(readableMap);
        if (currentScreenFrom != null) {
            iScope.setScreen(currentScreenFrom);
        }
    }

    public void clearBreadcrumbs() {
        Sentry.configureScope(new ScopeCallback() { // from class: io.sentry.react.RNSentryModuleImpl$$ExternalSyntheticLambda1
            @Override // io.sentry.ScopeCallback
            public final void run(IScope iScope) {
                iScope.clearBreadcrumbs();
            }
        });
    }

    public void popTimeToDisplayFor(String str, Promise promise) {
        if (str != null) {
            promise.resolve(RNSentryTimeToDisplay.popTimeToDisplayFor(str));
        } else {
            promise.resolve(null);
        }
    }

    public boolean setActiveSpanId(String str) {
        RNSentryTimeToDisplay.setActiveSpanId(str);
        return true;
    }

    public void setExtra(final String str, final String str2) {
        if (str == null || str2 == null) {
            logger.log(SentryLevel.ERROR, "RNSentry.setExtra called with null key or value, can't change extra.", new Object[0]);
        } else {
            Sentry.configureScope(new ScopeCallback() { // from class: io.sentry.react.RNSentryModuleImpl$$ExternalSyntheticLambda8
                @Override // io.sentry.ScopeCallback
                public final void run(IScope iScope) {
                    iScope.setExtra(str, str2);
                }
            });
        }
    }

    public void setContext(final String str, final ReadableMap readableMap) {
        if (str == null) {
            logger.log(SentryLevel.ERROR, "RNSentry.setContext called with null key, can't change context.", new Object[0]);
        } else {
            Sentry.configureScope(new ScopeCallback() { // from class: io.sentry.react.RNSentryModuleImpl$$ExternalSyntheticLambda5
                @Override // io.sentry.ScopeCallback
                public final void run(IScope iScope) {
                    RNSentryModuleImpl.lambda$setContext$8(ReadableMap.this, str, iScope);
                }
            });
        }
    }

    static /* synthetic */ void lambda$setContext$8(ReadableMap readableMap, String str, IScope iScope) {
        if (readableMap == null) {
            iScope.removeContexts(str);
        } else {
            iScope.setContexts(str, readableMap.toHashMap());
        }
    }

    public void removeContext(final String str) {
        if (str == null) {
            logger.log(SentryLevel.ERROR, "RNSentry.removeContext called with null key, can't remove context.", new Object[0]);
        } else {
            Sentry.configureScope(new ScopeCallback() { // from class: io.sentry.react.RNSentryModuleImpl$$ExternalSyntheticLambda10
                @Override // io.sentry.ScopeCallback
                public final void run(IScope iScope) {
                    iScope.removeContexts(str);
                }
            });
        }
    }

    public void setTag(final String str, final String str2) {
        Sentry.configureScope(new ScopeCallback() { // from class: io.sentry.react.RNSentryModuleImpl$$ExternalSyntheticLambda14
            @Override // io.sentry.ScopeCallback
            public final void run(IScope iScope) {
                iScope.setTag(str, str2);
            }
        });
    }

    public void addFeatureFlag(String str, boolean z) {
        Sentry.addFeatureFlag(str, Boolean.valueOf(z));
    }

    public void setAttribute(final String str, final String str2) {
        Sentry.configureScope(new ScopeCallback() { // from class: io.sentry.react.RNSentryModuleImpl$$ExternalSyntheticLambda13
            @Override // io.sentry.ScopeCallback
            public final void run(IScope iScope) {
                iScope.setAttribute(str, str2);
            }
        });
    }

    public void setAttributes(final ReadableMap readableMap) {
        Sentry.configureScope(new ScopeCallback() { // from class: io.sentry.react.RNSentryModuleImpl$$ExternalSyntheticLambda11
            @Override // io.sentry.ScopeCallback
            public final void run(IScope iScope) {
                iScope.setAttributes(SentryAttributes.fromMap(ReadableMap.this.toHashMap()));
            }
        });
    }

    public void removeAttribute(final String str) {
        Sentry.configureScope(new ScopeCallback() { // from class: io.sentry.react.RNSentryModuleImpl$$ExternalSyntheticLambda15
            @Override // io.sentry.ScopeCallback
            public final void run(IScope iScope) {
                iScope.removeAttribute(str);
            }
        });
    }

    public void closeNativeSdk(Promise promise) {
        Sentry.close();
        disableNativeFramesTracking();
        promise.resolve(true);
    }

    public void enableNativeFramesTracking() {
        SentryFrameMetricsCollector frameMetricsCollector;
        boolean checkAndroidXAvailability = checkAndroidXAvailability();
        this.androidXAvailable = checkAndroidXAvailability;
        if (checkAndroidXAvailability) {
            this.frameMetricsAggregator = new FrameMetricsAggregator();
            Activity currentActivity = getCurrentActivity();
            FrameMetricsAggregator frameMetricsAggregator = this.frameMetricsAggregator;
            if (frameMetricsAggregator != null && currentActivity != null) {
                try {
                    frameMetricsAggregator.add(currentActivity);
                    logger.log(SentryLevel.INFO, "FrameMetricsAggregator installed.", new Object[0]);
                } catch (Throwable unused) {
                    logger.log(SentryLevel.ERROR, "Error adding Activity to frameMetricsAggregator.", new Object[0]);
                }
            } else {
                logger.log(SentryLevel.INFO, "currentActivity isn't available.", new Object[0]);
            }
        } else {
            logger.log(SentryLevel.WARNING, "androidx.core' isn't available as a dependency.", new Object[0]);
        }
        try {
            SentryOptions options = Sentry.getCurrentScopes().getOptions();
            if (!(options instanceof SentryAndroidOptions) || (frameMetricsCollector = ((SentryAndroidOptions) options).getFrameMetricsCollector()) == null) {
                return;
            }
            stopFrameMetricsCollection();
            String startCollection = frameMetricsCollector.startCollection(new SentryFrameMetricsCollector.FrameMetricsCollectorListener() { // from class: io.sentry.react.RNSentryModuleImpl$$ExternalSyntheticLambda3
                @Override // io.sentry.android.core.internal.util.SentryFrameMetricsCollector.FrameMetricsCollectorListener
                public final void onFrameMetricCollected(long j, long j2, long j3, long j4, boolean z, boolean z2, float f) {
                    RNSentryModuleImpl.lambda$enableNativeFramesTracking$14(j, j2, j3, j4, z, z2, f);
                }
            });
            if (startCollection != null) {
                this.frameMetricsCollector = frameMetricsCollector;
                this.frameMetricsListenerId = startCollection;
                logger.log(SentryLevel.INFO, "SentryFrameMetricsCollector listener installed.", new Object[0]);
            }
        } catch (Throwable unused2) {
            logger.log(SentryLevel.WARNING, "Error starting frame metrics collection.", new Object[0]);
        }
    }

    public void disableNativeFramesTracking() {
        if (isFrameMetricsAggregatorAvailable()) {
            this.frameMetricsAggregator.stop();
            this.frameMetricsAggregator = null;
        }
        stopFrameMetricsCollection();
    }

    private void stopFrameMetricsCollection() {
        String str;
        SentryFrameMetricsCollector sentryFrameMetricsCollector = this.frameMetricsCollector;
        if (sentryFrameMetricsCollector != null && (str = this.frameMetricsListenerId) != null) {
            sentryFrameMetricsCollector.stopCollection(str);
        }
        this.frameMetricsCollector = null;
        this.frameMetricsListenerId = null;
    }

    public void getNewScreenTimeToDisplay(Promise promise) {
        RNSentryTimeToDisplay.getTimeToDisplay(promise, this.dateProvider);
    }

    private String getProfilingTracesDirPath() {
        if (this.cacheDirPath == null) {
            this.cacheDirPath = new File(getReactApplicationContext().getCacheDir(), "sentry/react").getAbsolutePath();
        }
        File file = new File(this.cacheDirPath, "profiling_trace");
        file.mkdirs();
        return file.getAbsolutePath();
    }

    private void initializeAndroidProfiler() {
        if (this.executorService == null) {
            this.executorService = new SentryExecutorService();
        }
        String profilingTracesDirPath = getProfilingTracesDirPath();
        SentryFrameMetricsCollector sentryFrameMetricsCollector = null;
        try {
            SentryOptions options = Sentry.getCurrentScopes().getOptions();
            if (options instanceof SentryAndroidOptions) {
                sentryFrameMetricsCollector = ((SentryAndroidOptions) options).getFrameMetricsCollector();
            }
        } catch (Throwable unused) {
        }
        if (sentryFrameMetricsCollector == null) {
            sentryFrameMetricsCollector = new SentryFrameMetricsCollector(this.reactApplicationContext, logger, buildInfo);
        }
        this.androidProfiler.set(new AndroidProfiler(profilingTracesDirPath, ((int) TimeUnit.SECONDS.toMicros(1L)) / this.profilingTracesHz, sentryFrameMetricsCollector, new LazyEvaluator.Evaluator() { // from class: io.sentry.react.RNSentryModuleImpl$$ExternalSyntheticLambda7
            @Override // io.sentry.util.LazyEvaluator.Evaluator
            public final Object evaluate() {
                ISentryExecutorService lambda$initializeAndroidProfiler$15;
                lambda$initializeAndroidProfiler$15 = RNSentryModuleImpl.this.lambda$initializeAndroidProfiler$15();
                return lambda$initializeAndroidProfiler$15;
            }
        }, logger));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ISentryExecutorService lambda$initializeAndroidProfiler$15() {
        return this.executorService;
    }

    public WritableMap startProfiling(boolean z) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        if (this.androidProfiler.get() == null && z) {
            initializeAndroidProfiler();
        }
        try {
            HermesSamplingProfiler.disable();
            HermesSamplingProfiler.enable();
            this.isProfiling.set(true);
            AndroidProfiler androidProfiler = this.androidProfiler.get();
            if (androidProfiler != null) {
                androidProfiler.start();
            }
            writableNativeMap.putBoolean(Session.JsonKeys.STARTED, true);
            return writableNativeMap;
        } catch (Throwable th) {
            if (this.isProfiling.getAndSet(false)) {
                try {
                    HermesSamplingProfiler.disable();
                } catch (Throwable unused) {
                }
            }
            writableNativeMap.putBoolean(Session.JsonKeys.STARTED, false);
            writableNativeMap.putString("error", th.toString());
            return writableNativeMap;
        }
    }

    public WritableMap stopProfiling() {
        AndroidProfiler.ProfileEndData endAndCollect;
        boolean isDebug = ScopesAdapter.getInstance().getOptions().isDebug();
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        if (!this.isProfiling.compareAndSet(true, false)) {
            writableNativeMap.putString("error", "Profiling not active");
            return writableNativeMap;
        }
        File file = null;
        AndroidProfiler andSet = this.androidProfiler.getAndSet(null);
        if (andSet != null) {
            try {
                endAndCollect = andSet.endAndCollect(false, null);
            } catch (Throwable th) {
                try {
                    writableNativeMap.putString("error", th.toString());
                    if (file != null) {
                        try {
                            if (!file.delete()) {
                                logger.log(SentryLevel.WARNING, "Profile not deleted from:" + file.getAbsolutePath(), new Object[0]);
                            }
                        } catch (Throwable unused) {
                            logger.log(SentryLevel.WARNING, "Profile not deleted from:" + file.getAbsolutePath(), new Object[0]);
                        }
                    }
                } catch (Throwable th2) {
                    if (file != null) {
                        try {
                            if (!file.delete()) {
                                logger.log(SentryLevel.WARNING, "Profile not deleted from:" + file.getAbsolutePath(), new Object[0]);
                            }
                        } catch (Throwable unused2) {
                            logger.log(SentryLevel.WARNING, "Profile not deleted from:" + file.getAbsolutePath(), new Object[0]);
                        }
                    }
                    throw th2;
                }
            }
        } else {
            endAndCollect = null;
        }
        HermesSamplingProfiler.disable();
        file = File.createTempFile("sampling-profiler-trace", ".cpuprofile", this.reactApplicationContext.getCacheDir());
        if (isDebug) {
            logger.log(SentryLevel.INFO, "Profile saved to: " + file.getAbsolutePath(), new Object[0]);
        }
        HermesSamplingProfiler.dumpSampledTraceToFile(file.getPath());
        writableNativeMap.putString("profile", readStringFromFile(file));
        if (endAndCollect != null) {
            WritableNativeMap writableNativeMap2 = new WritableNativeMap();
            writableNativeMap2.putString("sampled_profile", Base64.encodeToString(FileUtils.readBytesFromFile(endAndCollect.traceFile.getPath(), this.maxTraceFileSize), 3));
            writableNativeMap2.putInt(ProfilingTraceData.JsonKeys.ANDROID_API_LEVEL, buildInfo.getSdkInfoVersion());
            writableNativeMap2.putString(ProfilingTraceData.JsonKeys.BUILD_ID, getProguardUuid());
            if (endAndCollect.measurementsMap != null && !endAndCollect.measurementsMap.isEmpty()) {
                WritableNativeMap writableNativeMap3 = new WritableNativeMap();
                for (Map.Entry<String, ProfileMeasurement> entry : endAndCollect.measurementsMap.entrySet()) {
                    WritableNativeMap writableNativeMap4 = new WritableNativeMap();
                    writableNativeMap4.putString("unit", entry.getValue().getUnit());
                    WritableNativeArray writableNativeArray = new WritableNativeArray();
                    if (entry.getValue().getValues() != null) {
                        for (Iterator<ProfileMeasurementValue> it = entry.getValue().getValues().iterator(); it.hasNext(); it = it) {
                            ProfileMeasurementValue next = it.next();
                            WritableNativeMap writableNativeMap5 = new WritableNativeMap();
                            writableNativeMap5.putString(ProfileMeasurementValue.JsonKeys.START_NS, next.getRelativeStartNs());
                            writableNativeMap5.putDouble("value", next.getValue());
                            writableNativeArray.pushMap(writableNativeMap5);
                        }
                    }
                    writableNativeMap4.putArray("values", writableNativeArray);
                    writableNativeMap3.putMap(entry.getKey(), writableNativeMap4);
                }
                writableNativeMap2.putMap("measurements", writableNativeMap3);
            }
            writableNativeMap.putMap("androidProfile", writableNativeMap2);
        }
        if (file != null) {
            try {
                if (!file.delete()) {
                    logger.log(SentryLevel.WARNING, "Profile not deleted from:" + file.getAbsolutePath(), new Object[0]);
                    return writableNativeMap;
                }
            } catch (Throwable unused3) {
                logger.log(SentryLevel.WARNING, "Profile not deleted from:" + file.getAbsolutePath(), new Object[0]);
            }
        }
        return writableNativeMap;
    }

    public void invalidate() {
        if (this.isProfiling.getAndSet(false)) {
            AndroidProfiler andSet = this.androidProfiler.getAndSet(null);
            try {
                HermesSamplingProfiler.disable();
                logger.log(SentryLevel.INFO, "Stopped Hermes sampling profiler on React instance destroy.", new Object[0]);
            } catch (Throwable th) {
                logger.log(SentryLevel.WARNING, "Failed to stop Hermes sampling profiler on teardown: " + th, new Object[0]);
            }
            if (andSet != null) {
                try {
                    AndroidProfiler.ProfileEndData endAndCollect = andSet.endAndCollect(false, null);
                    if (endAndCollect != null) {
                        if (endAndCollect.traceFile != null) {
                            try {
                                endAndCollect.traceFile.delete();
                            } catch (Throwable unused) {
                            }
                        }
                    }
                } catch (Throwable th2) {
                    logger.log(SentryLevel.WARNING, "AndroidProfiler cleanup failed during invalidate: " + th2, new Object[0]);
                }
            }
        }
    }

    private String getProguardUuid() {
        if (this.isProguardDebugMetaLoaded) {
            return this.proguardUuid;
        }
        this.isProguardDebugMetaLoaded = true;
        List<Properties> loadDebugMeta = new AssetsDebugMetaLoader(getReactApplicationContext(), logger).loadDebugMeta();
        if (loadDebugMeta == null) {
            return null;
        }
        Iterator<Properties> it = loadDebugMeta.iterator();
        while (it.hasNext()) {
            String proguardUuid = DebugMetaPropertiesApplier.getProguardUuid(it.next());
            this.proguardUuid = proguardUuid;
            if (proguardUuid != null) {
                logger.log(SentryLevel.INFO, "Proguard uuid found: " + this.proguardUuid, new Object[0]);
                return this.proguardUuid;
            }
        }
        logger.log(SentryLevel.WARNING, "No proguard uuid found in debug meta properties file!", new Object[0]);
        return null;
    }

    private String readStringFromFile(File file) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
        try {
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb.append(readLine);
                    sb.append('\n');
                } else {
                    String sb2 = sb.toString();
                    bufferedReader.close();
                    return sb2;
                }
            }
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void fetchNativeLogAttributes(Promise promise) {
        fetchNativeLogContexts(promise, ScopesAdapter.getInstance().getOptions(), getReactApplicationContext().getApplicationContext(), InternalSentrySdk.getCurrentScope());
    }

    public void fetchNativeDeviceContexts(Promise promise) {
        fetchNativeDeviceContexts(promise, ScopesAdapter.getInstance().getOptions(), getReactApplicationContext().getApplicationContext(), InternalSentrySdk.getCurrentScope());
    }

    protected void fetchNativeDeviceContexts(Promise promise, SentryOptions sentryOptions, Context context, IScope iScope) {
        if (!(sentryOptions instanceof SentryAndroidOptions)) {
            promise.resolve(null);
            return;
        }
        if (context == null) {
            promise.resolve(null);
            return;
        }
        Map<String, Object> serializeScope = InternalSentrySdk.serializeScope(context, (SentryAndroidOptions) sentryOptions, iScope);
        Object obj = serializeScope.get(SentryBaseEvent.JsonKeys.BREADCRUMBS);
        if (obj instanceof List) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (List) obj) {
                if (obj2 instanceof Map) {
                    Map map = (Map) obj2;
                    if (!"react-native".equals(map.get("origin"))) {
                        arrayList.add(map);
                    }
                }
            }
            serializeScope.put(SentryBaseEvent.JsonKeys.BREADCRUMBS, arrayList);
        }
        promise.resolve(RNSentryMapConverter.convertToWritable(serializeScope));
    }

    protected void fetchNativeLogContexts(Promise promise, SentryOptions sentryOptions, Context context, IScope iScope) {
        if (!(sentryOptions instanceof SentryAndroidOptions) || context == null) {
            promise.resolve(null);
            return;
        }
        Object obj = InternalSentrySdk.serializeScope(context, (SentryAndroidOptions) sentryOptions, iScope).get("contexts");
        if (!(obj instanceof Map)) {
            promise.resolve(null);
            return;
        }
        Map map = (Map) obj;
        HashMap hashMap = new HashMap();
        if (map.containsKey(OperatingSystem.TYPE)) {
            hashMap.put(OperatingSystem.TYPE, map.get(OperatingSystem.TYPE));
        }
        if (map.containsKey("device")) {
            hashMap.put("device", map.get("device"));
        }
        hashMap.put("release", sentryOptions.getRelease());
        HashMap hashMap2 = new HashMap();
        hashMap2.put("contexts", hashMap);
        promise.resolve(RNSentryMapConverter.convertToWritable(hashMap2));
    }

    public void fetchNativeSdkInfo(Promise promise) {
        SdkVersion sdkVersion = ScopesAdapter.getInstance().getOptions().getSdkVersion();
        if (sdkVersion == null) {
            promise.resolve(null);
            return;
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("name", sdkVersion.getName());
        writableNativeMap.putString("version", sdkVersion.getVersion());
        promise.resolve(writableNativeMap);
    }

    public String fetchNativePackageName() {
        return this.packageInfo.packageName;
    }

    public void getDataFromUri(String str, Promise promise) {
        try {
            Uri parse = Uri.parse(str);
            if (!isAllowedUri(parse, getReactApplicationContext())) {
                String str2 = "Unsupported uri scheme or location: " + str;
                logger.log(SentryLevel.ERROR, str2, new Object[0]);
                promise.reject(new Exception(str2));
                return;
            }
            try {
                InputStream openInputStream = getReactApplicationContext().getContentResolver().openInputStream(parse);
                try {
                    if (openInputStream == null) {
                        String str3 = "File not found for uri: " + str;
                        logger.log(SentryLevel.ERROR, str3, new Object[0]);
                        promise.reject(new Exception(str3));
                        if (openInputStream == null) {
                            return;
                        }
                    } else {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int read = openInputStream.read(bArr);
                            if (read == -1) {
                                break;
                            } else {
                                byteArrayOutputStream.write(bArr, 0, read);
                            }
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        WritableArray createArray = Arguments.createArray();
                        for (byte b : byteArray) {
                            createArray.pushInt(b & 255);
                        }
                        promise.resolve(createArray);
                        if (openInputStream == null) {
                            return;
                        }
                    }
                    openInputStream.close();
                } finally {
                }
            } catch (IOException e) {
                String str4 = "Error reading uri: " + str + ": " + e.getMessage();
                logger.log(SentryLevel.ERROR, str4, new Object[0]);
                promise.reject(new Exception(str4));
            }
        } catch (Exception unused) {
            String str5 = "Invalid uri: " + str;
            logger.log(SentryLevel.ERROR, str5, new Object[0]);
            promise.reject(new Exception(str5));
        }
    }

    static boolean isAllowedUri(Uri uri, Context context) {
        String scheme = uri.getScheme();
        if (scheme == null) {
            return false;
        }
        String lowerCase = scheme.toLowerCase(Locale.ROOT);
        if ("content".equals(lowerCase)) {
            return isAllowedContentAuthority(uri.getAuthority(), context);
        }
        return "file".equals(lowerCase) && isPathUnderAppDirs(uri.getPath(), context);
    }

    static boolean isAllowedContentAuthority(String str, Context context) {
        String packageName;
        if (str == null) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if ("media".equals(lowerCase)) {
            return true;
        }
        return (context == null || (packageName = context.getPackageName()) == null || !lowerCase.equals(new StringBuilder().append(packageName.toLowerCase(Locale.ROOT)).append(".fileprovider").toString())) ? false : true;
    }

    static boolean isPathUnderAppDirs(String str, Context context) {
        if (str == null || str.isEmpty() || context == null) {
            return false;
        }
        try {
            String canonicalPath = new File(str).getCanonicalPath();
            File[] fileArr = {context.getFilesDir(), context.getCacheDir(), context.getExternalFilesDir(null), context.getExternalCacheDir()};
            for (int i = 0; i < 4; i++) {
                File file = fileArr[i];
                if (file != null) {
                    String canonicalPath2 = file.getCanonicalPath();
                    if (canonicalPath.equals(canonicalPath2) || canonicalPath.startsWith(canonicalPath2 + File.separator)) {
                        return true;
                    }
                }
            }
        } catch (IOException unused) {
        }
        return false;
    }

    public void encodeToBase64(ReadableArray readableArray, Promise promise) {
        byte[] bArr = new byte[readableArray.size()];
        for (int i = 0; i < readableArray.size(); i++) {
            bArr[i] = (byte) readableArray.getInt(i);
        }
        promise.resolve(android.util.Base64.encodeToString(bArr, 0));
    }

    public void crashedLastRun(Promise promise) {
        promise.resolve(Sentry.isCrashedLastRun());
    }

    private boolean checkAndroidXAvailability() {
        try {
            Class.forName("androidx.core.app.FrameMetricsAggregator");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private boolean isFrameMetricsAggregatorAvailable() {
        return this.androidXAvailable && this.frameMetricsAggregator != null;
    }

    public static String getURLFromDSN(String str) {
        if (str == null) {
            return null;
        }
        try {
            URI uri = new URI(str);
            return uri.getScheme() + "://" + uri.getHost();
        } catch (URISyntaxException unused) {
            return null;
        }
    }

    protected void trySetIgnoreErrors(SentryAndroidOptions sentryAndroidOptions, ReadableMap readableMap) {
        ReadableArray array = readableMap.hasKey("ignoreErrorsRegex") ? readableMap.getArray("ignoreErrorsRegex") : null;
        ReadableArray array2 = readableMap.hasKey("ignoreErrorsStr") ? readableMap.getArray("ignoreErrorsStr") : null;
        if (array == null && array2 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList((array != null ? array.size() : 0) + (array2 != null ? array2.size() : 0));
        if (array != null) {
            for (int i = 0; i < array.size(); i++) {
                arrayList.add(array.getString(i));
            }
        }
        if (array2 != null) {
            for (int i2 = 0; i2 < array2.size(); i2++) {
                arrayList.add(SentryOptions.DEFAULT_PROPAGATION_TARGETS + Pattern.quote(array2.getString(i2)) + SentryOptions.DEFAULT_PROPAGATION_TARGETS);
            }
        }
        sentryAndroidOptions.setIgnoredErrors(arrayList);
    }
}
