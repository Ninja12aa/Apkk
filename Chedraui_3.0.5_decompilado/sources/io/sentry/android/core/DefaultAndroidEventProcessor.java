package io.sentry.android.core;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.DisplayMetrics;
import androidx.core.os.EnvironmentCompat;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.sentry.DateUtils;
import io.sentry.EventProcessor;
import io.sentry.ILogger;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.android.core.util.ConnectivityChecker;
import io.sentry.android.core.util.DeviceOrientations;
import io.sentry.android.core.util.MainThreadChecker;
import io.sentry.android.core.util.RootChecker;
import io.sentry.protocol.App;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.Device;
import io.sentry.protocol.OperatingSystem;
import io.sentry.protocol.SentryThread;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.User;
import io.sentry.util.ApplyScopeUtils;
import io.sentry.util.Objects;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class DefaultAndroidEventProcessor implements EventProcessor {
    static final String EMULATOR = "emulator";
    static final String KERNEL_VERSION = "kernelVersion";
    static final String PROGUARD_UUID = "proGuardUuids";
    static final String ROOTED = "rooted";
    static final String SIDE_LOADED = "sideLoaded";
    private final IBuildInfoProvider buildInfoProvider;
    final Context context;
    final Future<Map<String, Object>> contextData;
    private final ILogger logger;
    private final RootChecker rootChecker;

    public DefaultAndroidEventProcessor(final Context context, final ILogger logger, final IBuildInfoProvider buildInfoProvider) {
        this(context, logger, buildInfoProvider, new RootChecker(context, buildInfoProvider, logger));
    }

    DefaultAndroidEventProcessor(final Context context, final ILogger logger, final IBuildInfoProvider buildInfoProvider, final RootChecker rootChecker) {
        this.context = (Context) Objects.requireNonNull(context, "The application context is required.");
        this.logger = (ILogger) Objects.requireNonNull(logger, "The Logger is required.");
        this.buildInfoProvider = (IBuildInfoProvider) Objects.requireNonNull(buildInfoProvider, "The BuildInfoProvider is required.");
        this.rootChecker = (RootChecker) Objects.requireNonNull(rootChecker, "The RootChecker is required.");
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        this.contextData = newSingleThreadExecutor.submit(new Callable() { // from class: io.sentry.android.core.-$$Lambda$DefaultAndroidEventProcessor$NYQ5qA7CeWYLjnxHfVDRm7bpPQ0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return DefaultAndroidEventProcessor.this.lambda$new$0$DefaultAndroidEventProcessor();
            }
        });
        newSingleThreadExecutor.shutdown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: loadContextData, reason: merged with bridge method [inline-methods] */
    public Map<String, Object> lambda$new$0$DefaultAndroidEventProcessor() {
        HashMap hashMap = new HashMap();
        String[] proguardUUIDs = getProguardUUIDs();
        if (proguardUUIDs != null) {
            hashMap.put(PROGUARD_UUID, proguardUUIDs);
        }
        hashMap.put(ROOTED, Boolean.valueOf(this.rootChecker.isDeviceRooted()));
        String kernelVersion = getKernelVersion();
        if (kernelVersion != null) {
            hashMap.put(KERNEL_VERSION, kernelVersion);
        }
        hashMap.put(EMULATOR, isEmulator());
        Map<String, String> sideLoadedInfo = getSideLoadedInfo();
        if (sideLoadedInfo != null) {
            hashMap.put(SIDE_LOADED, sideLoadedInfo);
        }
        return hashMap;
    }

    @Override // io.sentry.EventProcessor
    public SentryEvent process(final SentryEvent event, final Object hint) {
        boolean shouldApplyScopeData = shouldApplyScopeData(event, hint);
        if (shouldApplyScopeData) {
            processNonCachedEvent(event);
            mergeDebugImages(event);
            setThreads(event);
        }
        setCommons(event, true, shouldApplyScopeData);
        return event;
    }

    private void setCommons(final SentryBaseEvent event, final boolean errorEvent, final boolean applyScopeData) {
        mergeUser(event);
        setDevice(event, errorEvent, applyScopeData);
        mergeOS(event);
        setSideLoadedInfo(event);
    }

    private boolean shouldApplyScopeData(final SentryBaseEvent event, final Object hint) {
        if (ApplyScopeUtils.shouldApplyScopeData(hint)) {
            return true;
        }
        this.logger.log(SentryLevel.DEBUG, "Event was cached so not applying data relevant to the current app execution/version: %s", event.getEventId());
        return false;
    }

    private void mergeUser(final SentryBaseEvent event) {
        User user = event.getUser();
        if (user == null) {
            event.setUser(getDefaultUser());
        } else if (user.getId() == null) {
            user.setId(getDeviceId());
        }
    }

    private void setDevice(final SentryBaseEvent event, final boolean errorEvent, final boolean applyScopeData) {
        if (event.getContexts().getDevice() == null) {
            event.getContexts().setDevice(getDevice(errorEvent, applyScopeData));
        }
    }

    private void mergeOS(final SentryBaseEvent event) {
        String str;
        OperatingSystem operatingSystem = event.getContexts().getOperatingSystem();
        event.getContexts().setOperatingSystem(getOperatingSystem());
        if (operatingSystem != null) {
            String name = operatingSystem.getName();
            if (name == null || name.isEmpty()) {
                str = "os_1";
            } else {
                str = "os_" + name.trim().toLowerCase(Locale.ROOT);
            }
            event.getContexts().put(str, operatingSystem);
        }
    }

    private void processNonCachedEvent(final SentryBaseEvent event) {
        App app = event.getContexts().getApp();
        if (app == null) {
            app = new App();
        }
        setAppExtras(app);
        setPackageInfo(event, app);
        event.getContexts().setApp(app);
    }

    private void setThreads(final SentryEvent event) {
        if (event.getThreads() != null) {
            for (SentryThread sentryThread : event.getThreads()) {
                sentryThread.setCurrent(Boolean.valueOf(MainThreadChecker.isMainThread(sentryThread)));
            }
        }
    }

    private void setPackageInfo(final SentryBaseEvent event, final App app) {
        PackageInfo packageInfo = ContextUtils.getPackageInfo(this.context, this.logger);
        if (packageInfo != null) {
            setDist(event, ContextUtils.getVersionCode(packageInfo));
            setAppPackageInfo(app, packageInfo);
        }
    }

    private void setDist(final SentryBaseEvent event, final String versionCode) {
        if (event.getDist() == null) {
            event.setDist(versionCode);
        }
    }

    private void mergeDebugImages(final SentryEvent event) {
        List<DebugImage> debugImages = getDebugImages();
        if (debugImages == null) {
            return;
        }
        DebugMeta debugMeta = event.getDebugMeta();
        if (debugMeta == null) {
            debugMeta = new DebugMeta();
        }
        if (debugMeta.getImages() == null) {
            debugMeta.setImages(debugImages);
        } else {
            debugMeta.getImages().addAll(debugImages);
        }
        event.setDebugMeta(debugMeta);
    }

    private List<DebugImage> getDebugImages() {
        ArrayList arrayList = null;
        try {
            Object obj = this.contextData.get().get(PROGUARD_UUID);
            String[] strArr = obj != null ? (String[]) obj : null;
            if (strArr != null && strArr.length != 0) {
                arrayList = new ArrayList();
                for (String str : strArr) {
                    DebugImage debugImage = new DebugImage();
                    debugImage.setType("proguard");
                    debugImage.setUuid(str);
                    arrayList.add(debugImage);
                }
            }
            return arrayList;
        } catch (Exception e) {
            this.logger.log(SentryLevel.ERROR, "Error getting Proguard UUIDs.", e);
            return null;
        }
    }

    private void setAppExtras(final App app) {
        app.setAppName(getApplicationName());
        app.setAppStartTime(AppStartState.getInstance().getAppStartTime());
    }

    private String getAbi() {
        return Build.CPU_ABI;
    }

    private String getAbi2() {
        return Build.CPU_ABI2;
    }

    private void setArchitectures(final Device device) {
        if (Build.VERSION.SDK_INT >= 21) {
            device.setArchs(Build.SUPPORTED_ABIS);
        } else {
            device.setArchs(new String[]{getAbi(), getAbi2()});
        }
    }

    private Long getMemorySize(final ActivityManager.MemoryInfo memInfo) {
        if (Build.VERSION.SDK_INT >= 16) {
            return Long.valueOf(memInfo.totalMem);
        }
        return Long.valueOf(Runtime.getRuntime().totalMemory());
    }

    private Device getDevice(final boolean errorEvent, final boolean applyScopeData) {
        Device device = new Device();
        device.setName(getDeviceName());
        device.setManufacturer(Build.MANUFACTURER);
        device.setBrand(Build.BRAND);
        device.setFamily(getFamily());
        device.setModel(Build.MODEL);
        device.setModelId(Build.ID);
        setArchitectures(device);
        if (errorEvent) {
            setDeviceIO(device, applyScopeData);
        }
        device.setOrientation(getOrientation());
        try {
            Object obj = this.contextData.get().get(EMULATOR);
            if (obj != null) {
                device.setSimulator((Boolean) obj);
            }
        } catch (Exception e) {
            this.logger.log(SentryLevel.ERROR, "Error getting emulator.", e);
        }
        DisplayMetrics displayMetrics = getDisplayMetrics();
        if (displayMetrics != null) {
            device.setScreenWidthPixels(Integer.valueOf(displayMetrics.widthPixels));
            device.setScreenHeightPixels(Integer.valueOf(displayMetrics.heightPixels));
            device.setScreenDensity(Float.valueOf(displayMetrics.density));
            device.setScreenDpi(Integer.valueOf(displayMetrics.densityDpi));
        }
        device.setBootTime(getBootTime());
        device.setTimezone(getTimeZone());
        if (device.getId() == null) {
            device.setId(getDeviceId());
        }
        if (device.getLanguage() == null) {
            device.setLanguage(Locale.getDefault().toString());
        }
        return device;
    }

    private void setDeviceIO(final Device device, final boolean applyScopeData) {
        Boolean bool;
        Intent batteryIntent = getBatteryIntent();
        if (batteryIntent != null) {
            device.setBatteryLevel(getBatteryLevel(batteryIntent));
            device.setCharging(isCharging(batteryIntent));
            device.setBatteryTemperature(getBatteryTemperature(batteryIntent));
        }
        int i = AnonymousClass1.$SwitchMap$io$sentry$android$core$util$ConnectivityChecker$Status[ConnectivityChecker.getConnectionStatus(this.context, this.logger).ordinal()];
        if (i == 1) {
            bool = false;
        } else {
            bool = i != 2 ? null : true;
        }
        device.setOnline(bool);
        ActivityManager.MemoryInfo memInfo = getMemInfo();
        if (memInfo != null) {
            device.setMemorySize(getMemorySize(memInfo));
            if (applyScopeData) {
                device.setFreeMemory(Long.valueOf(memInfo.availMem));
                device.setLowMemory(Boolean.valueOf(memInfo.lowMemory));
            }
        }
        File externalFilesDir = this.context.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            StatFs statFs = new StatFs(externalFilesDir.getPath());
            device.setStorageSize(getTotalInternalStorage(statFs));
            device.setFreeStorage(getUnusedInternalStorage(statFs));
        }
        StatFs externalStorageStat = getExternalStorageStat(externalFilesDir);
        if (externalStorageStat != null) {
            device.setExternalStorageSize(getTotalExternalStorage(externalStorageStat));
            device.setExternalFreeStorage(getUnusedExternalStorage(externalStorageStat));
        }
        if (device.getConnectionType() == null) {
            device.setConnectionType(ConnectivityChecker.getConnectionType(this.context, this.logger, this.buildInfoProvider));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.sentry.android.core.DefaultAndroidEventProcessor$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$sentry$android$core$util$ConnectivityChecker$Status;

        static {
            int[] iArr = new int[ConnectivityChecker.Status.values().length];
            $SwitchMap$io$sentry$android$core$util$ConnectivityChecker$Status = iArr;
            try {
                iArr[ConnectivityChecker.Status.NOT_CONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$sentry$android$core$util$ConnectivityChecker$Status[ConnectivityChecker.Status.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private String getDeviceName() {
        if (Build.VERSION.SDK_INT >= 17) {
            return Settings.Global.getString(this.context.getContentResolver(), "device_name");
        }
        return null;
    }

    private TimeZone getTimeZone() {
        if (Build.VERSION.SDK_INT >= 24) {
            LocaleList locales = this.context.getResources().getConfiguration().getLocales();
            if (!locales.isEmpty()) {
                return Calendar.getInstance(locales.get(0)).getTimeZone();
            }
        }
        return Calendar.getInstance().getTimeZone();
    }

    private Date getBootTime() {
        try {
            return DateUtils.getDateTime(System.currentTimeMillis() - SystemClock.elapsedRealtime());
        } catch (IllegalArgumentException e) {
            this.logger.log(SentryLevel.ERROR, e, "Error getting the device's boot time.", new Object[0]);
            return null;
        }
    }

    private ActivityManager.MemoryInfo getMemInfo() {
        try {
            ActivityManager activityManager = (ActivityManager) this.context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
                return memoryInfo;
            }
            this.logger.log(SentryLevel.INFO, "Error getting MemoryInfo.", new Object[0]);
            return null;
        } catch (Exception e) {
            this.logger.log(SentryLevel.ERROR, "Error getting MemoryInfo.", e);
            return null;
        }
    }

    private Intent getBatteryIntent() {
        return this.context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
    }

    private String getFamily() {
        try {
            return Build.MODEL.split(" ", -1)[0];
        } catch (Exception e) {
            this.logger.log(SentryLevel.ERROR, "Error getting device family.", e);
            return null;
        }
    }

    private Float getBatteryLevel(final Intent batteryIntent) {
        try {
            int intExtra = batteryIntent.getIntExtra(FirebaseAnalytics.Param.LEVEL, -1);
            int intExtra2 = batteryIntent.getIntExtra("scale", -1);
            if (intExtra != -1 && intExtra2 != -1) {
                return Float.valueOf((intExtra / intExtra2) * 100.0f);
            }
            return null;
        } catch (Exception e) {
            this.logger.log(SentryLevel.ERROR, "Error getting device battery level.", e);
            return null;
        }
    }

    private Boolean isCharging(final Intent batteryIntent) {
        try {
            int intExtra = batteryIntent.getIntExtra("plugged", -1);
            boolean z = true;
            if (intExtra != 1 && intExtra != 2) {
                z = false;
            }
            return Boolean.valueOf(z);
        } catch (Exception e) {
            this.logger.log(SentryLevel.ERROR, "Error getting device charging state.", e);
            return null;
        }
    }

    private Float getBatteryTemperature(final Intent batteryIntent) {
        try {
            int intExtra = batteryIntent.getIntExtra("temperature", -1);
            if (intExtra != -1) {
                return Float.valueOf(intExtra / 10.0f);
            }
            return null;
        } catch (Exception e) {
            this.logger.log(SentryLevel.ERROR, "Error getting battery temperature.", e);
            return null;
        }
    }

    private Device.DeviceOrientation getOrientation() {
        Device.DeviceOrientation deviceOrientation;
        Exception e;
        try {
            deviceOrientation = DeviceOrientations.getOrientation(this.context.getResources().getConfiguration().orientation);
            if (deviceOrientation == null) {
                try {
                    this.logger.log(SentryLevel.INFO, "No device orientation available (ORIENTATION_SQUARE|ORIENTATION_UNDEFINED)", new Object[0]);
                    return null;
                } catch (Exception e2) {
                    e = e2;
                    this.logger.log(SentryLevel.ERROR, "Error getting device orientation.", e);
                    return deviceOrientation;
                }
            }
        } catch (Exception e3) {
            deviceOrientation = null;
            e = e3;
        }
        return deviceOrientation;
    }

    private Boolean isEmulator() {
        boolean z;
        try {
            if ((!Build.BRAND.startsWith("generic") || !Build.DEVICE.startsWith("generic")) && !Build.FINGERPRINT.startsWith("generic") && !Build.FINGERPRINT.startsWith(EnvironmentCompat.MEDIA_UNKNOWN) && !Build.HARDWARE.contains("goldfish") && !Build.HARDWARE.contains("ranchu") && !Build.MODEL.contains("google_sdk") && !Build.MODEL.contains("Emulator") && !Build.MODEL.contains("Android SDK built for x86") && !Build.MANUFACTURER.contains("Genymotion") && !Build.PRODUCT.contains("sdk_google") && !Build.PRODUCT.contains("google_sdk") && !Build.PRODUCT.contains("sdk") && !Build.PRODUCT.contains("sdk_x86") && !Build.PRODUCT.contains("vbox86p") && !Build.PRODUCT.contains(EMULATOR) && !Build.PRODUCT.contains("simulator")) {
                z = false;
                return Boolean.valueOf(z);
            }
            z = true;
            return Boolean.valueOf(z);
        } catch (Exception e) {
            this.logger.log(SentryLevel.ERROR, "Error checking whether application is running in an emulator.", e);
            return null;
        }
    }

    private Long getTotalInternalStorage(final StatFs stat) {
        try {
            return Long.valueOf(getBlockCountLong(stat) * getBlockSizeLong(stat));
        } catch (Exception e) {
            this.logger.log(SentryLevel.ERROR, "Error getting total internal storage amount.", e);
            return null;
        }
    }

    private long getBlockSizeLong(final StatFs stat) {
        if (Build.VERSION.SDK_INT >= 18) {
            return stat.getBlockSizeLong();
        }
        return getBlockSizeDep(stat);
    }

    private int getBlockSizeDep(final StatFs stat) {
        return stat.getBlockSize();
    }

    private long getBlockCountLong(final StatFs stat) {
        if (Build.VERSION.SDK_INT >= 18) {
            return stat.getBlockCountLong();
        }
        return getBlockCountDep(stat);
    }

    private int getBlockCountDep(final StatFs stat) {
        return stat.getBlockCount();
    }

    private long getAvailableBlocksLong(final StatFs stat) {
        if (Build.VERSION.SDK_INT >= 18) {
            return stat.getAvailableBlocksLong();
        }
        return getAvailableBlocksDep(stat);
    }

    private int getAvailableBlocksDep(final StatFs stat) {
        return stat.getAvailableBlocks();
    }

    private Long getUnusedInternalStorage(final StatFs stat) {
        try {
            return Long.valueOf(getAvailableBlocksLong(stat) * getBlockSizeLong(stat));
        } catch (Exception e) {
            this.logger.log(SentryLevel.ERROR, "Error getting unused internal storage amount.", e);
            return null;
        }
    }

    private StatFs getExternalStorageStat(final File internalStorage) {
        if (!isExternalStorageMounted()) {
            File externalStorageDep = getExternalStorageDep(internalStorage);
            if (externalStorageDep != null) {
                return new StatFs(externalStorageDep.getPath());
            }
            this.logger.log(SentryLevel.INFO, "Not possible to read external files directory", new Object[0]);
            return null;
        }
        this.logger.log(SentryLevel.INFO, "External storage is not mounted or emulated.", new Object[0]);
        return null;
    }

    private File[] getExternalFilesDirs() {
        if (Build.VERSION.SDK_INT >= 19) {
            return this.context.getExternalFilesDirs(null);
        }
        File externalFilesDir = this.context.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            return new File[]{externalFilesDir};
        }
        return null;
    }

    private File getExternalStorageDep(final File internalStorage) {
        File[] externalFilesDirs = getExternalFilesDirs();
        if (externalFilesDirs != null) {
            String absolutePath = internalStorage != null ? internalStorage.getAbsolutePath() : null;
            for (File file : externalFilesDirs) {
                if (file != null && (absolutePath == null || absolutePath.isEmpty() || !file.getAbsolutePath().contains(absolutePath))) {
                    return file;
                }
            }
        } else {
            this.logger.log(SentryLevel.INFO, "Not possible to read getExternalFilesDirs", new Object[0]);
        }
        return null;
    }

    private Long getTotalExternalStorage(final StatFs stat) {
        try {
            return Long.valueOf(getBlockCountLong(stat) * getBlockSizeLong(stat));
        } catch (Exception e) {
            this.logger.log(SentryLevel.ERROR, "Error getting total external storage amount.", e);
            return null;
        }
    }

    private boolean isExternalStorageMounted() {
        String externalStorageState = Environment.getExternalStorageState();
        return ("mounted".equals(externalStorageState) || "mounted_ro".equals(externalStorageState)) && !Environment.isExternalStorageEmulated();
    }

    private Long getUnusedExternalStorage(final StatFs stat) {
        try {
            return Long.valueOf(getAvailableBlocksLong(stat) * getBlockSizeLong(stat));
        } catch (Exception e) {
            this.logger.log(SentryLevel.ERROR, "Error getting unused external storage amount.", e);
            return null;
        }
    }

    private DisplayMetrics getDisplayMetrics() {
        try {
            return this.context.getResources().getDisplayMetrics();
        } catch (Exception e) {
            this.logger.log(SentryLevel.ERROR, "Error getting DisplayMetrics.", e);
            return null;
        }
    }

    private OperatingSystem getOperatingSystem() {
        OperatingSystem operatingSystem = new OperatingSystem();
        operatingSystem.setName("Android");
        operatingSystem.setVersion(Build.VERSION.RELEASE);
        operatingSystem.setBuild(Build.DISPLAY);
        try {
            Object obj = this.contextData.get().get(KERNEL_VERSION);
            if (obj != null) {
                operatingSystem.setKernelVersion((String) obj);
            }
            Object obj2 = this.contextData.get().get(ROOTED);
            if (obj2 != null) {
                operatingSystem.setRooted((Boolean) obj2);
            }
        } catch (Exception e) {
            this.logger.log(SentryLevel.ERROR, "Error getting OperatingSystem.", e);
        }
        return operatingSystem;
    }

    private void setAppPackageInfo(final App app, final PackageInfo packageInfo) {
        app.setAppIdentifier(packageInfo.packageName);
        app.setAppVersion(packageInfo.versionName);
        app.setAppBuild(ContextUtils.getVersionCode(packageInfo));
    }

    private String getKernelVersion() {
        String property = System.getProperty("os.version");
        File file = new File("/proc/version");
        if (!file.canRead()) {
            return property;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            try {
                String readLine = bufferedReader.readLine();
                $closeResource(null, bufferedReader);
                return readLine;
            } finally {
            }
        } catch (IOException e) {
            this.logger.log(SentryLevel.ERROR, "Exception while attempting to read kernel information", e);
            return property;
        }
    }

    private static /* synthetic */ void $closeResource(Throwable th, AutoCloseable autoCloseable) {
        if (th == null) {
            autoCloseable.close();
            return;
        }
        try {
            autoCloseable.close();
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
    }

    private String getApplicationName() {
        try {
            ApplicationInfo applicationInfo = this.context.getApplicationInfo();
            int i = applicationInfo.labelRes;
            if (i == 0) {
                if (applicationInfo.nonLocalizedLabel != null) {
                    return applicationInfo.nonLocalizedLabel.toString();
                }
                return this.context.getPackageManager().getApplicationLabel(applicationInfo).toString();
            }
            return this.context.getString(i);
        } catch (Exception e) {
            this.logger.log(SentryLevel.ERROR, "Error getting application name.", e);
            return null;
        }
    }

    public User getDefaultUser() {
        User user = new User();
        user.setId(getDeviceId());
        return user;
    }

    private String getDeviceId() {
        try {
            return Installation.id(this.context);
        } catch (Exception e) {
            this.logger.log(SentryLevel.ERROR, "Error getting installationId.", e);
            return null;
        }
    }

    private String[] getProguardUUIDs() {
        BufferedInputStream bufferedInputStream;
        String property;
        try {
            bufferedInputStream = new BufferedInputStream(this.context.getAssets().open("sentry-debug-meta.properties"));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                property = properties.getProperty("io.sentry.ProguardUuids");
            } finally {
            }
        } catch (FileNotFoundException unused) {
            this.logger.log(SentryLevel.INFO, "sentry-debug-meta.properties file was not found.", new Object[0]);
        } catch (IOException e) {
            this.logger.log(SentryLevel.ERROR, "Error getting Proguard UUIDs.", e);
        } catch (RuntimeException e2) {
            this.logger.log(SentryLevel.ERROR, "sentry-debug-meta.properties file is malformed.", e2);
        }
        if (property != null && !property.isEmpty()) {
            String[] split = property.split("\\|", -1);
            for (String str : split) {
                this.logger.log(SentryLevel.DEBUG, "Proguard UUID found: %s", str);
            }
            $closeResource(null, bufferedInputStream);
            return split;
        }
        this.logger.log(SentryLevel.INFO, "io.sentry.ProguardUuids property was not found or it is invalid.", new Object[0]);
        $closeResource(null, bufferedInputStream);
        return null;
    }

    private Map<String, String> getSideLoadedInfo() {
        String str;
        try {
            PackageInfo packageInfo = ContextUtils.getPackageInfo(this.context, this.logger);
            PackageManager packageManager = this.context.getPackageManager();
            if (packageInfo != null && packageManager != null) {
                str = packageInfo.packageName;
                try {
                    String installerPackageName = packageManager.getInstallerPackageName(str);
                    HashMap hashMap = new HashMap();
                    if (installerPackageName != null) {
                        hashMap.put("isSideLoaded", "false");
                        hashMap.put("installerStore", installerPackageName);
                    } else {
                        hashMap.put("isSideLoaded", "true");
                    }
                    return hashMap;
                } catch (IllegalArgumentException unused) {
                    this.logger.log(SentryLevel.DEBUG, "%s package isn't installed.", str);
                    return null;
                }
            }
        } catch (IllegalArgumentException unused2) {
            str = null;
        }
        return null;
    }

    private void setSideLoadedInfo(final SentryBaseEvent event) {
        try {
            Object obj = this.contextData.get().get(SIDE_LOADED);
            if (obj instanceof Map) {
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    event.setTag((String) entry.getKey(), (String) entry.getValue());
                }
            }
        } catch (Exception e) {
            this.logger.log(SentryLevel.ERROR, "Error getting side loaded info.", e);
        }
    }

    @Override // io.sentry.EventProcessor
    public SentryTransaction process(final SentryTransaction transaction, final Object hint) {
        boolean shouldApplyScopeData = shouldApplyScopeData(transaction, hint);
        if (shouldApplyScopeData) {
            processNonCachedEvent(transaction);
        }
        setCommons(transaction, false, shouldApplyScopeData);
        return transaction;
    }
}
