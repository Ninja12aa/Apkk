package androidx.cardview.widget;

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
abstract class RoundRectDrawableWithShadow extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    private static final double f1854a = Math.cos(Math.toRadians(45.0d));

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    interface RoundRectHelper {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static float a(float f6, float f7, boolean z6) {
        if (z6) {
            return (float) (f6 + ((1.0d - f1854a) * f7));
        }
        return f6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static float b(float f6, float f7, boolean z6) {
        if (z6) {
            return (float) ((f6 * 1.5f) + ((1.0d - f1854a) * f7));
        }
        return f6 * 1.5f;
    }
}
