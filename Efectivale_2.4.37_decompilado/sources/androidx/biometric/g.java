package androidx.biometric;

import android.content.Context;
import android.os.Build;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
abstract class g {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 30) {
            return false;
        }
        return b(context, str, l.f1785a);
    }

    private static boolean b(Context context, String str, int i6) {
        if (str == null) {
            return false;
        }
        for (String str2 : context.getResources().getStringArray(i6)) {
            if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean c(Context context, String str, int i6) {
        if (str == null) {
            return false;
        }
        for (String str2 : context.getResources().getStringArray(i6)) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean d(Context context, String str, int i6) {
        if (str == null) {
            return false;
        }
        for (String str2 : context.getResources().getStringArray(i6)) {
            if (str.equalsIgnoreCase(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean e(Context context, String str) {
        if (Build.VERSION.SDK_INT != 29) {
            return false;
        }
        return b(context, str, l.f1788d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean f(Context context, String str) {
        if (Build.VERSION.SDK_INT != 28) {
            return false;
        }
        return c(context, str, l.f1789e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean g(Context context, String str, String str2) {
        if (Build.VERSION.SDK_INT != 28) {
            return false;
        }
        if (!d(context, str, l.f1787c) && !c(context, str2, l.f1786b)) {
            return false;
        }
        return true;
    }
}
