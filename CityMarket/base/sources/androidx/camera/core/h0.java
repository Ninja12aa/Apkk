package androidx.camera.core;

import android.util.Log;

/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f13625a = 3;

    private h0() {
    }

    public static void a(String str, String str2) {
        if (e(3, str)) {
            Log.d(str, str2);
        }
    }

    public static void b(String str, String str2) {
        if (e(6, str)) {
            Log.e(str, str2);
        }
    }

    public static void c(String str, String str2, Throwable th) {
        if (e(6, str)) {
            Log.e(str, str2, th);
        }
    }

    public static void d(String str, String str2) {
        if (e(4, str)) {
            Log.i(str, str2);
        }
    }

    public static boolean e(int i10, String str) {
        return f13625a <= i10 || Log.isLoggable(str, i10);
    }

    public static void f(String str, String str2) {
        if (e(5, str)) {
            Log.w(str, str2);
        }
    }

    public static void g(String str, String str2, Throwable th) {
        if (e(5, str)) {
            Log.w(str, str2, th);
        }
    }
}
