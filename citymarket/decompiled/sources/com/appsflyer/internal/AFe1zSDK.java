package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.util.Map;

/* loaded from: classes.dex */
public final class AFe1zSDK {
    static void AFInAppEventType(String str) {
        if (AFb1zSDK.AFInAppEventParameterName != null) {
            AFLogger.afDebugLog("[GCD-A02] Calling onConversionFailure with:\n".concat(String.valueOf(str)));
            AFb1zSDK.AFInAppEventParameterName.onConversionDataFail(str);
        }
    }

    static void AFInAppEventType(Map<String, Object> map) {
        if (AFb1zSDK.AFInAppEventParameterName != null) {
            StringBuilder sb2 = new StringBuilder("[GCD-A02] Calling onConversionDataSuccess with:\n");
            sb2.append(map.toString());
            AFLogger.afDebugLog(sb2.toString());
            AFb1zSDK.AFInAppEventParameterName.onConversionDataSuccess(map);
        }
    }
}
