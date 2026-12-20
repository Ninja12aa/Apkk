package com.appsflyer.internal;

import android.content.pm.PackageItemInfo;
import android.os.Bundle;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;

/* loaded from: classes.dex */
public final class AFc1ySDK {
    private static String AFInAppEventType = "225";
    public final AFc1xSDK AFInAppEventParameterName;
    private Bundle AFKeystoreWrapper = null;
    public final AFd1mSDK valueOf;

    public AFc1ySDK(AFc1xSDK aFc1xSDK, AFd1mSDK aFd1mSDK) {
        this.AFInAppEventParameterName = aFc1xSDK;
        this.valueOf = aFd1mSDK;
    }

    public static String AFKeystoreWrapper() {
        StringBuilder sb2 = new StringBuilder("version: 6.9.4 (build ");
        sb2.append(AFInAppEventType);
        sb2.append(")");
        return sb2.toString();
    }

    public static String valueOf() {
        return AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.APP_USER_ID);
    }

    public final String AFInAppEventParameterName() {
        String string = AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.CHANNEL);
        if (string == null) {
            string = AFInAppEventType("CHANNEL");
        }
        if (string == null || !string.equals("")) {
            return string;
        }
        return null;
    }

    public final String AFInAppEventType(String str) {
        Object obj;
        try {
            if (this.AFKeystoreWrapper == null) {
                this.AFKeystoreWrapper = ((PackageItemInfo) this.AFInAppEventParameterName.valueOf.getPackageManager().getApplicationInfo(this.AFInAppEventParameterName.valueOf.getPackageName(), 128)).metaData;
            }
            Bundle bundle = this.AFKeystoreWrapper;
            if (bundle == null || (obj = bundle.get(str)) == null) {
                return null;
            }
            return obj.toString();
        } catch (Throwable th) {
            StringBuilder sb2 = new StringBuilder("Could not load manifest metadata!");
            sb2.append(th.getMessage());
            AFLogger.afErrorLog(sb2.toString(), th);
            return null;
        }
    }
}
