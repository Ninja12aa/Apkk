package androidx.camera.camera2.internal.compat.quirk;

import H.InterfaceC0103u0;
import android.os.Build;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class ExcludedSupportedSizesQuirk implements InterfaceC0103u0 {
    public static boolean b() {
        if ("Nokia".equalsIgnoreCase(Build.BRAND)) {
            String str = Build.DEVICE;
            if ("B2N".equalsIgnoreCase(str) || "B2N_sprout".equalsIgnoreCase(str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean c() {
        if ("SAMSUNG".equalsIgnoreCase(Build.BRAND) && "a05s".equalsIgnoreCase(Build.DEVICE) && Build.MODEL.toUpperCase().contains("SM-A057")) {
            return true;
        }
        return false;
    }

    public static boolean d() {
        if ("SAMSUNG".equalsIgnoreCase(Build.BRAND) && "J7XELTE".equalsIgnoreCase(Build.DEVICE) && Build.VERSION.SDK_INT >= 27) {
            return true;
        }
        return false;
    }

    public static boolean e() {
        if ("SAMSUNG".equalsIgnoreCase(Build.BRAND) && "ON7XELTE".equalsIgnoreCase(Build.DEVICE) && Build.VERSION.SDK_INT >= 27) {
            return true;
        }
        return false;
    }
}
