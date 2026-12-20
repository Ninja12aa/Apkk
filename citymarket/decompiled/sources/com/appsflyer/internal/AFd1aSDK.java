package com.appsflyer.internal;

import com.appsflyer.AFInAppEventParameterName;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AFd1aSDK extends AFd1vSDK<Map<String, Object>> {
    private static final List<String> afDebugLog = Arrays.asList("googleplay", "playstore", "googleplaystore");
    private Map<String, Object> AFLogger$LogLevel;
    private final AFc1vSDK AFVersionDeclaration;
    private final AFe1vSDK afErrorLogForExcManagerOnly;
    private final AFc1ySDK afWarnLog;
    private final AFd1mSDK getLevel;
    private String onInstallConversionDataLoadedNative;

    public AFd1aSDK(AFb1aSDK aFb1aSDK) {
        super(AFc1fSDK.GCDSDK, new AFc1fSDK[]{AFc1fSDK.RC_CDN}, aFb1aSDK, "GCD-FETCH");
        this.AFVersionDeclaration = aFb1aSDK.valueOf();
        this.getLevel = aFb1aSDK.afInfoLog();
        this.afErrorLogForExcManagerOnly = aFb1aSDK.AFLogger();
        this.afWarnLog = aFb1aSDK.values();
        this.AFInAppEventType.add(AFc1fSDK.CONVERSION);
        this.AFInAppEventType.add(AFc1fSDK.LAUNCH);
    }

    @Override // com.appsflyer.internal.AFd1vSDK, com.appsflyer.internal.AFc1eSDK
    public final void AFInAppEventType() {
        super.AFInAppEventType();
        Map<String, Object> map = this.AFLogger$LogLevel;
        String str = this.onInstallConversionDataLoadedNative;
        if (map != null) {
            AFe1zSDK.AFInAppEventType(map);
        } else if (str == null || str.isEmpty()) {
            AFe1zSDK.AFInAppEventType("Unknown error");
        } else {
            AFe1zSDK.AFInAppEventType(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0052 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0086 A[Catch: all -> 0x0069, Exception -> 0x006c, AFc1bSDK -> 0x006f, TryCatch #3 {AFc1bSDK -> 0x006f, Exception -> 0x006c, blocks: (B:11:0x0025, B:17:0x002f, B:23:0x003f, B:30:0x0052, B:37:0x0072, B:39:0x0086, B:41:0x00a0, B:43:0x00a6, B:44:0x00b1, B:46:0x00b7, B:48:0x00bd, B:49:0x00cf, B:50:0x00d3, B:51:0x00e2, B:53:0x0101, B:54:0x0106), top: B:10:0x0025, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b7 A[Catch: all -> 0x0069, Exception -> 0x006c, AFc1bSDK -> 0x006f, TryCatch #3 {AFc1bSDK -> 0x006f, Exception -> 0x006c, blocks: (B:11:0x0025, B:17:0x002f, B:23:0x003f, B:30:0x0052, B:37:0x0072, B:39:0x0086, B:41:0x00a0, B:43:0x00a6, B:44:0x00b1, B:46:0x00b7, B:48:0x00bd, B:49:0x00cf, B:50:0x00d3, B:51:0x00e2, B:53:0x0101, B:54:0x0106), top: B:10:0x0025, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0101 A[Catch: all -> 0x0069, Exception -> 0x006c, AFc1bSDK -> 0x006f, TryCatch #3 {AFc1bSDK -> 0x006f, Exception -> 0x006c, blocks: (B:11:0x0025, B:17:0x002f, B:23:0x003f, B:30:0x0052, B:37:0x0072, B:39:0x0086, B:41:0x00a0, B:43:0x00a6, B:44:0x00b1, B:46:0x00b7, B:48:0x00bd, B:49:0x00cf, B:50:0x00d3, B:51:0x00e2, B:53:0x0101, B:54:0x0106), top: B:10:0x0025, outer: #2 }] */
    @Override // com.appsflyer.internal.AFd1vSDK, com.appsflyer.internal.AFc1eSDK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AFc1lSDK AFKeystoreWrapper() {
        AFc1lSDK aFc1lSDK;
        boolean z10;
        Map<String, Object> map;
        int statusCode;
        Boolean bool;
        AFc1lSDK aFc1lSDK2;
        String format;
        if (((AFd1vSDK) this).afRDLog.values()) {
            AFLogger.afDebugLog("[GCD-E03] 'isStopTracking' enabled");
            this.onInstallConversionDataLoadedNative = "'isStopTracking' enabled";
            throw new AFc1aSDK();
        }
        AFc1lSDK aFc1lSDK3 = AFc1lSDK.FAILURE;
        int i10 = 0;
        while (i10 <= 2) {
            boolean z11 = i10 >= 2;
            this.afErrorLogForExcManagerOnly.getLevel = System.currentTimeMillis();
            try {
                try {
                    aFc1lSDK = super.AFKeystoreWrapper();
                    ResponseNetwork responseNetwork = ((AFd1vSDK) this).AFLogger;
                    if (responseNetwork != null) {
                        int statusCode2 = responseNetwork.getStatusCode();
                        if (statusCode2 != 403 && statusCode2 < 500) {
                            z10 = false;
                            if (!responseNetwork.isSuccessful() && statusCode2 != 404) {
                                if (!z11) {
                                    if (!z10) {
                                    }
                                }
                                this.onInstallConversionDataLoadedNative = "Error connection to server: ".concat(String.valueOf(statusCode2));
                                aFc1lSDK2 = AFc1lSDK.FAILURE;
                                return aFc1lSDK2;
                            }
                            map = (Map) responseNetwork.getBody();
                            statusCode = responseNetwork.getStatusCode();
                            bool = (Boolean) map.get("iscache");
                            if (statusCode == 404) {
                                map.remove("error_reason");
                                map.remove("status_code");
                                map.put("af_status", "Organic");
                                map.put("af_message", "organic install");
                            }
                            if (bool != null && !bool.booleanValue()) {
                                this.getLevel.valueOf("appsflyerConversionDataCacheExpiration", System.currentTimeMillis());
                            }
                            if (map.containsKey("af_siteid")) {
                                if (map.containsKey(AFInAppEventParameterName.AF_CHANNEL)) {
                                    StringBuilder sb2 = new StringBuilder("[Invite] Detected App-Invite via channel: ");
                                    sb2.append(map.get(AFInAppEventParameterName.AF_CHANNEL));
                                    format = sb2.toString();
                                } else {
                                    format = String.format("[CrossPromotion] App was installed via %s's Cross Promotion", map.get("af_siteid"));
                                }
                                AFLogger.afDebugLog(format);
                            }
                            map.put("is_first_launch", Boolean.FALSE);
                            this.getLevel.values("attributionId", new JSONObject(map).toString());
                            if (!this.getLevel.values("sixtyDayConversionData")) {
                                map.put("is_first_launch", Boolean.TRUE);
                            }
                            this.AFLogger$LogLevel = map;
                            aFc1lSDK2 = AFc1lSDK.SUCCESS;
                            return aFc1lSDK2;
                        }
                        z10 = true;
                        if (!responseNetwork.isSuccessful()) {
                            if (!z11) {
                            }
                            this.onInstallConversionDataLoadedNative = "Error connection to server: ".concat(String.valueOf(statusCode2));
                            aFc1lSDK2 = AFc1lSDK.FAILURE;
                            return aFc1lSDK2;
                        }
                        map = (Map) responseNetwork.getBody();
                        statusCode = responseNetwork.getStatusCode();
                        bool = (Boolean) map.get("iscache");
                        if (statusCode == 404) {
                        }
                        if (bool != null) {
                            this.getLevel.valueOf("appsflyerConversionDataCacheExpiration", System.currentTimeMillis());
                        }
                        if (map.containsKey("af_siteid")) {
                        }
                        map.put("is_first_launch", Boolean.FALSE);
                        this.getLevel.values("attributionId", new JSONObject(map).toString());
                        if (!this.getLevel.values("sixtyDayConversionData")) {
                        }
                        this.AFLogger$LogLevel = map;
                        aFc1lSDK2 = AFc1lSDK.SUCCESS;
                        return aFc1lSDK2;
                    }
                } catch (AFc1bSDK e10) {
                    AFLogger.afDebugLog("[GCD-E05] AppsFlyer dev key is missing");
                    this.onInstallConversionDataLoadedNative = "AppsFlyer dev key is missing";
                    throw e10;
                } catch (Exception e11) {
                    StringBuilder sb3 = new StringBuilder("[GCD] Error: ");
                    sb3.append(e11.getMessage());
                    AFLogger.afErrorLog(sb3.toString(), e11);
                    aFc1lSDK = AFc1lSDK.FAILURE;
                    if (z11) {
                        this.onInstallConversionDataLoadedNative = e11.getMessage();
                        throw e11;
                    }
                }
                aFc1lSDK3 = aFc1lSDK;
                i10++;
            } finally {
                this.afErrorLogForExcManagerOnly.valueOf(i10);
                AFLogger.afDebugLog("[GCD-A03] Server retrieving attempt finished");
            }
        }
        return aFc1lSDK3;
    }

    @Override // com.appsflyer.internal.AFd1vSDK
    public final boolean AFLogger() {
        return false;
    }

    @Override // com.appsflyer.internal.AFd1vSDK
    public final AppsFlyerRequestListener afInfoLog() {
        return null;
    }

    @Override // com.appsflyer.internal.AFd1vSDK, com.appsflyer.internal.AFc1eSDK
    public final boolean valueOf() {
        return false;
    }

    @Override // com.appsflyer.internal.AFd1vSDK
    public final AFc1uSDK<Map<String, Object>> AFKeystoreWrapper(String str) {
        String str2;
        String valueOf = AFb1zSDK.valueOf(this.getLevel, this.afWarnLog.AFInAppEventParameterName());
        if (valueOf != null && !valueOf.trim().isEmpty()) {
            if (!afDebugLog.contains(valueOf.toLowerCase())) {
                str2 = "-".concat(valueOf);
                AFc1uSDK<Map<String, Object>> AFInAppEventParameterName = this.AFVersionDeclaration.AFInAppEventParameterName(str2, str);
                StringBuilder sb2 = new StringBuilder("[GCD-B01] URL: ");
                sb2.append(AFInAppEventParameterName.AFKeystoreWrapper.AFInAppEventParameterName);
                AFb1rSDK.AFInAppEventType(sb2.toString());
                return AFInAppEventParameterName;
            }
            AFLogger.afWarnLog(String.format("[GCD] AF detected using redundant Google-Play channel for attribution - %s. Using without channel postfix.", valueOf));
        }
        str2 = "";
        AFc1uSDK<Map<String, Object>> AFInAppEventParameterName2 = this.AFVersionDeclaration.AFInAppEventParameterName(str2, str);
        StringBuilder sb22 = new StringBuilder("[GCD-B01] URL: ");
        sb22.append(AFInAppEventParameterName2.AFKeystoreWrapper.AFInAppEventParameterName);
        AFb1rSDK.AFInAppEventType(sb22.toString());
        return AFInAppEventParameterName2;
    }
}
