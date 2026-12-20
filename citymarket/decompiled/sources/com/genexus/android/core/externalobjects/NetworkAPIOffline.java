package com.genexus.android.core.externalobjects;

import android.net.ConnectivityManager;

/* loaded from: classes.dex */
public class NetworkAPIOffline {
    public static String applicationServerUrl() {
        return u3.g0.f34456a.get().d();
    }

    public static boolean isServerAvailable() {
        return isServerAvailable(null);
    }

    public static boolean trafficBasedCost() {
        return androidx.core.net.a.b((ConnectivityManager) u3.g0.f34456a.i().getSystemService("connectivity"));
    }

    public static int type() {
        return u3.g0.f34461f.u();
    }

    public static boolean isServerAvailable(String str) {
        if (!x3.v.d(str)) {
            str = u3.g0.f34456a.get().f27247h.s();
        }
        return u3.g0.f34461f.c(str);
    }

    public static boolean trafficBasedCost(String str) {
        return trafficBasedCost();
    }

    public static int type(String str) {
        return u3.g0.f34461f.u();
    }
}
