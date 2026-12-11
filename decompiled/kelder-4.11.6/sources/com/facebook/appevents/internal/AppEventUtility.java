package com.facebook.appevents.internal;

import H1.w;
import a5.o;
import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class AppEventUtility {
    public static final AppEventUtility INSTANCE = new AppEventUtility();
    private static final String PRICE_REGEX = "[-+]*\\d+([.,]\\d+)*([.,]\\d+)?";

    private AppEventUtility() {
    }

    public static final void assertIsMainThread() {
    }

    public static final void assertIsNotMainThread() {
    }

    public static final String bytesToHex(byte[] bytes) {
        l.f(bytes, "bytes");
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b2 : bytes) {
            stringBuffer.append(String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b2)}, 1)));
        }
        String stringBuffer2 = stringBuffer.toString();
        l.e(stringBuffer2, "sb.toString()");
        return stringBuffer2;
    }

    public static final String getAppVersion() {
        Context a3 = w.a();
        try {
            String str = a3.getPackageManager().getPackageInfo(a3.getPackageName(), 0).versionName;
            l.e(str, "{\n      val packageInfo …ageInfo.versionName\n    }");
            return str;
        } catch (PackageManager.NameNotFoundException unused) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
    }

    public static final View getRootView(Activity activity) {
        if (S1.a.b(AppEventUtility.class) || activity == null) {
            return null;
        }
        try {
            Window window = activity.getWindow();
            if (window == null) {
                return null;
            }
            return window.getDecorView().getRootView();
        } catch (Exception unused) {
            return null;
        } catch (Throwable th) {
            S1.a.a(AppEventUtility.class, th);
            return null;
        }
    }

    public static final boolean isEmulator() {
        String FINGERPRINT = Build.FINGERPRINT;
        l.e(FINGERPRINT, "FINGERPRINT");
        if (o.o(FINGERPRINT, "generic") || o.o(FINGERPRINT, "unknown")) {
            return true;
        }
        String MODEL = Build.MODEL;
        l.e(MODEL, "MODEL");
        if (o.c(MODEL, "google_sdk") || o.c(MODEL, "Emulator") || o.c(MODEL, "Android SDK built for x86")) {
            return true;
        }
        String MANUFACTURER = Build.MANUFACTURER;
        l.e(MANUFACTURER, "MANUFACTURER");
        if (o.c(MANUFACTURER, "Genymotion")) {
            return true;
        }
        String BRAND = Build.BRAND;
        l.e(BRAND, "BRAND");
        if (o.o(BRAND, "generic")) {
            String DEVICE = Build.DEVICE;
            l.e(DEVICE, "DEVICE");
            if (o.o(DEVICE, "generic")) {
                return true;
            }
        }
        return "google_sdk".equals(Build.PRODUCT);
    }

    private static final boolean isMainThread() {
        return l.a(Looper.myLooper(), Looper.getMainLooper());
    }

    public static final double normalizePrice(String str) {
        Locale locale;
        try {
            Matcher matcher = Pattern.compile(PRICE_REGEX, 8).matcher(str);
            if (!matcher.find()) {
                return 0.0d;
            }
            String group = matcher.group(0);
            try {
                locale = w.a().getResources().getConfiguration().locale;
            } catch (Exception unused) {
                locale = null;
            }
            if (locale == null) {
                locale = Locale.getDefault();
                l.e(locale, "getDefault()");
            }
            return NumberFormat.getNumberInstance(locale).parse(group).doubleValue();
        } catch (ParseException unused2) {
            return 0.0d;
        }
    }
}
