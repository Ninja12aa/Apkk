package androidx.core.os;

import android.os.Build;
import androidx.annotation.RequiresOptIn;
import java.util.Locale;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class BuildCompat {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @RequiresOptIn
    /* loaded from: classes.dex */
    public @interface PrereleaseSdkCheck {
    }

    protected static boolean a(String str, String str2) {
        if ("REL".equals(str2)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        if (str2.toUpperCase(locale).compareTo(str.toUpperCase(locale)) < 0) {
            return false;
        }
        return true;
    }

    public static boolean b() {
        if (Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        return false;
    }

    public static boolean c() {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 31) {
            if (i6 < 30 || !a("S", Build.VERSION.CODENAME)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean d() {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 33) {
            if (i6 < 32 || !a("Tiramisu", Build.VERSION.CODENAME)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
