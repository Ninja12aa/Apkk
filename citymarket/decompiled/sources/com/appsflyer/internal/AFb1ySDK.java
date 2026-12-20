package com.appsflyer.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.AFa1dSDK;
import com.appsflyer.oaid.OaidClient;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class AFb1ySDK {
    static String AFInAppEventParameterName;
    static Boolean AFKeystoreWrapper;
    private final ExecutorService AFInAppEventType;
    public final AFc1pSDK valueOf;

    public AFb1ySDK() {
    }

    public AFb1ySDK(AFc1pSDK aFc1pSDK, ExecutorService executorService) {
        this.valueOf = aFc1pSDK;
        this.AFInAppEventType = executorService;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AFa1rSDK AFInAppEventParameterName(Context context) {
        Boolean bool;
        OaidClient.Info fetch;
        AppsFlyerProperties appsFlyerProperties = AppsFlyerProperties.getInstance();
        String str = AFInAppEventParameterName;
        boolean z10 = str != null;
        if (!z10) {
            Boolean bool2 = AFKeystoreWrapper;
            if ((bool2 != null && bool2.booleanValue()) || (AFKeystoreWrapper == null && appsFlyerProperties.getBoolean(AppsFlyerProperties.COLLECT_OAID, true))) {
                try {
                    OaidClient oaidClient = new OaidClient(context);
                    oaidClient.setLogging(appsFlyerProperties.isEnableLog());
                    fetch = oaidClient.fetch();
                } catch (Throwable th) {
                    th = th;
                    str = null;
                }
                if (fetch != null) {
                    String id2 = fetch.getId();
                    try {
                        bool = fetch.getLat();
                        str = id2;
                    } catch (Throwable th2) {
                        th = th2;
                        str = id2;
                        AFLogger.afErrorLogForExcManagerOnly("No OAID library", th);
                        AFLogger.afDebugLog("No OAID library");
                        bool = null;
                        if (str != null) {
                        }
                    }
                    if (str != null) {
                        return null;
                    }
                    AFa1rSDK aFa1rSDK = new AFa1rSDK(str, bool);
                    aFa1rSDK.AFInAppEventParameterName = Boolean.valueOf(z10);
                    return aFa1rSDK;
                }
            }
            bool = null;
            str = null;
            if (str != null) {
            }
        }
        bool = null;
        if (str != null) {
        }
    }

    private static boolean AFInAppEventType() {
        Boolean bool = AFKeystoreWrapper;
        return bool == null || bool.booleanValue();
    }

    public static AFa1rSDK values(ContentResolver contentResolver) {
        String str;
        if (!AFInAppEventType() || contentResolver == null || AppsFlyerProperties.getInstance().getString("amazon_aid") != null || !"Amazon".equals(Build.MANUFACTURER)) {
            return null;
        }
        int i10 = Settings.Secure.getInt(contentResolver, "limit_ad_tracking", 2);
        if (i10 == 0) {
            return new AFa1rSDK(Settings.Secure.getString(contentResolver, "advertising_id"), Boolean.FALSE);
        }
        if (i10 == 2) {
            return null;
        }
        try {
            str = Settings.Secure.getString(contentResolver, "advertising_id");
        } catch (Throwable th) {
            AFLogger.afErrorLog("Couldn't fetch Amazon Advertising ID (Ad-Tracking is limited!)", th);
            str = "";
        }
        return new AFa1rSDK(str, Boolean.TRUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0143 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AFa1rSDK values(Context context, Map<String, Object> map) {
        int i10;
        Throwable th;
        boolean z10;
        Boolean bool;
        Object obj;
        String str;
        AdvertisingIdClient.Info advertisingIdInfo;
        Boolean bool2 = null;
        if (!AFInAppEventType()) {
            return null;
        }
        AFLogger.afInfoLog("Trying to fetch GAID..");
        StringBuilder sb2 = new StringBuilder();
        try {
            i10 = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context);
        } catch (Throwable th2) {
            AFLogger.afErrorLogForExcManagerOnly("isGooglePlayServicesAvailable error", th2);
            i10 = -1;
        }
        try {
            advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
        } catch (Throwable th3) {
            th = th3;
            z10 = false;
            bool = null;
        }
        if (advertisingIdInfo == null) {
            sb2.append("gpsAdInfo-null |");
            throw new IllegalStateException("GpsAdIndo is null");
        }
        String id2 = advertisingIdInfo.getId();
        try {
            bool2 = Boolean.valueOf(advertisingIdInfo.isLimitAdTrackingEnabled());
        } catch (Throwable th4) {
            th = th4;
            z10 = false;
        }
        if (id2 != 0) {
            try {
                if (id2.length() == 0) {
                }
                z10 = true;
                obj = id2;
            } catch (Throwable th5) {
                th = th5;
                z10 = true;
                Throwable th6 = th;
                bool = bool2;
                bool2 = id2;
                th = th6;
                AFLogger.afErrorLog(th.getMessage(), th);
                sb2.append(th.getClass().getSimpleName());
                sb2.append(" |");
                AFLogger.afInfoLog("WARNING: Google Play Services is missing.");
                if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.ENABLE_GPS_FALLBACK, true)) {
                    try {
                        AFa1dSDK.AFa1xSDK values = AFa1dSDK.values(context);
                        String str2 = values.values;
                        bool2 = Boolean.valueOf(values.values());
                        if (str2 != null) {
                            if (str2.length() == 0) {
                            }
                            obj = str2;
                        }
                        sb2.append("emptyOrNull (bypass) |");
                        obj = str2;
                    } catch (Throwable th7) {
                        AFLogger.afErrorLog(th7.getMessage(), th7, true, false, false);
                        sb2.append(th7.getClass().getSimpleName());
                        sb2.append(" |");
                        Object string = AppsFlyerProperties.getInstance().getString("advertiserId");
                        Boolean valueOf = Boolean.valueOf(!Boolean.parseBoolean(AppsFlyerProperties.getInstance().getString("advertiserIdEnabled")));
                        AFLogger.afInfoLog(th7.getLocalizedMessage() != null ? th7.getLocalizedMessage() : th7.toString());
                        bool2 = valueOf;
                        obj = string;
                    }
                } else {
                    obj = bool2;
                    bool2 = bool;
                }
                str = obj;
                if (context.getClass().getName().equals("android.app.ReceiverRestrictedContext")) {
                }
                if (sb2.length() > 0) {
                }
                if (str != 0) {
                }
                return new AFa1rSDK(str, bool2);
            }
            str = obj;
            if (context.getClass().getName().equals("android.app.ReceiverRestrictedContext")) {
                String string2 = AppsFlyerProperties.getInstance().getString("advertiserId");
                bool2 = Boolean.valueOf(!Boolean.parseBoolean(AppsFlyerProperties.getInstance().getString("advertiserIdEnabled")));
                sb2.append("context = android.app.ReceiverRestrictedContext |");
                str = string2;
            }
            if (sb2.length() > 0) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(i10);
                sb3.append(": ");
                sb3.append((Object) sb2);
                map.put("gaidError", sb3.toString());
            }
            if (str != 0 && bool2 != null) {
                map.put("advertiserId", str);
                map.put("advertiserIdEnabled", String.valueOf(!bool2.booleanValue()));
                AppsFlyerProperties.getInstance().set("advertiserId", str);
                AppsFlyerProperties.getInstance().set("advertiserIdEnabled", String.valueOf(!bool2.booleanValue()));
                map.put("isGaidWithGps", String.valueOf(z10));
            }
            return new AFa1rSDK(str, bool2);
        }
        sb2.append("emptyOrNull |");
        z10 = true;
        obj = id2;
        str = obj;
        if (context.getClass().getName().equals("android.app.ReceiverRestrictedContext")) {
        }
        if (sb2.length() > 0) {
        }
        if (str != 0) {
            map.put("advertiserId", str);
            map.put("advertiserIdEnabled", String.valueOf(!bool2.booleanValue()));
            AppsFlyerProperties.getInstance().set("advertiserId", str);
            AppsFlyerProperties.getInstance().set("advertiserIdEnabled", String.valueOf(!bool2.booleanValue()));
            map.put("isGaidWithGps", String.valueOf(z10));
        }
        return new AFa1rSDK(str, bool2);
    }
}
