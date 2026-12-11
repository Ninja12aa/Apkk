package e1;

import android.os.Build;

/* loaded from: classes.dex */
public abstract class y {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f8612a;

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f8613b;

    /* renamed from: c, reason: collision with root package name */
    public static final boolean f8614c;

    static {
        int i5 = Build.VERSION.SDK_INT;
        f8612a = true;
        f8613b = true;
        f8614c = i5 >= 28;
    }
}
