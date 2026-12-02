package u2;

import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final TimeInterpolator f15237a = new LinearInterpolator();

    /* renamed from: b, reason: collision with root package name */
    public static final TimeInterpolator f15238b = new w.b();

    /* renamed from: c, reason: collision with root package name */
    public static final TimeInterpolator f15239c = new w.a();

    /* renamed from: d, reason: collision with root package name */
    public static final TimeInterpolator f15240d = new w.c();

    /* renamed from: e, reason: collision with root package name */
    public static final TimeInterpolator f15241e = new DecelerateInterpolator();

    public static float a(float f6, float f7, float f8) {
        return f6 + (f8 * (f7 - f6));
    }

    public static float b(float f6, float f7, float f8, float f9, float f10) {
        if (f10 <= f8) {
            return f6;
        }
        if (f10 >= f9) {
            return f7;
        }
        return a(f6, f7, (f10 - f8) / (f9 - f8));
    }

    public static int c(int i6, int i7, float f6) {
        return i6 + Math.round(f6 * (i7 - i6));
    }
}
