package com.appsflyer;

import android.app.Application;
import android.content.SharedPreferences;
import android.util.Log;
import com.appsflyer.internal.AFb1gSDK;
import com.appsflyer.internal.AFb1nSDK;
import com.appsflyer.internal.AFb1zSDK;
import com.google.maps.android.BuildConfig;

/* loaded from: classes.dex */
public class AFLogger {
    private static final long AFKeystoreWrapper = System.currentTimeMillis();

    public enum LogLevel {
        NONE(0),
        ERROR(1),
        WARNING(2),
        INFO(3),
        DEBUG(4),
        VERBOSE(5);

        private int valueOf;

        LogLevel(int i10) {
            this.valueOf = i10;
        }

        public final int getLevel() {
            return this.valueOf;
        }
    }

    public static void AFInAppEventType(String str) {
        if (!values()) {
            Log.d("AppsFlyer_6.9.4", valueOf(str, false));
        }
        AFb1nSDK.AFInAppEventType().AFKeystoreWrapper("F", str);
    }

    public static void AFKeystoreWrapper(String str) {
        if (values(LogLevel.WARNING)) {
            Log.w("AppsFlyer_6.9.4", valueOf(str, false));
        }
        AFb1nSDK.AFInAppEventType().AFKeystoreWrapper("W", valueOf(str, true));
    }

    public static void afDebugLog(String str) {
        if (values(LogLevel.DEBUG)) {
            Log.d("AppsFlyer_6.9.4", valueOf(str, false));
        }
        AFb1nSDK.AFInAppEventType().AFKeystoreWrapper("D", valueOf(str, true));
    }

    public static void afErrorLog(String str, Throwable th) {
        afErrorLog(str, th, true, false, true);
    }

    public static void afErrorLogForExcManagerOnly(String str, Throwable th) {
        afErrorLogForExcManagerOnly(str, th, false);
    }

    public static void afInfoLog(String str) {
        afInfoLog(str, true);
    }

    public static void afRDLog(String str) {
        if (values(LogLevel.VERBOSE)) {
            Log.v("AppsFlyer_6.9.4", valueOf(str, false));
        }
        AFb1nSDK.AFInAppEventType().AFKeystoreWrapper("V", valueOf(str, true));
    }

    public static void afWarnLog(String str) {
        AFKeystoreWrapper(str);
    }

    private static String valueOf(String str, boolean z10) {
        if (str == null) {
            str = BuildConfig.TRAVIS;
        }
        if (!z10 && LogLevel.VERBOSE.getLevel() > AppsFlyerProperties.getInstance().getInt("logLevel", LogLevel.NONE.getLevel())) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(System.currentTimeMillis() - AFKeystoreWrapper);
        sb2.append(") [");
        sb2.append(Thread.currentThread().getName());
        sb2.append("] ");
        sb2.append(str);
        return sb2.toString();
    }

    private static boolean values() {
        return AppsFlyerProperties.getInstance().isLogsDisabledCompletely();
    }

    public static void afErrorLog(String str, Throwable th, boolean z10) {
        afErrorLog(str, th, true, z10, true);
    }

    public static void afErrorLogForExcManagerOnly(String str, Throwable th, boolean z10) {
        afErrorLog(str, th, false, false, !z10);
    }

    public static void afInfoLog(String str, boolean z10) {
        if (values(LogLevel.INFO)) {
            Log.i("AppsFlyer_6.9.4", valueOf(str, false));
        }
        if (z10) {
            AFb1nSDK.AFInAppEventType().AFKeystoreWrapper("I", valueOf(str, true));
        }
    }

    private static boolean values(LogLevel logLevel) {
        return logLevel.getLevel() <= AppsFlyerProperties.getInstance().getInt("logLevel", LogLevel.NONE.getLevel());
    }

    public static void afErrorLog(String str, Throwable th, boolean z10, boolean z11) {
        afErrorLog(str, th, true, z10, z11);
    }

    public static void afErrorLog(String str, Throwable th, boolean z10, boolean z11, boolean z12) {
        if (str == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(th.getClass().getSimpleName());
            sb2.append(" at ");
            sb2.append(th.getStackTrace()[0].toString());
            str = sb2.toString();
        }
        if (values(LogLevel.ERROR)) {
            String valueOf = valueOf(str, false);
            if (z11) {
                Log.e("AppsFlyer_6.9.4", valueOf, th);
            } else if (z10) {
                Log.d("AppsFlyer_6.9.4", valueOf);
            }
        }
        AFb1nSDK.AFInAppEventType().AFInAppEventParameterName(th);
        Application application = AFb1gSDK.AFKeystoreWrapper;
        if (application != null) {
            SharedPreferences.Editor edit = AFb1zSDK.AFKeystoreWrapper(application).edit();
            Application application2 = AFb1gSDK.AFKeystoreWrapper;
            edit.putLong("exception_number", (application2 == null ? -1L : AFb1zSDK.AFKeystoreWrapper(application2).getLong("exception_number", 0L)) + 1).apply();
        }
        if (z12) {
            AFb1zSDK.AFInAppEventType().valueOf().init().values();
        }
    }

    @Deprecated
    public static void afErrorLog(Throwable th) {
        afErrorLogForExcManagerOnly("Unknown", th);
    }
}
