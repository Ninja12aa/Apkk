package com.alphasoluciones.medallia;

import android.app.Application;
import android.util.Log;
import com.alphasoluciones.medallia.MedalliaEO;
import com.medallia.digital.mobilesdk.MedalliaDigital;

/* loaded from: classes.dex */
public final class MSingleton {
    private static final String LOG_TAG = "MSingleton";
    public static final MSingleton INSTANCE = new MSingleton();
    private static String tokenString = "";
    public static final int $stable = 8;

    private MSingleton() {
    }

    public final String getTokenString() {
        return tokenString;
    }

    public final void initializeMedalliaDigital(Application application) {
        aa.k.f(application, "application");
        MedalliaDigital.init(application, getTokenString(), new MedalliaEO.ResultCallback(MedalliaEO.EVENT_ON_INITIALIZATION));
    }

    public final void setTokenString(String str) {
        aa.k.c(str);
        tokenString = str;
        Log.d(LOG_TAG, "tokenString:  " + getTokenString());
    }
}
