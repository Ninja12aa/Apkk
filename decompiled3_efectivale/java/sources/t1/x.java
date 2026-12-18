package t1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f14699a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private static boolean f14700b;

    /* renamed from: c, reason: collision with root package name */
    private static String f14701c;

    /* renamed from: d, reason: collision with root package name */
    private static int f14702d;

    public static int a(Context context) {
        b(context);
        return f14702d;
    }

    private static void b(Context context) {
        Bundle bundle;
        synchronized (f14699a) {
            try {
                if (f14700b) {
                    return;
                }
                f14700b = true;
                try {
                    bundle = c2.c.a(context).c(context.getPackageName(), 128).metaData;
                } catch (PackageManager.NameNotFoundException e6) {
                    Log.wtf("MetadataValueReader", "This should never happen.", e6);
                }
                if (bundle == null) {
                    return;
                }
                f14701c = bundle.getString("com.google.app.id");
                f14702d = bundle.getInt("com.google.android.gms.version");
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
