package o2;

import android.os.Bundle;
import android.os.Parcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class h {
    public static Parcelable a(Bundle bundle, String str) {
        ClassLoader d6 = d();
        bundle.setClassLoader(d6);
        Bundle bundle2 = bundle.getBundle("map_state");
        if (bundle2 == null) {
            return null;
        }
        bundle2.setClassLoader(d6);
        return bundle2.getParcelable(str);
    }

    public static void b(Bundle bundle, Bundle bundle2) {
        if (bundle != null && bundle2 != null) {
            Parcelable a7 = a(bundle, "MapOptions");
            if (a7 != null) {
                c(bundle2, "MapOptions", a7);
            }
            Parcelable a8 = a(bundle, "StreetViewPanoramaOptions");
            if (a8 != null) {
                c(bundle2, "StreetViewPanoramaOptions", a8);
            }
            Parcelable a9 = a(bundle, "camera");
            if (a9 != null) {
                c(bundle2, "camera", a9);
            }
            if (bundle.containsKey("position")) {
                bundle2.putString("position", bundle.getString("position"));
            }
            if (bundle.containsKey("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT")) {
                bundle2.putBoolean("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT", bundle.getBoolean("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT", false));
            }
        }
    }

    public static void c(Bundle bundle, String str, Parcelable parcelable) {
        ClassLoader d6 = d();
        bundle.setClassLoader(d6);
        Bundle bundle2 = bundle.getBundle("map_state");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        bundle2.setClassLoader(d6);
        bundle2.putParcelable(str, parcelable);
        bundle.putBundle("map_state", bundle2);
    }

    private static ClassLoader d() {
        return (ClassLoader) t1.e.m(h.class.getClassLoader());
    }
}
