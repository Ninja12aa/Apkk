package S1;

import android.os.Build;

/* loaded from: classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f6264a;

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f6265b;

    /* renamed from: c, reason: collision with root package name */
    public static final boolean f6266c;

    static {
        int i9 = Build.VERSION.SDK_INT;
        f6264a = true;
        f6265b = true;
        f6266c = i9 >= 28;
    }
}
