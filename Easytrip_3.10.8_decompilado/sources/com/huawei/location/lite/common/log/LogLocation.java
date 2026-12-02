package com.huawei.location.lite.common.log;

/* loaded from: classes5.dex */
public class LogLocation {
    private static yn iLogLocation = new E5();

    private LogLocation() {
    }

    public static void d(String str, Vw vw, boolean z) {
        ((E5) iLogLocation).getClass();
        d2 d2Var = (d2) vw;
        if (z) {
            LW.yn(str, LW.yn(str, d2Var.yn()));
        }
    }

    public static void e(String str, Vw vw, boolean z) {
        ((E5) iLogLocation).yn(str, vw, z);
    }

    public static void e(String str, String str2) {
        ((E5) iLogLocation).yn(str, str2);
    }

    public static void e(String str, String str2, Throwable th) {
        ((E5) iLogLocation).yn(str, str2, th);
    }

    public static void e(String str, String str2, boolean z) {
        ((E5) iLogLocation).yn(str, str2, z);
    }

    public static void i(String str, Vw vw, boolean z) {
        ((E5) iLogLocation).Vw(str, vw, z);
    }

    public static void i(String str, String str2) {
        ((E5) iLogLocation).Vw(str, str2);
    }

    public static void i(String str, String str2, Throwable th) {
        ((E5) iLogLocation).Vw(str, str2, th);
    }

    public static void i(String str, String str2, boolean z) {
        ((E5) iLogLocation).Vw(str, str2, z);
    }

    public static boolean isDebug() {
        iLogLocation.getClass();
        return false;
    }

    public static void setRealLogImpl(yn ynVar) {
        iLogLocation = ynVar;
    }

    public static void w(String str, Vw vw, boolean z) {
        ((E5) iLogLocation).FB(str, vw, z);
    }

    public static void w(String str, String str2) {
        ((E5) iLogLocation).FB(str, str2);
    }

    public static void w(String str, String str2, boolean z) {
        ((E5) iLogLocation).FB(str, str2, z);
    }

    public static void d(String str, String str2) {
        ((E5) iLogLocation).getClass();
    }

    public static void d(String str, String str2, Throwable th) {
        ((E5) iLogLocation).getClass();
    }
}
