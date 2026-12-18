package com.dynatrace.android.agent.metrics;

import android.app.ActivityManager;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.view.Display;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.dynatrace.agent.di.CoreComponent;
import com.dynatrace.agent.metrics.AppVersion;
import com.dynatrace.agent.util.RootDetector;
import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.TimeLineProvider;
import com.dynatrace.android.agent.util.SdkVersionProviderImpl;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.lifecycle.activitytracking.ActivityScreenMetricsCollector;
import com.dynatrace.android.lifecycle.activitytracking.metrics.ScreenMetrics;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Locale;

/* loaded from: classes.dex */
public class AndroidMetrics {
    private static final String LOGTAG = Global.LOG_PREFIX + "AndroidMetrics";
    private static volatile AndroidMetrics theInstance = null;
    private AppVersion appVersion;
    private final AppVersionTracker appVersionTracker;
    private final BatteryTracker batteryTracker;
    private final Context context;
    public String cpuInformation;
    private String currentActivityName;
    public String deviceCarrier;
    public Integer deviceMemoryFree;
    public Integer deviceMemorySize;
    public boolean deviceRooted;
    public String manufacturer;
    public String modelId;
    public String operatingSystem;
    public String osVersion;
    TimeLineProvider timeLineProvider;
    public String userLang;
    public volatile ConnectionType connectionType = ConnectionType.OFFLINE;
    public String networkProtocol = null;
    public int deviceOrientation = 0;
    public int batteryLevel = Integer.MIN_VALUE;
    public Location mockDeviceLocation = null;
    ScreenMetrics screenMetrics = null;
    private long commonMetricsTimestamp = 0;

    public AndroidMetrics(Context context) {
        this.context = context;
        if (context == null) {
            this.appVersionTracker = null;
            this.batteryTracker = null;
        } else {
            this.appVersionTracker = new AppVersionTracker(context, new SdkVersionProviderImpl());
            this.batteryTracker = BatteryTracker.generateBatteryTracker(context);
        }
        this.timeLineProvider = TimeLineProvider.GLOBAL_TIME_LINE_PROVIDER;
    }

    public static AndroidMetrics getInstance() {
        if (theInstance == null) {
            synchronized (AndroidMetrics.class) {
                try {
                    if (theInstance == null) {
                        theInstance = new AndroidMetrics(AdkSettings.getInstance().getContext());
                        theInstance.init();
                    }
                } finally {
                }
            }
        }
        return theInstance;
    }

    public static String formatUserLanguage(Locale locale) {
        String language = locale.getLanguage();
        if (locale.getCountry().length() <= 0) {
            return language;
        }
        return language + "_" + locale.getCountry();
    }

    private void init() {
        this.manufacturer = Build.MANUFACTURER;
        Context context = this.context;
        this.deviceRooted = context != null && RootDetector.INSTANCE.isDeviceRooted(context);
        this.osVersion = Build.VERSION.RELEASE;
        this.operatingSystem = "Android " + this.osVersion;
        this.cpuInformation = Utility.getCPUInfo();
        this.modelId = Build.MODEL;
        this.userLang = formatUserLanguage(Locale.getDefault());
        updateVerboseMetrics();
        updateBasicMetrics();
        updateCommonMetrics();
        ScreenMetrics initialScreenMetrics = getInitialScreenMetrics();
        this.screenMetrics = initialScreenMetrics;
        setInitialScreenMetricsIn3rdGen(initialScreenMetrics);
    }

    private void setInitialScreenMetricsIn3rdGen(ScreenMetrics screenMetrics) {
        CoreComponent holder = CoreComponent.Holder.getInstance();
        if (holder != null) {
            holder.getMetricsRepository().updateScreenMetrics(screenMetrics);
        }
    }

