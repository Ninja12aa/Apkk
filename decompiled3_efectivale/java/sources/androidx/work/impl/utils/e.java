package androidx.work.impl.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    private static final String f5242a = androidx.work.i.f("PackageManagerHelper");

    public static void a(Context context, Class cls, boolean z6) {
        int i6;
        Object obj;
        String str = "disabled";
        try {
            PackageManager packageManager = context.getPackageManager();
            ComponentName componentName = new ComponentName(context, cls.getName());
            if (z6) {
                i6 = 1;
            } else {
                i6 = 2;
            }
            packageManager.setComponentEnabledSetting(componentName, i6, 1);
            androidx.work.i c7 = androidx.work.i.c();
            String str2 = f5242a;
            String name = cls.getName();
            if (!z6) {
                obj = "disabled";
            } else {
                obj = "enabled";
            }
            c7.a(str2, String.format("%s %s", name, obj), new Throwable[0]);
        } catch (Exception e6) {
            androidx.work.i c8 = androidx.work.i.c();
            String str3 = f5242a;
            String name2 = cls.getName();
            if (z6) {
                str = "enabled";
            }
            c8.a(str3, String.format("%s could not be %s", name2, str), e6);
        }
    }
}
