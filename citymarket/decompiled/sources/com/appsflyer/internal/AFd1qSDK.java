package com.appsflyer.internal;

import android.util.Base64;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import java.net.MalformedURLException;
import java.net.URL;

/* loaded from: classes.dex */
public final class AFd1qSDK extends AFd1vSDK<String> {
    private final AFe1rSDK afDebugLog;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AFd1qSDK(AFe1rSDK aFe1rSDK, AFb1aSDK aFb1aSDK) {
        super(r2, r3, aFb1aSDK, r0.toString(), aFe1rSDK.afErrorLog);
        AFc1fSDK aFc1fSDK = aFe1rSDK.AFLogger$LogLevel;
        AFc1fSDK aFc1fSDK2 = aFc1fSDK == null ? AFc1fSDK.CACHED_EVENT : aFc1fSDK;
        AFc1fSDK[] aFc1fSDKArr = {AFc1fSDK.RC_CDN};
        StringBuilder sb2 = new StringBuilder();
        sb2.append(aFe1rSDK.afErrorLog);
        sb2.append("-");
        sb2.append(AFInAppEventParameterName(aFe1rSDK));
        this.afDebugLog = aFe1rSDK;
    }

    private static String AFInAppEventParameterName(AFe1rSDK aFe1rSDK) {
        try {
            return new URL(aFe1rSDK.AFLogger).getHost();
        } catch (MalformedURLException unused) {
            return "";
        }
    }

    @Override // com.appsflyer.internal.AFd1vSDK
    protected final AFc1uSDK<String> AFKeystoreWrapper(String str) {
        String encodeToString = Base64.encodeToString(this.afDebugLog.AFInAppEventParameterName(), 2);
        AFLogger.afInfoLog("cached data: ".concat(String.valueOf(encodeToString)));
        this.afInfoLog.AFInAppEventType(this.afDebugLog.AFLogger, encodeToString);
        return ((AFd1vSDK) this).afErrorLog.values(this.afDebugLog);
    }

    @Override // com.appsflyer.internal.AFd1vSDK
    protected final boolean AFLogger() {
        return false;
    }

    @Override // com.appsflyer.internal.AFd1vSDK
    protected final AppsFlyerRequestListener afInfoLog() {
        return this.afDebugLog.values;
    }
}