    ScreenMetrics getInitialScreenMetrics() {
        Context context = this.context;
        if (context == null) {
            return null;
        }
        Display display = ((DisplayManager) context.getSystemService("display")).getDisplay(0);
        if (display == null) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, "Could not find a default Display");
            }
            return null;
        }
        return ActivityScreenMetricsCollector.calculateMetrics(display, this.deviceOrientation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
    
        if (com.dynatrace.android.agent.Global.DEBUG == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0058, code lost:
    
        com.dynatrace.android.agent.util.Utility.zlogD(com.dynatrace.android.agent.metrics.AndroidMetrics.LOGTAG, "Could not close input stream", r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0096, code lost:
    
        if (com.dynatrace.android.agent.Global.DEBUG == false) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void updateVerboseMetrics() {
        BufferedReader bufferedReader;
        IOException e;
        FileReader fileReader;
        Long valueOf = Global.DEBUG ? Long.valueOf(this.timeLineProvider.now()) : 0L;
        if (this.deviceMemorySize == null) {
            FileReader fileReader2 = null;
            int i = 0;
            try {
                fileReader = new FileReader("/proc/meminfo");
                try {
                    bufferedReader = new BufferedReader(fileReader, 8192);
                    try {
                        try {
                            i = Integer.parseInt(bufferedReader.readLine().split("\\s+")[1]);
                            bufferedReader.close();
                            fileReader.close();
                            try {
                                fileReader.close();
                            } catch (IOException e2) {
                                if (Global.DEBUG) {
                                    Utility.zlogD(LOGTAG, "Could not close input stream", e2);
                                }
                            }
                            try {
                                bufferedReader.close();
                            } catch (IOException e3) {
                                e = e3;
                            }
                        } catch (IOException e4) {
                            e = e4;
                            if (Global.DEBUG) {
                                Utility.zlogD(LOGTAG, "Unable to measure total memory", e);
                            }
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                } catch (IOException e5) {
                                    if (Global.DEBUG) {
                                        Utility.zlogD(LOGTAG, "Could not close input stream", e5);
                                    }
                                }
                            }
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e6) {
                                    e = e6;
                                }
                            }
                            this.deviceMemorySize = Integer.valueOf(i / 1024);
                            if (Global.DEBUG) {
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileReader2 = fileReader;
                        if (fileReader2 != null) {
                            try {
                                fileReader2.close();
                            } catch (IOException e7) {
                                if (Global.DEBUG) {
                                    Utility.zlogD(LOGTAG, "Could not close input stream", e7);
                                }
                            }
                        }
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e8) {
                                if (Global.DEBUG) {
                                    Utility.zlogD(LOGTAG, "Could not close input stream", e8);
                                }
                            }
                        }
                        throw th;
                    }
                } catch (IOException e9) {
                    bufferedReader = null;
                    e = e9;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = null;
                    fileReader2 = fileReader;
                    if (fileReader2 != null) {
                    }
                    if (bufferedReader != null) {
                    }
                    throw th;
                }
            } catch (IOException e10) {
                bufferedReader = null;
                e = e10;
                fileReader = null;
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
                if (fileReader2 != null) {
                }
                if (bufferedReader != null) {
                }
                throw th;
            }
            this.deviceMemorySize = Integer.valueOf(i / 1024);
        }
        if (Global.DEBUG) {
            return;
        }
        Utility.zlogD(LOGTAG, String.format("Verbose metrics updated in %s ms", Long.valueOf(this.timeLineProvider.now() - valueOf.longValue())));
    }

    public void updateBasicMetrics() {
        Long l = 0L;
        if (Global.DEBUG) {
            l = Long.valueOf(this.timeLineProvider.now());
        }
        updateCarrier();
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("Basic metrics updated in %s ms", Long.valueOf(this.timeLineProvider.now() - l.longValue())));
        }
    }

    public long getCommonMetricsAge() {
        return this.timeLineProvider.now() - this.commonMetricsTimestamp;
    }

    public void updateCommonMetrics() {
        Long l = 0L;
        if (Global.DEBUG) {
            l = Long.valueOf(this.timeLineProvider.now());
        }
        updateConnInfo();
        updateDeviceOrientation();
        updateBatteryStrength();
        updateMemoryInfo();
        AppVersionTracker appVersionTracker = this.appVersionTracker;
        if (appVersionTracker != null) {
            AppVersion determineAppVersion = appVersionTracker.determineAppVersion();
            if (determineAppVersion.getVersionCode() < 1 || determineAppVersion.getVersionName() == null) {
                this.appVersion = null;
            } else {
                this.appVersion = determineAppVersion;
            }
        }
        long now = this.timeLineProvider.now();
        this.commonMetricsTimestamp = now;
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("Common metrics updated in %s ms", Long.valueOf(now - l.longValue())));
        }
    }

    private void updateDeviceOrientation() {
        Context context = this.context;
        if (context != null) {
            this.deviceOrientation = context.getResources().getConfiguration().orientation;
        }
    }

    private void updateCarrier() {
        Context context = this.context;
        if (context == null) {
            return;
        }
        this.deviceCarrier = null;
        try {
            String networkOperatorName = ((TelephonyManager) context.getSystemService("phone")).getNetworkOperatorName();
            if (networkOperatorName != null) {
                this.deviceCarrier = Utility.truncateString(networkOperatorName, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
            }
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogW(LOGTAG, e.toString());
            }
        }
    }

    private void updateConnInfo() {
        NetworkInfo networkInfo = getNetworkInfo();
        this.connectionType = getConnType(networkInfo);
        int i = AnonymousClass1.$SwitchMap$com$dynatrace$android$agent$metrics$ConnectionType[this.connectionType.ordinal()];
        if (i == 1) {
            this.networkProtocol = "802.11x";
            return;
        }
        if (i == 2) {
            this.networkProtocol = getMobileNetworkProtocol(networkInfo);
        } else if (i == 3) {
            this.networkProtocol = "Ethernet";
        } else {
            this.networkProtocol = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.dynatrace.android.agent.metrics.AndroidMetrics$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dynatrace$android$agent$metrics$ConnectionType;

        static {
            int[] iArr = new int[ConnectionType.values().length];
            $SwitchMap$com$dynatrace$android$agent$metrics$ConnectionType = iArr;
            try {
                iArr[ConnectionType.WIFI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dynatrace$android$agent$metrics$ConnectionType[ConnectionType.MOBILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dynatrace$android$agent$metrics$ConnectionType[ConnectionType.LAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private String getMobileNetworkProtocol(NetworkInfo networkInfo) {
        switch (networkInfo.getSubtype()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return "2G";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                return "3G";
            case 13:
            case 18:
            case 19:
                return "4G";
            case 20:
                return "5G";
            default:
                return networkInfo.getSubtypeName();
        }
    }

    private void updateBatteryStrength() {
        BatteryTracker batteryTracker = this.batteryTracker;
        if (batteryTracker != null) {
            this.batteryLevel = batteryTracker.captureBatteryLevel();
        }
    }

    private void updateMemoryInfo() {
        ActivityManager activityMgr = getActivityMgr();
        if (activityMgr == null) {
            this.deviceMemoryFree = null;
            return;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityMgr.getMemoryInfo(memoryInfo);
        this.deviceMemoryFree = Integer.valueOf((int) (memoryInfo.availMem / 1048576));
    }

    private ActivityManager getActivityMgr() {
        try {
            return (ActivityManager) this.context.getSystemService("activity");
        } catch (Exception e) {
            if (!Global.DEBUG) {
                return null;
            }
            Utility.zlogW(LOGTAG, e.toString());
            return null;
        }
    }

    private NetworkInfo getNetworkInfo() {
        Context context = this.context;
        if (context == null) {
            return null;
        }
        try {
            return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception e) {
            if (!Global.DEBUG) {
                return null;
            }
            Utility.zlogW(LOGTAG, e.toString());
            return null;
        }
    }

    public boolean isNetworkAvailable() {
        NetworkInfo networkInfo = getNetworkInfo();
        boolean z = networkInfo != null && (networkInfo.isAvailable() || networkInfo.isConnected());
        if (!z && Global.DEBUG) {
            Utility.zlogI(LOGTAG, "Network connection is not available");
        }
        return z;
    }

    public ConnectionType getConnType() {
        return getConnType(getNetworkInfo());
    }

    public ConnectionType getConnType(NetworkInfo networkInfo) {
        if (networkInfo == null || !networkInfo.isAvailable() || !networkInfo.isConnected()) {
            return ConnectionType.OFFLINE;
        }
        switch (networkInfo.getType()) {
            case 0:
            case 2:
            case 3:
            case 4:
            case 5:
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
                return ConnectionType.MOBILE;
            case 1:
            case 13:
                return ConnectionType.WIFI;
            case 6:
            case 7:
            case 8:
            default:
                return ConnectionType.OTHER;
            case 9:
                return ConnectionType.LAN;
        }
    }

    public String getCurrentActivityName() {
        return this.currentActivityName;
    }

    public void setCurrentActivityName(String str) {
        this.currentActivityName = str;
    }

    public ScreenMetrics getScreenMetrics() {
        return this.screenMetrics;
    }

    public void updateScreenMetrics(ScreenMetrics screenMetrics) {
        if (!screenMetricsAreValid(screenMetrics)) {
            if (Global.DEBUG) {
                Utility.zlogW(LOGTAG, "Rejecting invalid screen metrics: " + screenMetrics);
            }
            this.screenMetrics = null;
        } else {
            this.screenMetrics = screenMetrics;
        }
        updateDeviceOrientation();
    }

    boolean screenMetricsAreValid(ScreenMetrics screenMetrics) {
        return screenMetrics != null && screenMetrics.getScreenHeight() > 0 && screenMetrics.getScreenWidth() > 0 && screenMetrics.getScreenDensityDpi() > 0 && screenMetrics.getScreenDensityFactor() != Float.POSITIVE_INFINITY && screenMetrics.getScreenDensityFactor() > 0.0f;
    }

    public AppVersion getAppVersion() {
        return this.appVersion;
    }

    public void setAppVersion(AppVersion appVersion) {
        this.appVersion = appVersion;
    }

    public void setGpsLocation(Location location) {
        this.mockDeviceLocation = location;
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, "GPS/Network getLastKnownLocation mockDeviceLocation:" + this.mockDeviceLocation);
        }
    }
}
