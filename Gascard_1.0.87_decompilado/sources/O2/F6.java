package O2;

import android.os.Build;
import android.util.Log;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class F6 {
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
        if (Build.VERSION.SDK_INT < 26) {
            String concat = "TRuntime.".concat(str);
            if (concat.length() > 23) {
                return concat.substring(0, 23);
            }
            return concat;
        }
        return "TRuntime.".concat(str);
    }
}
