package a2;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    private static Boolean f56a;

    /* renamed from: b, reason: collision with root package name */
    private static Boolean f57b;

    /* renamed from: c, reason: collision with root package name */
    private static Boolean f58c;

    /* renamed from: d, reason: collision with root package name */
    private static Boolean f59d;

    public static boolean a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f59d == null) {
            boolean z6 = false;
            if (m.h() && packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                z6 = true;
            }
            f59d = Boolean.valueOf(z6);
        }
        return f59d.booleanValue();
    }

    public static boolean b() {
        int i6 = com.google.android.gms.common.d.f7322a;
        return "user".equals(Build.TYPE);
    }

    public static boolean c(Context context) {
        return g(context.getPackageManager());
    }

    public static boolean d(Context context) {
        if (!c(context) || m.g()) {
            if (e(context)) {
                if (!m.h() || m.k()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean e(Context context) {
        if (f57b == null) {
            boolean z6 = false;
            if (m.f() && context.getPackageManager().hasSystemFeature("cn.google")) {
                z6 = true;
            }
            f57b = Boolean.valueOf(z6);
        }
        return f57b.booleanValue();
    }

    public static boolean f(Context context) {
        if (f58c == null) {
            boolean z6 = true;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.iot") && !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                z6 = false;
            }
            f58c = Boolean.valueOf(z6);
        }
        return f58c.booleanValue();
    }

    public static boolean g(PackageManager packageManager) {
        if (f56a == null) {
            boolean z6 = false;
            if (m.e() && packageManager.hasSystemFeature("android.hardware.type.watch")) {
                z6 = true;
            }
            f56a = Boolean.valueOf(z6);
        }
        return f56a.booleanValue();
    }
}
