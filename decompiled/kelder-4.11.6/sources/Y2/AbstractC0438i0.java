package Y2;

import android.os.Build;
import android.util.Log;

/* renamed from: Y2.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0438i0 {
    public static void a(String str, String str2, Object obj) {
        String c6 = c(str);
        if (Log.isLoggable(c6, 3)) {
            Log.d(c6, String.format(str2, obj));
        }
    }

    public static void b(String str, String str2, Exception exc) {
        String c6 = c(str);
        if (Log.isLoggable(c6, 6)) {
            Log.e(c6, str2, exc);
        }
    }

    public static String c(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return "TRuntime.".concat(str);
        }
        String concat = "TRuntime.".concat(str);
        return concat.length() > 23 ? concat.substring(0, 23) : concat;
    }
}
