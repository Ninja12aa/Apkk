package a2;

import android.content.Context;
import android.content.pm.PackageManager;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class p {
    public static boolean a(Context context, int i6) {
        if (b(context, i6, "com.google.android.gms")) {
            try {
                return com.google.android.gms.common.e.a(context).b(context.getPackageManager().getPackageInfo("com.google.android.gms", 64));
            } catch (PackageManager.NameNotFoundException unused) {
                return false;
            }
        }
        return false;
    }

    public static boolean b(Context context, int i6, String str) {
        return c2.c.a(context).g(i6, str);
    }
}
