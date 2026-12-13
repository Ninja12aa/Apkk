package P3;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import n0.C1002a;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f5305a = new LinearInterpolator();

    /* renamed from: b, reason: collision with root package name */
    public static final C1002a f5306b = new C1002a(C1002a.f14329d);

    /* renamed from: c, reason: collision with root package name */
    public static final C1002a f5307c = new C1002a();

    /* renamed from: d, reason: collision with root package name */
    public static final C1002a f5308d = new C1002a(C1002a.f14330e);

    static {
        new DecelerateInterpolator();
    }

    public static float a(float f9, float f10, float f11) {
        return ((f10 - f9) * f11) + f9;
    }

    public static float b(float f9, float f10, float f11, float f12, float f13) {
        return f13 <= f11 ? f9 : f13 >= f12 ? f10 : a(f9, f10, (f13 - f11) / (f12 - f11));
    }

    public static int c(float f9, int i9, int i10) {
        return Math.round(f9 * (i10 - i9)) + i9;
    }
}
