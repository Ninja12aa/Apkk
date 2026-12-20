package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.deeplink.DeepLink;
import com.appsflyer.deeplink.DeepLinkResult;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class AFb1kSDK {
    public AFe1gSDK AFInAppEventParameterName;
    private boolean valueOf;

    public AFb1kSDK() {
    }

    public AFb1kSDK(boolean z10, AFe1gSDK aFe1gSDK) {
        this.valueOf = z10;
        this.AFInAppEventParameterName = aFe1gSDK;
    }

    static void AFInAppEventParameterName(DeepLinkResult deepLinkResult) {
        if (AFa1sSDK.AFInAppEventType().AFInAppEventType == null) {
            AFLogger.afDebugLog("[DDL] skipping, no callback registered");
            return;
        }
        StringBuilder sb2 = new StringBuilder("[DDL] Calling onDeepLinking with:\n");
        sb2.append(deepLinkResult.toString());
        AFLogger.afDebugLog(sb2.toString());
        try {
            AFa1sSDK.AFInAppEventType().AFInAppEventType.onDeepLinking(deepLinkResult);
        } catch (Throwable th) {
            AFLogger.afErrorLog(th.getLocalizedMessage(), th);
        }
    }

    public static void AFKeystoreWrapper(String str, DeepLinkResult.Error error) {
        if (AFa1sSDK.AFInAppEventType().AFInAppEventType == null) {
            valueOf(str);
        } else {
            AFLogger.afDebugLog("[DDL] Error occurred: ".concat(String.valueOf(str)));
            AFInAppEventParameterName(new DeepLinkResult(null, error));
        }
    }

    private static void valueOf(String str) {
        if (AFb1zSDK.AFInAppEventParameterName != null) {
            try {
                AFLogger.afDebugLog("Calling onAppOpenAttributionFailure with: ".concat(String.valueOf(str)));
                AFb1zSDK.AFInAppEventParameterName.onAttributionFailure(str);
            } catch (Throwable th) {
                AFLogger.afErrorLog(th.getLocalizedMessage(), th);
            }
        }
    }

    public final boolean values() {
        return this.valueOf;
    }

    private static void AFKeystoreWrapper(Map<String, String> map) {
        if (AFb1zSDK.AFInAppEventParameterName != null) {
            try {
                StringBuilder sb2 = new StringBuilder("Calling onAppOpenAttribution with:\n");
                sb2.append(map.toString());
                AFLogger.afDebugLog(sb2.toString());
                AFb1zSDK.AFInAppEventParameterName.onAppOpenAttribution(map);
            } catch (Throwable th) {
                AFLogger.afErrorLog(th.getLocalizedMessage(), th);
            }
        }
    }

    public static void valueOf(Map<String, String> map) {
        DeepLinkResult deepLinkResult;
        if (AFa1sSDK.AFInAppEventType().AFInAppEventType == null) {
            AFKeystoreWrapper(map);
            return;
        }
        try {
            try {
                DeepLink valueOf = DeepLink.valueOf(map);
                valueOf.AFKeystoreWrapper.put("is_deferred", false);
                deepLinkResult = new DeepLinkResult(valueOf, null);
            } catch (JSONException e10) {
                AFLogger.afErrorLog("[DDL] Error occurred", e10, true);
                deepLinkResult = new DeepLinkResult(null, DeepLinkResult.Error.UNEXPECTED);
            }
            AFInAppEventParameterName(deepLinkResult);
        } catch (Throwable th) {
            AFInAppEventParameterName(new DeepLinkResult(null, null));
            throw th;
        }
    }
}
