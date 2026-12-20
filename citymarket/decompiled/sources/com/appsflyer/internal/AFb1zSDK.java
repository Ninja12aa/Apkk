package com.appsflyer.internal;

import android.app.Activity;
import android.app.Application;
import android.app.UiModeManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import com.appsflyer.AFInAppEventParameterName;
import com.appsflyer.AFInAppEventType;
import com.appsflyer.AFKeystoreWrapper;
import com.appsflyer.AFLogger;
import com.appsflyer.AFVersionDeclaration;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.AppsFlyerInAppPurchaseValidatorListener;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.PurchaseHandler;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.attribution.RequestError;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import com.appsflyer.internal.AFa1kSDK;
import com.appsflyer.internal.AFa1lSDK;
import com.appsflyer.internal.AFa1vSDK;
import com.appsflyer.internal.AFb1xSDK;
import com.appsflyer.internal.AFb1zSDK;
import com.appsflyer.internal.AFc1gSDK.AnonymousClass1;
import com.appsflyer.internal.AFd1oSDK;
import com.appsflyer.internal.AFe1dSDK;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.google.maps.android.BuildConfig;
import com.medallia.digital.mobilesdk.j3;
import com.medallia.digital.mobilesdk.o2;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.HttpURLConnection;
import java.net.NetworkInterface;
import java.net.URI;
import java.security.KeyStoreException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
public final class AFb1zSDK extends AppsFlyerLib {
    public static volatile AppsFlyerConversionListener AFInAppEventParameterName = null;
    static final String AFInAppEventType;
    public static final String AFKeystoreWrapper;
    private static String AFLogger = null;
    private static String AFLogger$LogLevel = null;
    private static String AFVersionDeclaration = null;
    private static int AppsFlyerConversionListener = 1;
    private static char AppsFlyerInAppPurchaseValidatorListener;
    private static String afDebugLog;
    private static AFb1zSDK afErrorLogForExcManagerOnly;
    private static final String afInfoLog;
    private static String afWarnLog;
    private static String getLevel;
    private static int onResponseError;
    private static char[] onValidateInApp;
    static AppsFlyerInAppPurchaseValidatorListener valueOf;
    public static final String values;
    public AFa1dSDK afErrorLog;
    String afRDLog;
    private String init;
    private SharedPreferences onAppOpenAttribution;
    private Map<Long, String> onAppOpenAttributionNative;
    private String onAttributionFailure;
    private boolean onAttributionFailureNative;
    private Map<String, Object> onConversionDataFail;
    private boolean onConversionDataSuccess;
    private Application onDeepLinkingNative;
    private AFb1dSDK onResponse;
    private final AFc1zSDK onValidateInAppFailure;
    private long AppsFlyer2dXConversionCallback = -1;
    private long onInstallConversionFailureNative = -1;
    private long onInstallConversionDataLoadedNative = TimeUnit.SECONDS.toMillis(5);
    private final AFb1uSDK onResponseErrorNative = new AFb1uSDK();
    private boolean onResponseNative = false;
    private boolean onDeepLinking = false;

    /* renamed from: com.appsflyer.internal.AFb1zSDK$1, reason: invalid class name */
    final class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void valueOf() {
            try {
                AFe1pSDK aFe1pSDK = new AFe1pSDK();
                Application AFKeystoreWrapper = AFb1zSDK.AFKeystoreWrapper(AFb1zSDK.this);
                if (AFKeystoreWrapper != null) {
                    aFe1pSDK.valueOf = (Application) AFKeystoreWrapper.getApplicationContext();
                }
                AFb1zSDK aFb1zSDK = AFb1zSDK.this;
                if (AFb1zSDK.valueOf(aFb1zSDK, aFe1pSDK, AFb1zSDK.AFKeystoreWrapper(AFb1zSDK.AFKeystoreWrapper(aFb1zSDK)))) {
                    AFb1zSDK.AFKeystoreWrapper(AFb1zSDK.this, aFe1pSDK);
                }
            } catch (Throwable th) {
                AFLogger.afErrorLog(th.getMessage(), th);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            AFb1zSDK.AFInAppEventParameterName(AFb1zSDK.values(AFb1zSDK.this).AFInAppEventParameterName(), new Runnable() { // from class: com.appsflyer.internal.f
                @Override // java.lang.Runnable
                public final void run() {
                    AFb1zSDK.AnonymousClass1.this.valueOf();
                }
            }, TimeUnit.MILLISECONDS);
        }
    }

