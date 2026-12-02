package X;

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class b extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public static final double f5037a = Math.cos(Math.toRadians(45.0d));

    public static float a(float f2, float f6, boolean z3) {
        if (z3) {
            return (float) (((1.0d - f5037a) * f6) + f2);
        }
        return f2;
    }

    public static float b(float f2, float f6, boolean z3) {
        if (z3) {
            return (float) (((1.0d - f5037a) * f6) + (f2 * 1.5f));
        }
        return f2 * 1.5f;
    }
}
