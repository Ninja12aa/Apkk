package com.alphasoluciones.appsflyereo;

import aa.k;
import android.util.Log;

/* loaded from: classes.dex */
public final class AFSingleton {
    private static final String LOG_TAG = "AFSingleton";
    public static final AFSingleton INSTANCE = new AFSingleton();
    private static String AF_DEV_KEY = "";
    public static final int $stable = 8;

    private AFSingleton() {
    }

    public final String getAF_DEV_KEY() {
        return AF_DEV_KEY;
    }

    public final void setAF_DEV_KEY(String str) {
        k.c(str);
        AF_DEV_KEY = str;
        Log.d(LOG_TAG, "tokenString:  " + getAF_DEV_KEY());
    }
}
