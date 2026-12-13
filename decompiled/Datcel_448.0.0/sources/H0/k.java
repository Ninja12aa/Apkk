package H0;

import android.os.Build;

/* loaded from: classes.dex */
public abstract class k implements B0.b {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f2492a;

    static {
        boolean z8;
        if ("Amazon".equals(Build.MANUFACTURER)) {
            String str = Build.MODEL;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z8 = true;
                f2492a = z8;
            }
        }
        z8 = false;
        f2492a = z8;
    }
}
