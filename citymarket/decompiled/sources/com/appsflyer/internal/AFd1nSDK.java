package com.appsflyer.internal;

import com.appsflyer.attribution.AppsFlyerRequestListener;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class AFd1nSDK extends AFd1vSDK<String> {
    private final Map<String, Object> afDebugLog;

    public AFd1nSDK(Map<String, Object> map, AFb1aSDK aFb1aSDK) {
        super(AFc1fSDK.MONITORSDK, new AFc1fSDK[]{AFc1fSDK.RC_CDN}, aFb1aSDK, String.valueOf(map.hashCode()));
        this.afDebugLog = new HashMap(map);
    }

    @Override // com.appsflyer.internal.AFd1vSDK
    protected final AFc1uSDK<String> AFKeystoreWrapper(String str) {
        return ((AFd1vSDK) this).afErrorLog.valueOf(this.afDebugLog);
    }

    @Override // com.appsflyer.internal.AFd1vSDK
    protected final boolean AFLogger() {
        return true;
    }

    @Override // com.appsflyer.internal.AFd1vSDK
    protected final AppsFlyerRequestListener afInfoLog() {
        return null;
    }
}
