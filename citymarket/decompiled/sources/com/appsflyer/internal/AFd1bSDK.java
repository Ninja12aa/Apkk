package com.appsflyer.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import com.appsflyer.AppsFlyerLib;

/* loaded from: classes.dex */
public final class AFd1bSDK extends AFa1qSDK {
    /* JADX WARN: Illegal instructions before constructor call */
    @SuppressLint({"VisibleForTests"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AFd1bSDK(Context context) {
        super("Register", r0.toString(), Boolean.FALSE, context);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format(AFd1dSDK.AFKeystoreWrapper, AppsFlyerLib.getInstance().getHostPrefix(), AFb1zSDK.AFInAppEventType().getHostName()));
        sb2.append(context.getPackageName());
    }

    @Override // com.appsflyer.internal.AFa1qSDK
    public final AFc1fSDK AFKeystoreWrapper() {
        return AFc1fSDK.REGISTER;
    }
}
