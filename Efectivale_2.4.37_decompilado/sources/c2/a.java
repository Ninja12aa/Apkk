package c2;

import a2.m;
import android.content.Context;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static Context f5700a;

    /* renamed from: b, reason: collision with root package name */
    private static Boolean f5701b;

    public static synchronized boolean a(Context context) {
        Boolean bool;
        synchronized (a.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = f5700a;
            if (context2 != null && (bool = f5701b) != null && context2 == applicationContext) {
                return bool.booleanValue();
            }
            f5701b = null;
            if (m.h()) {
                f5701b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
            } else {
                try {
                    context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                    f5701b = Boolean.TRUE;
                } catch (ClassNotFoundException unused) {
                    f5701b = Boolean.FALSE;
                }
            }
            f5700a = applicationContext;
            return f5701b.booleanValue();
        }
    }
}
