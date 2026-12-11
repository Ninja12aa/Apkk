package androidx.camera.camera2.internal.compat.quirk;

import D.InterfaceC0119z0;
import android.os.Build;

/* loaded from: classes.dex */
public class ExcludedSupportedSizesQuirk implements InterfaceC0119z0 {
    public static boolean e() {
        return "SAMSUNG".equalsIgnoreCase(Build.BRAND) && "J7XELTE".equalsIgnoreCase(Build.DEVICE) && Build.VERSION.SDK_INT >= 27;
    }

    public static boolean f() {
        return "SAMSUNG".equalsIgnoreCase(Build.BRAND) && "ON7XELTE".equalsIgnoreCase(Build.DEVICE) && Build.VERSION.SDK_INT >= 27;
    }
}
