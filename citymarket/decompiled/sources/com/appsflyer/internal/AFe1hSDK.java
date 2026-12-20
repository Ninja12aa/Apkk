package com.appsflyer.internal;

import android.content.Context;
import com.appsflyer.AFLogger;

/* loaded from: classes.dex */
public abstract class AFe1hSDK extends AFe1dSDK {
    public AFe1hSDK(String str, String str2, Runnable runnable) {
        super(str, str2, runnable);
    }

    protected static boolean AFKeystoreWrapper(Context context) {
        AFb1zSDK.AFInAppEventType();
        if (AFb1zSDK.AFInAppEventParameterName(AFb1zSDK.AFKeystoreWrapper(context), false) <= 0) {
            return true;
        }
        AFLogger.afRDLog("Install referrer will not load, the counter > 1, ");
        return false;
    }
}
