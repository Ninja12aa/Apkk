package N2;

import L2.d;
import android.content.Context;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static Context f2749a;

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f2750b;

    public static synchronized boolean a(Context context) {
        boolean isInstantApp;
        Boolean bool;
        synchronized (a.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = f2749a;
            if (context2 != null && (bool = f2750b) != null && context2 == applicationContext) {
                return bool.booleanValue();
            }
            f2750b = null;
            if (d.d()) {
                isInstantApp = applicationContext.getPackageManager().isInstantApp();
                f2750b = Boolean.valueOf(isInstantApp);
            } else {
                try {
                    context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                    f2750b = Boolean.TRUE;
                } catch (ClassNotFoundException unused) {
                    f2750b = Boolean.FALSE;
                }
            }
            f2749a = applicationContext;
            return f2750b.booleanValue();
        }
    }

    public static int b(int i5) {
        int[] iArr = {1, 2, 3};
        for (int i6 = 0; i6 < 3; i6++) {
            int i7 = iArr[i6];
            int i8 = i7 - 1;
            if (i7 == 0) {
                throw null;
            }
            if (i8 == i5) {
                return i7;
            }
        }
        return 1;
    }
}
