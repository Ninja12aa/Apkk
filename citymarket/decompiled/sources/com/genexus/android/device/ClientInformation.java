package com.genexus.android.device;

import android.os.Build;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale;
import org.apache.commons.codec.language.Soundex;
import u3.g0;
import x3.n;
import x3.v;

/* loaded from: classes.dex */
public class ClientInformation {
    private static final String OS_NAME = "Android";

    public static String applicationId() {
        if (!g0.f34456a.n()) {
            return g0.f34456a.i().getPackageName();
        }
        g0.f34456a.u();
        throw null;
    }

    public static String deviceName() {
        return Build.BRAND + " - " + Build.MODEL;
    }

    public static int deviceType() {
        return 1;
    }

    public static String getAppVersionCode() {
        return (g0.f34456a.get() == null || g0.f34456a.get().n() == null) ? "" : g0.f34456a.get().n().k("@idAPPAndroidVersionCode");
    }

    public static String getAppVersionName() {
        if (g0.f34456a.get() == null || g0.f34456a.get().n() == null) {
            return "";
        }
        String k10 = g0.f34456a.get().n().k("@idAPPAndroidVersionName");
        return v.d(k10) ? k10 : "1.0";
    }

    public static String getLanguage() {
        ArrayList arrayList = new ArrayList();
        for (Locale locale : g0.f34463h.c()) {
            arrayList.add(v.d(locale.getCountry()) ? locale.getLanguage() + Soundex.SILENT_MARKER + locale.getCountry() : locale.getLanguage());
        }
        return TextUtils.join(",", arrayList);
    }

    public static String getPlatformName() {
        return n.g().getName();
    }

    public static String id() {
        return new b(g0.f34456a.i()).a().toString();
    }

    public static String instalationId() {
        return new a(g0.f34456a.i()).a().toString();
    }

    public static String osName() {
        return OS_NAME;
    }

    public static String osVersion() {
        return String.valueOf(Build.VERSION.RELEASE);
    }
}
