package com.appsflyer.internal;

import android.content.Context;
import com.appsflyer.internal.AFe1dSDK;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class AFe1iSDK extends AFe1dSDK {
    AFe1iSDK(String str, String str2, Runnable runnable) {
        super(str, str2, runnable);
    }

    final void AFKeystoreWrapper(Context context, AFb1cSDK<Map<String, Object>> aFb1cSDK) {
        AFb1zSDK.AFInAppEventType();
        if (AFb1zSDK.AFInAppEventParameterName(AFb1zSDK.AFKeystoreWrapper(context), false) > 0 || !aFb1cSDK.AFKeystoreWrapper()) {
            return;
        }
        aFb1cSDK.AFInAppEventType.AFKeystoreWrapper().execute(aFb1cSDK.valueOf);
        this.afDebugLog = System.currentTimeMillis();
        this.afErrorLog = AFe1dSDK.AFa1zSDK.STARTED;
        addObserver(new AFe1dSDK.AnonymousClass2());
    }
}
