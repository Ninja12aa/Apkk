package p021b5;

import android.util.Log;

/* JADX INFO: compiled from: Logging.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private a() {
    }

    public static void a(String str, String str2, Object obj) {
        String strConcat = "TRuntime.".concat(str);
        if (Log.isLoggable(strConcat, 3)) {
            Log.d(strConcat, String.format(str2, obj));
        }
    }

    public static void b(String str, String str2, Object... objArr) {
        String strConcat = "TRuntime.".concat(str);
        if (Log.isLoggable(strConcat, 3)) {
            Log.d(strConcat, String.format(str2, objArr));
        }
    }

    public static void c(String str, String str2, Exception exc) {
        String strConcat = "TRuntime.".concat(str);
        if (Log.isLoggable(strConcat, 6)) {
            Log.e(strConcat, str2, exc);
        }
    }

    public static void d(String str, String str2, Object obj) {
        String strConcat = "TRuntime.".concat(str);
        if (Log.isLoggable(strConcat, 5)) {
            Log.w(strConcat, String.format(str2, obj));
        }
    }
}