    /* renamed from: com.appsflyer.internal.AFb1zSDK$10, reason: invalid class name */
    static /* synthetic */ class AnonymousClass10 {
        static final /* synthetic */ int[] values;

        static {
            int[] iArr = new int[AppsFlyerProperties.EmailsCryptType.values().length];
            values = iArr;
            try {
                iArr[AppsFlyerProperties.EmailsCryptType.SHA256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                values[AppsFlyerProperties.EmailsCryptType.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    class AFa1wSDK implements Runnable {
        private final AFa1qSDK valueOf;

        private AFa1wSDK(AFa1qSDK aFa1qSDK) {
            this.valueOf = aFa1qSDK;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AFd1rSDK aFd1rSDK;
            if (this.valueOf.values()) {
                AFd1pSDK aFd1pSDK = new AFd1pSDK(this.valueOf, AFb1zSDK.this.valueOf());
                aFd1pSDK.afWarnLog = AFb1zSDK.AFInAppEventType(AFb1zSDK.this);
                aFd1rSDK = aFd1pSDK;
            } else {
                aFd1rSDK = new AFd1rSDK(this.valueOf, AFb1zSDK.this.valueOf());
            }
            AFc1gSDK afDebugLog = AFb1zSDK.this.valueOf().afDebugLog();
            afDebugLog.valueOf.execute(afDebugLog.new AnonymousClass1(aFd1rSDK));
        }

        /* synthetic */ AFa1wSDK(AFb1zSDK aFb1zSDK, AFa1qSDK aFa1qSDK, byte b10) {
            this(aFa1qSDK);
        }
    }

    class AFa1ySDK implements AFc1hSDK {
        private AFa1ySDK() {
        }

        private static boolean AFKeystoreWrapper() {
            return AFb1zSDK.AFInAppEventParameterName != null;
        }

        @Override // com.appsflyer.internal.AFc1hSDK
        public final void AFInAppEventParameterName(AFc1eSDK<?> aFc1eSDK) {
        }

        @Override // com.appsflyer.internal.AFc1hSDK
        public final void AFInAppEventType(AFc1eSDK<?> aFc1eSDK, AFc1lSDK aFc1lSDK) {
            JSONObject AFInAppEventParameterName;
            AFb1rSDK AFInAppEventType;
            if (!(aFc1eSDK instanceof AFd1rSDK)) {
                if (!(aFc1eSDK instanceof AFd1cSDK) || aFc1lSDK == AFc1lSDK.SUCCESS) {
                    return;
                }
                AFd1aSDK aFd1aSDK = new AFd1aSDK(AFb1zSDK.values(AFb1zSDK.this));
                AFc1gSDK afDebugLog = AFb1zSDK.values(AFb1zSDK.this).afDebugLog();
                afDebugLog.valueOf.execute(afDebugLog.new AnonymousClass1(aFd1aSDK));
                return;
            }
            AFd1rSDK aFd1rSDK = (AFd1rSDK) aFc1eSDK;
            boolean z10 = aFc1eSDK instanceof AFd1pSDK;
            if (z10 && AFKeystoreWrapper()) {
                AFd1pSDK aFd1pSDK = (AFd1pSDK) aFc1eSDK;
                if (aFd1pSDK.AFKeystoreWrapper == AFc1lSDK.SUCCESS || aFd1pSDK.valueOf == 1) {
                    Context context = AFb1zSDK.values(AFb1zSDK.this).AFInAppEventType.valueOf;
                    if (context == null) {
                        throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
                    }
                    AFd1cSDK aFd1cSDK = new AFd1cSDK(aFd1pSDK, new AFb1bSDK(AFb1zSDK.AFKeystoreWrapper(context)));
                    AFc1gSDK afDebugLog2 = AFb1zSDK.values(AFb1zSDK.this).afDebugLog();
                    afDebugLog2.valueOf.execute(afDebugLog2.new AnonymousClass1(aFd1cSDK));
                }
            }
            if (aFc1lSDK == AFc1lSDK.SUCCESS) {
                AFb1zSDK aFb1zSDK = AFb1zSDK.this;
                aFb1zSDK.AFInAppEventParameterName(AFb1zSDK.AFKeystoreWrapper(aFb1zSDK)).values("sentSuccessfully", "true");
                if (!(aFc1eSDK instanceof AFd1lSDK) && (AFInAppEventType = new AFd1dSDK(AFb1zSDK.AFKeystoreWrapper(AFb1zSDK.this)).AFInAppEventType()) != null && AFInAppEventType.AFKeystoreWrapper()) {
                    String str = AFInAppEventType.values;
                    AFLogger.afDebugLog("Resending Uninstall token to AF servers: ".concat(String.valueOf(str)));
                    AFd1dSDK.values(str);
                }
                ResponseNetwork responseNetwork = ((AFd1vSDK) aFd1rSDK).AFLogger;
                if (responseNetwork != null && (AFInAppEventParameterName = AFb1oSDK.AFInAppEventParameterName((String) responseNetwork.getBody())) != null) {
                    AFb1zSDK.AFKeystoreWrapper(AFb1zSDK.this, AFInAppEventParameterName.optBoolean("send_background", false));
                }
                if (z10) {
                    AFb1zSDK.AFInAppEventParameterName(AFb1zSDK.this, System.currentTimeMillis());
                }
            }
        }

        @Override // com.appsflyer.internal.AFc1hSDK
        public final void values(AFc1eSDK<?> aFc1eSDK) {
            if (aFc1eSDK instanceof AFd1pSDK) {
                AFb1zSDK.this.valueOf().AFLogger().values(((AFd1rSDK) aFc1eSDK).afDebugLog.afInfoLog);
            }
        }

        /* synthetic */ AFa1ySDK(AFb1zSDK aFb1zSDK, byte b10) {
            this();
        }
    }

    class AFa1zSDK implements Runnable {
        private final AFa1qSDK AFInAppEventType;

        private AFa1zSDK(AFa1qSDK aFa1qSDK) {
            this.AFInAppEventType = aFa1qSDK;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AFb1zSDK.AFKeystoreWrapper(AFb1zSDK.this, this.AFInAppEventType);
        }

        /* synthetic */ AFa1zSDK(AFb1zSDK aFb1zSDK, AFa1qSDK aFa1qSDK, byte b10) {
            this(aFa1qSDK);
        }
    }

    static {
        values();
        AFInAppEventType = "225";
        Object[] objArr = new Object[1];
        AFKeystoreWrapper((byte) (7 - TextUtils.indexOf("", PolyshapeWriter.KEY_POINT)), "㖼", 1 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), objArr);
        String substring = "6.9.4".substring(0, "6.9.4".lastIndexOf(((String) objArr[0]).intern()));
        values = substring;
        afDebugLog = "https://%sstats.%s/stats";
        StringBuilder sb2 = new StringBuilder();
        sb2.append(substring);
        sb2.append("/androidevent?buildnumber=6.9.4&app_id=");
        AFKeystoreWrapper = sb2.toString();
        AFLogger = "https://%sadrevenue.%s/api/v2/generic/v6.9.4/android?app_id=";
        StringBuilder sb3 = new StringBuilder();
        sb3.append(substring);
        sb3.append("/androidevent?app_id=");
        String obj = sb3.toString();
        afInfoLog = obj;
        StringBuilder sb4 = new StringBuilder("https://%sconversions.%s/api/v");
        sb4.append(obj);
        AFLogger$LogLevel = sb4.toString();
        StringBuilder sb5 = new StringBuilder("https://%slaunches.%s/api/v");
        sb5.append(obj);
        AFVersionDeclaration = sb5.toString();
        StringBuilder sb6 = new StringBuilder("https://%sinapps.%s/api/v");
        sb6.append(obj);
        getLevel = sb6.toString();
        StringBuilder sb7 = new StringBuilder("https://%sattr.%s/api/v");
        sb7.append(obj);
        afWarnLog = sb7.toString();
        valueOf = null;
        AFInAppEventParameterName = null;
        afErrorLogForExcManagerOnly = new AFb1zSDK();
        int i10 = AppsFlyerConversionListener + 29;
        onResponseError = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 71 / 0;
        }
    }

    public AFb1zSDK() {
        Executors.newSingleThreadExecutor();
        AFVersionDeclaration.init();
        AFc1zSDK aFc1zSDK = new AFc1zSDK();
        this.onValidateInAppFailure = aFc1zSDK;
        AFc1gSDK afDebugLog2 = aFc1zSDK.afDebugLog();
        afDebugLog2.AFInAppEventType.add(new AFa1ySDK(this, (byte) 0));
    }

    private static int AFInAppEventParameterName(SharedPreferences sharedPreferences, String str, boolean z10) {
        int i10 = AppsFlyerConversionListener + 19;
        onResponseError = i10 % 128;
        int i11 = i10 % 2;
        int i12 = sharedPreferences.getInt(str, 0);
        if (z10) {
            int i13 = AppsFlyerConversionListener + 67;
            onResponseError = i13 % 128;
            i12 = i13 % 2 != 0 ? i12 + 111 : i12 + 1;
            sharedPreferences.edit().putInt(str, i12).apply();
        }
        if (AFb1nSDK.AFInAppEventType().afDebugLog()) {
            int i14 = AppsFlyerConversionListener + 49;
            onResponseError = i14 % 128;
            int i15 = i14 % 2;
            AFb1nSDK.AFInAppEventType().values(String.valueOf(i12));
        }
        int i16 = onResponseError + 95;
        AppsFlyerConversionListener = i16 % 128;
        if (i16 % 2 != 0) {
            return i12;
        }
        throw null;
    }

    private static int AFInAppEventType(SharedPreferences sharedPreferences, boolean z10) {
        int i10 = AppsFlyerConversionListener + 85;
        onResponseError = i10 % 128;
        if (i10 % 2 == 0) {
            return AFInAppEventParameterName(sharedPreferences, "appsFlyerInAppEventCount", z10);
        }
        AFInAppEventParameterName(sharedPreferences, "appsFlyerInAppEventCount", z10);
        throw null;
    }

    static /* synthetic */ Application AFKeystoreWrapper(AFb1zSDK aFb1zSDK) {
        int i10 = onResponseError;
        int i11 = i10 + 107;
        AppsFlyerConversionListener = i11 % 128;
        int i12 = i11 % 2;
        Application application = aFb1zSDK.onDeepLinkingNative;
        if (i12 == 0) {
            throw null;
        }
        int i13 = i10 + 53;
        AppsFlyerConversionListener = i13 % 128;
        int i14 = i13 % 2;
        return application;
    }

    private static String AFLogger() {
        String AFInAppEventParameterName2;
        int i10 = onResponseError + 63;
        AppsFlyerConversionListener = i10 % 128;
        if (i10 % 2 == 0) {
            AFInAppEventParameterName2 = AFInAppEventParameterName(AppsFlyerProperties.APP_ID);
            int i11 = 71 / 0;
        } else {
            AFInAppEventParameterName2 = AFInAppEventParameterName(AppsFlyerProperties.APP_ID);
        }
        int i12 = AppsFlyerConversionListener + 97;
        onResponseError = i12 % 128;
        if (i12 % 2 == 0) {
            return AFInAppEventParameterName2;
        }
        throw null;
    }

    private String AFLogger$LogLevel(Context context) {
        int i10 = AppsFlyerConversionListener + 89;
        onResponseError = i10 % 128;
        int i11 = i10 % 2;
        File afDebugLog2 = afDebugLog(AFInAppEventType("ro.appsflyer.preinstall.path"));
        if (AFKeystoreWrapper(afDebugLog2)) {
            int i12 = AppsFlyerConversionListener + 53;
            onResponseError = i12 % 128;
            int i13 = i12 % 2;
            afDebugLog2 = afDebugLog(values(context, "AF_PRE_INSTALL_PATH"));
        }
        if (!(!AFKeystoreWrapper(afDebugLog2))) {
            int i14 = onResponseError + 107;
            AppsFlyerConversionListener = i14 % 128;
            if (i14 % 2 == 0) {
                afDebugLog2 = afDebugLog("/data/local/tmp/pre_install.appsflyer");
                int i15 = 58 / 0;
            } else {
                afDebugLog2 = afDebugLog("/data/local/tmp/pre_install.appsflyer");
            }
        }
        if (AFKeystoreWrapper(afDebugLog2)) {
            int i16 = onResponseError + 51;
            AppsFlyerConversionListener = i16 % 128;
            int i17 = i16 % 2;
            afDebugLog2 = afDebugLog("/etc/pre_install.appsflyer");
        }
        if (AFKeystoreWrapper(afDebugLog2)) {
            return null;
        }
        return valueOf(afDebugLog2, context.getPackageName());
    }

    private String AFVersionDeclaration(Context context) {
        String str;
        SharedPreferences AFKeystoreWrapper2 = AFKeystoreWrapper(context);
        String AFInAppEventParameterName2 = AFInAppEventParameterName("preInstallName");
        if (AFInAppEventParameterName2 != null) {
            int i10 = onResponseError + 63;
            AppsFlyerConversionListener = i10 % 128;
            int i11 = i10 % 2;
            return AFInAppEventParameterName2;
        }
        if (AFKeystoreWrapper2.contains("preInstallName")) {
            str = AFKeystoreWrapper2.getString("preInstallName", null);
        } else {
            if (afInfoLog(context) && (AFInAppEventParameterName2 = AFLogger$LogLevel(context)) == null) {
                AFInAppEventParameterName2 = values(context, "AF_PRE_INSTALL_NAME");
            }
            if (AFInAppEventParameterName2 != null) {
                AFInAppEventParameterName(context).values("preInstallName", AFInAppEventParameterName2);
                int i12 = onResponseError + 33;
                AppsFlyerConversionListener = i12 % 128;
                int i13 = i12 % 2;
            }
            str = AFInAppEventParameterName2;
        }
        if (str != null) {
            values("preInstallName", str);
        }
        return str;
    }

    private static float AppsFlyer2dXConversionCallback(Context context) {
        float f10;
        int intExtra;
        int intExtra2;
        try {
            Intent registerReceiver = context.getApplicationContext().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            intExtra = registerReceiver.getIntExtra(FirebaseAnalytics.Param.LEVEL, -1);
            intExtra2 = registerReceiver.getIntExtra("scale", -1);
        } catch (Throwable th) {
            AFLogger.afErrorLog(th.getMessage(), th);
            f10 = 1.0f;
        }
        if (intExtra == -1) {
            return 50.0f;
        }
        int i10 = onResponseError + 111;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        if (intExtra2 == -1) {
            return 50.0f;
        }
        f10 = (intExtra / intExtra2) * 100.0f;
        int i12 = onResponseError + 51;
        AppsFlyerConversionListener = i12 % 128;
        int i13 = i12 % 2;
        return f10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
    
        if (r3.trim().length() > 0) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static File afDebugLog(String str) {
        int i10 = onResponseError;
        int i11 = i10 + 111;
        AppsFlyerConversionListener = i11 % 128;
        try {
        } catch (Throwable th) {
            AFLogger.afErrorLog(th.getMessage(), th);
        }
        if (i11 % 2 == 0) {
            throw null;
        }
        if (str != null) {
            int i12 = i10 + 15;
            AppsFlyerConversionListener = i12 % 128;
            if (i12 % 2 == 0) {
                int i13 = 0 / 0;
                if (str.trim().length() > 0) {
                }
            }
            return new File(str.trim());
        }
        return null;
    }

    private void afErrorLog(Context context) {
        String str;
        this.onConversionDataFail = new HashMap();
        final long currentTimeMillis = System.currentTimeMillis();
        final AFa1lSDK.AFa1wSDK aFa1wSDK = new AFa1lSDK.AFa1wSDK() { // from class: com.appsflyer.internal.AFb1zSDK.4
            @Override // com.appsflyer.internal.AFa1lSDK.AFa1wSDK
            public final void AFInAppEventType(String str2) {
                AFb1zSDK.AFInAppEventType(AFb1zSDK.this).put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, str2);
            }

            @Override // com.appsflyer.internal.AFa1lSDK.AFa1wSDK
            public final void AFKeystoreWrapper(String str2, String str3, String str4) {
                if (str2 != null) {
                    AFLogger.afInfoLog("Facebook Deferred AppLink data received: ".concat(str2));
                    AFb1zSDK.AFInAppEventType(AFb1zSDK.this).put("link", str2);
                    if (str3 != null) {
                        AFb1zSDK.AFInAppEventType(AFb1zSDK.this).put("target_url", str3);
                    }
                    if (str4 != null) {
                        HashMap hashMap = new HashMap();
                        HashMap hashMap2 = new HashMap();
                        hashMap2.put("promo_code", str4);
                        hashMap.put("deeplink_context", hashMap2);
                        AFb1zSDK.AFInAppEventType(AFb1zSDK.this).put("extras", hashMap);
                    }
                } else {
                    AFb1zSDK.AFInAppEventType(AFb1zSDK.this).put("link", "");
                }
                AFb1zSDK.AFInAppEventType(AFb1zSDK.this).put("ttr", String.valueOf(System.currentTimeMillis() - currentTimeMillis));
            }
        };
        try {
            Class.forName("com.facebook.FacebookSdk").getMethod("sdkInitialize", Context.class).invoke(null, context);
            final Class<?> cls = Class.forName("com.facebook.applinks.AppLinkData");
            Class<?> cls2 = Class.forName("com.facebook.applinks.AppLinkData$CompletionHandler");
            Method method = cls.getMethod("fetchDeferredAppLinkData", Context.class, String.class, cls2);
            Object newProxyInstance = Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, new InvocationHandler() { // from class: com.appsflyer.internal.AFa1lSDK.4
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method2, Object[] objArr) {
                    String str2;
                    String str3;
                    String str4;
                    Bundle bundle;
                    if (!method2.getName().equals("onDeferredAppLinkDataFetched")) {
                        AFa1wSDK aFa1wSDK2 = aFa1wSDK;
                        if (aFa1wSDK2 != null) {
                            aFa1wSDK2.AFInAppEventType("onDeferredAppLinkDataFetched invocation failed");
                        }
                        return null;
                    }
                    Object obj2 = objArr[0];
                    if (obj2 != null) {
                        Bundle bundle2 = (Bundle) Bundle.class.cast(cls.getMethod("getArgumentBundle", new Class[0]).invoke(cls.cast(obj2), new Object[0]));
                        if (bundle2 != null) {
                            str3 = bundle2.getString("com.facebook.platform.APPLINK_NATIVE_URL");
                            str4 = bundle2.getString("target_url");
                            Bundle bundle3 = bundle2.getBundle("extras");
                            str2 = (bundle3 == null || (bundle = bundle3.getBundle("deeplink_context")) == null) ? null : bundle.getString("promo_code");
                        } else {
                            str2 = null;
                            str3 = null;
                            str4 = null;
                        }
                        AFa1wSDK aFa1wSDK3 = aFa1wSDK;
                        if (aFa1wSDK3 != null) {
                            aFa1wSDK3.AFKeystoreWrapper(str3, str4, str2);
                        }
                    } else {
                        AFa1wSDK aFa1wSDK4 = aFa1wSDK;
                        if (aFa1wSDK4 != null) {
                            aFa1wSDK4.AFKeystoreWrapper(null, null, null);
                        }
                    }
                    return null;
                }
            });
            String string = context.getString(context.getResources().getIdentifier("facebook_app_id", "string", context.getPackageName()));
            if (!TextUtils.isEmpty(string)) {
                method.invoke(null, context, string, newProxyInstance);
                return;
            }
            int i10 = AppsFlyerConversionListener + 123;
            onResponseError = i10 % 128;
            if (i10 % 2 == 0) {
                aFa1wSDK.AFInAppEventType("Facebook app id not defined in resources");
            } else {
                aFa1wSDK.AFInAppEventType("Facebook app id not defined in resources");
                int i11 = 68 / 0;
            }
        } catch (ClassNotFoundException e10) {
            e = e10;
            str = "FB class missing error";
            AFLogger.afErrorLogForExcManagerOnly(str, e);
            aFa1wSDK.AFInAppEventType(e.toString());
        } catch (IllegalAccessException e11) {
            e = e11;
            str = "FB illegal access";
            AFLogger.afErrorLogForExcManagerOnly(str, e);
            aFa1wSDK.AFInAppEventType(e.toString());
        } catch (NoSuchMethodException e12) {
            e = e12;
            str = "FB method missing error";
            AFLogger.afErrorLogForExcManagerOnly(str, e);
            aFa1wSDK.AFInAppEventType(e.toString());
        } catch (InvocationTargetException e13) {
            e = e13;
            str = "FB invocation error";
            AFLogger.afErrorLogForExcManagerOnly(str, e);
            aFa1wSDK.AFInAppEventType(e.toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0049, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004a, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
    
        r6 = r0.getString("INSTALL_STORE", null);
        r0 = com.appsflyer.internal.AFb1zSDK.AppsFlyerConversionListener + 95;
        com.appsflyer.internal.AFb1zSDK.onResponseError = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0059, code lost:
    
        if ((r0 % 2) != 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005b, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005c, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0028, code lost:
    
        if ((!r0.contains("INSTALL_STORE")) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x001b, code lost:
    
        if (r0.contains("INSTALL_STORE") != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x002e, code lost:
    
        if (afInfoLog(r6) == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0030, code lost:
    
        r0 = afWarnLog(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0036, code lost:
    
        AFInAppEventParameterName(r6).values("INSTALL_STORE", r0);
        r6 = com.appsflyer.internal.AFb1zSDK.onResponseError + 49;
        com.appsflyer.internal.AFb1zSDK.AppsFlyerConversionListener = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0047, code lost:
    
        if ((r6 % 2) == 0) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String afErrorLogForExcManagerOnly(Context context) {
        SharedPreferences AFKeystoreWrapper2;
        int i10 = onResponseError + 111;
        AppsFlyerConversionListener = i10 % 128;
        if (i10 % 2 == 0) {
            AFKeystoreWrapper2 = AFKeystoreWrapper(context);
            int i11 = 37 / 0;
        } else {
            AFKeystoreWrapper2 = AFKeystoreWrapper(context);
        }
    }

    private void afInfoLog() {
        int i10 = AppsFlyerConversionListener + 103;
        onResponseError = i10 % 128;
        if (i10 % 2 != 0) {
            AFd1wSDK.AFLogger();
            throw null;
        }
        if (!AFd1wSDK.AFLogger()) {
            AFb1aSDK valueOf2 = valueOf();
            AFc1gSDK afDebugLog2 = valueOf2.afDebugLog();
            afDebugLog2.valueOf.execute(afDebugLog2.new AnonymousClass1(new AFd1wSDK(valueOf2)));
            return;
        }
        int i11 = onResponseError + 3;
        AppsFlyerConversionListener = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 23 / 0;
        }
    }

    private boolean afRDLog() {
        int i10 = AppsFlyerConversionListener;
        int i11 = i10 + 95;
        onResponseError = i11 % 128;
        int i12 = i11 % 2;
        Map<String, Object> map = this.onConversionDataFail;
        if (map == null) {
            return false;
        }
        int i13 = i10 + 39;
        onResponseError = i13 % 128;
        if (i13 % 2 == 0) {
            return !map.isEmpty();
        }
        map.isEmpty();
        throw null;
    }

    private String afWarnLog(Context context) {
        int i10 = AppsFlyerConversionListener + 15;
        onResponseError = i10 % 128;
        if (i10 % 2 != 0) {
            AppsFlyerProperties.getInstance().getString("api_store_value");
            throw null;
        }
        String string = AppsFlyerProperties.getInstance().getString("api_store_value");
        if (string == null) {
            return values(context, "AF_STORE");
        }
        int i11 = AppsFlyerConversionListener + 19;
        onResponseError = i11 % 128;
        int i12 = i11 % 2;
        return string;
    }

    private long getLevel(Context context) {
        long j10 = AFKeystoreWrapper(context).getLong("AppsFlyerTimePassedSincePrevLaunch", 0L);
        long currentTimeMillis = System.currentTimeMillis();
        AFInAppEventParameterName(context).valueOf("AppsFlyerTimePassedSincePrevLaunch", currentTimeMillis);
        if (j10 <= 0) {
            return -1L;
        }
        int i10 = onResponseError + 113;
        int i11 = i10 % 128;
        AppsFlyerConversionListener = i11;
        int i12 = i10 % 2;
        int i13 = i11 + 101;
        onResponseError = i13 % 128;
        int i14 = i13 % 2;
        return (currentTimeMillis - j10) / 1000;
    }

    private static boolean onInstallConversionFailureNative(Context context) {
        if (context != null) {
            int i10 = AppsFlyerConversionListener + 101;
            onResponseError = i10 % 128;
            try {
                if (i10 % 2 == 0 ? Build.VERSION.SDK_INT < 23 : Build.VERSION.SDK_INT < 73) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
                    while (it.hasNext()) {
                        int i11 = onResponseError + 97;
                        AppsFlyerConversionListener = i11 % 128;
                        int i12 = i11 % 2;
                        NetworkInterface networkInterface = (NetworkInterface) it.next();
                        if (networkInterface.isUp()) {
                            arrayList.add(networkInterface.getName());
                        }
                    }
                    return arrayList.contains("tun0");
                }
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                Network[] allNetworks = connectivityManager.getAllNetworks();
                int length = allNetworks.length;
                int i13 = 0;
                while (i13 < length) {
                    int i14 = AppsFlyerConversionListener + 35;
                    onResponseError = i14 % 128;
                    int i15 = i14 % 2;
                    NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(allNetworks[i13]);
                    if (networkCapabilities.hasTransport(4) && !networkCapabilities.hasCapability(15)) {
                        return true;
                    }
                    i13++;
                    int i16 = onResponseError + 61;
                    AppsFlyerConversionListener = i16 % 128;
                    int i17 = i16 % 2;
                }
                int i18 = onResponseError + 15;
                AppsFlyerConversionListener = i18 % 128;
                if (i18 % 2 != 0) {
                    return false;
                }
                throw null;
            } catch (Exception e10) {
                AFLogger.afErrorLog("Failed collecting ivc data", e10);
            }
        }
        return false;
    }

    private static int valueOf(SharedPreferences sharedPreferences) {
        int i10 = onResponseError + 71;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        int AFInAppEventParameterName2 = AFInAppEventParameterName(sharedPreferences, "appsFlyerAdRevenueCount", true);
        int i12 = AppsFlyerConversionListener + 89;
        onResponseError = i12 % 128;
        if (i12 % 2 != 0) {
            int i13 = 88 / 0;
        }
        return AFInAppEventParameterName2;
    }

    static /* synthetic */ AFc1zSDK values(AFb1zSDK aFb1zSDK) {
        int i10 = AppsFlyerConversionListener;
        int i11 = i10 + 75;
        onResponseError = i11 % 128;
        int i12 = i11 % 2;
        AFc1zSDK aFc1zSDK = aFb1zSDK.onValidateInAppFailure;
        int i13 = i10 + 77;
        onResponseError = i13 % 128;
        int i14 = i13 % 2;
        return aFc1zSDK;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void addPushNotificationDeepLinkPath(String... strArr) {
        int i10 = AppsFlyerConversionListener + 99;
        onResponseError = i10 % 128;
        int i11 = i10 % 2;
        List<String> asList = Arrays.asList(strArr);
        if (i11 != 0) {
            AFa1sSDK.AFInAppEventType().afInfoLog.contains(asList);
            throw null;
        }
        List<List<String>> list = AFa1sSDK.AFInAppEventType().afInfoLog;
        if (!list.contains(asList)) {
            list.add(asList);
        }
        int i12 = AppsFlyerConversionListener + 75;
        onResponseError = i12 % 128;
        int i13 = i12 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void anonymizeUser(boolean z10) {
        int i10 = onResponseError + 111;
        AppsFlyerConversionListener = i10 % 128;
        if (i10 % 2 == 0) {
            AFb1nSDK AFInAppEventType2 = AFb1nSDK.AFInAppEventType();
            String[] strArr = new String[0];
            strArr[0] = String.valueOf(z10);
            AFInAppEventType2.values("anonymizeUser", strArr);
        } else {
            AFb1nSDK.AFInAppEventType().values("anonymizeUser", String.valueOf(z10));
        }
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, z10);
        int i11 = onResponseError + 65;
        AppsFlyerConversionListener = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void appendParametersToDeepLinkingURL(String str, Map<String, String> map) {
        int i10 = onResponseError + 53;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        AFa1sSDK AFInAppEventType2 = AFa1sSDK.AFInAppEventType();
        AFInAppEventType2.AFInAppEventParameterName = str;
        AFInAppEventType2.afRDLog = map;
        int i12 = onResponseError + 51;
        AppsFlyerConversionListener = i12 % 128;
        if (i12 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void enableFacebookDeferredApplinks(boolean z10) {
        int i10 = onResponseError + 63;
        int i11 = i10 % 128;
        AppsFlyerConversionListener = i11;
        int i12 = i10 % 2;
        this.onDeepLinking = z10;
        int i13 = i11 + 21;
        onResponseError = i13 % 128;
        int i14 = i13 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getAppsFlyerUID(Context context) {
        int i10 = onResponseError + 23;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        AFb1nSDK.AFInAppEventType().values("getAppsFlyerUID", new String[0]);
        if (context == null) {
            int i12 = onResponseError + 7;
            AppsFlyerConversionListener = i12 % 128;
            if (i12 % 2 != 0) {
                return null;
            }
            throw null;
        }
        AFc1zSDK aFc1zSDK = this.onValidateInAppFailure;
        if (context != null) {
            int i13 = onResponseError + 27;
            AppsFlyerConversionListener = i13 % 128;
            int i14 = i13 % 2;
            AFc1xSDK aFc1xSDK = aFc1zSDK.AFInAppEventType;
            if (i14 == 0) {
                int i15 = 11 / 0;
            }
            aFc1xSDK.valueOf = context.getApplicationContext();
        }
        return AFb1sSDK.AFInAppEventType((WeakReference<Context>) new WeakReference(this.onValidateInAppFailure.values().AFInAppEventParameterName.valueOf));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getAttributionId(Context context) {
        try {
            String valueOf2 = new AFa1aSDK(context, valueOf()).valueOf();
            int i10 = onResponseError + 65;
            AppsFlyerConversionListener = i10 % 128;
            int i11 = i10 % 2;
            return valueOf2;
        } catch (Throwable th) {
            AFLogger.afErrorLog("Could not collect facebook attribution id. ", th);
            return null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getHostName() {
        int i10 = AppsFlyerConversionListener + 111;
        onResponseError = i10 % 128;
        int i11 = i10 % 2;
        String AFInAppEventParameterName2 = AFInAppEventParameterName("custom_host");
        if (AFInAppEventParameterName2 == null) {
            return "appsflyer.com";
        }
        int i12 = AppsFlyerConversionListener + LocationRequest.PRIORITY_NO_POWER;
        onResponseError = i12 % 128;
        int i13 = i12 % 2;
        return AFInAppEventParameterName2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getHostPrefix() {
        int i10 = onResponseError + 41;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        String AFInAppEventParameterName2 = AFInAppEventParameterName("custom_host_prefix");
        if (AFInAppEventParameterName2 == null) {
            return "";
        }
        int i12 = AppsFlyerConversionListener + 77;
        onResponseError = i12 % 128;
        if (i12 % 2 == 0) {
            return AFInAppEventParameterName2;
        }
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getOutOfStore(Context context) {
        String string = AppsFlyerProperties.getInstance().getString("api_store_value");
        if (string != null) {
            int i10 = AppsFlyerConversionListener + 39;
            onResponseError = i10 % 128;
            if (i10 % 2 == 0) {
                return string;
            }
            throw null;
        }
        String values2 = values(context, "AF_STORE");
        if (values2 == null) {
            AFLogger.afInfoLog("No out-of-store value set");
            return null;
        }
        int i11 = AppsFlyerConversionListener + 95;
        onResponseError = i11 % 128;
        int i12 = i11 % 2;
        return values2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getSdkVersion() {
        AFb1aSDK valueOf2;
        int i10 = onResponseError + 89;
        AppsFlyerConversionListener = i10 % 128;
        if (i10 % 2 == 0) {
            valueOf2 = valueOf();
            valueOf2.getLevel().values("getSdkVersion", new String[0]);
        } else {
            valueOf2 = valueOf();
            valueOf2.getLevel().values("getSdkVersion", new String[0]);
        }
        valueOf2.values();
        String AFKeystoreWrapper2 = AFc1ySDK.AFKeystoreWrapper();
        int i11 = onResponseError + 81;
        AppsFlyerConversionListener = i11 % 128;
        if (i11 % 2 != 0) {
            return AFKeystoreWrapper2;
        }
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final AppsFlyerLib init(String str, AppsFlyerConversionListener appsFlyerConversionListener, Context context) {
        String str2;
        if (!this.onConversionDataSuccess) {
            this.onConversionDataSuccess = true;
            this.onValidateInAppFailure.AFLogger$LogLevel().AFInAppEventType = str;
            AFb1rSDK.values(str);
            if (context != null) {
                this.onDeepLinkingNative = (Application) context.getApplicationContext();
                AFc1xSDK aFc1xSDK = this.onValidateInAppFailure.AFInAppEventType;
                int i10 = onResponseError + 59;
                AppsFlyerConversionListener = i10 % 128;
                int i11 = i10 % 2;
                aFc1xSDK.valueOf = context.getApplicationContext();
                if (i11 == 0) {
                    int i12 = 10 / 0;
                }
                valueOf().AFLogger().AFInAppEventType = System.currentTimeMillis();
                valueOf().afRDLog().AFInAppEventParameterName((AFd1mSDK) null);
                AFe1aSDK AFVersionDeclaration2 = valueOf().AFVersionDeclaration();
                final AFe1fSDK aFe1fSDK = new AFe1fSDK(new AnonymousClass1());
                Runnable runnable = new Runnable() { // from class: com.appsflyer.internal.AFb1zSDK.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        SharedPreferences AFKeystoreWrapper2 = AFb1zSDK.AFKeystoreWrapper(AFb1zSDK.AFKeystoreWrapper(AFb1zSDK.this));
                        int AFInAppEventParameterName2 = AFb1zSDK.AFInAppEventParameterName(AFKeystoreWrapper2, false);
                        boolean z10 = AFKeystoreWrapper2.getBoolean(AppsFlyerProperties.NEW_REFERRER_SENT, false);
                        boolean z11 = aFe1fSDK.afErrorLog == AFe1dSDK.AFa1zSDK.NOT_STARTED;
                        if (AFInAppEventParameterName2 == 1) {
                            if (z11 || z10) {
                                AFb1zSDK aFb1zSDK = AFb1zSDK.this;
                                AFe1pSDK aFe1pSDK = new AFe1pSDK();
                                Application AFKeystoreWrapper3 = AFb1zSDK.AFKeystoreWrapper(AFb1zSDK.this);
                                if (AFKeystoreWrapper3 != null) {
                                    aFe1pSDK.valueOf = (Application) AFKeystoreWrapper3.getApplicationContext();
                                }
                                AFb1zSDK.AFKeystoreWrapper(aFb1zSDK, aFe1pSDK);
                            }
                        }
                    }
                };
                AFVersionDeclaration2.AFInAppEventType(aFe1fSDK);
                AFVersionDeclaration2.AFInAppEventType(new AFf1zSDK(runnable));
                AFVersionDeclaration2.AFInAppEventType(new AFe1cSDK(runnable, valueOf()));
                AFVersionDeclaration2.AFInAppEventType(new AFe1eSDK(runnable, valueOf()));
                Application application = this.onDeepLinkingNative;
                AFb1aSDK valueOf2 = valueOf();
                List<ResolveInfo> queryIntentContentProviders = application.getPackageManager().queryIntentContentProviders(new Intent("com.appsflyer.referrer.INSTALL_PROVIDER"), 0);
                if (queryIntentContentProviders != null && !queryIntentContentProviders.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<ResolveInfo> it = queryIntentContentProviders.iterator();
                    while (!(!it.hasNext())) {
                        ProviderInfo providerInfo = it.next().providerInfo;
                        if (providerInfo != null) {
                            arrayList.add(new AFe1bSDK(providerInfo, runnable, valueOf2));
                        } else {
                            AFLogger.afWarnLog("[Preinstall]: com.appsflyer.referrer.INSTALL_PROVIDER Action is set for non ContentProvider component");
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        AFVersionDeclaration2.AFInAppEventType.addAll(arrayList);
                        StringBuilder sb2 = new StringBuilder("[Preinstall]: Detected ");
                        sb2.append(arrayList.size());
                        sb2.append(" valid preinstall provider(s)");
                        AFLogger.afDebugLog(sb2.toString());
                        int i13 = onResponseError + 39;
                        AppsFlyerConversionListener = i13 % 128;
                        int i14 = i13 % 2;
                    }
                }
                for (AFe1dSDK aFe1dSDK : AFVersionDeclaration2.valueOf()) {
                    aFe1dSDK.AFInAppEventType(this.onDeepLinkingNative);
                }
                this.onValidateInAppFailure.AFLogger$LogLevel().valueOf();
                AFb1gSDK.AFKeystoreWrapper = this.onDeepLinkingNative;
            } else {
                AFLogger.afWarnLog("context is null, Google Install Referrer will be not initialized");
            }
            AFb1nSDK AFInAppEventType2 = AFb1nSDK.AFInAppEventType();
            String[] strArr = new String[2];
            strArr[0] = str;
            if (appsFlyerConversionListener == null) {
                int i15 = AppsFlyerConversionListener + 117;
                onResponseError = i15 % 128;
                int i16 = i15 % 2;
                str2 = BuildConfig.TRAVIS;
            } else {
                str2 = "conversionDataListener";
            }
            strArr[1] = str2;
            AFInAppEventType2.values("init", strArr);
            AFLogger.AFInAppEventType(String.format("Initializing AppsFlyer SDK: (v%s.%s)", "6.9.4", AFInAppEventType));
            AFInAppEventParameterName = appsFlyerConversionListener;
        }
        return this;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final boolean isPreInstalledApp(Context context) {
        int i10 = onResponseError + 115;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        try {
            if ((context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).flags & 1) != 0) {
                int i12 = onResponseError + 75;
                AppsFlyerConversionListener = i12 % 128;
                return i12 % 2 != 0;
            }
        } catch (PackageManager.NameNotFoundException e10) {
            AFLogger.afErrorLog("Could not check if app is pre installed", e10);
        }
        return false;
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final boolean isStopped() {
        int i10 = onResponseError + 15;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        boolean values2 = this.onValidateInAppFailure.AFLogger$LogLevel().values();
        int i12 = AppsFlyerConversionListener + 107;
        onResponseError = i12 % 128;
        if (i12 % 2 != 0) {
            int i13 = 86 / 0;
        }
        return values2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logEvent(Context context, String str, Map<String, Object> map) {
        int i10 = onResponseError + 111;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        logEvent(context, str, map, null);
        if (i11 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logLocation(Context context, double d10, double d11) {
        AFb1nSDK.AFInAppEventType().values("logLocation", String.valueOf(d10), String.valueOf(d11));
        HashMap hashMap = new HashMap();
        hashMap.put(AFInAppEventParameterName.LONGTITUDE, Double.toString(d11));
        hashMap.put(AFInAppEventParameterName.LATITUDE, Double.toString(d10));
        AFInAppEventType(context, AFInAppEventType.LOCATION_COORDINATES, hashMap);
        int i10 = onResponseError + 99;
        AppsFlyerConversionListener = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logSession(Context context) {
        int i10 = AppsFlyerConversionListener + 123;
        onResponseError = i10 % 128;
        if (i10 % 2 != 0) {
            AFb1nSDK.AFInAppEventType().values("logSession", new String[1]);
        } else {
            AFb1nSDK.AFInAppEventType().values("logSession", new String[0]);
        }
        AFb1nSDK.AFInAppEventType().afErrorLog();
        values(context, AFe1ySDK.logSession);
        AFInAppEventType(context, (String) null, (Map<String, Object>) null);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void onPause(Context context) {
        int i10 = AppsFlyerConversionListener + 57;
        onResponseError = i10 % 128;
        int i11 = i10 % 2;
        AFb1xSDK.AFa1vSDK aFa1vSDK = AFb1xSDK.AFKeystoreWrapper;
        if (aFa1vSDK != null) {
            aFa1vSDK.values(context);
        }
        int i12 = onResponseError + 21;
        AppsFlyerConversionListener = i12 % 128;
        if (i12 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void performOnAppAttribution(Context context, URI uri) {
        int i10 = onResponseError + 111;
        AppsFlyerConversionListener = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
        if (uri == null || uri.toString().isEmpty()) {
            StringBuilder sb2 = new StringBuilder("Link is \"");
            sb2.append(uri);
            sb2.append("\"");
            AFb1kSDK.AFKeystoreWrapper(sb2.toString(), DeepLinkResult.Error.NETWORK);
            return;
        }
        if (context != null) {
            AFa1sSDK.AFInAppEventType();
            AFa1sSDK.valueOf(context, new HashMap(), Uri.parse(uri.toString()));
            return;
        }
        StringBuilder sb3 = new StringBuilder("Context is \"");
        sb3.append(context);
        sb3.append("\"");
        AFb1kSDK.AFKeystoreWrapper(sb3.toString(), DeepLinkResult.Error.NETWORK);
        int i11 = AppsFlyerConversionListener + 11;
        onResponseError = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void performOnDeepLinking(final Intent intent, Context context) {
        if (intent == null) {
            AFb1kSDK.AFKeystoreWrapper("performOnDeepLinking was called with null intent", DeepLinkResult.Error.DEVELOPER_ERROR);
            return;
        }
        if (context == null) {
            AFb1kSDK.AFKeystoreWrapper("performOnDeepLinking was called with null context", DeepLinkResult.Error.DEVELOPER_ERROR);
            int i10 = AppsFlyerConversionListener + 15;
            onResponseError = i10 % 128;
            int i11 = i10 % 2;
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        AFc1zSDK aFc1zSDK = this.onValidateInAppFailure;
        if (applicationContext != null) {
            AFc1xSDK aFc1xSDK = aFc1zSDK.AFInAppEventType;
            if (applicationContext != null) {
                aFc1xSDK.valueOf = applicationContext.getApplicationContext();
                int i12 = AppsFlyerConversionListener + 27;
                onResponseError = i12 % 128;
                int i13 = i12 % 2;
            }
        }
        this.onValidateInAppFailure.AFKeystoreWrapper().execute(new Runnable() { // from class: com.appsflyer.internal.e
            @Override // java.lang.Runnable
            public final void run() {
                AFb1zSDK.this.AFInAppEventType(applicationContext, intent);
            }
        });
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void registerConversionListener(Context context, AppsFlyerConversionListener appsFlyerConversionListener) {
        int i10 = onResponseError + 81;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        AFb1nSDK.AFInAppEventType().values("registerConversionListener", new String[0]);
        valueOf(appsFlyerConversionListener);
        int i12 = onResponseError + 119;
        AppsFlyerConversionListener = i12 % 128;
        int i13 = i12 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void registerValidatorListener(Context context, AppsFlyerInAppPurchaseValidatorListener appsFlyerInAppPurchaseValidatorListener) {
        int i10 = AppsFlyerConversionListener + 53;
        onResponseError = i10 % 128;
        int i11 = i10 % 2;
        AFb1nSDK.AFInAppEventType().values("registerValidatorListener", new String[0]);
        AFLogger.afDebugLog("registerValidatorListener called");
        if (appsFlyerInAppPurchaseValidatorListener != null) {
            valueOf = appsFlyerInAppPurchaseValidatorListener;
            return;
        }
        int i12 = onResponseError + 95;
        AppsFlyerConversionListener = i12 % 128;
        int i13 = i12 % 2;
        AFLogger.afDebugLog("registerValidatorListener null listener");
        if (i13 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendAdRevenue(Context context, Map<String, Object> map) {
        int i10 = AppsFlyerConversionListener;
        int i11 = i10 + 113;
        onResponseError = i11 % 128;
        int i12 = i11 % 2;
        AFc1zSDK aFc1zSDK = this.onValidateInAppFailure;
        if (context != null) {
            AFc1xSDK aFc1xSDK = aFc1zSDK.AFInAppEventType;
            if (context != null) {
                int i13 = i10 + 81;
                onResponseError = i13 % 128;
                if (i13 % 2 != 0) {
                    aFc1xSDK.valueOf = context.getApplicationContext();
                    int i14 = 15 / 0;
                } else {
                    aFc1xSDK.valueOf = context.getApplicationContext();
                }
            }
        }
        AFe1uSDK aFe1uSDK = new AFe1uSDK();
        if (context != null) {
            int i15 = onResponseError + 1;
            AppsFlyerConversionListener = i15 % 128;
            int i16 = i15 % 2;
            aFe1uSDK.valueOf = (Application) context.getApplicationContext();
        }
        int valueOf2 = valueOf(AFKeystoreWrapper(context));
        aFe1uSDK.valueOf().put("ad_network", map);
        aFe1uSDK.valueOf().put("adrevenue_counter", Integer.valueOf(valueOf2));
        AFInAppEventParameterName(aFe1uSDK, context instanceof Activity ? (Activity) context : null);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendInAppPurchaseData(Context context, Map<String, Object> map, PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback) {
        int i10 = onResponseError + 13;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        AFc1zSDK aFc1zSDK = this.onValidateInAppFailure;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            int i12 = AppsFlyerConversionListener + 53;
            onResponseError = i12 % 128;
            int i13 = i12 % 2;
            AFc1xSDK aFc1xSDK = aFc1zSDK.AFInAppEventType;
            if (i13 != 0) {
                int i14 = 97 / 0;
            }
            aFc1xSDK.valueOf = applicationContext.getApplicationContext();
        }
        PurchaseHandler afErrorLog = valueOf().afErrorLog();
        if (afErrorLog.AFKeystoreWrapper(map, purchaseValidationCallback, "purchases")) {
            AFd1xSDK aFd1xSDK = new AFd1xSDK(map, purchaseValidationCallback, afErrorLog.values);
            AFc1gSDK aFc1gSDK = afErrorLog.AFInAppEventType;
            aFc1gSDK.valueOf.execute(aFc1gSDK.new AnonymousClass1(aFd1xSDK));
        }
        int i15 = onResponseError + 31;
        AppsFlyerConversionListener = i15 % 128;
        if (i15 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendPurchaseData(Context context, Map<String, Object> map, PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback) {
        AFc1zSDK aFc1zSDK = this.onValidateInAppFailure;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            int i10 = AppsFlyerConversionListener + 45;
            onResponseError = i10 % 128;
            if (i10 % 2 != 0) {
                AFc1xSDK aFc1xSDK = aFc1zSDK.AFInAppEventType;
                throw null;
            }
            aFc1zSDK.AFInAppEventType.valueOf = applicationContext.getApplicationContext();
            int i11 = AppsFlyerConversionListener + 111;
            onResponseError = i11 % 128;
            int i12 = i11 % 2;
        }
        PurchaseHandler afErrorLog = valueOf().afErrorLog();
        if (afErrorLog.AFKeystoreWrapper(map, purchaseValidationCallback, "subscriptions")) {
            AFd1ySDK aFd1ySDK = new AFd1ySDK(map, purchaseValidationCallback, afErrorLog.values);
            AFc1gSDK aFc1gSDK = afErrorLog.AFInAppEventType;
            aFc1gSDK.valueOf.execute(aFc1gSDK.new AnonymousClass1(aFd1ySDK));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x01a0  */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void sendPushNotificationData(Activity activity) {
        long j10;
        if (activity != null && activity.getIntent() != null) {
            AFb1nSDK AFInAppEventType2 = AFb1nSDK.AFInAppEventType();
            String localClassName = activity.getLocalClassName();
            StringBuilder sb2 = new StringBuilder("activity_intent_");
            sb2.append(activity.getIntent().toString());
            AFInAppEventType2.values("sendPushNotificationData", localClassName, sb2.toString());
        } else if (activity != null) {
            int i10 = onResponseError + 99;
            AppsFlyerConversionListener = i10 % 128;
            if (i10 % 2 == 0) {
                AFb1nSDK.AFInAppEventType().values("sendPushNotificationData", activity.getLocalClassName(), "activity_intent_null");
            } else {
                AFb1nSDK.AFInAppEventType().values("sendPushNotificationData", activity.getLocalClassName(), "activity_intent_null");
            }
        } else {
            AFb1nSDK.AFInAppEventType().values("sendPushNotificationData", "activity_null");
        }
        String AFInAppEventParameterName2 = AFInAppEventParameterName(activity);
        this.init = AFInAppEventParameterName2;
        if (AFInAppEventParameterName2 != null) {
            long currentTimeMillis = System.currentTimeMillis();
            if (this.onAppOpenAttributionNative == null) {
                AFLogger.afInfoLog("pushes: initializing pushes history..");
                this.onAppOpenAttributionNative = new ConcurrentHashMap();
                int i11 = AppsFlyerConversionListener + 79;
                onResponseError = i11 % 128;
                int i12 = i11 % 2;
                j10 = currentTimeMillis;
            } else {
                try {
                    long j11 = AppsFlyerProperties.getInstance().getLong("pushPayloadMaxAging", 1800000L);
                    j10 = currentTimeMillis;
                    for (Long l10 : this.onAppOpenAttributionNative.keySet()) {
                        try {
                            JSONObject jSONObject = new JSONObject(this.init);
                            JSONObject jSONObject2 = new JSONObject(this.onAppOpenAttributionNative.get(l10));
                            if (jSONObject.opt("pid").equals(jSONObject2.opt("pid")) && jSONObject.opt("c").equals(jSONObject2.opt("c"))) {
                                StringBuilder sb3 = new StringBuilder("PushNotificationMeasurement: A previous payload with same PID and campaign was already acknowledged! (old: ");
                                sb3.append(jSONObject2);
                                sb3.append(", new: ");
                                sb3.append(jSONObject);
                                sb3.append(")");
                                AFLogger.afInfoLog(sb3.toString());
                                this.init = null;
                                int i13 = AppsFlyerConversionListener + 39;
                                onResponseError = i13 % 128;
                                if (i13 % 2 != 0) {
                                    throw null;
                                }
                                return;
                            }
                            if (currentTimeMillis - l10.longValue() > j11) {
                                int i14 = AppsFlyerConversionListener + 101;
                                onResponseError = i14 % 128;
                                if (i14 % 2 != 0) {
                                    this.onAppOpenAttributionNative.remove(l10);
                                    int i15 = 18 / 0;
                                } else {
                                    this.onAppOpenAttributionNative.remove(l10);
                                }
                            }
                            if (l10.longValue() <= j10) {
                                int i16 = AppsFlyerConversionListener + 59;
                                onResponseError = i16 % 128;
                                if (i16 % 2 != 0) {
                                    l10.longValue();
                                    throw null;
                                }
                                j10 = l10.longValue();
                            }
                        } catch (Throwable th) {
                            th = th;
                            StringBuilder sb4 = new StringBuilder("Error while handling push notification measurement: ");
                            sb4.append(th.getClass().getSimpleName());
                            AFLogger.afErrorLog(sb4.toString(), th);
                            if (this.onAppOpenAttributionNative.size() == AppsFlyerProperties.getInstance().getInt("pushPayloadHistorySize", 2)) {
                            }
                            this.onAppOpenAttributionNative.put(Long.valueOf(currentTimeMillis), this.init);
                            start(activity);
                        }
                    }
                    int i17 = AppsFlyerConversionListener + 27;
                    onResponseError = i17 % 128;
                    int i18 = i17 % 2;
                } catch (Throwable th2) {
                    th = th2;
                    j10 = currentTimeMillis;
                }
            }
            if (this.onAppOpenAttributionNative.size() == AppsFlyerProperties.getInstance().getInt("pushPayloadHistorySize", 2)) {
                StringBuilder sb5 = new StringBuilder("pushes: removing oldest overflowing push (oldest push:");
                sb5.append(j10);
                sb5.append(")");
                AFLogger.afInfoLog(sb5.toString());
                this.onAppOpenAttributionNative.remove(Long.valueOf(j10));
            }
            this.onAppOpenAttributionNative.put(Long.valueOf(currentTimeMillis), this.init);
            start(activity);
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAdditionalData(Map<String, Object> map) {
        int i10 = AppsFlyerConversionListener + 125;
        onResponseError = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
        if (map != null) {
            AFb1nSDK.AFInAppEventType().values("setAdditionalData", map.toString());
            AppsFlyerProperties.getInstance().setCustomData(new JSONObject(map).toString());
            int i11 = onResponseError + 73;
            AppsFlyerConversionListener = i11 % 128;
            int i12 = i11 % 2;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAndroidIdData(String str) {
        int i10 = onResponseError + 9;
        AppsFlyerConversionListener = i10 % 128;
        if (i10 % 2 == 0) {
            AFb1nSDK AFInAppEventType2 = AFb1nSDK.AFInAppEventType();
            String[] strArr = new String[1];
            strArr[1] = str;
            AFInAppEventType2.values("setAndroidIdData", strArr);
        } else {
            AFb1nSDK.AFInAppEventType().values("setAndroidIdData", str);
        }
        this.afRDLog = str;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAppId(String str) {
        int i10 = onResponseError + 109;
        AppsFlyerConversionListener = i10 % 128;
        if (i10 % 2 == 0) {
            AFb1nSDK.AFInAppEventType().values("setAppId", str);
        } else {
            AFb1nSDK.AFInAppEventType().values("setAppId", str);
        }
        values(AppsFlyerProperties.APP_ID, str);
        int i11 = AppsFlyerConversionListener + 29;
        onResponseError = i11 % 128;
        int i12 = i11 % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0037, code lost:
    
        if (r5.equals(com.appsflyer.AppsFlyerProperties.getInstance().getString(com.appsflyer.AppsFlyerProperties.ONELINK_ID)) == false) goto L11;
     */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setAppInviteOneLink(String str) {
        AFb1nSDK.AFInAppEventType().values("setAppInviteOneLink", str);
        AFLogger.afInfoLog("setAppInviteOneLink = ".concat(String.valueOf(str)));
        if (str != null) {
            int i10 = onResponseError + 99;
            AppsFlyerConversionListener = i10 % 128;
            if (i10 % 2 == 0) {
                str.equals(AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.ONELINK_ID));
                throw null;
            }
        }
        AppsFlyerProperties.getInstance().remove(AppsFlyerProperties.ONELINK_DOMAIN);
        AppsFlyerProperties.getInstance().remove("onelinkVersion");
        AppsFlyerProperties.getInstance().remove(AppsFlyerProperties.ONELINK_SCHEME);
        values(AppsFlyerProperties.ONELINK_ID, str);
        int i11 = onResponseError + 7;
        AppsFlyerConversionListener = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCollectAndroidID(boolean z10) {
        int i10 = AppsFlyerConversionListener + 19;
        onResponseError = i10 % 128;
        if (i10 % 2 != 0) {
            AFb1nSDK AFInAppEventType2 = AFb1nSDK.AFInAppEventType();
            String[] strArr = new String[0];
            strArr[1] = String.valueOf(z10);
            AFInAppEventType2.values("setCollectAndroidID", strArr);
        } else {
            AFb1nSDK.AFInAppEventType().values("setCollectAndroidID", String.valueOf(z10));
        }
        values(AppsFlyerProperties.COLLECT_ANDROID_ID, Boolean.toString(z10));
        values(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, Boolean.toString(z10));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCollectIMEI(boolean z10) {
        int i10 = AppsFlyerConversionListener + 97;
        onResponseError = i10 % 128;
        if (i10 % 2 != 0) {
            AFb1nSDK AFInAppEventType2 = AFb1nSDK.AFInAppEventType();
            String[] strArr = new String[0];
            strArr[1] = String.valueOf(z10);
            AFInAppEventType2.values("setCollectIMEI", strArr);
        } else {
            AFb1nSDK.AFInAppEventType().values("setCollectIMEI", String.valueOf(z10));
        }
        values(AppsFlyerProperties.COLLECT_IMEI, Boolean.toString(z10));
        values(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, Boolean.toString(z10));
        int i11 = onResponseError + 25;
        AppsFlyerConversionListener = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setCollectOaid(boolean z10) {
        int i10 = onResponseError + 113;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        AFb1nSDK.AFInAppEventType().values("setCollectOaid", String.valueOf(z10));
        values(AppsFlyerProperties.COLLECT_OAID, Boolean.toString(z10));
        int i12 = onResponseError + 7;
        AppsFlyerConversionListener = i12 % 128;
        int i13 = i12 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCurrencyCode(String str) {
        int i10 = onResponseError + 37;
        AppsFlyerConversionListener = i10 % 128;
        if (i10 % 2 == 0) {
            AFb1nSDK.AFInAppEventType().values("setCurrencyCode", str);
        } else {
            AFb1nSDK.AFInAppEventType().values("setCurrencyCode", str);
        }
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.CURRENCY_CODE, str);
        int i11 = onResponseError + 85;
        AppsFlyerConversionListener = i11 % 128;
        int i12 = i11 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCustomerIdAndLogSession(String str, Context context) {
        if (context != null) {
            boolean AFInAppEventParameterName2 = AFInAppEventParameterName();
            setCustomerUserId(str);
            if (!AFInAppEventParameterName2) {
                AFLogger.afInfoLog("waitForCustomerUserId is false; setting CustomerUserID: ".concat(String.valueOf(str)), true);
                int i10 = AppsFlyerConversionListener + 67;
                onResponseError = i10 % 128;
                int i11 = i10 % 2;
                return;
            }
            StringBuilder sb2 = new StringBuilder("CustomerUserId set: ");
            sb2.append(str);
            sb2.append(" - Initializing AppsFlyer Tacking");
            AFLogger.afInfoLog(sb2.toString(), true);
            String referrer = AppsFlyerProperties.getInstance().getReferrer(context);
            values(context, AFe1ySDK.setCustomerIdAndLogSession);
            String str2 = this.onValidateInAppFailure.AFLogger$LogLevel().AFInAppEventType;
            if (referrer == null) {
                int i12 = AppsFlyerConversionListener + 27;
                onResponseError = i12 % 128;
                int i13 = i12 % 2;
                referrer = "";
            }
            String str3 = referrer;
            if (context instanceof Activity) {
                int i14 = onResponseError + 85;
                AppsFlyerConversionListener = i14 % 128;
                int i15 = i14 % 2;
                ((Activity) context).getIntent();
            }
            AFKeystoreWrapper(context, null, null, str3, null);
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCustomerUserId(String str) {
        int i10 = AppsFlyerConversionListener + 59;
        onResponseError = i10 % 128;
        int i11 = i10 % 2;
        AFb1nSDK.AFInAppEventType().values("setCustomerUserId", str);
        AFLogger.afInfoLog("setCustomerUserId = ".concat(String.valueOf(str)));
        values(AppsFlyerProperties.APP_USER_ID, str);
        values(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, false);
        int i12 = onResponseError + 27;
        AppsFlyerConversionListener = i12 % 128;
        int i13 = i12 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDebugLog(boolean z10) {
        AFLogger.LogLevel logLevel;
        if (z10) {
            int i10 = onResponseError + LocationRequest.PRIORITY_NO_POWER;
            AppsFlyerConversionListener = i10 % 128;
            int i11 = i10 % 2;
            logLevel = AFLogger.LogLevel.DEBUG;
        } else {
            logLevel = AFLogger.LogLevel.NONE;
            int i12 = AppsFlyerConversionListener + 113;
            onResponseError = i12 % 128;
            int i13 = i12 % 2;
        }
        setLogLevel(logLevel);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDisableAdvertisingIdentifiers(boolean z10) {
        int i10 = AppsFlyerConversionListener + 59;
        onResponseError = i10 % 128;
        if (i10 % 2 != 0) {
            AFLogger.afDebugLog("setDisableAdvertisingIdentifiers: ".concat(String.valueOf(z10)));
            throw null;
        }
        AFLogger.afDebugLog("setDisableAdvertisingIdentifiers: ".concat(String.valueOf(z10)));
        AFb1ySDK.AFKeystoreWrapper = Boolean.valueOf(!z10);
        AppsFlyerProperties.getInstance().remove("advertiserIdEnabled");
        AppsFlyerProperties.getInstance().remove("advertiserId");
        int i11 = onResponseError + 43;
        AppsFlyerConversionListener = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDisableNetworkData(boolean z10) {
        int i10 = AppsFlyerConversionListener + 3;
        onResponseError = i10 % 128;
        int i11 = i10 % 2;
        AFLogger.afDebugLog("setDisableNetworkData: ".concat(String.valueOf(z10)));
        values(AppsFlyerProperties.DISABLE_NETWORK_DATA, z10);
        int i12 = AppsFlyerConversionListener + 117;
        onResponseError = i12 % 128;
        int i13 = i12 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setExtension(String str) {
        int i10 = onResponseError + 59;
        AppsFlyerConversionListener = i10 % 128;
        if (i10 % 2 == 0) {
            AFb1nSDK AFInAppEventType2 = AFb1nSDK.AFInAppEventType();
            String[] strArr = new String[1];
            strArr[1] = str;
            AFInAppEventType2.values("setExtension", strArr);
        } else {
            AFb1nSDK.AFInAppEventType().values("setExtension", str);
        }
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.EXTENSION, str);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setHost(String str, String str2) {
        if (str != null) {
            int i10 = AppsFlyerConversionListener + 23;
            onResponseError = i10 % 128;
            int i11 = i10 % 2;
            values("custom_host_prefix", str);
        }
        if (str2 == null || str2.isEmpty()) {
            AFLogger.afWarnLog("hostName cannot be null or empty");
            return;
        }
        int i12 = AppsFlyerConversionListener + 123;
        onResponseError = i12 % 128;
        int i13 = i12 % 2;
        values("custom_host", str2);
        if (i13 != 0) {
            int i14 = 80 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setImeiData(String str) {
        int i10 = AppsFlyerConversionListener + 115;
        onResponseError = i10 % 128;
        int i11 = i10 % 2;
        AFb1nSDK.AFInAppEventType().values("setImeiData", str);
        this.onValidateInAppFailure.AFLogger$LogLevel().values = str;
        int i12 = AppsFlyerConversionListener + 117;
        onResponseError = i12 % 128;
        if (i12 % 2 != 0) {
            int i13 = 11 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setIsUpdate(boolean z10) {
        int i10 = onResponseError + 67;
        AppsFlyerConversionListener = i10 % 128;
        if (i10 % 2 == 0) {
            AFb1nSDK AFInAppEventType2 = AFb1nSDK.AFInAppEventType();
            String[] strArr = new String[0];
            strArr[1] = String.valueOf(z10);
            AFInAppEventType2.values("setIsUpdate", strArr);
        } else {
            AFb1nSDK.AFInAppEventType().values("setIsUpdate", String.valueOf(z10));
        }
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.IS_UPDATE, z10);
        int i11 = AppsFlyerConversionListener + 49;
        onResponseError = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setLogLevel(AFLogger.LogLevel logLevel) {
        boolean z10;
        if (logLevel.getLevel() > AFLogger.LogLevel.NONE.getLevel()) {
            int i10 = AppsFlyerConversionListener + 65;
            int i11 = i10 % 128;
            onResponseError = i11;
            int i12 = i10 % 2;
            int i13 = i11 + 73;
            AppsFlyerConversionListener = i13 % 128;
            int i14 = i13 % 2;
            z10 = true;
        } else {
            z10 = false;
        }
        this.onValidateInAppFailure.getLevel().values("log", String.valueOf(z10));
        AppsFlyerProperties.getInstance().set("logLevel", logLevel.getLevel());
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setMinTimeBetweenSessions(int i10) {
        int i11 = onResponseError + 123;
        AppsFlyerConversionListener = i11 % 128;
        if (i11 % 2 != 0) {
            this.onInstallConversionDataLoadedNative = TimeUnit.SECONDS.toMillis(i10);
        } else {
            this.onInstallConversionDataLoadedNative = TimeUnit.SECONDS.toMillis(i10);
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOaidData(String str) {
        int i10 = AppsFlyerConversionListener + 13;
        onResponseError = i10 % 128;
        if (i10 % 2 != 0) {
            AFb1nSDK AFInAppEventType2 = AFb1nSDK.AFInAppEventType();
            String[] strArr = new String[1];
            strArr[1] = str;
            AFInAppEventType2.values("setOaidData", strArr);
        } else {
            AFb1nSDK.AFInAppEventType().values("setOaidData", str);
        }
        AFb1ySDK.AFInAppEventParameterName = str;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOneLinkCustomDomain(String... strArr) {
        int i10 = AppsFlyerConversionListener + 33;
        onResponseError = i10 % 128;
        int i11 = i10 % 2;
        AFLogger.afDebugLog(String.format("setOneLinkCustomDomain %s", Arrays.toString(strArr)));
        AFa1sSDK.valueOf = strArr;
        int i12 = onResponseError + 31;
        AppsFlyerConversionListener = i12 % 128;
        if (i12 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOutOfStore(String str) {
        if (str == null) {
            AFLogger.AFKeystoreWrapper("Cannot set setOutOfStore with null");
            int i10 = AppsFlyerConversionListener + 81;
            onResponseError = i10 % 128;
            int i11 = i10 % 2;
            return;
        }
        int i12 = onResponseError + 61;
        AppsFlyerConversionListener = i12 % 128;
        int i13 = i12 % 2;
        String lowerCase = str.toLowerCase();
        AppsFlyerProperties.getInstance().set("api_store_value", lowerCase);
        AFLogger.afInfoLog("Store API set with value: ".concat(String.valueOf(lowerCase)), true);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPartnerData(String str, Map<String, Object> map) {
        String concat;
        if (this.onResponse == null) {
            this.onResponse = new AFb1dSDK();
        }
        AFb1dSDK aFb1dSDK = this.onResponse;
        if (str != null) {
            int i10 = onResponseError + 59;
            AppsFlyerConversionListener = i10 % 128;
            int i11 = i10 % 2;
            if (!str.isEmpty()) {
                if (map != null) {
                    int i12 = onResponseError + 57;
                    AppsFlyerConversionListener = i12 % 128;
                    if (i12 % 2 == 0) {
                        map.isEmpty();
                        throw null;
                    }
                    if (!map.isEmpty()) {
                        StringBuilder sb2 = new StringBuilder("Setting partner data for ");
                        sb2.append(str);
                        sb2.append(": ");
                        sb2.append(map);
                        AFLogger.afDebugLog(sb2.toString());
                        int length = new JSONObject(map).toString().length();
                        if (length <= 1000) {
                            aFb1dSDK.values.put(str, map);
                            aFb1dSDK.AFInAppEventType.remove(str);
                            return;
                        } else {
                            AFLogger.afWarnLog("Partner data 1000 characters limit exceeded");
                            HashMap hashMap = new HashMap();
                            hashMap.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, "limit exceeded: ".concat(String.valueOf(length)));
                            aFb1dSDK.AFInAppEventType.put(str, hashMap);
                            return;
                        }
                    }
                }
                if (aFb1dSDK.values.remove(str) == null) {
                    concat = "Partner data is missing or `null`";
                } else {
                    concat = "Cleared partner data for ".concat(str);
                    int i13 = onResponseError + 53;
                    AppsFlyerConversionListener = i13 % 128;
                    int i14 = i13 % 2;
                }
                AFLogger.afWarnLog(concat);
                return;
            }
        }
        AFLogger.afWarnLog("Partner ID is missing or `null`");
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPhoneNumber(String str) {
        int i10 = onResponseError + 35;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        this.onAttributionFailure = AFb1vSDK.AFInAppEventParameterName(str);
        int i12 = onResponseError + 113;
        AppsFlyerConversionListener = i12 % 128;
        int i13 = i12 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPreinstallAttribution(String str, String str2, String str3) {
        AFLogger.afDebugLog("setPreinstallAttribution API called");
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            int i10 = onResponseError + 123;
            AppsFlyerConversionListener = i10 % 128;
            int i11 = i10 % 2;
            try {
                jSONObject.put("pid", str);
            } catch (JSONException e10) {
                AFLogger.afErrorLog(e10.getMessage(), e10);
            }
        }
        if (str2 != null) {
            jSONObject.put("c", str2);
        }
        if (str3 != null) {
            jSONObject.put("af_siteid", str3);
        }
        int i12 = onResponseError + 75;
        AppsFlyerConversionListener = i12 % 128;
        int i13 = i12 % 2;
        if (!jSONObject.has("pid")) {
            AFLogger.afWarnLog("Cannot set preinstall attribution data without a media source");
            int i14 = AppsFlyerConversionListener + 61;
            onResponseError = i14 % 128;
            int i15 = i14 % 2;
            return;
        }
        int i16 = onResponseError + 47;
        AppsFlyerConversionListener = i16 % 128;
        if (i16 % 2 != 0) {
            values("preInstallName", jSONObject.toString());
        } else {
            values("preInstallName", jSONObject.toString());
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setResolveDeepLinkURLs(String... strArr) {
        int i10 = AppsFlyerConversionListener + 75;
        onResponseError = i10 % 128;
        int i11 = i10 % 2;
        AFLogger.afDebugLog(String.format("setResolveDeepLinkURLs %s", Arrays.toString(strArr)));
        List<String> list = AFa1sSDK.values;
        list.clear();
        list.addAll(Arrays.asList(strArr));
        int i12 = onResponseError + 25;
        AppsFlyerConversionListener = i12 % 128;
        if (i12 % 2 == 0) {
            int i13 = 84 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setSharingFilter(String... strArr) {
        int i10 = AppsFlyerConversionListener + 31;
        onResponseError = i10 % 128;
        int i11 = i10 % 2;
        setSharingFilterForPartners(strArr);
        int i12 = AppsFlyerConversionListener + 39;
        onResponseError = i12 % 128;
        if (i12 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setSharingFilterForAllPartners() {
        int i10 = onResponseError + 57;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        setSharingFilterForPartners("all");
        int i12 = onResponseError + 43;
        AppsFlyerConversionListener = i12 % 128;
        if (i12 % 2 == 0) {
            int i13 = 84 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setSharingFilterForPartners(String... strArr) {
        this.afErrorLog = new AFa1dSDK(strArr);
        int i10 = AppsFlyerConversionListener + 47;
        onResponseError = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setUserEmails(AppsFlyerProperties.EmailsCryptType emailsCryptType, String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length + 1);
        arrayList.add(emailsCryptType.toString());
        arrayList.addAll(Arrays.asList(strArr));
        AFb1nSDK.AFInAppEventType().values("setUserEmails", (String[]) arrayList.toArray(new String[strArr.length + 1]));
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.EMAIL_CRYPT_TYPE, emailsCryptType.getValue());
        HashMap hashMap = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        String str = null;
        for (String str2 : strArr) {
            int i10 = onResponseError + 11;
            AppsFlyerConversionListener = i10 % 128;
            int i11 = i10 % 2;
            if (AnonymousClass10.values[emailsCryptType.ordinal()] != 2) {
                arrayList2.add(AFb1vSDK.AFInAppEventParameterName(str2));
                int i12 = onResponseError + 23;
                AppsFlyerConversionListener = i12 % 128;
                int i13 = i12 % 2;
                str = "sha256_el_arr";
            } else {
                arrayList2.add(str2);
                str = "plain_el_arr";
            }
        }
        hashMap.put(str, arrayList2);
        AppsFlyerProperties.getInstance().setUserEmails(new JSONObject(hashMap).toString());
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(Context context) {
        int i10 = AppsFlyerConversionListener + 57;
        onResponseError = i10 % 128;
        int i11 = i10 % 2;
        start(context, null);
        if (i11 != 0) {
            int i12 = 22 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void stop(boolean z10, Context context) {
        AFc1zSDK aFc1zSDK = this.onValidateInAppFailure;
        if (context != null) {
            int i10 = AppsFlyerConversionListener + 3;
            onResponseError = i10 % 128;
            if (i10 % 2 != 0) {
                AFc1xSDK aFc1xSDK = aFc1zSDK.AFInAppEventType;
                throw null;
            }
            AFc1xSDK aFc1xSDK2 = aFc1zSDK.AFInAppEventType;
            if (context != null) {
                aFc1xSDK2.valueOf = context.getApplicationContext();
            }
        }
        this.onValidateInAppFailure.AFLogger$LogLevel().valueOf = z10;
        try {
            File file = new File(this.onValidateInAppFailure.afErrorLogForExcManagerOnly().AFKeystoreWrapper.valueOf.getFilesDir(), "AFRequestCache");
            if (!(!file.exists())) {
                File[] listFiles = file.listFiles();
                if (listFiles != null) {
                    int length = listFiles.length;
                    int i11 = 0;
                    while (i11 < length) {
                        File file2 = listFiles[i11];
                        StringBuilder sb2 = new StringBuilder("CACHE: Found cached request");
                        sb2.append(file2.getName());
                        AFLogger.afInfoLog(sb2.toString());
                        StringBuilder sb3 = new StringBuilder("CACHE: Deleting ");
                        sb3.append(file2.getName());
                        sb3.append(" from cache");
                        AFLogger.afInfoLog(sb3.toString());
                        file2.delete();
                        i11++;
                        int i12 = onResponseError + 15;
                        AppsFlyerConversionListener = i12 % 128;
                        int i13 = i12 % 2;
                    }
                }
            } else {
                int i14 = onResponseError + 39;
                AppsFlyerConversionListener = i14 % 128;
                int i15 = i14 % 2;
                file.mkdir();
            }
        } catch (Exception e10) {
            AFLogger.afErrorLog("CACHE: Could not cache request", e10);
        }
        if (z10) {
            AFInAppEventParameterName(context).AFInAppEventParameterName("is_stop_tracking_used", true);
        }
        int i16 = onResponseError + 3;
        AppsFlyerConversionListener = i16 % 128;
        int i17 = i16 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void subscribeForDeepLink(DeepLinkListener deepLinkListener) {
        int i10 = onResponseError + 87;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        subscribeForDeepLink(deepLinkListener, TimeUnit.SECONDS.toMillis(3L));
        int i12 = onResponseError + 57;
        AppsFlyerConversionListener = i12 % 128;
        int i13 = i12 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void unregisterConversionListener() {
        int i10 = AppsFlyerConversionListener + 59;
        onResponseError = i10 % 128;
        if (i10 % 2 != 0) {
            AFb1nSDK.AFInAppEventType().values("unregisterConversionListener", new String[0]);
        } else {
            AFb1nSDK.AFInAppEventType().values("unregisterConversionListener", new String[0]);
        }
        AFInAppEventParameterName = null;
        int i11 = AppsFlyerConversionListener + 51;
        onResponseError = i11 % 128;
        int i12 = i11 % 2;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void updateServerUninstallToken(Context context, String str) {
        AFc1zSDK aFc1zSDK = this.onValidateInAppFailure;
        if (context != null) {
            aFc1zSDK.AFInAppEventType.valueOf = context.getApplicationContext();
        }
        AFd1dSDK aFd1dSDK = new AFd1dSDK(context);
        if (str == null || str.trim().isEmpty()) {
            AFLogger.afWarnLog("[register] Firebase Token is either empty or null and was not registered.");
            return;
        }
        AFLogger.afInfoLog("[register] Firebase Refreshed Token = ".concat(str));
        AFb1rSDK AFInAppEventType2 = aFd1dSDK.AFInAppEventType();
        if (AFInAppEventType2 == null || !str.equals(AFInAppEventType2.values)) {
            long currentTimeMillis = System.currentTimeMillis();
            boolean z10 = AFInAppEventType2 == null || currentTimeMillis - AFInAppEventType2.AFInAppEventParameterName > TimeUnit.SECONDS.toMillis(2L);
            AFb1rSDK aFb1rSDK = new AFb1rSDK(str, currentTimeMillis, !z10);
            aFd1dSDK.AFInAppEventType.values("afUninstallToken", aFb1rSDK.values);
            aFd1dSDK.AFInAppEventType.valueOf("afUninstallToken_received_time", aFb1rSDK.AFInAppEventParameterName);
            aFd1dSDK.AFInAppEventType.AFInAppEventParameterName("afUninstallToken_queued", aFb1rSDK.AFKeystoreWrapper());
            if (z10) {
                AFd1dSDK.values(str);
            }
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void validateAndLogInAppPurchase(Context context, String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        AFb1nSDK AFInAppEventType2 = AFb1nSDK.AFInAppEventType();
        String[] strArr = new String[6];
        strArr[0] = str;
        strArr[1] = str2;
        strArr[2] = str3;
        strArr[3] = str4;
        strArr[4] = str5;
        strArr[5] = map == null ? "" : map.toString();
        AFInAppEventType2.values("validateAndTrackInAppPurchase", strArr);
        if (!isStopped()) {
            StringBuilder sb2 = new StringBuilder("Validate in app called with parameters: ");
            sb2.append(str3);
            sb2.append(" ");
            sb2.append(str4);
            sb2.append(" ");
            sb2.append(str5);
            AFLogger.afInfoLog(sb2.toString());
        }
        if (str == null || str4 == null || str2 == null || str5 == null || str3 == null) {
            AppsFlyerInAppPurchaseValidatorListener appsFlyerInAppPurchaseValidatorListener = valueOf;
            if (appsFlyerInAppPurchaseValidatorListener != null) {
                appsFlyerInAppPurchaseValidatorListener.onValidateInAppFailure("Please provide purchase parameters");
                return;
            }
            return;
        }
        Context applicationContext = context.getApplicationContext();
        String str6 = this.onValidateInAppFailure.AFLogger$LogLevel().AFInAppEventType;
        if (context instanceof Activity) {
            ((Activity) context).getIntent();
        }
        new Thread(new AFa1fSDK(applicationContext, str6, str, str2, str3, str4, str5, map)).start();
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void waitForCustomerUserId(boolean z10) {
        String concat;
        boolean z11;
        int i10 = AppsFlyerConversionListener + 95;
        onResponseError = i10 % 128;
        if (i10 % 2 != 0) {
            concat = "initAfterCustomerUserID: ".concat(String.valueOf(z10));
            z11 = false;
        } else {
            concat = "initAfterCustomerUserID: ".concat(String.valueOf(z10));
            z11 = true;
        }
        AFLogger.afInfoLog(concat, z11);
        values(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, z10);
        int i11 = onResponseError + 73;
        AppsFlyerConversionListener = i11 % 128;
        int i12 = i11 % 2;
    }

    public static int AFInAppEventParameterName(SharedPreferences sharedPreferences, boolean z10) {
        int i10 = onResponseError + 45;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        int AFInAppEventParameterName2 = AFInAppEventParameterName(sharedPreferences, "appsFlyerCount", z10);
        int i12 = onResponseError + 89;
        AppsFlyerConversionListener = i12 % 128;
        if (i12 % 2 == 0) {
            int i13 = 82 / 0;
        }
        return AFInAppEventParameterName2;
    }

    public static AFb1zSDK AFInAppEventType() {
        int i10 = onResponseError + 63;
        AppsFlyerConversionListener = i10 % 128;
        if (i10 % 2 != 0) {
            return afErrorLogForExcManagerOnly;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
    
        if (AFInAppEventType().onAppOpenAttribution == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0028, code lost:
    
        AFInAppEventType().onAppOpenAttribution = r4.getApplicationContext().getSharedPreferences("appsflyer-data", 0);
        r4 = com.appsflyer.internal.AFb1zSDK.AppsFlyerConversionListener + 51;
        com.appsflyer.internal.AFb1zSDK.onResponseError = r4 % 128;
        r4 = r4 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0026, code lost:
    
        if (AFInAppEventType().onAppOpenAttribution == null) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized SharedPreferences AFKeystoreWrapper(Context context) {
        SharedPreferences sharedPreferences;
        synchronized (AFb1zSDK.class) {
            try {
                int i10 = onResponseError + 17;
                AppsFlyerConversionListener = i10 % 128;
                if (i10 % 2 == 0) {
                    int i11 = 68 / 0;
                }
                sharedPreferences = AFInAppEventType().onAppOpenAttribution;
            } catch (Throwable th) {
                throw th;
            }
        }
        return sharedPreferences;
    }

    private static void AFLogger(Context context) {
        int i10;
        if (AFb1wSDK.valueOf()) {
            AFLogger.afRDLog("OPPO device found");
            i10 = 23;
        } else {
            i10 = 18;
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < i10 || AFInAppEventType(AppsFlyerProperties.DISABLE_KEYSTORE, true)) {
            StringBuilder sb2 = new StringBuilder("OS SDK is=");
            sb2.append(i11);
            sb2.append("; no KeyStore usage");
            AFLogger.afRDLog(sb2.toString());
            return;
        }
        StringBuilder sb3 = new StringBuilder("OS SDK is=");
        sb3.append(i11);
        sb3.append("; use KeyStore");
        AFLogger.afRDLog(sb3.toString());
        AFKeystoreWrapper aFKeystoreWrapper = new AFKeystoreWrapper(context);
        if (aFKeystoreWrapper.AFInAppEventType()) {
            String valueOf2 = aFKeystoreWrapper.valueOf();
            synchronized (aFKeystoreWrapper.values) {
                aFKeystoreWrapper.AFInAppEventType++;
                AFLogger.afInfoLog("Deleting key with alias: ".concat(String.valueOf(valueOf2)));
                try {
                    synchronized (aFKeystoreWrapper.values) {
                        aFKeystoreWrapper.AFKeystoreWrapper.deleteEntry(valueOf2);
                    }
                } catch (KeyStoreException e10) {
                    StringBuilder sb4 = new StringBuilder("Exception ");
                    sb4.append(e10.getMessage());
                    sb4.append(" occurred");
                    AFLogger.afErrorLog(sb4.toString(), e10);
                }
            }
        } else {
            aFKeystoreWrapper.valueOf = AFb1sSDK.AFInAppEventType((WeakReference<Context>) new WeakReference(context));
            aFKeystoreWrapper.AFInAppEventType = 0;
        }
        aFKeystoreWrapper.AFInAppEventType(aFKeystoreWrapper.valueOf());
        values("KSAppsFlyerId", aFKeystoreWrapper.AFInAppEventParameterName());
        values("KSAppsFlyerRICounter", String.valueOf(aFKeystoreWrapper.values()));
    }

    private static void afDebugLog(Context context) {
        int i10 = onResponseError + 89;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        try {
            if ((context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.flags & 32768) != 0) {
                int i12 = onResponseError + 23;
                AppsFlyerConversionListener = i12 % 128;
                if (i12 % 2 == 0) {
                    context.getResources().getIdentifier("appsflyer_backup_rules", "xml", context.getPackageName());
                    throw null;
                }
                if (context.getResources().getIdentifier("appsflyer_backup_rules", "xml", context.getPackageName()) != 0) {
                    int i13 = onResponseError + 21;
                    AppsFlyerConversionListener = i13 % 128;
                    int i14 = i13 % 2;
                    AFLogger.afInfoLog("appsflyer_backup_rules.xml detected, using AppsFlyer defined backup rules for AppsFlyer SDK data", true);
                    return;
                }
                AFLogger.AFKeystoreWrapper("'allowBackup' is set to true; appsflyer_backup_rules.xml not detected.\nAppsFlyer shared preferences should be excluded from auto backup by adding: <exclude domain=\"sharedpref\" path=\"appsflyer-data\"/> to the Application's <full-backup-content> rules");
                int i15 = onResponseError + 23;
                AppsFlyerConversionListener = i15 % 128;
                int i16 = i15 % 2;
            }
        } catch (Exception e10) {
            AFLogger.afErrorLogForExcManagerOnly("checkBackupRules Exception", e10);
            AFLogger.afRDLog("checkBackupRules Exception: ".concat(String.valueOf(e10)));
        }
    }

    private boolean afErrorLog() {
        int i10 = onResponseError + 31;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        long j10 = this.AppsFlyer2dXConversionCallback;
        if (i11 != 0 ? j10 > 0 : j10 > 0) {
            long currentTimeMillis = System.currentTimeMillis() - this.AppsFlyer2dXConversionCallback;
            Locale locale = Locale.US;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss.SSS Z", locale);
            String values2 = values(simpleDateFormat, this.AppsFlyer2dXConversionCallback);
            String values3 = values(simpleDateFormat, this.onInstallConversionFailureNative);
            if (currentTimeMillis < this.onInstallConversionDataLoadedNative && (!isStopped())) {
                int i12 = onResponseError + 23;
                AppsFlyerConversionListener = i12 % 128;
                int i13 = i12 % 2;
                AFLogger.afInfoLog(String.format(locale, "Last Launch attempt: %s;\nLast successful Launch event: %s;\nThis launch is blocked: %s ms < %s ms", values2, values3, Long.valueOf(currentTimeMillis), Long.valueOf(this.onInstallConversionDataLoadedNative)));
                int i14 = AppsFlyerConversionListener + 93;
                onResponseError = i14 % 128;
                int i15 = i14 % 2;
                return true;
            }
            if (!isStopped()) {
                int i16 = onResponseError + 49;
                AppsFlyerConversionListener = i16 % 128;
                int i17 = i16 % 2;
                AFLogger.afInfoLog(String.format(locale, "Last Launch attempt: %s;\nLast successful Launch event: %s;\nSending launch (+%s ms)", values2, values3, Long.valueOf(currentTimeMillis)));
            }
        } else if (!isStopped()) {
            AFLogger.afInfoLog("Sending first launch for this session!");
            int i18 = AppsFlyerConversionListener + 29;
            onResponseError = i18 % 128;
            int i19 = i18 % 2;
        }
        return false;
    }

    private static boolean afInfoLog(Context context) {
        int i10 = AppsFlyerConversionListener + 57;
        onResponseError = i10 % 128;
        int i11 = i10 % 2;
        SharedPreferences AFKeystoreWrapper2 = AFKeystoreWrapper(context);
        if (i11 != 0) {
            AFKeystoreWrapper2.contains("appsFlyerCount");
            throw null;
        }
        if (!AFKeystoreWrapper2.contains("appsFlyerCount")) {
            int i12 = onResponseError + 125;
            AppsFlyerConversionListener = i12 % 128;
            int i13 = i12 % 2;
            return true;
        }
        int i14 = onResponseError + 99;
        AppsFlyerConversionListener = i14 % 128;
        if (i14 % 2 != 0) {
            return false;
        }
        throw null;
    }

    private static boolean afRDLog(Context context) {
        int i10 = onResponseError + 5;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        if (!AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, false)) {
            int i12 = AppsFlyerConversionListener + 95;
            onResponseError = i12 % 128;
            if (i12 % 2 == 0 ? !AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false) : (!AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false))) {
                if (AFInAppEventType(context)) {
                    return false;
                }
            }
        }
        int i13 = AppsFlyerConversionListener + 125;
        onResponseError = i13 % 128;
        if (i13 % 2 == 0) {
            return true;
        }
        throw null;
    }

    private AFd1oSDK.AFa1zSDK values(final Map<String, String> map) {
        AFd1oSDK.AFa1zSDK aFa1zSDK = new AFd1oSDK.AFa1zSDK() { // from class: com.appsflyer.internal.AFb1zSDK.2
            @Override // com.appsflyer.internal.AFd1oSDK.AFa1zSDK
            public final void AFKeystoreWrapper(String str) {
                AFb1kSDK.AFKeystoreWrapper(str, DeepLinkResult.Error.NETWORK);
            }

            @Override // com.appsflyer.internal.AFd1oSDK.AFa1zSDK
            public final void AFKeystoreWrapper(Map<String, String> map2) {
                for (String str : map2.keySet()) {
                    map.put(str, map2.get(str));
                }
                AFb1kSDK.valueOf((Map<String, String>) map);
            }
        };
        int i10 = onResponseError + 45;
        AppsFlyerConversionListener = i10 % 128;
        if (i10 % 2 != 0) {
            return aFa1zSDK;
        }
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logEvent(Context context, String str, Map<String, Object> map, AppsFlyerRequestListener appsFlyerRequestListener) {
        HashMap hashMap = map == null ? null : new HashMap(map);
        AFc1zSDK aFc1zSDK = this.onValidateInAppFailure;
        if (context != null) {
            aFc1zSDK.AFInAppEventType.valueOf = context.getApplicationContext();
        }
        AFe1tSDK aFe1tSDK = new AFe1tSDK();
        if (context != null) {
            aFe1tSDK.valueOf = (Application) context.getApplicationContext();
        }
        aFe1tSDK.afDebugLog = str;
        aFe1tSDK.values = appsFlyerRequestListener;
        if (hashMap != null && hashMap.containsKey(AFInAppEventParameterName.TOUCH_OBJ)) {
            HashMap hashMap2 = new HashMap();
            Object obj = hashMap.get(AFInAppEventParameterName.TOUCH_OBJ);
            if (obj instanceof MotionEvent) {
                MotionEvent motionEvent = (MotionEvent) obj;
                HashMap hashMap3 = new HashMap();
                hashMap3.put("x", Float.valueOf(motionEvent.getX()));
                hashMap3.put("y", Float.valueOf(motionEvent.getY()));
                hashMap2.put("loc", hashMap3);
                hashMap2.put("pf", Float.valueOf(motionEvent.getPressure()));
                hashMap2.put("rad", Float.valueOf(motionEvent.getTouchMajor() / 2.0f));
            } else {
                hashMap2.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Parsing failed due to invalid input in 'af_touch_obj'.");
                AFLogger.AFKeystoreWrapper("Parsing failed due to invalid input in 'af_touch_obj'.");
            }
            Map<String, ?> singletonMap = Collections.singletonMap("tch_data", hashMap2);
            hashMap.remove(AFInAppEventParameterName.TOUCH_OBJ);
            aFe1tSDK.values(singletonMap);
        }
        aFe1tSDK.AFKeystoreWrapper = hashMap;
        AFb1nSDK level = valueOf().getLevel();
        String[] strArr = new String[2];
        strArr[0] = str;
        Map map2 = aFe1tSDK.AFKeystoreWrapper;
        if (map2 == null) {
            map2 = new HashMap();
        }
        strArr[1] = new JSONObject(map2).toString();
        level.values("logEvent", strArr);
        if (str == null) {
            values(context, AFe1ySDK.logEvent);
        }
        AFInAppEventParameterName(aFe1tSDK, context instanceof Activity ? (Activity) context : null);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setUserEmails(String... strArr) {
        int i10 = AppsFlyerConversionListener + 83;
        onResponseError = i10 % 128;
        if (i10 % 2 == 0) {
            AFb1nSDK.AFInAppEventType().values("setUserEmails", strArr);
            setUserEmails(AppsFlyerProperties.EmailsCryptType.NONE, strArr);
        } else {
            AFb1nSDK.AFInAppEventType().values("setUserEmails", strArr);
            setUserEmails(AppsFlyerProperties.EmailsCryptType.NONE, strArr);
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(Context context, String str) {
        int i10 = onResponseError + 119;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        start(context, str, null);
        int i12 = AppsFlyerConversionListener + 49;
        onResponseError = i12 % 128;
        if (i12 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void subscribeForDeepLink(DeepLinkListener deepLinkListener, long j10) {
        int i10 = onResponseError + LocationRequest.PRIORITY_NO_POWER;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        AFa1sSDK.AFInAppEventType().AFInAppEventType = deepLinkListener;
        AFb1mSDK.getLevel = j10;
        int i12 = onResponseError + 123;
        AppsFlyerConversionListener = i12 % 128;
        if (i12 % 2 == 0) {
            throw null;
        }
    }

    public final AFb1aSDK valueOf() {
        int i10 = onResponseError + 41;
        AppsFlyerConversionListener = i10 % 128;
        if (i10 % 2 != 0) {
            return this.onValidateInAppFailure;
        }
        throw null;
    }

    static /* synthetic */ long AFInAppEventParameterName(AFb1zSDK aFb1zSDK, long j10) {
        int i10 = onResponseError;
        int i11 = i10 + 27;
        AppsFlyerConversionListener = i11 % 128;
        int i12 = i11 % 2;
        aFb1zSDK.onInstallConversionFailureNative = j10;
        int i13 = i10 + 57;
        AppsFlyerConversionListener = i13 % 128;
        if (i13 % 2 == 0) {
            int i14 = 24 / 0;
        }
        return j10;
    }

    private static String AFInAppEventType(String str) {
        String str2;
        try {
            str2 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
            int i10 = AppsFlyerConversionListener + 49;
            onResponseError = i10 % 128;
            int i11 = i10 % 2;
        } catch (Throwable th) {
            AFLogger.afErrorLog(th.getMessage(), th);
            str2 = null;
        }
        int i12 = onResponseError + 71;
        AppsFlyerConversionListener = i12 % 128;
        if (i12 % 2 != 0) {
            return str2;
        }
        throw null;
    }

    public static String AFKeystoreWrapper() {
        int i10 = onResponseError + 25;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        String AFInAppEventParameterName2 = AFInAppEventParameterName(AppsFlyerProperties.APP_USER_ID);
        int i12 = AppsFlyerConversionListener + 43;
        onResponseError = i12 % 128;
        if (i12 % 2 == 0) {
            return AFInAppEventParameterName2;
        }
        throw null;
    }

    private AFe1dSDK[] afDebugLog() {
        int i10 = AppsFlyerConversionListener + 29;
        onResponseError = i10 % 128;
        if (i10 % 2 == 0) {
            return valueOf().AFVersionDeclaration().valueOf();
        }
        valueOf().AFVersionDeclaration().valueOf();
        throw null;
    }

    public static String valueOf(AFd1mSDK aFd1mSDK, String str) {
        int i10 = onResponseError + 13;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        String AFKeystoreWrapper2 = aFd1mSDK.AFKeystoreWrapper("CACHED_CHANNEL", (String) null);
        if (AFKeystoreWrapper2 == null) {
            aFd1mSDK.values("CACHED_CHANNEL", str);
            return str;
        }
        int i12 = AppsFlyerConversionListener + 1;
        onResponseError = i12 % 128;
        if (i12 % 2 != 0) {
            int i13 = 69 / 0;
        }
        return AFKeystoreWrapper2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003a, code lost:
    
        if (r10 == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003c, code lost:
    
        r9 = r9 + 33;
        com.appsflyer.internal.AFb1zSDK.AppsFlyerConversionListener = r9 % 128;
        r9 = r9 % 2;
        r10.onError(com.appsflyer.attribution.RequestError.NO_DEV_KEY, com.appsflyer.internal.AFb1eSDK.AFInAppEventParameterName);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004b, code lost:
    
        r0 = r7.onValidateInAppFailure;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004d, code lost:
    
        if (r8 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004f, code lost:
    
        r0 = r0.AFInAppEventType;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
    
        if (r8 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
    
        r0.valueOf = r8.getApplicationContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
    
        r0 = valueOf().AFLogger();
        r0.AFInAppEventParameterName(com.appsflyer.internal.AFa1mSDK.AFInAppEventParameterName(r8));
        r7.onDeepLinkingNative = (android.app.Application) r8.getApplicationContext();
        com.appsflyer.internal.AFb1nSDK.AFInAppEventType().values("start", r9);
        r5 = com.appsflyer.internal.AFb1zSDK.AFInAppEventType;
        com.appsflyer.AFLogger.afInfoLog(java.lang.String.format("Starting AppsFlyer: (v%s.%s)", "6.9.4", r5));
        r4 = new java.lang.StringBuilder("Build Number: ");
        r4.append(r5);
        com.appsflyer.AFLogger.afInfoLog(r4.toString());
        com.appsflyer.AppsFlyerProperties.getInstance().loadProperties(r7.onDeepLinkingNative.getApplicationContext());
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b3, code lost:
    
        if (android.text.TextUtils.isEmpty(r9) != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00b5, code lost:
    
        r7.onValidateInAppFailure.AFLogger$LogLevel().AFInAppEventType = r9;
        com.appsflyer.internal.AFb1rSDK.values(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00ef, code lost:
    
        valueOf().afRDLog().AFInAppEventParameterName((com.appsflyer.internal.AFd1mSDK) null);
        afInfoLog();
        afDebugLog(r7.onDeepLinkingNative.getBaseContext());
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0108, code lost:
    
        if (r7.onDeepLinking == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x010a, code lost:
    
        afErrorLog(r7.onDeepLinkingNative.getApplicationContext());
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0113, code lost:
    
        com.appsflyer.internal.AFb1xSDK.AFInAppEventType(r8, new com.appsflyer.internal.AFb1zSDK.AnonymousClass3(r7), r7.onValidateInAppFailure.AFInAppEventType());
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0121, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00cd, code lost:
    
        if (android.text.TextUtils.isEmpty(r7.onValidateInAppFailure.AFLogger$LogLevel().AFInAppEventType) == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00cf, code lost:
    
        r8 = com.appsflyer.internal.AFb1zSDK.onResponseError + 43;
        com.appsflyer.internal.AFb1zSDK.AppsFlyerConversionListener = r8 % 128;
        r8 = r8 % 2;
        com.appsflyer.AFLogger.afWarnLog("ERROR: AppsFlyer SDK is not initialized! You must provide AppsFlyer Dev-Key either in the 'init' API method (should be called on Application's onCreate),or in the start() API (should be called on Activity's onCreate).");
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00dd, code lost:
    
        if (r8 != 0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00df, code lost:
    
        r8 = 24 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00e2, code lost:
    
        if (r10 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e7, code lost:
    
        r10.onError(com.appsflyer.attribution.RequestError.NO_DEV_KEY, com.appsflyer.internal.AFb1eSDK.AFInAppEventParameterName);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ee, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e5, code lost:
    
        if (r10 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0019, code lost:
    
        r8 = com.appsflyer.internal.AFb1zSDK.AppsFlyerConversionListener + com.google.android.gms.location.LocationRequest.PRIORITY_NO_POWER;
        com.appsflyer.internal.AFb1zSDK.onResponseError = r8 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0022, code lost:
    
        if ((r8 % 2) != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0024, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0025, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0017, code lost:
    
        if (com.appsflyer.internal.AFb1xSDK.AFKeystoreWrapper != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
    
        if (com.appsflyer.internal.AFb1xSDK.AFKeystoreWrapper != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0028, code lost:
    
        if (r7.onConversionDataSuccess != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x002a, code lost:
    
        com.appsflyer.AFLogger.afWarnLog("ERROR: AppsFlyer SDK is not initialized! The API call 'start()' must be called after the 'init(String, AppsFlyerConversionListener)' API method, which should be called on the Application's onCreate.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002f, code lost:
    
        if (r9 != null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0031, code lost:
    
        r8 = com.appsflyer.internal.AFb1zSDK.AppsFlyerConversionListener + 27;
        r9 = r8 % 128;
        com.appsflyer.internal.AFb1zSDK.onResponseError = r9;
        r8 = r8 % 2;
     */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void start(Context context, String str, final AppsFlyerRequestListener appsFlyerRequestListener) {
        int i10 = AppsFlyerConversionListener + 13;
        onResponseError = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 4 / 0;
        }
    }

    @Deprecated
    public final String values(Context context) {
        AFc1zSDK aFc1zSDK = this.onValidateInAppFailure;
        if (context != null) {
            int i10 = AppsFlyerConversionListener + 71;
            int i11 = i10 % 128;
            onResponseError = i11;
            if (i10 % 2 != 0) {
                AFc1xSDK aFc1xSDK = aFc1zSDK.AFInAppEventType;
                throw null;
            }
            AFc1xSDK aFc1xSDK2 = aFc1zSDK.AFInAppEventType;
            int i12 = i11 + 63;
            AppsFlyerConversionListener = i12 % 128;
            int i13 = i12 % 2;
            aFc1xSDK2.valueOf = context.getApplicationContext();
        }
        return this.onValidateInAppFailure.values().AFInAppEventParameterName();
    }

    static /* synthetic */ Map AFInAppEventType(AFb1zSDK aFb1zSDK) {
        int i10 = onResponseError + 95;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        Map<String, Object> map = aFb1zSDK.onConversionDataFail;
        if (i11 == 0) {
            int i12 = 48 / 0;
        }
        return map;
    }

    private static String AFKeystoreWrapper(String str) {
        if (str == null) {
            return null;
        }
        if (!str.matches("fb\\d*?://authorize.*")) {
            return str;
        }
        int i10 = onResponseError + 89;
        AppsFlyerConversionListener = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 31 / 0;
            if (!str.contains("access_token")) {
                return str;
            }
        } else if (!str.contains("access_token")) {
            return str;
        }
        String values2 = values(str);
        if (values2.length() == 0) {
            return str;
        }
        ArrayList arrayList = new ArrayList();
        if (values2.contains("&")) {
            arrayList = new ArrayList(Arrays.asList(values2.split("&")));
        } else {
            arrayList.add(values2);
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator it = arrayList.iterator();
        int i12 = AppsFlyerConversionListener + 45;
        onResponseError = i12 % 128;
        int i13 = i12 % 2;
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (str2.contains("access_token")) {
                it.remove();
            } else {
                if (sb2.length() != 0) {
                    int i14 = AppsFlyerConversionListener + 79;
                    onResponseError = i14 % 128;
                    int i15 = i14 % 2;
                    sb2.append("&");
                } else if (!str2.startsWith("?")) {
                    int i16 = AppsFlyerConversionListener + 121;
                    onResponseError = i16 % 128;
                    int i17 = i16 % 2;
                    sb2.append("?");
                }
                sb2.append(str2);
            }
        }
        return str.replace(values2, sb2.toString());
    }

    private static String valueOf(File file, String str) {
        FileReader fileReader;
        int i10;
        Properties properties;
        try {
            try {
                try {
                    properties = new Properties();
                    fileReader = new FileReader(file);
                } catch (Throwable th) {
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (Throwable th2) {
                            AFLogger.afErrorLog(th2.getMessage(), th2);
                        }
                    }
                    throw th;
                }
            } catch (FileNotFoundException unused) {
                fileReader = null;
            } catch (Throwable th3) {
                th = th3;
                fileReader = null;
            }
        } catch (Throwable th4) {
            AFLogger.afErrorLog(th4.getMessage(), th4);
        }
        try {
            properties.load(fileReader);
            AFLogger.afInfoLog("Found PreInstall property!");
            String property = properties.getProperty(str);
            try {
                fileReader.close();
                int i11 = onResponseError + 125;
                AppsFlyerConversionListener = i11 % 128;
                int i12 = i11 % 2;
            } catch (Throwable th5) {
                AFLogger.afErrorLog(th5.getMessage(), th5);
            }
            return property;
        } catch (FileNotFoundException unused2) {
            StringBuilder sb2 = new StringBuilder("PreInstall file wasn't found: ");
            sb2.append(file.getAbsolutePath());
            AFLogger.afDebugLog(sb2.toString());
            if (fileReader != null) {
                fileReader.close();
            }
            i10 = onResponseError + 43;
            AppsFlyerConversionListener = i10 % 128;
            int i13 = i10 % 2;
            return null;
        } catch (Throwable th6) {
            th = th6;
            AFLogger.afErrorLog(th.getMessage(), th);
            if (fileReader != null) {
                fileReader.close();
                i10 = onResponseError + 27;
                AppsFlyerConversionListener = i10 % 128;
                int i132 = i10 % 2;
            }
            return null;
        }
    }

    private String values(Context context, String str) {
        if (context == null) {
            int i10 = onResponseError + 29;
            AppsFlyerConversionListener = i10 % 128;
            if (i10 % 2 != 0) {
                return null;
            }
            throw null;
        }
        AFc1xSDK aFc1xSDK = this.onValidateInAppFailure.AFInAppEventType;
        int i11 = onResponseError + 93;
        AppsFlyerConversionListener = i11 % 128;
        int i12 = i11 % 2;
        aFc1xSDK.valueOf = context.getApplicationContext();
        int i13 = onResponseError + 29;
        AppsFlyerConversionListener = i13 % 128;
        int i14 = i13 % 2;
        return valueOf().values().AFInAppEventType(str);
    }

    public final AFd1mSDK AFInAppEventParameterName(Context context) {
        AFc1zSDK aFc1zSDK = this.onValidateInAppFailure;
        if (context != null) {
            aFc1zSDK.AFInAppEventType.valueOf = context.getApplicationContext();
        }
        Context context2 = this.onValidateInAppFailure.AFInAppEventType.valueOf;
        if (context2 != null) {
            return new AFb1bSDK(AFKeystoreWrapper(context2));
        }
        throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001a, code lost:
    
        r1 = r6.getIntent();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        if (r1 == null) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0020, code lost:
    
        r3 = r1.getExtras();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0024, code lost:
    
        if (r3 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0026, code lost:
    
        r4 = r3.getString("af");
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002a, code lost:
    
        if (r4 == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0046, code lost:
    
        r6 = com.appsflyer.internal.AFb1zSDK.AppsFlyerConversionListener + com.google.android.gms.location.LocationRequest.PRIORITY_NO_POWER;
        com.appsflyer.internal.AFb1zSDK.onResponseError = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x002c, code lost:
    
        com.appsflyer.AFLogger.afInfoLog("Push Notification received af payload = ".concat(r4));
        r3.remove("af");
        r6.setIntent(r1.putExtras(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0040, code lost:
    
        r6 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        com.appsflyer.AFLogger.afErrorLog(r6.getMessage(), r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0045, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0042, code lost:
    
        r6 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0043, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0018, code lost:
    
        if (r6 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0013, code lost:
    
        if (r6 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0016, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0064 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String AFInAppEventParameterName(Activity activity) {
        String str;
        int i10 = onResponseError + 51;
        AppsFlyerConversionListener = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 40 / 0;
        }
        int i12 = onResponseError + 79;
        AppsFlyerConversionListener = i12 % 128;
        if (i12 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        if (r3.containsKey("meta") != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0016, code lost:
    
        if (r3.containsKey("meta") != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x003a, code lost:
    
        r0 = new java.util.HashMap();
        r3.put("meta", r0);
        r3 = com.appsflyer.internal.AFb1zSDK.onResponseError + 121;
        com.appsflyer.internal.AFb1zSDK.AppsFlyerConversionListener = r3 % 128;
        r3 = r3 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x004d, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001f, code lost:
    
        r0 = com.appsflyer.internal.AFb1zSDK.onResponseError + 57;
        com.appsflyer.internal.AFb1zSDK.AppsFlyerConversionListener = r0 % 128;
        r0 = r0 % 2;
        r3 = (java.util.Map) r3.get("meta");
        r0 = com.appsflyer.internal.AFb1zSDK.onResponseError + 49;
        com.appsflyer.internal.AFb1zSDK.AppsFlyerConversionListener = r0 % 128;
        r0 = r0 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:?, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Map<String, Object> AFInAppEventType(Map<String, Object> map) {
        int i10 = onResponseError + 17;
        AppsFlyerConversionListener = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 36 / 0;
        }
    }

    @Deprecated
    public static String AFKeystoreWrapper(HttpURLConnection httpURLConnection) {
        InputStreamReader inputStreamReader;
        String obj;
        Object obj2;
        StringBuilder sb2 = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            try {
                InputStream errorStream = httpURLConnection.getErrorStream();
                if (errorStream == null) {
                    int i10 = onResponseError + 51;
                    AppsFlyerConversionListener = i10 % 128;
                    if (i10 % 2 == 0) {
                        httpURLConnection.getInputStream();
                        throw null;
                    }
                    errorStream = httpURLConnection.getInputStream();
                }
                inputStreamReader = new InputStreamReader(errorStream);
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                    int i11 = onResponseError + 103;
                    AppsFlyerConversionListener = i11 % 128;
                    int i12 = i11 % 2;
                    boolean z10 = false;
                    while (true) {
                        try {
                            String readLine = bufferedReader2.readLine();
                            if (readLine == null) {
                                break;
                            }
                            int i13 = AppsFlyerConversionListener + 15;
                            int i14 = i13 % 128;
                            onResponseError = i14;
                            int i15 = i13 % 2;
                            if (z10) {
                                int i16 = i14 + 87;
                                AppsFlyerConversionListener = i16 % 128;
                                int i17 = i16 % 2;
                                obj2 = '\n';
                            } else {
                                obj2 = "";
                            }
                            sb2.append(obj2);
                            sb2.append(readLine);
                            z10 = true;
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            try {
                                StringBuilder sb3 = new StringBuilder("Could not read connection response from: ");
                                sb3.append(httpURLConnection.getURL().toString());
                                AFLogger.afErrorLog(sb3.toString(), th);
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                if (inputStreamReader != null) {
                                    int i18 = onResponseError + 107;
                                    AppsFlyerConversionListener = i18 % 128;
                                    int i19 = i18 % 2;
                                    inputStreamReader.close();
                                }
                                obj = sb2.toString();
                                new JSONObject(obj);
                                return obj;
                            } catch (Throwable th2) {
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (Throwable th3) {
                                        AFLogger.afErrorLogForExcManagerOnly("readServerResponse error", th3);
                                        throw th2;
                                    }
                                }
                                if (inputStreamReader != null) {
                                    int i20 = AppsFlyerConversionListener + 39;
                                    onResponseError = i20 % 128;
                                    int i21 = i20 % 2;
                                    inputStreamReader.close();
                                }
                                throw th2;
                            }
                        }
                    }
                    bufferedReader2.close();
                    inputStreamReader.close();
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                AFLogger.afErrorLogForExcManagerOnly("readServerResponse error", th5);
            }
        } catch (Throwable th6) {
            th = th6;
            inputStreamReader = null;
        }
        obj = sb2.toString();
        try {
            new JSONObject(obj);
            return obj;
        } catch (JSONException e10) {
            AFLogger.afErrorLogForExcManagerOnly("error while parsing readServerResponse", e10);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("string_response", obj);
                return jSONObject.toString();
            } catch (JSONException e11) {
                AFLogger.afErrorLogForExcManagerOnly("RESPONSE_NOT_JSON error", e11);
                return new JSONObject().toString();
            }
        }
    }

    private static String values(String str) {
        int indexOf;
        int i10 = AppsFlyerConversionListener + 95;
        onResponseError = i10 % 128;
        if (i10 % 2 == 0 ? (indexOf = str.indexOf(63)) != -1 : (indexOf = str.indexOf(19)) != -1) {
            return str.substring(indexOf);
        }
        int i11 = AppsFlyerConversionListener + 93;
        onResponseError = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 96 / 0;
        }
        return "";
    }

    public final void valueOf(Context context) {
        int i10 = onResponseError;
        int i11 = i10 + 93;
        AppsFlyerConversionListener = i11 % 128;
        int i12 = i11 % 2;
        AFc1zSDK aFc1zSDK = this.onValidateInAppFailure;
        if (context != null) {
            int i13 = i10 + 29;
            AppsFlyerConversionListener = i13 % 128;
            int i14 = i13 % 2;
            AFc1xSDK aFc1xSDK = aFc1zSDK.AFInAppEventType;
            if (context != null) {
                aFc1xSDK.valueOf = context.getApplicationContext();
            }
        }
    }

    private static String AFInAppEventParameterName(String str) {
        String string;
        int i10 = onResponseError + 47;
        AppsFlyerConversionListener = i10 % 128;
        if (i10 % 2 == 0) {
            string = AppsFlyerProperties.getInstance().getString(str);
            int i11 = 75 / 0;
        } else {
            string = AppsFlyerProperties.getInstance().getString(str);
        }
        int i12 = onResponseError + 117;
        AppsFlyerConversionListener = i12 % 128;
        if (i12 % 2 == 0) {
            int i13 = 65 / 0;
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void AFInAppEventType(Context context, Intent intent) {
        AFc1zSDK aFc1zSDK = this.onValidateInAppFailure;
        if (context != null) {
            aFc1zSDK.AFInAppEventType.valueOf = context.getApplicationContext();
        }
        AFa1sSDK.AFInAppEventType();
        Context context2 = this.onValidateInAppFailure.AFInAppEventType.valueOf;
        if (context2 == null) {
            throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
        }
        AFb1bSDK aFb1bSDK = new AFb1bSDK(AFKeystoreWrapper(context2));
        Uri values2 = AFa1sSDK.values(intent);
        boolean z10 = (values2 == null || values2.toString().isEmpty()) ? false : true;
        if (!aFb1bSDK.values("ddl_sent") || z10) {
            AFa1sSDK.AFInAppEventType().AFInAppEventType(new HashMap(), intent, context);
        } else {
            AFb1kSDK.AFKeystoreWrapper("No direct deep link", null);
        }
    }

    private static void AFKeystoreWrapper(byte b10, String str, int i10, Object[] objArr) {
        int i11;
        String str2;
        char[] cArr = str;
        if (str != null) {
            cArr = str.toCharArray();
        }
        char[] cArr2 = cArr;
        synchronized (AFf1iSDK.afErrorLog) {
            try {
                char[] cArr3 = onValidateInApp;
                char c10 = AppsFlyerInAppPurchaseValidatorListener;
                char[] cArr4 = new char[i10];
                if (i10 % 2 != 0) {
                    i11 = i10 - 1;
                    cArr4[i11] = (char) (cArr2[i11] - b10);
                } else {
                    i11 = i10;
                }
                if (i11 > 1) {
                    AFf1iSDK.valueOf = 0;
                    while (true) {
                        int i12 = AFf1iSDK.valueOf;
                        if (i12 >= i11) {
                            break;
                        }
                        AFf1iSDK.AFInAppEventParameterName = cArr2[i12];
                        AFf1iSDK.values = cArr2[AFf1iSDK.valueOf + 1];
                        if (AFf1iSDK.AFInAppEventParameterName == AFf1iSDK.values) {
                            cArr4[AFf1iSDK.valueOf] = (char) (AFf1iSDK.AFInAppEventParameterName - b10);
                            cArr4[AFf1iSDK.valueOf + 1] = (char) (AFf1iSDK.values - b10);
                        } else {
                            AFf1iSDK.AFKeystoreWrapper = AFf1iSDK.AFInAppEventParameterName / c10;
                            AFf1iSDK.afDebugLog = AFf1iSDK.AFInAppEventParameterName % c10;
                            AFf1iSDK.AFInAppEventType = AFf1iSDK.values / c10;
                            AFf1iSDK.afInfoLog = AFf1iSDK.values % c10;
                            if (AFf1iSDK.afDebugLog == AFf1iSDK.afInfoLog) {
                                AFf1iSDK.AFKeystoreWrapper = ((AFf1iSDK.AFKeystoreWrapper + c10) - 1) % c10;
                                AFf1iSDK.AFInAppEventType = ((AFf1iSDK.AFInAppEventType + c10) - 1) % c10;
                                int i13 = (AFf1iSDK.AFKeystoreWrapper * c10) + AFf1iSDK.afDebugLog;
                                int i14 = (AFf1iSDK.AFInAppEventType * c10) + AFf1iSDK.afInfoLog;
                                int i15 = AFf1iSDK.valueOf;
                                cArr4[i15] = cArr3[i13];
                                cArr4[i15 + 1] = cArr3[i14];
                            } else if (AFf1iSDK.AFKeystoreWrapper == AFf1iSDK.AFInAppEventType) {
                                AFf1iSDK.afDebugLog = ((AFf1iSDK.afDebugLog + c10) - 1) % c10;
                                AFf1iSDK.afInfoLog = ((AFf1iSDK.afInfoLog + c10) - 1) % c10;
                                int i16 = (AFf1iSDK.AFKeystoreWrapper * c10) + AFf1iSDK.afDebugLog;
                                int i17 = (AFf1iSDK.AFInAppEventType * c10) + AFf1iSDK.afInfoLog;
                                int i18 = AFf1iSDK.valueOf;
                                cArr4[i18] = cArr3[i16];
                                cArr4[i18 + 1] = cArr3[i17];
                            } else {
                                int i19 = (AFf1iSDK.AFKeystoreWrapper * c10) + AFf1iSDK.afInfoLog;
                                int i20 = (AFf1iSDK.AFInAppEventType * c10) + AFf1iSDK.afDebugLog;
                                int i21 = AFf1iSDK.valueOf;
                                cArr4[i21] = cArr3[i19];
                                cArr4[i21 + 1] = cArr3[i20];
                            }
                        }
                        AFf1iSDK.valueOf += 2;
                    }
                }
                for (int i22 = 0; i22 < i10; i22++) {
                    cArr4[i22] = (char) (cArr4[i22] ^ 13722);
                }
                str2 = new String(cArr4);
            } catch (Throwable th) {
                throw th;
            }
        }
        objArr[0] = str2;
    }

    public static String values(SimpleDateFormat simpleDateFormat, long j10) {
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        String format = simpleDateFormat.format(new Date(j10));
        int i10 = AppsFlyerConversionListener + 49;
        onResponseError = i10 % 128;
        int i11 = i10 % 2;
        return format;
    }

    public final void valueOf(Context context, Intent intent) {
        if (intent.getStringExtra("appsflyer_preinstall") != null) {
            valueOf(intent.getStringExtra("appsflyer_preinstall"));
        }
        AFLogger.afInfoLog("****** onReceive called *******");
        AppsFlyerProperties.getInstance();
        String stringExtra = intent.getStringExtra("referrer");
        AFLogger.afInfoLog("Play store referrer: ".concat(String.valueOf(stringExtra)));
        if (stringExtra != null) {
            int i10 = AppsFlyerConversionListener + 23;
            onResponseError = i10 % 128;
            if (i10 % 2 != 0) {
                AFInAppEventParameterName(context).values("referrer", stringExtra);
                AppsFlyerProperties appsFlyerProperties = AppsFlyerProperties.getInstance();
                appsFlyerProperties.set("AF_REFERRER", stringExtra);
                appsFlyerProperties.AFInAppEventParameterName = stringExtra;
                AppsFlyerProperties.getInstance().AFInAppEventParameterName();
                throw null;
            }
            AFInAppEventParameterName(context).values("referrer", stringExtra);
            AppsFlyerProperties appsFlyerProperties2 = AppsFlyerProperties.getInstance();
            appsFlyerProperties2.set("AF_REFERRER", stringExtra);
            appsFlyerProperties2.AFInAppEventParameterName = stringExtra;
            if (AppsFlyerProperties.getInstance().AFInAppEventParameterName()) {
                AFLogger.afInfoLog("onReceive: isLaunchCalled");
                values(context, AFe1ySDK.onReceive);
                AFKeystoreWrapper(context, stringExtra);
            }
        }
        int i11 = AppsFlyerConversionListener + 55;
        onResponseError = i11 % 128;
        int i12 = i11 % 2;
    }

    private void AFInAppEventType(Context context, String str, Map<String, Object> map) {
        AFe1tSDK aFe1tSDK = new AFe1tSDK();
        if (context != null) {
            int i10 = onResponseError + 11;
            AppsFlyerConversionListener = i10 % 128;
            int i11 = i10 % 2;
            aFe1tSDK.valueOf = (Application) context.getApplicationContext();
        }
        aFe1tSDK.afDebugLog = str;
        aFe1tSDK.AFKeystoreWrapper = map;
        Activity activity = null;
        if (!(!(context instanceof Activity))) {
            int i12 = onResponseError + 99;
            AppsFlyerConversionListener = i12 % 128;
            if (i12 % 2 == 0) {
                throw null;
            }
            activity = (Activity) context;
        }
        AFInAppEventParameterName(aFe1tSDK, activity);
    }

    private void AFKeystoreWrapper(Context context, String str) {
        AFe1qSDK aFe1qSDK = new AFe1qSDK();
        if (context != null) {
            aFe1qSDK.valueOf = (Application) context.getApplicationContext();
        }
        AFa1qSDK AFInAppEventParameterName2 = aFe1qSDK.AFInAppEventParameterName(this.onValidateInAppFailure.values().valueOf.AFInAppEventType("appsFlyerCount"));
        AFInAppEventParameterName2.afRDLog = str;
        if (str != null) {
            int i10 = AppsFlyerConversionListener + 111;
            onResponseError = i10 % 128;
            int i11 = i10 % 2;
            int length = str.length();
            if (i11 != 0) {
                if (length <= 4) {
                    return;
                }
            } else if (length <= 5) {
                return;
            }
            if (AFInAppEventParameterName(AFInAppEventParameterName2, AFKeystoreWrapper(context))) {
                AFKeystoreWrapper(this.onValidateInAppFailure.AFInAppEventParameterName(), new AFa1zSDK(this, AFInAppEventParameterName2, (byte) 0), 5L, TimeUnit.MILLISECONDS);
                int i12 = AppsFlyerConversionListener + 15;
                onResponseError = i12 % 128;
                int i13 = i12 % 2;
            }
        }
    }

    private String values(SimpleDateFormat simpleDateFormat, Context context) {
        String str;
        int i10 = onResponseError + 121;
        AppsFlyerConversionListener = i10 % 128;
        if (i10 % 2 == 0) {
            AFKeystoreWrapper(context).getString("appsFlyerFirstInstall", null);
            throw null;
        }
        String string = AFKeystoreWrapper(context).getString("appsFlyerFirstInstall", null);
        if (string == null) {
            if (afInfoLog(context)) {
                AFLogger.afDebugLog("AppsFlyer: first launch detected");
                str = simpleDateFormat.format(new Date());
            } else {
                str = "";
            }
            string = str;
            AFInAppEventParameterName(context).values("appsFlyerFirstInstall", string);
        }
        AFLogger.afInfoLog("AppsFlyer: first launch date: ".concat(String.valueOf(string)));
        int i11 = AppsFlyerConversionListener + 117;
        onResponseError = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 29 / 0;
        }
        return string;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(106:0|1|(1:3)|4|(1:326)(1:8)|9|(1:11)|12|13|(3:15|(1:17)(1:321)|18)(1:322)|19|20|(3:21|22|(1:24))|26|27|(1:29)|30|(1:32)|33|(1:37)|39|(18:41|(8:43|(1:45)|46|(1:48)(1:57)|49|(1:53)|54|(1:56))|58|(1:60)|61|62|(1:64)|65|(1:67)|68|(1:72)|73|(1:75)|76|77|(1:79)(1:313)|80|(5:82|83|(1:85)|86|(1:88)))(1:314)|89|(1:94)|95|(1:97)|98|99|(1:101)|103|104|(1:108)|109|(1:113)|114|(1:116)|117|(1:119)|120|(1:122)|123|(2:301|(2:306|307)(1:305))(1:127)|128|(1:130)|131|(1:133)(60:298|(1:300)|(1:136)|137|(1:139)|140|(3:142|(1:144)|145)|146|(1:148)|149|(5:281|282|284|285|(1:287))|151|152|153|(1:155)|157|158|159|160|162|163|164|165|166|168|169|(2:257|258)|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|(1:189)|(4:191|(2:193|(1:195)(1:196))|197|198)|(6:228|229|230|(1:232)(1:236)|233|234)|200|(3:202|(1:204)(1:206)|205)|207|(1:209)|210|(1:212)(1:227)|213|(1:216)|217|(1:219)|220|(1:224)|225)|134|(0)|137|(0)|140|(0)|146|(0)|149|(0)|151|152|153|(0)|157|158|159|160|162|163|164|165|166|168|169|(0)|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|(0)|(0)|(0)|200|(0)|207|(0)|210|(0)(0)|213|(1:216)|217|(0)|220|(2:222|224)|225|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(108:0|1|(1:3)|4|(1:326)(1:8)|9|(1:11)|12|13|(3:15|(1:17)(1:321)|18)(1:322)|19|20|21|22|(1:24)|26|27|(1:29)|30|(1:32)|33|(1:37)|39|(18:41|(8:43|(1:45)|46|(1:48)(1:57)|49|(1:53)|54|(1:56))|58|(1:60)|61|62|(1:64)|65|(1:67)|68|(1:72)|73|(1:75)|76|77|(1:79)(1:313)|80|(5:82|83|(1:85)|86|(1:88)))(1:314)|89|(1:94)|95|(1:97)|98|99|(1:101)|103|104|(1:108)|109|(1:113)|114|(1:116)|117|(1:119)|120|(1:122)|123|(2:301|(2:306|307)(1:305))(1:127)|128|(1:130)|131|(1:133)(60:298|(1:300)|(1:136)|137|(1:139)|140|(3:142|(1:144)|145)|146|(1:148)|149|(5:281|282|284|285|(1:287))|151|152|153|(1:155)|157|158|159|160|162|163|164|165|166|168|169|(2:257|258)|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|(1:189)|(4:191|(2:193|(1:195)(1:196))|197|198)|(6:228|229|230|(1:232)(1:236)|233|234)|200|(3:202|(1:204)(1:206)|205)|207|(1:209)|210|(1:212)(1:227)|213|(1:216)|217|(1:219)|220|(1:224)|225)|134|(0)|137|(0)|140|(0)|146|(0)|149|(0)|151|152|153|(0)|157|158|159|160|162|163|164|165|166|168|169|(0)|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|(0)|(0)|(0)|200|(0)|207|(0)|210|(0)(0)|213|(1:216)|217|(0)|220|(2:222|224)|225|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(69:0|1|(1:3)|4|(1:326)(1:8)|9|(1:11)|(38:12|13|(3:15|(1:17)(1:321)|18)(1:322)|19|20|(3:21|22|(1:24))|26|27|(1:29)|30|(1:32)|33|(1:37)|39|(18:41|(8:43|(1:45)|46|(1:48)(1:57)|49|(1:53)|54|(1:56))|58|(1:60)|61|62|(1:64)|65|(1:67)|68|(1:72)|73|(1:75)|76|77|(1:79)(1:313)|80|(5:82|83|(1:85)|86|(1:88)))(1:314)|89|(1:94)|95|(1:97)|98|99|(1:101)|103|104|(1:108)|109|(1:113)|114|(1:116)|117|(1:119)|120|(1:122)|123|(2:301|(2:306|307)(1:305))(1:127)|128|(1:130)|131)|(1:133)(60:298|(1:300)|(1:136)|137|(1:139)|140|(3:142|(1:144)|145)|146|(1:148)|149|(5:281|282|284|285|(1:287))|151|152|153|(1:155)|157|158|159|160|162|163|164|165|166|168|169|(2:257|258)|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|(1:189)|(4:191|(2:193|(1:195)(1:196))|197|198)|(6:228|229|230|(1:232)(1:236)|233|234)|200|(3:202|(1:204)(1:206)|205)|207|(1:209)|210|(1:212)(1:227)|213|(1:216)|217|(1:219)|220|(1:224)|225)|134|(0)|137|(0)|140|(0)|146|(0)|149|(0)|151|152|153|(0)|157|158|159|160|162|163|164|165|166|168|169|(0)|171|172|173|174|175|176|177|178|179|180|181|182|183|184|185|186|187|(0)|(0)|(0)|200|(0)|207|(0)|210|(0)(0)|213|(1:216)|217|(0)|220|(2:222|224)|225|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x0599, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x059a, code lost:
    
        r3 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x059c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x059d, code lost:
    
        r4 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x05a0, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x05a1, code lost:
    
        r23 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x05a4, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x05a5, code lost:
    
        r23 = r7;
        r22 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x05aa, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x05ab, code lost:
    
        r23 = r7;
        r22 = r9;
        r4 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x05b1, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x05b2, code lost:
    
        r23 = r7;
        r22 = r9;
        r4 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x04f6, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x04f8, code lost:
    
        com.appsflyer.AFLogger.afErrorLog("Exception while collecting install date. ", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x04bf, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x04c1, code lost:
    
        com.appsflyer.AFLogger.afErrorLog("Exception while collecting country name. ", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x04aa, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x04ac, code lost:
    
        com.appsflyer.AFLogger.afErrorLog("Exception while collecting display language code. ", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x0495, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x0497, code lost:
    
        com.appsflyer.AFLogger.afErrorLog("Exception while collecting display language name. ", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x0470, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x0472, code lost:
    
        r4 = new java.lang.StringBuilder("ERROR: could not get uid ");
        r4.append(r0.getMessage());
        com.appsflyer.AFLogger.afErrorLog(r4.toString(), r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03c1 A[Catch: all -> 0x00c8, TryCatch #7 {all -> 0x00c8, blocks: (B:13:0x00b6, B:15:0x00bc, B:18:0x00cd, B:19:0x00d4, B:20:0x00db, B:22:0x00e3, B:24:0x00f6, B:27:0x010e, B:29:0x012a, B:30:0x0133, B:32:0x013b, B:33:0x0140, B:35:0x0146, B:37:0x014e, B:39:0x0159, B:41:0x01e2, B:43:0x01e8, B:45:0x01ee, B:46:0x01fb, B:48:0x0202, B:49:0x0208, B:51:0x0214, B:53:0x021b, B:54:0x0222, B:56:0x0228, B:57:0x020b, B:58:0x022f, B:60:0x0246, B:61:0x024b, B:64:0x0253, B:65:0x0256, B:67:0x025c, B:68:0x025f, B:70:0x0269, B:72:0x026f, B:73:0x0272, B:75:0x027a, B:76:0x0283, B:80:0x0294, B:82:0x029f, B:85:0x02a9, B:86:0x02ae, B:88:0x02b6, B:89:0x02ca, B:92:0x02da, B:94:0x02e4, B:95:0x02ee, B:97:0x02f6, B:99:0x02fb, B:101:0x0309, B:104:0x031b, B:106:0x0321, B:108:0x0327, B:109:0x032a, B:111:0x0338, B:113:0x0342, B:114:0x0347, B:116:0x034d, B:117:0x0356, B:119:0x035c, B:120:0x0365, B:122:0x036b, B:125:0x0378, B:127:0x037e, B:128:0x0397, B:130:0x039d, B:131:0x03a2, B:134:0x03ac, B:136:0x03c1, B:137:0x03cd, B:139:0x03d3, B:140:0x03dc, B:142:0x03e4, B:144:0x03eb, B:145:0x0401, B:146:0x0406, B:148:0x040e, B:149:0x0413, B:287:0x0457, B:291:0x044b, B:151:0x045c, B:153:0x045f, B:155:0x046a, B:158:0x0487, B:160:0x049c, B:163:0x04b1, B:164:0x04c6, B:166:0x04dd, B:187:0x05be, B:189:0x05db, B:191:0x05e4, B:193:0x05e8, B:195:0x05f0, B:196:0x05f7, B:198:0x060d, B:229:0x0618, B:232:0x062d, B:233:0x0636, B:234:0x0640, B:200:0x065e, B:202:0x0664, B:205:0x0672, B:207:0x0679, B:209:0x0683, B:210:0x0695, B:213:0x06b6, B:216:0x06c6, B:217:0x06ca, B:219:0x070c, B:220:0x071c, B:222:0x07bd, B:224:0x07c1, B:239:0x0644, B:243:0x05b8, B:266:0x04f8, B:270:0x04c1, B:273:0x04ac, B:277:0x0497, B:280:0x0472, B:297:0x0442, B:298:0x03b0, B:300:0x03b8, B:301:0x0384, B:303:0x038e, B:305:0x0394, B:306:0x07c7, B:312:0x0315, B:313:0x028c, B:314:0x02c7, B:317:0x0154, B:320:0x0109, B:282:0x0429, B:285:0x042d), top: B:12:0x00b6, inners: #1, #2, #3, #6, #9, #10, #12, #13, #14, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03d3 A[Catch: all -> 0x00c8, TryCatch #7 {all -> 0x00c8, blocks: (B:13:0x00b6, B:15:0x00bc, B:18:0x00cd, B:19:0x00d4, B:20:0x00db, B:22:0x00e3, B:24:0x00f6, B:27:0x010e, B:29:0x012a, B:30:0x0133, B:32:0x013b, B:33:0x0140, B:35:0x0146, B:37:0x014e, B:39:0x0159, B:41:0x01e2, B:43:0x01e8, B:45:0x01ee, B:46:0x01fb, B:48:0x0202, B:49:0x0208, B:51:0x0214, B:53:0x021b, B:54:0x0222, B:56:0x0228, B:57:0x020b, B:58:0x022f, B:60:0x0246, B:61:0x024b, B:64:0x0253, B:65:0x0256, B:67:0x025c, B:68:0x025f, B:70:0x0269, B:72:0x026f, B:73:0x0272, B:75:0x027a, B:76:0x0283, B:80:0x0294, B:82:0x029f, B:85:0x02a9, B:86:0x02ae, B:88:0x02b6, B:89:0x02ca, B:92:0x02da, B:94:0x02e4, B:95:0x02ee, B:97:0x02f6, B:99:0x02fb, B:101:0x0309, B:104:0x031b, B:106:0x0321, B:108:0x0327, B:109:0x032a, B:111:0x0338, B:113:0x0342, B:114:0x0347, B:116:0x034d, B:117:0x0356, B:119:0x035c, B:120:0x0365, B:122:0x036b, B:125:0x0378, B:127:0x037e, B:128:0x0397, B:130:0x039d, B:131:0x03a2, B:134:0x03ac, B:136:0x03c1, B:137:0x03cd, B:139:0x03d3, B:140:0x03dc, B:142:0x03e4, B:144:0x03eb, B:145:0x0401, B:146:0x0406, B:148:0x040e, B:149:0x0413, B:287:0x0457, B:291:0x044b, B:151:0x045c, B:153:0x045f, B:155:0x046a, B:158:0x0487, B:160:0x049c, B:163:0x04b1, B:164:0x04c6, B:166:0x04dd, B:187:0x05be, B:189:0x05db, B:191:0x05e4, B:193:0x05e8, B:195:0x05f0, B:196:0x05f7, B:198:0x060d, B:229:0x0618, B:232:0x062d, B:233:0x0636, B:234:0x0640, B:200:0x065e, B:202:0x0664, B:205:0x0672, B:207:0x0679, B:209:0x0683, B:210:0x0695, B:213:0x06b6, B:216:0x06c6, B:217:0x06ca, B:219:0x070c, B:220:0x071c, B:222:0x07bd, B:224:0x07c1, B:239:0x0644, B:243:0x05b8, B:266:0x04f8, B:270:0x04c1, B:273:0x04ac, B:277:0x0497, B:280:0x0472, B:297:0x0442, B:298:0x03b0, B:300:0x03b8, B:301:0x0384, B:303:0x038e, B:305:0x0394, B:306:0x07c7, B:312:0x0315, B:313:0x028c, B:314:0x02c7, B:317:0x0154, B:320:0x0109, B:282:0x0429, B:285:0x042d), top: B:12:0x00b6, inners: #1, #2, #3, #6, #9, #10, #12, #13, #14, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03e4 A[Catch: all -> 0x00c8, TryCatch #7 {all -> 0x00c8, blocks: (B:13:0x00b6, B:15:0x00bc, B:18:0x00cd, B:19:0x00d4, B:20:0x00db, B:22:0x00e3, B:24:0x00f6, B:27:0x010e, B:29:0x012a, B:30:0x0133, B:32:0x013b, B:33:0x0140, B:35:0x0146, B:37:0x014e, B:39:0x0159, B:41:0x01e2, B:43:0x01e8, B:45:0x01ee, B:46:0x01fb, B:48:0x0202, B:49:0x0208, B:51:0x0214, B:53:0x021b, B:54:0x0222, B:56:0x0228, B:57:0x020b, B:58:0x022f, B:60:0x0246, B:61:0x024b, B:64:0x0253, B:65:0x0256, B:67:0x025c, B:68:0x025f, B:70:0x0269, B:72:0x026f, B:73:0x0272, B:75:0x027a, B:76:0x0283, B:80:0x0294, B:82:0x029f, B:85:0x02a9, B:86:0x02ae, B:88:0x02b6, B:89:0x02ca, B:92:0x02da, B:94:0x02e4, B:95:0x02ee, B:97:0x02f6, B:99:0x02fb, B:101:0x0309, B:104:0x031b, B:106:0x0321, B:108:0x0327, B:109:0x032a, B:111:0x0338, B:113:0x0342, B:114:0x0347, B:116:0x034d, B:117:0x0356, B:119:0x035c, B:120:0x0365, B:122:0x036b, B:125:0x0378, B:127:0x037e, B:128:0x0397, B:130:0x039d, B:131:0x03a2, B:134:0x03ac, B:136:0x03c1, B:137:0x03cd, B:139:0x03d3, B:140:0x03dc, B:142:0x03e4, B:144:0x03eb, B:145:0x0401, B:146:0x0406, B:148:0x040e, B:149:0x0413, B:287:0x0457, B:291:0x044b, B:151:0x045c, B:153:0x045f, B:155:0x046a, B:158:0x0487, B:160:0x049c, B:163:0x04b1, B:164:0x04c6, B:166:0x04dd, B:187:0x05be, B:189:0x05db, B:191:0x05e4, B:193:0x05e8, B:195:0x05f0, B:196:0x05f7, B:198:0x060d, B:229:0x0618, B:232:0x062d, B:233:0x0636, B:234:0x0640, B:200:0x065e, B:202:0x0664, B:205:0x0672, B:207:0x0679, B:209:0x0683, B:210:0x0695, B:213:0x06b6, B:216:0x06c6, B:217:0x06ca, B:219:0x070c, B:220:0x071c, B:222:0x07bd, B:224:0x07c1, B:239:0x0644, B:243:0x05b8, B:266:0x04f8, B:270:0x04c1, B:273:0x04ac, B:277:0x0497, B:280:0x0472, B:297:0x0442, B:298:0x03b0, B:300:0x03b8, B:301:0x0384, B:303:0x038e, B:305:0x0394, B:306:0x07c7, B:312:0x0315, B:313:0x028c, B:314:0x02c7, B:317:0x0154, B:320:0x0109, B:282:0x0429, B:285:0x042d), top: B:12:0x00b6, inners: #1, #2, #3, #6, #9, #10, #12, #13, #14, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x040e A[Catch: all -> 0x00c8, TryCatch #7 {all -> 0x00c8, blocks: (B:13:0x00b6, B:15:0x00bc, B:18:0x00cd, B:19:0x00d4, B:20:0x00db, B:22:0x00e3, B:24:0x00f6, B:27:0x010e, B:29:0x012a, B:30:0x0133, B:32:0x013b, B:33:0x0140, B:35:0x0146, B:37:0x014e, B:39:0x0159, B:41:0x01e2, B:43:0x01e8, B:45:0x01ee, B:46:0x01fb, B:48:0x0202, B:49:0x0208, B:51:0x0214, B:53:0x021b, B:54:0x0222, B:56:0x0228, B:57:0x020b, B:58:0x022f, B:60:0x0246, B:61:0x024b, B:64:0x0253, B:65:0x0256, B:67:0x025c, B:68:0x025f, B:70:0x0269, B:72:0x026f, B:73:0x0272, B:75:0x027a, B:76:0x0283, B:80:0x0294, B:82:0x029f, B:85:0x02a9, B:86:0x02ae, B:88:0x02b6, B:89:0x02ca, B:92:0x02da, B:94:0x02e4, B:95:0x02ee, B:97:0x02f6, B:99:0x02fb, B:101:0x0309, B:104:0x031b, B:106:0x0321, B:108:0x0327, B:109:0x032a, B:111:0x0338, B:113:0x0342, B:114:0x0347, B:116:0x034d, B:117:0x0356, B:119:0x035c, B:120:0x0365, B:122:0x036b, B:125:0x0378, B:127:0x037e, B:128:0x0397, B:130:0x039d, B:131:0x03a2, B:134:0x03ac, B:136:0x03c1, B:137:0x03cd, B:139:0x03d3, B:140:0x03dc, B:142:0x03e4, B:144:0x03eb, B:145:0x0401, B:146:0x0406, B:148:0x040e, B:149:0x0413, B:287:0x0457, B:291:0x044b, B:151:0x045c, B:153:0x045f, B:155:0x046a, B:158:0x0487, B:160:0x049c, B:163:0x04b1, B:164:0x04c6, B:166:0x04dd, B:187:0x05be, B:189:0x05db, B:191:0x05e4, B:193:0x05e8, B:195:0x05f0, B:196:0x05f7, B:198:0x060d, B:229:0x0618, B:232:0x062d, B:233:0x0636, B:234:0x0640, B:200:0x065e, B:202:0x0664, B:205:0x0672, B:207:0x0679, B:209:0x0683, B:210:0x0695, B:213:0x06b6, B:216:0x06c6, B:217:0x06ca, B:219:0x070c, B:220:0x071c, B:222:0x07bd, B:224:0x07c1, B:239:0x0644, B:243:0x05b8, B:266:0x04f8, B:270:0x04c1, B:273:0x04ac, B:277:0x0497, B:280:0x0472, B:297:0x0442, B:298:0x03b0, B:300:0x03b8, B:301:0x0384, B:303:0x038e, B:305:0x0394, B:306:0x07c7, B:312:0x0315, B:313:0x028c, B:314:0x02c7, B:317:0x0154, B:320:0x0109, B:282:0x0429, B:285:0x042d), top: B:12:0x00b6, inners: #1, #2, #3, #6, #9, #10, #12, #13, #14, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x046a A[Catch: all -> 0x00c8, Exception -> 0x0470, TRY_LEAVE, TryCatch #1 {Exception -> 0x0470, blocks: (B:153:0x045f, B:155:0x046a), top: B:152:0x045f, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x05db A[Catch: all -> 0x00c8, TryCatch #7 {all -> 0x00c8, blocks: (B:13:0x00b6, B:15:0x00bc, B:18:0x00cd, B:19:0x00d4, B:20:0x00db, B:22:0x00e3, B:24:0x00f6, B:27:0x010e, B:29:0x012a, B:30:0x0133, B:32:0x013b, B:33:0x0140, B:35:0x0146, B:37:0x014e, B:39:0x0159, B:41:0x01e2, B:43:0x01e8, B:45:0x01ee, B:46:0x01fb, B:48:0x0202, B:49:0x0208, B:51:0x0214, B:53:0x021b, B:54:0x0222, B:56:0x0228, B:57:0x020b, B:58:0x022f, B:60:0x0246, B:61:0x024b, B:64:0x0253, B:65:0x0256, B:67:0x025c, B:68:0x025f, B:70:0x0269, B:72:0x026f, B:73:0x0272, B:75:0x027a, B:76:0x0283, B:80:0x0294, B:82:0x029f, B:85:0x02a9, B:86:0x02ae, B:88:0x02b6, B:89:0x02ca, B:92:0x02da, B:94:0x02e4, B:95:0x02ee, B:97:0x02f6, B:99:0x02fb, B:101:0x0309, B:104:0x031b, B:106:0x0321, B:108:0x0327, B:109:0x032a, B:111:0x0338, B:113:0x0342, B:114:0x0347, B:116:0x034d, B:117:0x0356, B:119:0x035c, B:120:0x0365, B:122:0x036b, B:125:0x0378, B:127:0x037e, B:128:0x0397, B:130:0x039d, B:131:0x03a2, B:134:0x03ac, B:136:0x03c1, B:137:0x03cd, B:139:0x03d3, B:140:0x03dc, B:142:0x03e4, B:144:0x03eb, B:145:0x0401, B:146:0x0406, B:148:0x040e, B:149:0x0413, B:287:0x0457, B:291:0x044b, B:151:0x045c, B:153:0x045f, B:155:0x046a, B:158:0x0487, B:160:0x049c, B:163:0x04b1, B:164:0x04c6, B:166:0x04dd, B:187:0x05be, B:189:0x05db, B:191:0x05e4, B:193:0x05e8, B:195:0x05f0, B:196:0x05f7, B:198:0x060d, B:229:0x0618, B:232:0x062d, B:233:0x0636, B:234:0x0640, B:200:0x065e, B:202:0x0664, B:205:0x0672, B:207:0x0679, B:209:0x0683, B:210:0x0695, B:213:0x06b6, B:216:0x06c6, B:217:0x06ca, B:219:0x070c, B:220:0x071c, B:222:0x07bd, B:224:0x07c1, B:239:0x0644, B:243:0x05b8, B:266:0x04f8, B:270:0x04c1, B:273:0x04ac, B:277:0x0497, B:280:0x0472, B:297:0x0442, B:298:0x03b0, B:300:0x03b8, B:301:0x0384, B:303:0x038e, B:305:0x0394, B:306:0x07c7, B:312:0x0315, B:313:0x028c, B:314:0x02c7, B:317:0x0154, B:320:0x0109, B:282:0x0429, B:285:0x042d), top: B:12:0x00b6, inners: #1, #2, #3, #6, #9, #10, #12, #13, #14, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x05e4 A[Catch: all -> 0x00c8, TryCatch #7 {all -> 0x00c8, blocks: (B:13:0x00b6, B:15:0x00bc, B:18:0x00cd, B:19:0x00d4, B:20:0x00db, B:22:0x00e3, B:24:0x00f6, B:27:0x010e, B:29:0x012a, B:30:0x0133, B:32:0x013b, B:33:0x0140, B:35:0x0146, B:37:0x014e, B:39:0x0159, B:41:0x01e2, B:43:0x01e8, B:45:0x01ee, B:46:0x01fb, B:48:0x0202, B:49:0x0208, B:51:0x0214, B:53:0x021b, B:54:0x0222, B:56:0x0228, B:57:0x020b, B:58:0x022f, B:60:0x0246, B:61:0x024b, B:64:0x0253, B:65:0x0256, B:67:0x025c, B:68:0x025f, B:70:0x0269, B:72:0x026f, B:73:0x0272, B:75:0x027a, B:76:0x0283, B:80:0x0294, B:82:0x029f, B:85:0x02a9, B:86:0x02ae, B:88:0x02b6, B:89:0x02ca, B:92:0x02da, B:94:0x02e4, B:95:0x02ee, B:97:0x02f6, B:99:0x02fb, B:101:0x0309, B:104:0x031b, B:106:0x0321, B:108:0x0327, B:109:0x032a, B:111:0x0338, B:113:0x0342, B:114:0x0347, B:116:0x034d, B:117:0x0356, B:119:0x035c, B:120:0x0365, B:122:0x036b, B:125:0x0378, B:127:0x037e, B:128:0x0397, B:130:0x039d, B:131:0x03a2, B:134:0x03ac, B:136:0x03c1, B:137:0x03cd, B:139:0x03d3, B:140:0x03dc, B:142:0x03e4, B:144:0x03eb, B:145:0x0401, B:146:0x0406, B:148:0x040e, B:149:0x0413, B:287:0x0457, B:291:0x044b, B:151:0x045c, B:153:0x045f, B:155:0x046a, B:158:0x0487, B:160:0x049c, B:163:0x04b1, B:164:0x04c6, B:166:0x04dd, B:187:0x05be, B:189:0x05db, B:191:0x05e4, B:193:0x05e8, B:195:0x05f0, B:196:0x05f7, B:198:0x060d, B:229:0x0618, B:232:0x062d, B:233:0x0636, B:234:0x0640, B:200:0x065e, B:202:0x0664, B:205:0x0672, B:207:0x0679, B:209:0x0683, B:210:0x0695, B:213:0x06b6, B:216:0x06c6, B:217:0x06ca, B:219:0x070c, B:220:0x071c, B:222:0x07bd, B:224:0x07c1, B:239:0x0644, B:243:0x05b8, B:266:0x04f8, B:270:0x04c1, B:273:0x04ac, B:277:0x0497, B:280:0x0472, B:297:0x0442, B:298:0x03b0, B:300:0x03b8, B:301:0x0384, B:303:0x038e, B:305:0x0394, B:306:0x07c7, B:312:0x0315, B:313:0x028c, B:314:0x02c7, B:317:0x0154, B:320:0x0109, B:282:0x0429, B:285:0x042d), top: B:12:0x00b6, inners: #1, #2, #3, #6, #9, #10, #12, #13, #14, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0664 A[Catch: all -> 0x00c8, TryCatch #7 {all -> 0x00c8, blocks: (B:13:0x00b6, B:15:0x00bc, B:18:0x00cd, B:19:0x00d4, B:20:0x00db, B:22:0x00e3, B:24:0x00f6, B:27:0x010e, B:29:0x012a, B:30:0x0133, B:32:0x013b, B:33:0x0140, B:35:0x0146, B:37:0x014e, B:39:0x0159, B:41:0x01e2, B:43:0x01e8, B:45:0x01ee, B:46:0x01fb, B:48:0x0202, B:49:0x0208, B:51:0x0214, B:53:0x021b, B:54:0x0222, B:56:0x0228, B:57:0x020b, B:58:0x022f, B:60:0x0246, B:61:0x024b, B:64:0x0253, B:65:0x0256, B:67:0x025c, B:68:0x025f, B:70:0x0269, B:72:0x026f, B:73:0x0272, B:75:0x027a, B:76:0x0283, B:80:0x0294, B:82:0x029f, B:85:0x02a9, B:86:0x02ae, B:88:0x02b6, B:89:0x02ca, B:92:0x02da, B:94:0x02e4, B:95:0x02ee, B:97:0x02f6, B:99:0x02fb, B:101:0x0309, B:104:0x031b, B:106:0x0321, B:108:0x0327, B:109:0x032a, B:111:0x0338, B:113:0x0342, B:114:0x0347, B:116:0x034d, B:117:0x0356, B:119:0x035c, B:120:0x0365, B:122:0x036b, B:125:0x0378, B:127:0x037e, B:128:0x0397, B:130:0x039d, B:131:0x03a2, B:134:0x03ac, B:136:0x03c1, B:137:0x03cd, B:139:0x03d3, B:140:0x03dc, B:142:0x03e4, B:144:0x03eb, B:145:0x0401, B:146:0x0406, B:148:0x040e, B:149:0x0413, B:287:0x0457, B:291:0x044b, B:151:0x045c, B:153:0x045f, B:155:0x046a, B:158:0x0487, B:160:0x049c, B:163:0x04b1, B:164:0x04c6, B:166:0x04dd, B:187:0x05be, B:189:0x05db, B:191:0x05e4, B:193:0x05e8, B:195:0x05f0, B:196:0x05f7, B:198:0x060d, B:229:0x0618, B:232:0x062d, B:233:0x0636, B:234:0x0640, B:200:0x065e, B:202:0x0664, B:205:0x0672, B:207:0x0679, B:209:0x0683, B:210:0x0695, B:213:0x06b6, B:216:0x06c6, B:217:0x06ca, B:219:0x070c, B:220:0x071c, B:222:0x07bd, B:224:0x07c1, B:239:0x0644, B:243:0x05b8, B:266:0x04f8, B:270:0x04c1, B:273:0x04ac, B:277:0x0497, B:280:0x0472, B:297:0x0442, B:298:0x03b0, B:300:0x03b8, B:301:0x0384, B:303:0x038e, B:305:0x0394, B:306:0x07c7, B:312:0x0315, B:313:0x028c, B:314:0x02c7, B:317:0x0154, B:320:0x0109, B:282:0x0429, B:285:0x042d), top: B:12:0x00b6, inners: #1, #2, #3, #6, #9, #10, #12, #13, #14, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0683 A[Catch: all -> 0x00c8, TryCatch #7 {all -> 0x00c8, blocks: (B:13:0x00b6, B:15:0x00bc, B:18:0x00cd, B:19:0x00d4, B:20:0x00db, B:22:0x00e3, B:24:0x00f6, B:27:0x010e, B:29:0x012a, B:30:0x0133, B:32:0x013b, B:33:0x0140, B:35:0x0146, B:37:0x014e, B:39:0x0159, B:41:0x01e2, B:43:0x01e8, B:45:0x01ee, B:46:0x01fb, B:48:0x0202, B:49:0x0208, B:51:0x0214, B:53:0x021b, B:54:0x0222, B:56:0x0228, B:57:0x020b, B:58:0x022f, B:60:0x0246, B:61:0x024b, B:64:0x0253, B:65:0x0256, B:67:0x025c, B:68:0x025f, B:70:0x0269, B:72:0x026f, B:73:0x0272, B:75:0x027a, B:76:0x0283, B:80:0x0294, B:82:0x029f, B:85:0x02a9, B:86:0x02ae, B:88:0x02b6, B:89:0x02ca, B:92:0x02da, B:94:0x02e4, B:95:0x02ee, B:97:0x02f6, B:99:0x02fb, B:101:0x0309, B:104:0x031b, B:106:0x0321, B:108:0x0327, B:109:0x032a, B:111:0x0338, B:113:0x0342, B:114:0x0347, B:116:0x034d, B:117:0x0356, B:119:0x035c, B:120:0x0365, B:122:0x036b, B:125:0x0378, B:127:0x037e, B:128:0x0397, B:130:0x039d, B:131:0x03a2, B:134:0x03ac, B:136:0x03c1, B:137:0x03cd, B:139:0x03d3, B:140:0x03dc, B:142:0x03e4, B:144:0x03eb, B:145:0x0401, B:146:0x0406, B:148:0x040e, B:149:0x0413, B:287:0x0457, B:291:0x044b, B:151:0x045c, B:153:0x045f, B:155:0x046a, B:158:0x0487, B:160:0x049c, B:163:0x04b1, B:164:0x04c6, B:166:0x04dd, B:187:0x05be, B:189:0x05db, B:191:0x05e4, B:193:0x05e8, B:195:0x05f0, B:196:0x05f7, B:198:0x060d, B:229:0x0618, B:232:0x062d, B:233:0x0636, B:234:0x0640, B:200:0x065e, B:202:0x0664, B:205:0x0672, B:207:0x0679, B:209:0x0683, B:210:0x0695, B:213:0x06b6, B:216:0x06c6, B:217:0x06ca, B:219:0x070c, B:220:0x071c, B:222:0x07bd, B:224:0x07c1, B:239:0x0644, B:243:0x05b8, B:266:0x04f8, B:270:0x04c1, B:273:0x04ac, B:277:0x0497, B:280:0x0472, B:297:0x0442, B:298:0x03b0, B:300:0x03b8, B:301:0x0384, B:303:0x038e, B:305:0x0394, B:306:0x07c7, B:312:0x0315, B:313:0x028c, B:314:0x02c7, B:317:0x0154, B:320:0x0109, B:282:0x0429, B:285:0x042d), top: B:12:0x00b6, inners: #1, #2, #3, #6, #9, #10, #12, #13, #14, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x06c4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x070c A[Catch: all -> 0x00c8, TryCatch #7 {all -> 0x00c8, blocks: (B:13:0x00b6, B:15:0x00bc, B:18:0x00cd, B:19:0x00d4, B:20:0x00db, B:22:0x00e3, B:24:0x00f6, B:27:0x010e, B:29:0x012a, B:30:0x0133, B:32:0x013b, B:33:0x0140, B:35:0x0146, B:37:0x014e, B:39:0x0159, B:41:0x01e2, B:43:0x01e8, B:45:0x01ee, B:46:0x01fb, B:48:0x0202, B:49:0x0208, B:51:0x0214, B:53:0x021b, B:54:0x0222, B:56:0x0228, B:57:0x020b, B:58:0x022f, B:60:0x0246, B:61:0x024b, B:64:0x0253, B:65:0x0256, B:67:0x025c, B:68:0x025f, B:70:0x0269, B:72:0x026f, B:73:0x0272, B:75:0x027a, B:76:0x0283, B:80:0x0294, B:82:0x029f, B:85:0x02a9, B:86:0x02ae, B:88:0x02b6, B:89:0x02ca, B:92:0x02da, B:94:0x02e4, B:95:0x02ee, B:97:0x02f6, B:99:0x02fb, B:101:0x0309, B:104:0x031b, B:106:0x0321, B:108:0x0327, B:109:0x032a, B:111:0x0338, B:113:0x0342, B:114:0x0347, B:116:0x034d, B:117:0x0356, B:119:0x035c, B:120:0x0365, B:122:0x036b, B:125:0x0378, B:127:0x037e, B:128:0x0397, B:130:0x039d, B:131:0x03a2, B:134:0x03ac, B:136:0x03c1, B:137:0x03cd, B:139:0x03d3, B:140:0x03dc, B:142:0x03e4, B:144:0x03eb, B:145:0x0401, B:146:0x0406, B:148:0x040e, B:149:0x0413, B:287:0x0457, B:291:0x044b, B:151:0x045c, B:153:0x045f, B:155:0x046a, B:158:0x0487, B:160:0x049c, B:163:0x04b1, B:164:0x04c6, B:166:0x04dd, B:187:0x05be, B:189:0x05db, B:191:0x05e4, B:193:0x05e8, B:195:0x05f0, B:196:0x05f7, B:198:0x060d, B:229:0x0618, B:232:0x062d, B:233:0x0636, B:234:0x0640, B:200:0x065e, B:202:0x0664, B:205:0x0672, B:207:0x0679, B:209:0x0683, B:210:0x0695, B:213:0x06b6, B:216:0x06c6, B:217:0x06ca, B:219:0x070c, B:220:0x071c, B:222:0x07bd, B:224:0x07c1, B:239:0x0644, B:243:0x05b8, B:266:0x04f8, B:270:0x04c1, B:273:0x04ac, B:277:0x0497, B:280:0x0472, B:297:0x0442, B:298:0x03b0, B:300:0x03b8, B:301:0x0384, B:303:0x038e, B:305:0x0394, B:306:0x07c7, B:312:0x0315, B:313:0x028c, B:314:0x02c7, B:317:0x0154, B:320:0x0109, B:282:0x0429, B:285:0x042d), top: B:12:0x00b6, inners: #1, #2, #3, #6, #9, #10, #12, #13, #14, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x07bd A[Catch: all -> 0x00c8, TryCatch #7 {all -> 0x00c8, blocks: (B:13:0x00b6, B:15:0x00bc, B:18:0x00cd, B:19:0x00d4, B:20:0x00db, B:22:0x00e3, B:24:0x00f6, B:27:0x010e, B:29:0x012a, B:30:0x0133, B:32:0x013b, B:33:0x0140, B:35:0x0146, B:37:0x014e, B:39:0x0159, B:41:0x01e2, B:43:0x01e8, B:45:0x01ee, B:46:0x01fb, B:48:0x0202, B:49:0x0208, B:51:0x0214, B:53:0x021b, B:54:0x0222, B:56:0x0228, B:57:0x020b, B:58:0x022f, B:60:0x0246, B:61:0x024b, B:64:0x0253, B:65:0x0256, B:67:0x025c, B:68:0x025f, B:70:0x0269, B:72:0x026f, B:73:0x0272, B:75:0x027a, B:76:0x0283, B:80:0x0294, B:82:0x029f, B:85:0x02a9, B:86:0x02ae, B:88:0x02b6, B:89:0x02ca, B:92:0x02da, B:94:0x02e4, B:95:0x02ee, B:97:0x02f6, B:99:0x02fb, B:101:0x0309, B:104:0x031b, B:106:0x0321, B:108:0x0327, B:109:0x032a, B:111:0x0338, B:113:0x0342, B:114:0x0347, B:116:0x034d, B:117:0x0356, B:119:0x035c, B:120:0x0365, B:122:0x036b, B:125:0x0378, B:127:0x037e, B:128:0x0397, B:130:0x039d, B:131:0x03a2, B:134:0x03ac, B:136:0x03c1, B:137:0x03cd, B:139:0x03d3, B:140:0x03dc, B:142:0x03e4, B:144:0x03eb, B:145:0x0401, B:146:0x0406, B:148:0x040e, B:149:0x0413, B:287:0x0457, B:291:0x044b, B:151:0x045c, B:153:0x045f, B:155:0x046a, B:158:0x0487, B:160:0x049c, B:163:0x04b1, B:164:0x04c6, B:166:0x04dd, B:187:0x05be, B:189:0x05db, B:191:0x05e4, B:193:0x05e8, B:195:0x05f0, B:196:0x05f7, B:198:0x060d, B:229:0x0618, B:232:0x062d, B:233:0x0636, B:234:0x0640, B:200:0x065e, B:202:0x0664, B:205:0x0672, B:207:0x0679, B:209:0x0683, B:210:0x0695, B:213:0x06b6, B:216:0x06c6, B:217:0x06ca, B:219:0x070c, B:220:0x071c, B:222:0x07bd, B:224:0x07c1, B:239:0x0644, B:243:0x05b8, B:266:0x04f8, B:270:0x04c1, B:273:0x04ac, B:277:0x0497, B:280:0x0472, B:297:0x0442, B:298:0x03b0, B:300:0x03b8, B:301:0x0384, B:303:0x038e, B:305:0x0394, B:306:0x07c7, B:312:0x0315, B:313:0x028c, B:314:0x02c7, B:317:0x0154, B:320:0x0109, B:282:0x0429, B:285:0x042d), top: B:12:0x00b6, inners: #1, #2, #3, #6, #9, #10, #12, #13, #14, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x06b5  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0618 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0514 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0429 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0457 A[Catch: all -> 0x00c8, TryCatch #7 {all -> 0x00c8, blocks: (B:13:0x00b6, B:15:0x00bc, B:18:0x00cd, B:19:0x00d4, B:20:0x00db, B:22:0x00e3, B:24:0x00f6, B:27:0x010e, B:29:0x012a, B:30:0x0133, B:32:0x013b, B:33:0x0140, B:35:0x0146, B:37:0x014e, B:39:0x0159, B:41:0x01e2, B:43:0x01e8, B:45:0x01ee, B:46:0x01fb, B:48:0x0202, B:49:0x0208, B:51:0x0214, B:53:0x021b, B:54:0x0222, B:56:0x0228, B:57:0x020b, B:58:0x022f, B:60:0x0246, B:61:0x024b, B:64:0x0253, B:65:0x0256, B:67:0x025c, B:68:0x025f, B:70:0x0269, B:72:0x026f, B:73:0x0272, B:75:0x027a, B:76:0x0283, B:80:0x0294, B:82:0x029f, B:85:0x02a9, B:86:0x02ae, B:88:0x02b6, B:89:0x02ca, B:92:0x02da, B:94:0x02e4, B:95:0x02ee, B:97:0x02f6, B:99:0x02fb, B:101:0x0309, B:104:0x031b, B:106:0x0321, B:108:0x0327, B:109:0x032a, B:111:0x0338, B:113:0x0342, B:114:0x0347, B:116:0x034d, B:117:0x0356, B:119:0x035c, B:120:0x0365, B:122:0x036b, B:125:0x0378, B:127:0x037e, B:128:0x0397, B:130:0x039d, B:131:0x03a2, B:134:0x03ac, B:136:0x03c1, B:137:0x03cd, B:139:0x03d3, B:140:0x03dc, B:142:0x03e4, B:144:0x03eb, B:145:0x0401, B:146:0x0406, B:148:0x040e, B:149:0x0413, B:287:0x0457, B:291:0x044b, B:151:0x045c, B:153:0x045f, B:155:0x046a, B:158:0x0487, B:160:0x049c, B:163:0x04b1, B:164:0x04c6, B:166:0x04dd, B:187:0x05be, B:189:0x05db, B:191:0x05e4, B:193:0x05e8, B:195:0x05f0, B:196:0x05f7, B:198:0x060d, B:229:0x0618, B:232:0x062d, B:233:0x0636, B:234:0x0640, B:200:0x065e, B:202:0x0664, B:205:0x0672, B:207:0x0679, B:209:0x0683, B:210:0x0695, B:213:0x06b6, B:216:0x06c6, B:217:0x06ca, B:219:0x070c, B:220:0x071c, B:222:0x07bd, B:224:0x07c1, B:239:0x0644, B:243:0x05b8, B:266:0x04f8, B:270:0x04c1, B:273:0x04ac, B:277:0x0497, B:280:0x0472, B:297:0x0442, B:298:0x03b0, B:300:0x03b8, B:301:0x0384, B:303:0x038e, B:305:0x0394, B:306:0x07c7, B:312:0x0315, B:313:0x028c, B:314:0x02c7, B:317:0x0154, B:320:0x0109, B:282:0x0429, B:285:0x042d), top: B:12:0x00b6, inners: #1, #2, #3, #6, #9, #10, #12, #13, #14, #16 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final Map<String, Object> AFInAppEventParameterName(AFa1qSDK aFa1qSDK) {
        String str;
        String str2;
        Object obj;
        String str3;
        AppsFlyerProperties appsFlyerProperties;
        AFb1fSDK aFb1fSDK;
        Object string;
        String str4;
        String AFInAppEventParameterName2;
        Object AFInAppEventParameterName3;
        String str5;
        PackageManager.NameNotFoundException nameNotFoundException;
        String str6;
        AppsFlyerProperties appsFlyerProperties2;
        AFb1fSDK aFb1fSDK2;
        Context context;
        AFa1rSDK values2;
        AFa1dSDK aFa1dSDK;
        Object obj2;
        PackageInfo packageInfo;
        Object AFInAppEventType2;
        Context context2 = aFa1qSDK.valueOf;
        String str7 = this.onValidateInAppFailure.AFLogger$LogLevel().AFInAppEventType;
        String str8 = aFa1qSDK.afDebugLog;
        Map map = aFa1qSDK.AFKeystoreWrapper;
        if (map == null) {
            map = new HashMap();
        }
        Object jSONObject = new JSONObject(map).toString();
        String str9 = aFa1qSDK.afRDLog;
        SharedPreferences AFKeystoreWrapper2 = AFKeystoreWrapper(context2);
        boolean values3 = aFa1qSDK.values();
        Object obj3 = aFa1qSDK.AFInAppEventParameterName;
        Map<String, Object> map2 = aFa1qSDK.AFInAppEventType;
        AFb1ySDK.values(context2, map2);
        Boolean bool = AFb1ySDK.AFKeystoreWrapper;
        if (bool == null || bool.booleanValue()) {
            str = "Exception while collecting facebook's attribution ID. ";
            str2 = AppsFlyerProperties.APP_ID;
            obj = obj3;
        } else {
            obj = obj3;
            Map<String, Object> AFInAppEventType3 = AFInAppEventType(map2);
            str = "Exception while collecting facebook's attribution ID. ";
            str2 = AppsFlyerProperties.APP_ID;
            AFInAppEventType3.put("ad_ids_disabled", Boolean.TRUE);
        }
        long time = new Date().getTime();
        Object[] objArr = new Object[1];
        AFKeystoreWrapper((byte) ((Process.myTid() >> 22) + 120), "\r\u0001\u000e\r\u0000\u0003\u0015\u0005\r\f\u0000\u0007", (Process.myPid() >> 22) + 12, objArr);
        map2.put(((String) objArr[0]).intern(), Long.toString(time));
        Object values4 = AFa1xSDK.values(context2, time);
        if (values4 != null) {
            map2.put("cksm_v1", values4);
        }
        try {
            if (isStopped()) {
                str3 = "Reporting has been stopped";
            } else {
                StringBuilder sb2 = new StringBuilder("******* sendTrackingWithEvent: ");
                sb2.append(values3 ? "Launch" : str8);
                str3 = sb2.toString();
            }
            AFLogger.afInfoLog(str3);
            AFa1mSDK afErrorLogForExcManagerOnly2 = valueOf().afErrorLogForExcManagerOnly();
            try {
                if (!new File(afErrorLogForExcManagerOnly2.AFKeystoreWrapper.valueOf.getFilesDir(), "AFRequestCache").exists()) {
                    new File(afErrorLogForExcManagerOnly2.AFKeystoreWrapper.valueOf.getFilesDir(), "AFRequestCache").mkdir();
                }
            } catch (Exception e10) {
                AFLogger.afErrorLog("CACHE: Could not create cache directory", e10);
            }
            try {
                List asList = Arrays.asList(context2.getPackageManager().getPackageInfo(context2.getPackageName(), 4096).requestedPermissions);
                if (!asList.contains("android.permission.INTERNET")) {
                    AFLogger.afWarnLog("Permission android.permission.INTERNET is missing in the AndroidManifest.xml");
                }
                if (!asList.contains("android.permission.ACCESS_NETWORK_STATE")) {
                    AFLogger.afWarnLog("Permission android.permission.ACCESS_NETWORK_STATE is missing in the AndroidManifest.xml");
                }
                if (Build.VERSION.SDK_INT > 32 && !asList.contains("com.google.android.gms.permission.AD_ID")) {
                    AFLogger.afWarnLog("Permission com.google.android.gms.permission.AD_ID is missing in the AndroidManifest.xml");
                }
            } catch (Exception e11) {
                AFLogger.afErrorLog("Exception while validation permissions. ", e11);
            }
            Object[] objArr2 = new Object[1];
            AFKeystoreWrapper((byte) (View.MeasureSpec.getMode(0) + 77), "㗸", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1, objArr2);
            map2.put("af_events_api", ((String) objArr2[0]).intern());
            Object[] objArr3 = new Object[1];
            AFKeystoreWrapper((byte) (9 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), "\u0014\u0002\f\n㘆", (ViewConfiguration.getTouchSlop() >> 8) + 5, objArr3);
            map2.put(((String) objArr3[0]).intern(), Build.BRAND);
            map2.put("device", Build.DEVICE);
            map2.put("product", Build.PRODUCT);
            int i10 = Build.VERSION.SDK_INT;
            map2.put("sdk", Integer.toString(i10));
            map2.put("model", Build.MODEL);
            map2.put("deviceType", Build.TYPE);
            AFKeystoreWrapper(context2, map2);
            appsFlyerProperties = AppsFlyerProperties.getInstance();
            aFb1fSDK = new AFb1fSDK(context2);
            AFe1vSDK AFLogger2 = valueOf().AFLogger();
            if (values3) {
                if (afInfoLog(context2)) {
                    if (!appsFlyerProperties.isOtherSdkStringDisabled()) {
                        map2.put("batteryLevel", String.valueOf(AppsFlyer2dXConversionCallback(context2)));
                    }
                    AFLogger(context2);
                    UiModeManager uiModeManager = (UiModeManager) (i10 >= 23 ? context2.getSystemService(UiModeManager.class) : context2.getSystemService("uimode"));
                    if (uiModeManager != null && uiModeManager.getCurrentModeType() == 4) {
                        map2.put("tv", Boolean.TRUE);
                    }
                    if (AFe1wSDK.AFKeystoreWrapper(context2)) {
                        map2.put("inst_app", Boolean.TRUE);
                    }
                }
                map2.put("timepassedsincelastlaunch", Long.toString(getLevel(context2)));
                AFKeystoreWrapper(map2);
                valueOf(map2, AFLogger2);
                Object obj4 = this.onAttributionFailure;
                if (obj4 != null) {
                    map2.put("phone", obj4);
                }
                if (!TextUtils.isEmpty(str9)) {
                    map2.put("referrer", str9);
                }
                Object string2 = AFKeystoreWrapper2.getString("extraReferrers", null);
                if (string2 != null) {
                    map2.put("extraReferrers", string2);
                }
                String referrer = appsFlyerProperties.getReferrer(context2);
                if (!TextUtils.isEmpty(referrer) && map2.get("referrer") == null) {
                    map2.put("referrer", referrer);
                }
                long j10 = AFLogger2.afWarnLog;
                if (j10 != 0) {
                    map2.put("prev_session_dur", Long.valueOf(j10));
                }
                Application application = AFb1gSDK.AFKeystoreWrapper;
                map2.put("exception_number", Long.valueOf(application == null ? -1L : AFKeystoreWrapper(application).getLong("exception_number", 0L)));
                AFb1dSDK aFb1dSDK = this.onResponse;
                if (aFb1dSDK != null) {
                    if (!aFb1dSDK.values.isEmpty()) {
                        map2.put("partner_data", aFb1dSDK.values);
                    }
                    if (!aFb1dSDK.AFInAppEventType.isEmpty()) {
                        AFInAppEventType(map2).put("partner_data", aFb1dSDK.AFInAppEventType);
                        aFb1dSDK.AFInAppEventType = new HashMap();
                    }
                }
            } else {
                values(context2, map2, str8);
            }
            Object AFInAppEventParameterName4 = AFInAppEventParameterName("KSAppsFlyerId");
            String AFInAppEventParameterName5 = AFInAppEventParameterName("KSAppsFlyerRICounter");
            if (AFInAppEventParameterName4 != null && AFInAppEventParameterName5 != null && Integer.valueOf(AFInAppEventParameterName5).intValue() > 0) {
                map2.put("reinstallCounter", AFInAppEventParameterName5);
                map2.put("originalAppsflyerId", AFInAppEventParameterName4);
            }
            Object AFInAppEventParameterName6 = AFInAppEventParameterName(AppsFlyerProperties.ADDITIONAL_CUSTOM_DATA);
            if (AFInAppEventParameterName6 != null) {
                map2.put("customData", AFInAppEventParameterName6);
            }
            try {
                String installerPackageName = context2.getPackageManager().getInstallerPackageName(context2.getPackageName());
                if (installerPackageName != null) {
                    map2.put("installer_package", installerPackageName);
                }
            } catch (Exception e12) {
                AFLogger.afErrorLog("Exception while getting the app's installer package. ", e12);
            }
            String string3 = appsFlyerProperties.getString(AppsFlyerProperties.EXTENSION);
            if (string3 != null && string3.length() > 0) {
                map2.put(AppsFlyerProperties.EXTENSION, string3);
            }
            String values5 = values(context2);
            String valueOf2 = valueOf(AFInAppEventParameterName(context2), values5);
            if ((valueOf2 != null && !valueOf2.equals(values5)) || (valueOf2 == null && values5 != null)) {
                map2.put("af_latestchannel", values5);
            }
            String afErrorLogForExcManagerOnly3 = afErrorLogForExcManagerOnly(context2);
            if (afErrorLogForExcManagerOnly3 != null) {
                map2.put("af_installstore", afErrorLogForExcManagerOnly3.toLowerCase());
            }
            String AFVersionDeclaration2 = AFVersionDeclaration(context2);
            if (AFVersionDeclaration2 != null) {
                map2.put("af_preinstall_name", AFVersionDeclaration2.toLowerCase());
            }
            String afWarnLog2 = afWarnLog(context2);
            if (afWarnLog2 != null) {
                map2.put("af_currentstore", afWarnLog2.toLowerCase());
            }
            if (str7 == null || str7.length() <= 0) {
                String str10 = this.onValidateInAppFailure.AFLogger$LogLevel().AFInAppEventType;
                if (str10 == null || str10.length() <= 0) {
                    AFLogger.afInfoLog("AppsFlyer dev key is missing!!! Please use  AppsFlyerLib.getInstance().setAppsFlyerKey(...) to set it. ");
                    AFLogger.afInfoLog("AppsFlyer will not track this event.");
                    return null;
                }
                map2.put("appsflyerKey", str10);
            } else {
                map2.put("appsflyerKey", str7);
            }
            Object AFKeystoreWrapper3 = AFKeystoreWrapper();
            if (AFKeystoreWrapper3 != null) {
                map2.put("appUserId", AFKeystoreWrapper3);
            }
            string = appsFlyerProperties.getString(AppsFlyerProperties.USER_EMAILS);
        } catch (Throwable th) {
            AFLogger.afErrorLog(th.getLocalizedMessage(), th, true);
        }
        if (string == null) {
            String AFInAppEventParameterName7 = AFInAppEventParameterName(AppsFlyerProperties.USER_EMAIL);
            if (AFInAppEventParameterName7 != null) {
                str4 = "sha1_el";
                string = AFb1vSDK.AFInAppEventType(AFInAppEventParameterName7);
            }
            if (str8 != null) {
                map2.put("eventName", str8);
                map2.put("eventValue", jSONObject);
            }
            if (AFLogger() != null) {
                map2.put(str2, AFInAppEventParameterName(str2));
            }
            AFInAppEventParameterName2 = AFInAppEventParameterName(AppsFlyerProperties.CURRENCY_CODE);
            if (AFInAppEventParameterName2 != null) {
                if (AFInAppEventParameterName2.length() != 3) {
                    StringBuilder sb3 = new StringBuilder("WARNING: currency code should be 3 characters!!! '");
                    sb3.append(AFInAppEventParameterName2);
                    sb3.append("' is not a legal value.");
                    AFLogger.afWarnLog(sb3.toString());
                }
                map2.put(FirebaseAnalytics.Param.CURRENCY, AFInAppEventParameterName2);
            }
            AFInAppEventParameterName3 = AFInAppEventParameterName(AppsFlyerProperties.IS_UPDATE);
            if (AFInAppEventParameterName3 != null) {
                map2.put("isUpdate", AFInAppEventParameterName3);
            }
            map2.put("af_preinstalled", Boolean.toString(isPreInstalledApp(context2)));
            if (appsFlyerProperties.getBoolean(AppsFlyerProperties.COLLECT_FACEBOOK_ATTR_ID, true)) {
                try {
                    try {
                    } catch (PackageManager.NameNotFoundException e13) {
                        str5 = str;
                        nameNotFoundException = e13;
                    }
                } catch (Throwable th2) {
                    AFLogger.afErrorLog(str, th2);
                    str6 = null;
                    if (str6 != null) {
                    }
                    AFInAppEventParameterName(context2, map2);
                    AFInAppEventType2 = AFb1sSDK.AFInAppEventType((WeakReference<Context>) new WeakReference(context2));
                    if (AFInAppEventType2 != null) {
                    }
                    map2.put("lang", Locale.getDefault().getDisplayLanguage());
                    map2.put("lang_code", Locale.getDefault().getLanguage());
                    map2.put("country", Locale.getDefault().getCountry());
                    map2.put("platformextension", this.onResponseErrorNative.values());
                    values(context2, (Map<String, ? super String>) map2);
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US);
                    map2.put("installDate", values(simpleDateFormat, context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).firstInstallTime));
                    packageInfo = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0);
                    if (packageInfo.versionCode > AFKeystoreWrapper2.getInt("versionCode", 0)) {
                    }
                    map2.put("app_version_code", Integer.toString(packageInfo.versionCode));
                    map2.put("app_version_name", packageInfo.versionName);
                    long j11 = packageInfo.firstInstallTime;
                    long j12 = packageInfo.lastUpdateTime;
                    aFb1fSDK2 = aFb1fSDK;
                    Locale locale = Locale.US;
                    appsFlyerProperties2 = appsFlyerProperties;
                    map2.put("date1", new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", locale).format(new Date(j11)));
                    map2.put("date2", new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", locale).format(new Date(j12)));
                    context = context2;
                    Object values6 = values(simpleDateFormat, context);
                    Object[] objArr4 = new Object[1];
                    AFKeystoreWrapper((byte) (TextUtils.lastIndexOf("", PolyshapeWriter.KEY_POINT, 0) + j3.f23712d), "\u0004\u0000\u0001\u0005\u000b\u0011\r\u0010\u0013\u0018\r\u0003\f\r㙽", 14 - TextUtils.lastIndexOf("", PolyshapeWriter.KEY_POINT), objArr4);
                    map2.put(((String) objArr4[0]).intern(), values6);
                    this.onAttributionFailureNative = AFd1dSDK.AFInAppEventType(context);
                    StringBuilder sb4 = new StringBuilder("didConfigureTokenRefreshService=");
                    sb4.append(this.onAttributionFailureNative);
                    AFLogger.afDebugLog(sb4.toString());
                    if (!this.onAttributionFailureNative) {
                    }
                    if (values3) {
                    }
                    if (!values3) {
                    }
                    if (AFInAppEventParameterName("advertiserId") == null) {
                    }
                    values2 = AFb1ySDK.values(context.getContentResolver());
                    if (values2 != null) {
                    }
                    map2.put("registeredUninstall", Boolean.valueOf(AFd1dSDK.valueOf(AFKeystoreWrapper2)));
                    int AFInAppEventParameterName8 = AFInAppEventParameterName(AFKeystoreWrapper2, values3);
                    map2.put("counter", Integer.toString(AFInAppEventParameterName8));
                    map2.put("iaecounter", Integer.toString(AFInAppEventType(AFKeystoreWrapper2, str8 != null)));
                    if (values3) {
                    }
                    map2.put("isFirstCall", Boolean.toString(!AFInAppEventType(AFKeystoreWrapper2)));
                    values(context, values3, map2, AFInAppEventParameterName8);
                    new AFb1vSDK();
                    map2.put("af_v", AFb1vSDK.AFInAppEventType(map2));
                    new AFb1vSDK();
                    map2.put("af_v2", AFb1vSDK.values(map2));
                    map2.put("ivc", Boolean.valueOf(onInstallConversionFailureNative(context)));
                    if (AFKeystoreWrapper2.contains("is_stop_tracking_used")) {
                    }
                    HashMap hashMap = new HashMap();
                    hashMap.put("mcc", Integer.valueOf(context.getResources().getConfiguration().mcc));
                    hashMap.put("mnc", Integer.valueOf(context.getResources().getConfiguration().mnc));
                    map2.put("cell", hashMap);
                    AFb1fSDK aFb1fSDK3 = aFb1fSDK2;
                    map2.put("sig", AFb1wSDK.values(aFb1fSDK3.AFKeystoreWrapper.getPackageManager(), aFb1fSDK3.AFKeystoreWrapper.getPackageName()));
                    map2.put("last_boot_time", Long.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
                    StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
                    long blockSizeLong = statFs.getBlockSizeLong();
                    long availableBlocksLong = statFs.getAvailableBlocksLong() * blockSizeLong;
                    long blockCountLong = statFs.getBlockCountLong() * blockSizeLong;
                    double pow = Math.pow(2.0d, 20.0d);
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append((long) (availableBlocksLong / pow));
                    sb5.append(o2.f23978c);
                    sb5.append((long) (blockCountLong / pow));
                    map2.put("disk", sb5.toString());
                    aFa1dSDK = this.afErrorLog;
                    if (aFa1dSDK != null) {
                    }
                    return map2;
                }
                try {
                    context2.getPackageManager().getApplicationInfo("com.facebook.katana", 0);
                    str6 = getAttributionId(context2);
                } catch (PackageManager.NameNotFoundException e14) {
                    nameNotFoundException = e14;
                    str5 = str;
                    AFLogger.afErrorLogForExcManagerOnly("com.facebook.katana not found", nameNotFoundException, true);
                    AFLogger.afWarnLog(str5);
                    str6 = null;
                    if (str6 != null) {
                    }
                    AFInAppEventParameterName(context2, map2);
                    AFInAppEventType2 = AFb1sSDK.AFInAppEventType((WeakReference<Context>) new WeakReference(context2));
                    if (AFInAppEventType2 != null) {
                    }
                    map2.put("lang", Locale.getDefault().getDisplayLanguage());
                    map2.put("lang_code", Locale.getDefault().getLanguage());
                    map2.put("country", Locale.getDefault().getCountry());
                    map2.put("platformextension", this.onResponseErrorNative.values());
                    values(context2, (Map<String, ? super String>) map2);
                    SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US);
                    map2.put("installDate", values(simpleDateFormat2, context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).firstInstallTime));
                    packageInfo = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0);
                    if (packageInfo.versionCode > AFKeystoreWrapper2.getInt("versionCode", 0)) {
                    }
                    map2.put("app_version_code", Integer.toString(packageInfo.versionCode));
                    map2.put("app_version_name", packageInfo.versionName);
                    long j112 = packageInfo.firstInstallTime;
                    long j122 = packageInfo.lastUpdateTime;
                    aFb1fSDK2 = aFb1fSDK;
                    Locale locale2 = Locale.US;
                    appsFlyerProperties2 = appsFlyerProperties;
                    map2.put("date1", new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", locale2).format(new Date(j112)));
                    map2.put("date2", new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", locale2).format(new Date(j122)));
                    context = context2;
                    Object values62 = values(simpleDateFormat2, context);
                    Object[] objArr42 = new Object[1];
                    AFKeystoreWrapper((byte) (TextUtils.lastIndexOf("", PolyshapeWriter.KEY_POINT, 0) + j3.f23712d), "\u0004\u0000\u0001\u0005\u000b\u0011\r\u0010\u0013\u0018\r\u0003\f\r㙽", 14 - TextUtils.lastIndexOf("", PolyshapeWriter.KEY_POINT), objArr42);
                    map2.put(((String) objArr42[0]).intern(), values62);
                    this.onAttributionFailureNative = AFd1dSDK.AFInAppEventType(context);
                    StringBuilder sb42 = new StringBuilder("didConfigureTokenRefreshService=");
                    sb42.append(this.onAttributionFailureNative);
                    AFLogger.afDebugLog(sb42.toString());
                    if (!this.onAttributionFailureNative) {
                    }
                    if (values3) {
                    }
                    if (!values3) {
                    }
                    if (AFInAppEventParameterName("advertiserId") == null) {
                    }
                    values2 = AFb1ySDK.values(context.getContentResolver());
                    if (values2 != null) {
                    }
                    map2.put("registeredUninstall", Boolean.valueOf(AFd1dSDK.valueOf(AFKeystoreWrapper2)));
                    int AFInAppEventParameterName82 = AFInAppEventParameterName(AFKeystoreWrapper2, values3);
                    map2.put("counter", Integer.toString(AFInAppEventParameterName82));
                    map2.put("iaecounter", Integer.toString(AFInAppEventType(AFKeystoreWrapper2, str8 != null)));
                    if (values3) {
                    }
                    map2.put("isFirstCall", Boolean.toString(!AFInAppEventType(AFKeystoreWrapper2)));
                    values(context, values3, map2, AFInAppEventParameterName82);
                    new AFb1vSDK();
                    map2.put("af_v", AFb1vSDK.AFInAppEventType(map2));
                    new AFb1vSDK();
                    map2.put("af_v2", AFb1vSDK.values(map2));
                    map2.put("ivc", Boolean.valueOf(onInstallConversionFailureNative(context)));
                    if (AFKeystoreWrapper2.contains("is_stop_tracking_used")) {
                    }
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("mcc", Integer.valueOf(context.getResources().getConfiguration().mcc));
                    hashMap2.put("mnc", Integer.valueOf(context.getResources().getConfiguration().mnc));
                    map2.put("cell", hashMap2);
                    AFb1fSDK aFb1fSDK32 = aFb1fSDK2;
                    map2.put("sig", AFb1wSDK.values(aFb1fSDK32.AFKeystoreWrapper.getPackageManager(), aFb1fSDK32.AFKeystoreWrapper.getPackageName()));
                    map2.put("last_boot_time", Long.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
                    StatFs statFs2 = new StatFs(Environment.getDataDirectory().getAbsolutePath());
                    long blockSizeLong2 = statFs2.getBlockSizeLong();
                    long availableBlocksLong2 = statFs2.getAvailableBlocksLong() * blockSizeLong2;
                    long blockCountLong2 = statFs2.getBlockCountLong() * blockSizeLong2;
                    double pow2 = Math.pow(2.0d, 20.0d);
                    StringBuilder sb52 = new StringBuilder();
                    sb52.append((long) (availableBlocksLong2 / pow2));
                    sb52.append(o2.f23978c);
                    sb52.append((long) (blockCountLong2 / pow2));
                    map2.put("disk", sb52.toString());
                    aFa1dSDK = this.afErrorLog;
                    if (aFa1dSDK != null) {
                    }
                    return map2;
                }
                if (str6 != null) {
                    map2.put("fb", str6);
                }
            }
            AFInAppEventParameterName(context2, map2);
            AFInAppEventType2 = AFb1sSDK.AFInAppEventType((WeakReference<Context>) new WeakReference(context2));
            if (AFInAppEventType2 != null) {
                map2.put("uid", AFInAppEventType2);
            }
            map2.put("lang", Locale.getDefault().getDisplayLanguage());
            map2.put("lang_code", Locale.getDefault().getLanguage());
            map2.put("country", Locale.getDefault().getCountry());
            map2.put("platformextension", this.onResponseErrorNative.values());
            values(context2, (Map<String, ? super String>) map2);
            SimpleDateFormat simpleDateFormat22 = new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US);
            map2.put("installDate", values(simpleDateFormat22, context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).firstInstallTime));
            packageInfo = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0);
            if (packageInfo.versionCode > AFKeystoreWrapper2.getInt("versionCode", 0)) {
                try {
                    AFInAppEventParameterName(context2).AFKeystoreWrapper("versionCode", packageInfo.versionCode);
                } catch (Throwable th3) {
                    Throwable th4 = th3;
                    appsFlyerProperties2 = appsFlyerProperties;
                    aFb1fSDK2 = aFb1fSDK;
                    context = context2;
                    AFLogger.afErrorLog("Exception while collecting app version data ", th4, true);
                    this.onAttributionFailureNative = AFd1dSDK.AFInAppEventType(context);
                    StringBuilder sb422 = new StringBuilder("didConfigureTokenRefreshService=");
                    sb422.append(this.onAttributionFailureNative);
                    AFLogger.afDebugLog(sb422.toString());
                    if (!this.onAttributionFailureNative) {
                    }
                    if (values3) {
                    }
                    if (!values3) {
                    }
                    if (AFInAppEventParameterName("advertiserId") == null) {
                    }
                    values2 = AFb1ySDK.values(context.getContentResolver());
                    if (values2 != null) {
                    }
                    map2.put("registeredUninstall", Boolean.valueOf(AFd1dSDK.valueOf(AFKeystoreWrapper2)));
                    int AFInAppEventParameterName822 = AFInAppEventParameterName(AFKeystoreWrapper2, values3);
                    map2.put("counter", Integer.toString(AFInAppEventParameterName822));
                    map2.put("iaecounter", Integer.toString(AFInAppEventType(AFKeystoreWrapper2, str8 != null)));
                    if (values3) {
                    }
                    map2.put("isFirstCall", Boolean.toString(!AFInAppEventType(AFKeystoreWrapper2)));
                    values(context, values3, map2, AFInAppEventParameterName822);
                    new AFb1vSDK();
                    map2.put("af_v", AFb1vSDK.AFInAppEventType(map2));
                    new AFb1vSDK();
                    map2.put("af_v2", AFb1vSDK.values(map2));
                    map2.put("ivc", Boolean.valueOf(onInstallConversionFailureNative(context)));
                    if (AFKeystoreWrapper2.contains("is_stop_tracking_used")) {
                    }
                    HashMap hashMap22 = new HashMap();
                    hashMap22.put("mcc", Integer.valueOf(context.getResources().getConfiguration().mcc));
                    hashMap22.put("mnc", Integer.valueOf(context.getResources().getConfiguration().mnc));
                    map2.put("cell", hashMap22);
                    AFb1fSDK aFb1fSDK322 = aFb1fSDK2;
                    map2.put("sig", AFb1wSDK.values(aFb1fSDK322.AFKeystoreWrapper.getPackageManager(), aFb1fSDK322.AFKeystoreWrapper.getPackageName()));
                    map2.put("last_boot_time", Long.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
                    StatFs statFs22 = new StatFs(Environment.getDataDirectory().getAbsolutePath());
                    long blockSizeLong22 = statFs22.getBlockSizeLong();
                    long availableBlocksLong22 = statFs22.getAvailableBlocksLong() * blockSizeLong22;
                    long blockCountLong22 = statFs22.getBlockCountLong() * blockSizeLong22;
                    double pow22 = Math.pow(2.0d, 20.0d);
                    StringBuilder sb522 = new StringBuilder();
                    sb522.append((long) (availableBlocksLong22 / pow22));
                    sb522.append(o2.f23978c);
                    sb522.append((long) (blockCountLong22 / pow22));
                    map2.put("disk", sb522.toString());
                    aFa1dSDK = this.afErrorLog;
                    if (aFa1dSDK != null) {
                    }
                    return map2;
                }
            }
            map2.put("app_version_code", Integer.toString(packageInfo.versionCode));
            map2.put("app_version_name", packageInfo.versionName);
            long j1122 = packageInfo.firstInstallTime;
            long j1222 = packageInfo.lastUpdateTime;
            aFb1fSDK2 = aFb1fSDK;
            Locale locale22 = Locale.US;
            appsFlyerProperties2 = appsFlyerProperties;
            map2.put("date1", new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", locale22).format(new Date(j1122)));
            map2.put("date2", new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", locale22).format(new Date(j1222)));
            context = context2;
            Object values622 = values(simpleDateFormat22, context);
            Object[] objArr422 = new Object[1];
            AFKeystoreWrapper((byte) (TextUtils.lastIndexOf("", PolyshapeWriter.KEY_POINT, 0) + j3.f23712d), "\u0004\u0000\u0001\u0005\u000b\u0011\r\u0010\u0013\u0018\r\u0003\f\r㙽", 14 - TextUtils.lastIndexOf("", PolyshapeWriter.KEY_POINT), objArr422);
            map2.put(((String) objArr422[0]).intern(), values622);
            this.onAttributionFailureNative = AFd1dSDK.AFInAppEventType(context);
            StringBuilder sb4222 = new StringBuilder("didConfigureTokenRefreshService=");
            sb4222.append(this.onAttributionFailureNative);
            AFLogger.afDebugLog(sb4222.toString());
            if (!this.onAttributionFailureNative) {
                map2.put("tokenRefreshConfigured", Boolean.FALSE);
            }
            if (values3) {
                if (this.init != null) {
                    if (map2.get("af_deeplink") != null) {
                        AFLogger.afDebugLog("Skip 'af' payload as deeplink was found by path");
                    } else {
                        JSONObject jSONObject2 = new JSONObject(this.init);
                        jSONObject2.put("isPush", "true");
                        map2.put("af_deeplink", jSONObject2.toString());
                    }
                }
                this.init = null;
                map2.put("open_referrer", obj);
            }
            if (!values3) {
                try {
                    AFa1cSDK AFInAppEventType4 = AFa1cSDK.AFInAppEventType(context);
                    Map<? extends String, ? extends Object> concurrentHashMap = new ConcurrentHashMap<>();
                    List<Map<String, Object>> valueOf3 = AFInAppEventType4.valueOf();
                    concurrentHashMap.put("sensors", !valueOf3.isEmpty() ? new AFa1tSDK().valueOf(valueOf3) : "na");
                    map2.putAll(concurrentHashMap);
                } catch (Exception e15) {
                    AFLogger.afErrorLogForExcManagerOnly("error while getting sensors data", e15);
                    StringBuilder sb6 = new StringBuilder("Unexpected exception from AFSensorManager: ");
                    sb6.append(e15.getMessage());
                    AFLogger.afRDLog(sb6.toString());
                }
            }
            if (AFInAppEventParameterName("advertiserId") == null) {
                AFb1ySDK.values(context, map2);
                map2.put("GAID_retry", String.valueOf(AFInAppEventParameterName("advertiserId") != null));
            }
            values2 = AFb1ySDK.values(context.getContentResolver());
            if (values2 != null) {
                map2.put("amazon_aid", values2.AFKeystoreWrapper);
                map2.put("amazon_aid_limit", String.valueOf(values2.values));
            }
            map2.put("registeredUninstall", Boolean.valueOf(AFd1dSDK.valueOf(AFKeystoreWrapper2)));
            int AFInAppEventParameterName8222 = AFInAppEventParameterName(AFKeystoreWrapper2, values3);
            map2.put("counter", Integer.toString(AFInAppEventParameterName8222));
            map2.put("iaecounter", Integer.toString(AFInAppEventType(AFKeystoreWrapper2, str8 != null)));
            if (values3 && AFInAppEventParameterName8222 == 1) {
                appsFlyerProperties2.AFKeystoreWrapper = true;
            }
            map2.put("isFirstCall", Boolean.toString(!AFInAppEventType(AFKeystoreWrapper2)));
            values(context, values3, map2, AFInAppEventParameterName8222);
            new AFb1vSDK();
            map2.put("af_v", AFb1vSDK.AFInAppEventType(map2));
            new AFb1vSDK();
            map2.put("af_v2", AFb1vSDK.values(map2));
            map2.put("ivc", Boolean.valueOf(onInstallConversionFailureNative(context)));
            if (AFKeystoreWrapper2.contains("is_stop_tracking_used")) {
                map2.put("istu", String.valueOf(AFKeystoreWrapper2.getBoolean("is_stop_tracking_used", false)));
            }
            HashMap hashMap222 = new HashMap();
            hashMap222.put("mcc", Integer.valueOf(context.getResources().getConfiguration().mcc));
            hashMap222.put("mnc", Integer.valueOf(context.getResources().getConfiguration().mnc));
            map2.put("cell", hashMap222);
            AFb1fSDK aFb1fSDK3222 = aFb1fSDK2;
            map2.put("sig", AFb1wSDK.values(aFb1fSDK3222.AFKeystoreWrapper.getPackageManager(), aFb1fSDK3222.AFKeystoreWrapper.getPackageName()));
            map2.put("last_boot_time", Long.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
            StatFs statFs222 = new StatFs(Environment.getDataDirectory().getAbsolutePath());
            long blockSizeLong222 = statFs222.getBlockSizeLong();
            long availableBlocksLong222 = statFs222.getAvailableBlocksLong() * blockSizeLong222;
            long blockCountLong222 = statFs222.getBlockCountLong() * blockSizeLong222;
            double pow222 = Math.pow(2.0d, 20.0d);
            StringBuilder sb5222 = new StringBuilder();
            sb5222.append((long) (availableBlocksLong222 / pow222));
            sb5222.append(o2.f23978c);
            sb5222.append((long) (blockCountLong222 / pow222));
            map2.put("disk", sb5222.toString());
            aFa1dSDK = this.afErrorLog;
            if (aFa1dSDK != null && (obj2 = aFa1dSDK.AFInAppEventType) != null) {
                map2.put("sharing_filter", obj2);
            }
            return map2;
        }
        str4 = "user_emails";
        map2.put(str4, string);
        if (str8 != null) {
        }
        if (AFLogger() != null) {
        }
        AFInAppEventParameterName2 = AFInAppEventParameterName(AppsFlyerProperties.CURRENCY_CODE);
        if (AFInAppEventParameterName2 != null) {
        }
        AFInAppEventParameterName3 = AFInAppEventParameterName(AppsFlyerProperties.IS_UPDATE);
        if (AFInAppEventParameterName3 != null) {
        }
        map2.put("af_preinstalled", Boolean.toString(isPreInstalledApp(context2)));
        if (appsFlyerProperties.getBoolean(AppsFlyerProperties.COLLECT_FACEBOOK_ATTR_ID, true)) {
        }
        AFInAppEventParameterName(context2, map2);
        AFInAppEventType2 = AFb1sSDK.AFInAppEventType((WeakReference<Context>) new WeakReference(context2));
        if (AFInAppEventType2 != null) {
        }
        map2.put("lang", Locale.getDefault().getDisplayLanguage());
        map2.put("lang_code", Locale.getDefault().getLanguage());
        map2.put("country", Locale.getDefault().getCountry());
        map2.put("platformextension", this.onResponseErrorNative.values());
        values(context2, (Map<String, ? super String>) map2);
        SimpleDateFormat simpleDateFormat222 = new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US);
        map2.put("installDate", values(simpleDateFormat222, context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).firstInstallTime));
        packageInfo = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0);
        if (packageInfo.versionCode > AFKeystoreWrapper2.getInt("versionCode", 0)) {
        }
        map2.put("app_version_code", Integer.toString(packageInfo.versionCode));
        map2.put("app_version_name", packageInfo.versionName);
        long j11222 = packageInfo.firstInstallTime;
        long j12222 = packageInfo.lastUpdateTime;
        aFb1fSDK2 = aFb1fSDK;
        Locale locale222 = Locale.US;
        appsFlyerProperties2 = appsFlyerProperties;
        map2.put("date1", new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", locale222).format(new Date(j11222)));
        map2.put("date2", new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", locale222).format(new Date(j12222)));
        context = context2;
        Object values6222 = values(simpleDateFormat222, context);
        Object[] objArr4222 = new Object[1];
        AFKeystoreWrapper((byte) (TextUtils.lastIndexOf("", PolyshapeWriter.KEY_POINT, 0) + j3.f23712d), "\u0004\u0000\u0001\u0005\u000b\u0011\r\u0010\u0013\u0018\r\u0003\f\r㙽", 14 - TextUtils.lastIndexOf("", PolyshapeWriter.KEY_POINT), objArr4222);
        map2.put(((String) objArr4222[0]).intern(), values6222);
        this.onAttributionFailureNative = AFd1dSDK.AFInAppEventType(context);
        StringBuilder sb42222 = new StringBuilder("didConfigureTokenRefreshService=");
        sb42222.append(this.onAttributionFailureNative);
        AFLogger.afDebugLog(sb42222.toString());
        if (!this.onAttributionFailureNative) {
        }
        if (values3) {
        }
        if (!values3) {
        }
        if (AFInAppEventParameterName("advertiserId") == null) {
        }
        values2 = AFb1ySDK.values(context.getContentResolver());
        if (values2 != null) {
        }
        map2.put("registeredUninstall", Boolean.valueOf(AFd1dSDK.valueOf(AFKeystoreWrapper2)));
        int AFInAppEventParameterName82222 = AFInAppEventParameterName(AFKeystoreWrapper2, values3);
        map2.put("counter", Integer.toString(AFInAppEventParameterName82222));
        map2.put("iaecounter", Integer.toString(AFInAppEventType(AFKeystoreWrapper2, str8 != null)));
        if (values3) {
            appsFlyerProperties2.AFKeystoreWrapper = true;
        }
        map2.put("isFirstCall", Boolean.toString(!AFInAppEventType(AFKeystoreWrapper2)));
        values(context, values3, map2, AFInAppEventParameterName82222);
        new AFb1vSDK();
        map2.put("af_v", AFb1vSDK.AFInAppEventType(map2));
        new AFb1vSDK();
        map2.put("af_v2", AFb1vSDK.values(map2));
        map2.put("ivc", Boolean.valueOf(onInstallConversionFailureNative(context)));
        if (AFKeystoreWrapper2.contains("is_stop_tracking_used")) {
        }
        HashMap hashMap2222 = new HashMap();
        hashMap2222.put("mcc", Integer.valueOf(context.getResources().getConfiguration().mcc));
        hashMap2222.put("mnc", Integer.valueOf(context.getResources().getConfiguration().mnc));
        map2.put("cell", hashMap2222);
        AFb1fSDK aFb1fSDK32222 = aFb1fSDK2;
        map2.put("sig", AFb1wSDK.values(aFb1fSDK32222.AFKeystoreWrapper.getPackageManager(), aFb1fSDK32222.AFKeystoreWrapper.getPackageName()));
        map2.put("last_boot_time", Long.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
        StatFs statFs2222 = new StatFs(Environment.getDataDirectory().getAbsolutePath());
        long blockSizeLong2222 = statFs2222.getBlockSizeLong();
        long availableBlocksLong2222 = statFs2222.getAvailableBlocksLong() * blockSizeLong2222;
        long blockCountLong2222 = statFs2222.getBlockCountLong() * blockSizeLong2222;
        double pow2222 = Math.pow(2.0d, 20.0d);
        StringBuilder sb52222 = new StringBuilder();
        sb52222.append((long) (availableBlocksLong2222 / pow2222));
        sb52222.append(o2.f23978c);
        sb52222.append((long) (blockCountLong2222 / pow2222));
        map2.put("disk", sb52222.toString());
        aFa1dSDK = this.afErrorLog;
        if (aFa1dSDK != null) {
            map2.put("sharing_filter", obj2);
        }
        return map2;
    }

    public final void valueOf(Context context, String str) {
        JSONArray jSONArray;
        JSONObject jSONObject;
        AFLogger.afDebugLog("received a new (extra) referrer: ".concat(String.valueOf(str)));
        try {
            long currentTimeMillis = System.currentTimeMillis();
            String string = AFKeystoreWrapper(context).getString("extraReferrers", null);
            if (string == null) {
                jSONObject = new JSONObject();
                jSONArray = new JSONArray();
            } else {
                JSONObject jSONObject2 = new JSONObject(string);
                jSONArray = jSONObject2.has(str) ? new JSONArray((String) jSONObject2.get(str)) : new JSONArray();
                jSONObject = jSONObject2;
            }
            if (jSONArray.length() < 5) {
                int i10 = AppsFlyerConversionListener + 117;
                onResponseError = i10 % 128;
                int i11 = i10 % 2;
                jSONArray.put(currentTimeMillis);
            }
            if (jSONObject.length() >= 4) {
                values(jSONObject);
            }
            jSONObject.put(str, jSONArray.toString());
            AFInAppEventParameterName(context).values("extraReferrers", jSONObject.toString());
            int i12 = AppsFlyerConversionListener + 121;
            onResponseError = i12 % 128;
            int i13 = i12 % 2;
        } catch (JSONException e10) {
            AFLogger.afErrorLogForExcManagerOnly("error at addReferrer", e10);
        } catch (Throwable th) {
            StringBuilder sb2 = new StringBuilder("Couldn't save referrer - ");
            sb2.append(str);
            sb2.append(": ");
            AFLogger.afErrorLog(sb2.toString(), th);
        }
    }

    private void AFInAppEventParameterName(Context context, Map<String, Object> map) {
        AppsFlyerProperties appsFlyerProperties = AppsFlyerProperties.getInstance();
        if (appsFlyerProperties.getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
            map.put(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
            return;
        }
        Context context2 = this.onValidateInAppFailure.AFInAppEventType.valueOf;
        if (context2 == null) {
            throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
        }
        AFb1bSDK aFb1bSDK = new AFb1bSDK(AFKeystoreWrapper(context2));
        String AFInAppEventParameterName2 = this.onValidateInAppFailure.AFLogger$LogLevel().AFInAppEventParameterName(aFb1bSDK);
        if (!AFb1qSDK.values(AFInAppEventParameterName2)) {
            map.put("imei", AFInAppEventParameterName2);
        }
        boolean z10 = appsFlyerProperties.getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID, false);
        String str = null;
        String AFKeystoreWrapper2 = aFb1bSDK.AFKeystoreWrapper("androidIdCached", (String) null);
        if (!z10 || !AFb1qSDK.values(this.afRDLog)) {
            String str2 = this.afRDLog;
            if (str2 != null) {
                str = str2;
            }
        } else if (afRDLog(context)) {
            try {
                String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
                if (string != null) {
                    str = string;
                } else if (AFKeystoreWrapper2 != null) {
                    AFLogger.afDebugLog("use cached AndroidId: ".concat(AFKeystoreWrapper2));
                    str = AFKeystoreWrapper2;
                }
            } catch (Exception e10) {
                if (AFKeystoreWrapper2 != null) {
                    AFLogger.afDebugLog("use cached AndroidId: ".concat(AFKeystoreWrapper2));
                    str = AFKeystoreWrapper2;
                }
                AFLogger.afErrorLog(e10.getMessage(), e10);
            }
        }
        if (str != null) {
            aFb1bSDK.values("androidIdCached", str);
            map.put("android_id", str);
        } else {
            AFLogger.afInfoLog("Android ID was not collected.");
        }
        AFa1rSDK AFInAppEventParameterName3 = AFb1ySDK.AFInAppEventParameterName(context);
        if (AFInAppEventParameterName3 != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("isManual", AFInAppEventParameterName3.AFInAppEventParameterName);
            hashMap.put("val", AFInAppEventParameterName3.AFKeystoreWrapper);
            Boolean bool = AFInAppEventParameterName3.values;
            if (bool != null) {
                hashMap.put("isLat", bool);
            }
            map.put("oaid", hashMap);
        }
    }

    private void AFKeystoreWrapper(Context context, String str, Map<String, Object> map, String str2, String str3) {
        int i10 = AppsFlyerConversionListener + 113;
        onResponseError = i10 % 128;
        int i11 = i10 % 2;
        AFa1qSDK aFe1lSDK = (str == null || str.trim().isEmpty()) ? new AFe1lSDK() : new AFe1tSDK();
        if (context != null) {
            aFe1lSDK.valueOf = (Application) context.getApplicationContext();
        }
        aFe1lSDK.afDebugLog = str;
        aFe1lSDK.AFKeystoreWrapper = map;
        aFe1lSDK.afRDLog = str2;
        aFe1lSDK.AFInAppEventParameterName = str3;
        valueOf(aFe1lSDK);
        int i12 = AppsFlyerConversionListener + 23;
        onResponseError = i12 % 128;
        int i13 = i12 % 2;
    }

    private static void valueOf(Context context, Map<String, Object> map) {
        int i10 = AppsFlyerConversionListener + 61;
        onResponseError = i10 % 128;
        if (i10 % 2 != 0) {
            map.put("btl", Float.toString(AFa1vSDK.AFa1wSDK.AFInAppEventType.AFInAppEventType(context).AFKeystoreWrapper));
            throw null;
        }
        AFa1vSDK.AFa1ySDK AFInAppEventType2 = AFa1vSDK.AFa1wSDK.AFInAppEventType.AFInAppEventType(context);
        map.put("btl", Float.toString(AFInAppEventType2.AFKeystoreWrapper));
        String str = AFInAppEventType2.AFInAppEventType;
        if (str != null) {
            int i11 = AppsFlyerConversionListener + 43;
            onResponseError = i11 % 128;
            int i12 = i11 % 2;
            map.put("btch", str);
            int i13 = AppsFlyerConversionListener + 25;
            onResponseError = i13 % 128;
            int i14 = i13 % 2;
        }
    }

    static void values() {
        onValidateInApp = new char[]{13800, 13748, 13815, 13820, 13811, 13802, 13801, 13804, 13810, 13803, 13805, 13819, 13806, 13765, 13812, 13739, 13782, 13822, 13807, 13817, 13823, 13808, 13816, 13790, 13809};
        AppsFlyerInAppPurchaseValidatorListener = (char) 5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0064, code lost:
    
        if ((true ^ r1.contains(r4)) != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006d, code lost:
    
        r1 = android.net.Uri.parse(r1).buildUpon();
        r2 = android.net.Uri.EMPTY.buildUpon();
        r3 = r3.afRDLog.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0089, code lost:
    
        if (r3.hasNext() == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x008b, code lost:
    
        r4 = r3.next();
        r1.appendQueryParameter(r4.getKey(), r4.getValue());
        r2.appendQueryParameter(r4.getKey(), r4.getValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b0, code lost:
    
        r1 = r1.build().toString();
        r9.put("appended_query_params", r2.build().getEncodedQuery());
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
    
        if (r1.contains(r4) != false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void AFInAppEventType(Context context, Map<String, Object> map, Uri uri) {
        AFc1zSDK aFc1zSDK = this.onValidateInAppFailure;
        if (context != null) {
            AFc1xSDK aFc1xSDK = aFc1zSDK.AFInAppEventType;
            int i10 = onResponseError + 51;
            AppsFlyerConversionListener = i10 % 128;
            if (i10 % 2 == 0) {
                aFc1xSDK.valueOf = context.getApplicationContext();
                int i11 = 39 / 0;
            } else {
                aFc1xSDK.valueOf = context.getApplicationContext();
            }
        }
        if (!map.containsKey("af_deeplink")) {
            int i12 = AppsFlyerConversionListener + 31;
            onResponseError = i12 % 128;
            if (i12 % 2 != 0) {
                AFKeystoreWrapper(uri.toString());
                String str = AFa1sSDK.AFInAppEventType().AFInAppEventParameterName;
                throw null;
            }
            String AFKeystoreWrapper2 = AFKeystoreWrapper(uri.toString());
            AFa1sSDK AFInAppEventType2 = AFa1sSDK.AFInAppEventType();
            String str2 = AFInAppEventType2.AFInAppEventParameterName;
            if (str2 != null && AFInAppEventType2.afRDLog != null) {
                int i13 = onResponseError + 79;
                AppsFlyerConversionListener = i13 % 128;
                if (i13 % 2 == 0) {
                    int i14 = 52 / 0;
                }
            }
            map.put("af_deeplink", AFKeystoreWrapper2);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("link", uri.toString());
        AFd1oSDK aFd1oSDK = new AFd1oSDK(valueOf(), UUID.randomUUID(), uri);
        if (aFd1oSDK.afWarnLog()) {
            int i15 = onResponseError + 101;
            AppsFlyerConversionListener = i15 % 128;
            if (i15 % 2 == 0) {
                map.put("isBrandedDomain", Boolean.TRUE);
                int i16 = 49 / 0;
            } else {
                map.put("isBrandedDomain", Boolean.TRUE);
            }
        }
        AFb1wSDK.AFKeystoreWrapper(context, hashMap, uri);
        if (!aFd1oSDK.afErrorLogForExcManagerOnly()) {
            AFb1kSDK.valueOf(hashMap);
            return;
        }
        aFd1oSDK.afDebugLog = values(hashMap);
        AFc1gSDK afDebugLog2 = this.onValidateInAppFailure.afDebugLog();
        afDebugLog2.valueOf.execute(afDebugLog2.new AnonymousClass1(aFd1oSDK));
    }

    public static boolean AFInAppEventType(Context context) {
        try {
            if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context) == 0) {
                int i10 = onResponseError + 33;
                AppsFlyerConversionListener = i10 % 128;
                return i10 % 2 != 0;
            }
        } catch (Throwable th) {
            AFLogger.afErrorLog("WARNING:  Google play services is unavailable. ", th);
        }
        try {
            context.getPackageManager().getPackageInfo("com.google.android.gms", 0);
            int i11 = AppsFlyerConversionListener + 73;
            onResponseError = i11 % 128;
            int i12 = i11 % 2;
            return true;
        } catch (PackageManager.NameNotFoundException e10) {
            AFLogger.afErrorLog("WARNING:  Google Play Services is unavailable. ", e10);
            return false;
        }
    }

    private static void AFKeystoreWrapper(Context context, Map<String, Object> map) {
        String str;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            int rotation = windowManager.getDefaultDisplay().getRotation();
            if (rotation == 0) {
                str = "p";
            } else if (rotation == 1) {
                str = "l";
            } else if (rotation == 2) {
                str = "pr";
            } else if (rotation != 3) {
                str = "";
            } else {
                int i10 = onResponseError + 125;
                AppsFlyerConversionListener = i10 % 128;
                int i11 = i10 % 2;
                str = "lr";
            }
            map.put("sc_o", str);
            int i12 = AppsFlyerConversionListener + 9;
            onResponseError = i12 % 128;
            int i13 = i12 % 2;
        }
    }

    private static void valueOf(AppsFlyerConversionListener appsFlyerConversionListener) {
        int i10 = AppsFlyerConversionListener;
        int i11 = i10 + 109;
        onResponseError = i11 % 128;
        int i12 = i11 % 2;
        if (appsFlyerConversionListener != null) {
            AFInAppEventParameterName = appsFlyerConversionListener;
            return;
        }
        int i13 = i10 + 39;
        onResponseError = i13 % 128;
        if (i13 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0019, code lost:
    
        r1 = r1.AFInAppEventType;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001b, code lost:
    
        if (r4 == null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x001d, code lost:
    
        r0 = r0 + 123;
        com.appsflyer.internal.AFb1zSDK.onResponseError = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0025, code lost:
    
        if ((r0 % 2) != 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
    
        r1.valueOf = r4.getApplicationContext();
        r0 = com.appsflyer.internal.AFb1zSDK.onResponseError + 29;
        com.appsflyer.internal.AFb1zSDK.AppsFlyerConversionListener = r0 % 128;
        r0 = r0 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
    
        r1.valueOf = r4.getApplicationContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0017, code lost:
    
        if (r4 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
    
        if (r4 != null) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void values(Context context, AFe1ySDK aFe1ySDK) {
        AFc1zSDK aFc1zSDK;
        int i10 = AppsFlyerConversionListener;
        int i11 = i10 + 117;
        onResponseError = i11 % 128;
        if (i11 % 2 != 0) {
            aFc1zSDK = this.onValidateInAppFailure;
            int i12 = 82 / 0;
        } else {
            aFc1zSDK = this.onValidateInAppFailure;
        }
        AFe1vSDK AFLogger2 = valueOf().AFLogger();
        AFe1xSDK AFInAppEventParameterName2 = AFa1mSDK.AFInAppEventParameterName(context);
        if (AFLogger2.valueOf()) {
            int i13 = onResponseError + 51;
            AppsFlyerConversionListener = i13 % 128;
            int i14 = i13 % 2;
            AFLogger2.valueOf.put("api_name", aFe1ySDK.toString());
            AFLogger2.AFInAppEventParameterName(AFInAppEventParameterName2);
        }
        AFLogger2.AFInAppEventType();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void AFInAppEventParameterName(AFa1qSDK aFa1qSDK, Activity activity) {
        String str;
        int i10 = AppsFlyerConversionListener + 69;
        int i11 = i10 % 128;
        onResponseError = i11;
        int i12 = i10 % 2;
        Application application = aFa1qSDK.valueOf;
        String str2 = "";
        if (activity != null) {
            int i13 = i11 + 119;
            AppsFlyerConversionListener = i13 % 128;
            int i14 = i13 % 2;
            if (activity.getIntent() != null) {
                int i15 = AppsFlyerConversionListener + 67;
                onResponseError = i15 % 128;
                int i16 = i15 % 2;
                Uri AFInAppEventType2 = AFb1iSDK.AFInAppEventType(activity);
                if (AFInAppEventType2 != null) {
                    int i17 = AppsFlyerConversionListener + 39;
                    onResponseError = i17 % 128;
                    if (i17 % 2 != 0) {
                        AFInAppEventType2.toString();
                        throw null;
                    }
                    str = AFInAppEventType2.toString();
                    if (this.onValidateInAppFailure.AFLogger$LogLevel().AFInAppEventType != null) {
                        AFLogger.afWarnLog("[LogEvent/Launch] AppsFlyer's SDK cannot send any event without providing DevKey.");
                        AppsFlyerRequestListener appsFlyerRequestListener = aFa1qSDK.values;
                        if (appsFlyerRequestListener != null) {
                            appsFlyerRequestListener.onError(RequestError.NO_DEV_KEY, AFb1eSDK.AFInAppEventParameterName);
                            return;
                        }
                        return;
                    }
                    String referrer = AppsFlyerProperties.getInstance().getReferrer(application);
                    if (referrer == null) {
                        int i18 = onResponseError + 9;
                        AppsFlyerConversionListener = i18 % 128;
                        int i19 = i18 % 2;
                    } else {
                        str2 = referrer;
                    }
                    aFa1qSDK.afRDLog = str2;
                    aFa1qSDK.AFInAppEventParameterName = str;
                    valueOf(aFa1qSDK);
                    int i20 = onResponseError + 83;
                    AppsFlyerConversionListener = i20 % 128;
                    int i21 = i20 % 2;
                    return;
                }
            }
        }
        str = "";
        if (this.onValidateInAppFailure.AFLogger$LogLevel().AFInAppEventType != null) {
        }
    }

    static /* synthetic */ void AFInAppEventParameterName(AFb1zSDK aFb1zSDK) {
        int i10 = onResponseError + 91;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        aFb1zSDK.afInfoLog();
        int i12 = onResponseError + 81;
        AppsFlyerConversionListener = i12 % 128;
        if (i12 % 2 == 0) {
            throw null;
        }
    }

    private static boolean AFInAppEventType(SharedPreferences sharedPreferences) {
        int i10 = onResponseError + 75;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        boolean parseBoolean = Boolean.parseBoolean(sharedPreferences.getString("sentSuccessfully", null));
        int i12 = onResponseError + 111;
        AppsFlyerConversionListener = i12 % 128;
        if (i12 % 2 != 0) {
            return parseBoolean;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x01e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void AFKeystoreWrapper(AFa1qSDK aFa1qSDK) {
        long j10;
        AFe1dSDK[] afDebugLog2;
        int length;
        int i10 = onResponseError + 109;
        int i11 = i10 % 128;
        AppsFlyerConversionListener = i11;
        int i12 = i10 % 2;
        Application application = aFa1qSDK.valueOf;
        if (application == null) {
            int i13 = i11 + 107;
            onResponseError = i13 % 128;
            int i14 = i13 % 2;
            AFLogger.afDebugLog("sendWithEvent - got null context. skipping event/launch.");
            return;
        }
        SharedPreferences AFKeystoreWrapper2 = AFKeystoreWrapper(application);
        AppsFlyerProperties.getInstance().saveProperties(AFKeystoreWrapper2);
        if (!this.onValidateInAppFailure.AFLogger$LogLevel().values()) {
            StringBuilder sb2 = new StringBuilder("sendWithEvent from activity: ");
            sb2.append(application.getClass().getName());
            AFLogger.afInfoLog(sb2.toString());
        }
        boolean values2 = aFa1qSDK.values();
        boolean z10 = aFa1qSDK instanceof AFe1uSDK;
        boolean z11 = aFa1qSDK instanceof AFe1qSDK;
        boolean z12 = aFa1qSDK instanceof AFe1pSDK;
        Map<String, ?> AFInAppEventParameterName2 = AFInAppEventParameterName(aFa1qSDK);
        String str = (String) AFInAppEventParameterName2.get("appsflyerKey");
        if (str != null) {
            int i15 = onResponseError + 47;
            AppsFlyerConversionListener = i15 % 128;
            int i16 = i15 % 2;
            if (str.length() != 0) {
                if (!isStopped()) {
                    AFLogger.afInfoLog("AppsFlyerLib.sendWithEvent");
                }
                byte b10 = 0;
                int AFInAppEventParameterName3 = AFInAppEventParameterName(AFKeystoreWrapper2, false);
                String format = (z12 || z11) ? String.format(afWarnLog, AppsFlyerLib.getInstance().getHostPrefix(), AFInAppEventType().getHostName()) : z10 ? String.format(AFLogger, AppsFlyerLib.getInstance().getHostPrefix(), AFInAppEventType().getHostName()) : values2 ? AFInAppEventParameterName3 < 2 ? String.format(AFLogger$LogLevel, AppsFlyerLib.getInstance().getHostPrefix(), AFInAppEventType().getHostName()) : String.format(AFVersionDeclaration, AppsFlyerLib.getInstance().getHostPrefix(), AFInAppEventType().getHostName()) : String.format(getLevel, AppsFlyerLib.getInstance().getHostPrefix(), AFInAppEventType().getHostName());
                StringBuilder sb3 = new StringBuilder();
                sb3.append(format);
                sb3.append(application.getPackageName());
                String obj = sb3.toString();
                String values3 = values(application);
                if (!z10) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(obj);
                    sb4.append("&buildnumber=6.9.4");
                    obj = sb4.toString();
                }
                if (values3 != null) {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(obj);
                    sb5.append("&channel=");
                    sb5.append(values3);
                    obj = sb5.toString();
                }
                AFInAppEventParameterName(AFInAppEventParameterName2);
                AFa1wSDK aFa1wSDK = new AFa1wSDK(this, aFa1qSDK.AFInAppEventType(obj).values(AFInAppEventParameterName2).AFInAppEventParameterName(AFInAppEventParameterName3), b10);
                if (values2) {
                    int i17 = AppsFlyerConversionListener + 97;
                    onResponseError = i17 % 128;
                    if (i17 % 2 != 0) {
                        afDebugLog2 = afDebugLog();
                        length = afDebugLog2.length;
                    } else {
                        afDebugLog2 = afDebugLog();
                        length = afDebugLog2.length;
                    }
                    boolean z13 = false;
                    for (int i18 = 0; i18 < length; i18++) {
                        AFe1dSDK aFe1dSDK = afDebugLog2[i18];
                        if (aFe1dSDK.afErrorLog == AFe1dSDK.AFa1zSDK.STARTED) {
                            StringBuilder sb6 = new StringBuilder("Failed to get ");
                            sb6.append(aFe1dSDK.valueOf);
                            sb6.append(" referrer, wait ...");
                            AFLogger.afDebugLog(sb6.toString());
                            z13 = true;
                        }
                    }
                    if (this.onDeepLinking) {
                        int i19 = AppsFlyerConversionListener + 7;
                        onResponseError = i19 % 128;
                        if (i19 % 2 != 0) {
                            afRDLog();
                            throw null;
                        }
                        if (!afRDLog()) {
                            AFLogger.afDebugLog("fetching Facebook deferred AppLink data, wait ...");
                            b10 = 1;
                            if (this.onValidateInAppFailure.AFLogger$LogLevel().AFInAppEventType()) {
                                b10 = 1;
                            }
                        }
                    }
                    b10 = z13 ? 1 : 0;
                    if (this.onValidateInAppFailure.AFLogger$LogLevel().AFInAppEventType()) {
                    }
                }
                ScheduledExecutorService AFInAppEventParameterName4 = this.onValidateInAppFailure.AFInAppEventParameterName();
                if (b10 != 0) {
                    int i20 = AppsFlyerConversionListener + 41;
                    onResponseError = i20 % 128;
                    if (i20 % 2 != 0) {
                        throw null;
                    }
                    j10 = 500;
                } else {
                    j10 = 0;
                }
                AFKeystoreWrapper(AFInAppEventParameterName4, aFa1wSDK, j10, TimeUnit.MILLISECONDS);
                return;
            }
        }
        AFLogger.afDebugLog("Not sending data yet, waiting for dev key");
        AppsFlyerRequestListener appsFlyerRequestListener = aFa1qSDK.values;
        if (appsFlyerRequestListener != null) {
            appsFlyerRequestListener.onError(RequestError.NO_DEV_KEY, AFb1eSDK.AFInAppEventParameterName);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004a, code lost:
    
        if (afErrorLog() != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        r6 = r6.values;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0055, code lost:
    
        if (r6 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
    
        r6.onError(com.appsflyer.attribution.RequestError.EVENT_TIMEOUT, com.appsflyer.internal.AFb1eSDK.values);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
    
        r6 = com.appsflyer.internal.AFb1zSDK.AppsFlyerConversionListener + 29;
        com.appsflyer.internal.AFb1zSDK.onResponseError = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0068, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        if (afErrorLog() != false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void valueOf(AFa1qSDK aFa1qSDK) {
        byte b10 = 0;
        boolean z10 = aFa1qSDK.afDebugLog == null;
        if (AFInAppEventParameterName()) {
            int i10 = AppsFlyerConversionListener + 87;
            onResponseError = i10 % 128;
            int i11 = i10 % 2;
            AFLogger.afInfoLog("CustomerUserId not set, reporting is disabled", true);
            return;
        }
        if (z10) {
            int i12 = AppsFlyerConversionListener + 17;
            onResponseError = i12 % 128;
            int i13 = i12 % 2;
            if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.LAUNCH_PROTECT_ENABLED, true)) {
                int i14 = onResponseError + 7;
                AppsFlyerConversionListener = i14 % 128;
                if (i14 % 2 == 0) {
                    int i15 = 48 / 0;
                }
            } else {
                AFLogger.afInfoLog("Allowing multiple launches within a 5 second time window.");
            }
            this.AppsFlyer2dXConversionCallback = System.currentTimeMillis();
        }
        AFKeystoreWrapper(this.onValidateInAppFailure.AFInAppEventParameterName(), new AFa1zSDK(this, aFa1qSDK, b10), 0L, TimeUnit.MILLISECONDS);
    }

    public static void values(Context context, Map<String, ? super String> map) {
        String str;
        String str2;
        int i10 = onResponseError + 113;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        boolean AFInAppEventType2 = AFInAppEventType(AppsFlyerProperties.DISABLE_NETWORK_DATA, false);
        AFa1kSDK aFa1kSDK = AFa1kSDK.AFa1zSDK.valueOf;
        AFa1kSDK.AFa1xSDK AFInAppEventParameterName2 = AFa1kSDK.AFInAppEventParameterName(context);
        map.put("network", AFInAppEventParameterName2.valueOf);
        if ((!AFInAppEventType2) && (str2 = AFInAppEventParameterName2.values) != null) {
            map.put("operator", str2);
            int i12 = AppsFlyerConversionListener + 45;
            onResponseError = i12 % 128;
            int i13 = i12 % 2;
        }
        if (AFInAppEventType2 || (str = AFInAppEventParameterName2.AFInAppEventType) == null) {
            return;
        }
        int i14 = AppsFlyerConversionListener + LocationRequest.PRIORITY_NO_POWER;
        onResponseError = i14 % 128;
        int i15 = i14 % 2;
        map.put("carrier", str);
        if (i15 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
    
        if (r4.remove("android_id") != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
    
        com.appsflyer.AFLogger.afInfoLog("validateGaidAndIMEI :: removing: android_id");
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0055, code lost:
    
        if (r4.remove("android_id") != null) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void AFInAppEventParameterName(Map<String, Object> map) {
        int i10 = onResponseError + 39;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        if (!AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, false) && !AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false) && map.get("advertiserId") != null) {
            try {
                if (!(!AFb1qSDK.values(this.afRDLog))) {
                    int i12 = AppsFlyerConversionListener + 35;
                    onResponseError = i12 % 128;
                    if (i12 % 2 != 0) {
                        int i13 = 42 / 0;
                    }
                }
                if (AFb1qSDK.values(this.onValidateInAppFailure.AFLogger$LogLevel().values)) {
                    int i14 = onResponseError + 109;
                    AppsFlyerConversionListener = i14 % 128;
                    if (i14 % 2 == 0) {
                        map.remove("imei");
                        throw null;
                    }
                    if (map.remove("imei") != null) {
                        AFLogger.afInfoLog("validateGaidAndIMEI :: removing: imei");
                        return;
                    }
                    return;
                }
                return;
            } catch (Exception e10) {
                AFLogger.afErrorLog("failed to remove IMEI or AndroidID key from params; ", e10);
            }
        }
        int i15 = onResponseError + 65;
        AppsFlyerConversionListener = i15 % 128;
        int i16 = i15 % 2;
    }

    private static boolean AFInAppEventType(String str, boolean z10) {
        int i10 = onResponseError + 27;
        AppsFlyerConversionListener = i10 % 128;
        if (i10 % 2 != 0) {
            return AppsFlyerProperties.getInstance().getBoolean(str, z10);
        }
        AppsFlyerProperties.getInstance().getBoolean(str, z10);
        throw null;
    }

    static /* synthetic */ void AFKeystoreWrapper(AFb1zSDK aFb1zSDK, AFa1qSDK aFa1qSDK) {
        int i10 = onResponseError + 109;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        aFb1zSDK.AFKeystoreWrapper(aFa1qSDK);
        if (i11 == 0) {
            throw null;
        }
        int i12 = AppsFlyerConversionListener + 119;
        onResponseError = i12 % 128;
        int i13 = i12 % 2;
    }

    private static void valueOf(String str) {
        try {
            if (!new JSONObject(str).has("pid")) {
                AFLogger.afWarnLog("Cannot set preinstall attribution data without a media source");
                return;
            }
            int i10 = AppsFlyerConversionListener + 87;
            onResponseError = i10 % 128;
            int i11 = i10 % 2;
            values("preInstallName", str);
            int i12 = AppsFlyerConversionListener + 19;
            onResponseError = i12 % 128;
            int i13 = i12 % 2;
        } catch (JSONException e10) {
            AFLogger.afErrorLog("Error parsing JSON for preinstall", e10);
        }
    }

    private static void values(Context context, Map<String, Object> map, String str) {
        int i10 = AppsFlyerConversionListener + 17;
        onResponseError = i10 % 128;
        int i11 = i10 % 2;
        SharedPreferences AFKeystoreWrapper2 = AFKeystoreWrapper(context);
        SharedPreferences.Editor edit = AFKeystoreWrapper2.edit();
        try {
            String string = AFKeystoreWrapper2.getString("prev_event_name", null);
            if (string != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("prev_event_timestamp", AFKeystoreWrapper2.getLong("prev_event_timestamp", -1L));
                jSONObject.put("prev_event_name", string);
                map.put("prev_event", jSONObject);
            }
            edit.putString("prev_event_name", str).putLong("prev_event_timestamp", System.currentTimeMillis()).apply();
            int i12 = onResponseError + 91;
            AppsFlyerConversionListener = i12 % 128;
            if (i12 % 2 == 0) {
                throw null;
            }
        } catch (Exception e10) {
            AFLogger.afErrorLog("Error while processing previous event.", e10);
        }
    }

    static /* synthetic */ void AFInAppEventParameterName(ScheduledExecutorService scheduledExecutorService, Runnable runnable, TimeUnit timeUnit) {
        int i10 = AppsFlyerConversionListener + 13;
        onResponseError = i10 % 128;
        int i11 = i10 % 2;
        AFKeystoreWrapper(scheduledExecutorService, runnable, 0L, timeUnit);
        int i12 = AppsFlyerConversionListener + 85;
        onResponseError = i12 % 128;
        if (i12 % 2 != 0) {
            int i13 = 57 / 0;
        }
    }

    private static void valueOf(Map<String, Object> map, AFe1vSDK aFe1vSDK) {
        HashMap hashMap = new HashMap(aFe1vSDK.values);
        aFe1vSDK.values.clear();
        aFe1vSDK.AFKeystoreWrapper.AFInAppEventParameterName("gcd");
        if (!hashMap.isEmpty()) {
            int i10 = AppsFlyerConversionListener + 69;
            onResponseError = i10 % 128;
            int i11 = i10 % 2;
            AFInAppEventType(map).put("gcd", hashMap);
            if (i11 != 0) {
                throw null;
            }
        }
        int i12 = onResponseError + 67;
        AppsFlyerConversionListener = i12 % 128;
        int i13 = i12 % 2;
    }

    private static void values(Context context, boolean z10, Map<String, Object> map, int i10) {
        HashMap hashMap = new HashMap();
        hashMap.put("cpu_abi", AFInAppEventType("ro.product.cpu.abi"));
        hashMap.put("cpu_abi2", AFInAppEventType("ro.product.cpu.abi2"));
        hashMap.put("arch", AFInAppEventType("os.arch"));
        hashMap.put("build_display_id", AFInAppEventType("ro.build.display.id"));
        if (z10) {
            int i11 = AppsFlyerConversionListener + 93;
            onResponseError = i11 % 128;
            int i12 = i11 % 2;
            valueOf(context, hashMap);
            if (i12 == 0 ? i10 <= 2 : i10 <= 2) {
                hashMap.putAll(AFa1cSDK.AFInAppEventType(context).values());
                int i13 = AppsFlyerConversionListener + 75;
                onResponseError = i13 % 128;
                int i14 = i13 % 2;
            }
        }
        hashMap.put("dim", AFa1bSDK.valueOf(context));
        map.put("deviceData", hashMap);
    }

    final void AFKeystoreWrapper(WeakReference<Context> weakReference) {
        int i10 = AppsFlyerConversionListener + 27;
        onResponseError = i10 % 128;
        int i11 = i10 % 2;
        if (weakReference.get() == null) {
            return;
        }
        AFLogger.afInfoLog("app went to background");
        SharedPreferences AFKeystoreWrapper2 = AFKeystoreWrapper(weakReference.get());
        AppsFlyerProperties.getInstance().saveProperties(AFKeystoreWrapper2);
        long j10 = valueOf().AFLogger().afWarnLog;
        HashMap hashMap = new HashMap();
        String str = this.onValidateInAppFailure.AFLogger$LogLevel().AFInAppEventType;
        if (str == null) {
            AFLogger.afWarnLog("[callStats] AppsFlyer's SDK cannot send any event without providing DevKey.");
            return;
        }
        String AFInAppEventParameterName2 = AFInAppEventParameterName("KSAppsFlyerId");
        if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
            int i12 = onResponseError + 27;
            AppsFlyerConversionListener = i12 % 128;
            int i13 = i12 % 2;
            hashMap.put(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
            if (i13 == 0) {
                throw null;
            }
        }
        AFa1rSDK values2 = AFb1ySDK.values(weakReference.get().getContentResolver());
        if (values2 != null) {
            hashMap.put("amazon_aid", values2.AFKeystoreWrapper);
            hashMap.put("amazon_aid_limit", String.valueOf(values2.values));
        }
        String string = AppsFlyerProperties.getInstance().getString("advertiserId");
        if (string != null) {
            int i14 = onResponseError + 73;
            AppsFlyerConversionListener = i14 % 128;
            int i15 = i14 % 2;
            hashMap.put("advertiserId", string);
        }
        hashMap.put("app_id", weakReference.get().getPackageName());
        hashMap.put("devkey", str);
        hashMap.put("uid", AFb1sSDK.AFInAppEventType(weakReference));
        hashMap.put("time_in_app", String.valueOf(j10));
        hashMap.put("statType", "user_closed_app");
        hashMap.put("platform", "Android");
        hashMap.put("launch_counter", Integer.toString(AFInAppEventParameterName(AFKeystoreWrapper2, false)));
        hashMap.put(AppsFlyerProperties.CHANNEL, values(weakReference.get()));
        if (AFInAppEventParameterName2 == null) {
            int i16 = onResponseError + 23;
            AppsFlyerConversionListener = i16 % 128;
            int i17 = i16 % 2;
            AFInAppEventParameterName2 = "";
        }
        hashMap.put("originalAppsflyerId", AFInAppEventParameterName2);
        if (!this.onResponseNative) {
            AFLogger.afDebugLog("Stats call is disabled, ignore ...");
            return;
        }
        AFe1nSDK aFe1nSDK = new AFe1nSDK();
        aFe1nSDK.afWarnLog = isStopped();
        AFd1rSDK aFd1rSDK = new AFd1rSDK((AFe1nSDK) aFe1nSDK.AFInAppEventParameterName(this.onValidateInAppFailure.values().valueOf.AFInAppEventType("appsFlyerCount")).values(hashMap).AFInAppEventType(String.format(afDebugLog, AppsFlyerLib.getInstance().getHostPrefix(), AFInAppEventType().getHostName())), this.onValidateInAppFailure);
        AFc1gSDK afDebugLog2 = this.onValidateInAppFailure.afDebugLog();
        afDebugLog2.valueOf.execute(afDebugLog2.new AnonymousClass1(aFd1rSDK));
        int i18 = AppsFlyerConversionListener + 107;
        onResponseError = i18 % 128;
        int i19 = i18 % 2;
    }

    private static void AFKeystoreWrapper(Map<String, Object> map) {
        int i10 = onResponseError + 25;
        AppsFlyerConversionListener = i10 % 128;
        if (i10 % 2 == 0) {
            AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.ONELINK_ID);
            AppsFlyerProperties.getInstance().getString("onelinkVersion");
            throw null;
        }
        String string = AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.ONELINK_ID);
        String string2 = AppsFlyerProperties.getInstance().getString("onelinkVersion");
        if (string != null) {
            int i11 = onResponseError + 19;
            AppsFlyerConversionListener = i11 % 128;
            int i12 = i11 % 2;
            map.put("onelink_id", string);
            if (i12 == 0) {
                throw null;
            }
        }
        if (string2 != null) {
            map.put("onelink_ver", string2);
        }
    }

    static /* synthetic */ boolean valueOf(AFb1zSDK aFb1zSDK, AFa1qSDK aFa1qSDK, SharedPreferences sharedPreferences) {
        int i10 = AppsFlyerConversionListener + 89;
        onResponseError = i10 % 128;
        if (i10 % 2 == 0) {
            return aFb1zSDK.AFInAppEventParameterName(aFa1qSDK, sharedPreferences);
        }
        aFb1zSDK.AFInAppEventParameterName(aFa1qSDK, sharedPreferences);
        throw null;
    }

    private static void values(String str, String str2) {
        int i10 = AppsFlyerConversionListener + 59;
        onResponseError = i10 % 128;
        int i11 = i10 % 2;
        AppsFlyerProperties.getInstance().set(str, str2);
        int i12 = AppsFlyerConversionListener + 103;
        onResponseError = i12 % 128;
        int i13 = i12 % 2;
    }

    public final boolean AFInAppEventParameterName() {
        int i10 = onResponseError + 59;
        AppsFlyerConversionListener = i10 % 128;
        if (i10 % 2 != 0 ? !(!AFInAppEventType(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, false)) : AFInAppEventType(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, false)) {
            if (AFKeystoreWrapper() == null) {
                int i11 = onResponseError + 61;
                AppsFlyerConversionListener = i11 % 128;
                int i12 = i11 % 2;
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0060 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean AFInAppEventParameterName(AFa1qSDK aFa1qSDK, SharedPreferences sharedPreferences) {
        int AFInAppEventParameterName2;
        boolean z10;
        int i10;
        int i11 = onResponseError + 27;
        AppsFlyerConversionListener = i11 % 128;
        if (i11 % 2 != 0 ? (AFInAppEventParameterName2 = AFInAppEventParameterName(sharedPreferences, false)) == 1 : (AFInAppEventParameterName2 = AFInAppEventParameterName(sharedPreferences, false)) == 0) {
            if (!(aFa1qSDK instanceof AFe1pSDK)) {
                z10 = true;
                if (!sharedPreferences.getBoolean(AppsFlyerProperties.NEW_REFERRER_SENT, false)) {
                    int i12 = onResponseError + 123;
                    int i13 = i12 % 128;
                    AppsFlyerConversionListener = i13;
                    if (i12 % 2 != 0 ? AFInAppEventParameterName2 == 1 : AFInAppEventParameterName2 == 1) {
                        int i14 = i13 + 19;
                        onResponseError = i14 % 128;
                        int i15 = i14 % 2;
                        i10 = onResponseError + 23;
                        AppsFlyerConversionListener = i10 % 128;
                        if (i10 % 2 != 0) {
                            return true;
                        }
                        throw null;
                    }
                }
                if (!z10) {
                    return false;
                }
                i10 = onResponseError + 23;
                AppsFlyerConversionListener = i10 % 128;
                if (i10 % 2 != 0) {
                }
            }
        }
        int i16 = AppsFlyerConversionListener + 65;
        onResponseError = i16 % 128;
        int i17 = i16 % 2;
        z10 = false;
        if (!sharedPreferences.getBoolean(AppsFlyerProperties.NEW_REFERRER_SENT, false)) {
        }
        if (!z10) {
        }
        i10 = onResponseError + 23;
        AppsFlyerConversionListener = i10 % 128;
        if (i10 % 2 != 0) {
        }
    }

    private static void AFKeystoreWrapper(ScheduledExecutorService scheduledExecutorService, Runnable runnable, long j10, TimeUnit timeUnit) {
        String str;
        int i10 = AppsFlyerConversionListener + 93;
        onResponseError = i10 % 128;
        int i11 = i10 % 2;
        try {
            scheduledExecutorService.schedule(runnable, j10, timeUnit);
            int i12 = onResponseError + LocationRequest.PRIORITY_NO_POWER;
            AppsFlyerConversionListener = i12 % 128;
            if (i12 % 2 == 0) {
                throw null;
            }
        } catch (RejectedExecutionException e10) {
            e = e10;
            str = "scheduleJob failed with RejectedExecutionException Exception";
            AFLogger.afErrorLog(str, e);
        } catch (Throwable th) {
            e = th;
            str = "scheduleJob failed with Exception";
            AFLogger.afErrorLog(str, e);
        }
    }

    private static void values(String str, boolean z10) {
        int i10 = onResponseError + 35;
        AppsFlyerConversionListener = i10 % 128;
        if (i10 % 2 != 0) {
            AppsFlyerProperties.getInstance().set(str, z10);
        } else {
            AppsFlyerProperties.getInstance().set(str, z10);
            int i11 = 95 / 0;
        }
    }

    static /* synthetic */ boolean AFKeystoreWrapper(AFb1zSDK aFb1zSDK, boolean z10) {
        int i10 = AppsFlyerConversionListener + 17;
        int i11 = i10 % 128;
        onResponseError = i11;
        int i12 = i10 % 2;
        aFb1zSDK.onResponseNative = z10;
        if (i12 != 0) {
            throw null;
        }
        int i13 = i11 + 7;
        AppsFlyerConversionListener = i13 % 128;
        if (i13 % 2 != 0) {
            return z10;
        }
        throw null;
    }

    private static void values(JSONObject jSONObject) {
        String str;
        ArrayList arrayList = new ArrayList();
        Iterator<String> keys = jSONObject.keys();
        int i10 = onResponseError + 51;
        AppsFlyerConversionListener = i10 % 128;
        int i11 = i10 % 2;
        while (true) {
            int i12 = 0;
            if (!keys.hasNext()) {
                break;
            }
            try {
                JSONArray jSONArray = new JSONArray((String) jSONObject.get(keys.next()));
                while (i12 < jSONArray.length()) {
                    int i13 = AppsFlyerConversionListener + 97;
                    onResponseError = i13 % 128;
                    if (i13 % 2 != 0) {
                        arrayList.add(Long.valueOf(jSONArray.getLong(i12)));
                        i12 += 14;
                    } else {
                        arrayList.add(Long.valueOf(jSONArray.getLong(i12)));
                        i12++;
                    }
                }
            } catch (JSONException e10) {
                AFLogger.afErrorLogForExcManagerOnly("error at timeStampArr", e10);
            }
        }
        Collections.sort(arrayList);
        Iterator<String> keys2 = jSONObject.keys();
        loop2: while (true) {
            str = null;
            while (keys2.hasNext()) {
                int i14 = AppsFlyerConversionListener + 65;
                onResponseError = i14 % 128;
                int i15 = i14 % 2;
                if (str != null) {
                    break loop2;
                }
                String next = keys2.next();
                try {
                    JSONArray jSONArray2 = new JSONArray((String) jSONObject.get(next));
                    int i16 = 0;
                    while (i16 < jSONArray2.length()) {
                        int i17 = AppsFlyerConversionListener + 45;
                        onResponseError = i17 % 128;
                        if (i17 % 2 == 0) {
                            if (jSONArray2.getLong(i16) == ((Long) arrayList.get(0)).longValue()) {
                                break;
                            }
                            if (jSONArray2.getLong(i16) == ((Long) arrayList.get(1)).longValue()) {
                                break;
                            }
                            i16++;
                            str = next;
                        } else if (jSONArray2.getLong(i16) != ((Long) arrayList.get(1)).longValue()) {
                            if (jSONArray2.getLong(i16) == ((Long) arrayList.get(1)).longValue() && jSONArray2.getLong(i16) != ((Long) arrayList.get(arrayList.size() - 1)).longValue()) {
                                i16++;
                                str = next;
                            }
                        }
                    }
                } catch (JSONException e11) {
                    AFLogger.afErrorLogForExcManagerOnly("error at manageExtraReferrers", e11);
                }
            }
            break loop2;
        }
        if (str != null) {
            jSONObject.remove(str);
        }
    }

    private static boolean AFKeystoreWrapper(File file) {
        if (file != null) {
            int i10 = onResponseError + 93;
            AppsFlyerConversionListener = i10 % 128;
            int i11 = i10 % 2;
            if (file.exists()) {
                return false;
            }
        }
        int i12 = onResponseError + 59;
        AppsFlyerConversionListener = i12 % 128;
        int i13 = i12 % 2;
        return true;
    }
}
