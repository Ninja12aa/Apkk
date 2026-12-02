package t1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f14701a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private static boolean f14702b;

    /* renamed from: c, reason: collision with root package name */
    private static String f14703c;

    /* renamed from: d, reason: collision with root package name */
    private static int f14704d;

    public static int a(Context context) {
        b(context);
        return f14704d;
    }

    private static void b(Context context) {
        Bundle bundle;
        synchronized (f14701a) {
            try {
                if (f14702b) {
                    return;
                }
                f14702b = true;
                try {
                    bundle = c2.c.a(context).c(context.getPackageName(), 128).metaData;
                } catch (PackageManager.NameNotFoundException e6) {
                    Log.wtf("MetadataValueReader", "This should never happen.", e6);
                }
                if (bundle == null) {
                    return;
                }
                f14703c = bundle.getString("com.google.app.id");
                f14704d = bundle.getInt("com.google.android.gms.version");
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
