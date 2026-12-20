package com.genexus.android.core.externalobjects;

/* loaded from: classes.dex */
public class LogAPIOffline {
    public static void debug(String str) {
        debug(str, "");
    }

    public static void error(String str) {
        error(str, "");
    }

    public static void fatal(String str) {
        error(str, "");
    }

    public static void info(String str) {
        info(str, "");
    }

    public static void warning(String str) {
        warning(str, "");
    }

    public static void write(String str) {
        write(str, "");
    }

    public static void debug(String str, String str2) {
        u3.g0.f34465j.h(str2, str);
    }

    public static void error(String str, String str2) {
        u3.g0.f34465j.i(str2, str);
    }

    public static void fatal(String str, String str2) {
        u3.g0.f34465j.i(str2, str);
    }

    public static void info(String str, String str2) {
        u3.g0.f34465j.v(str2, str);
    }

    public static void warning(String str, String str2) {
        u3.g0.f34465j.t(str2, str);
    }

    public static void write(String str, String str2) {
        u3.g0.f34465j.n(str2, str);
    }

    public static void write(String str, String str2, int i10) {
        u3.g0.f34465j.m(str2, str, i10);
    }
}
