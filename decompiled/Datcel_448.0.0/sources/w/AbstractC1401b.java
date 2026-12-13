package w;

import android.graphics.drawable.Drawable;

/* renamed from: w.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1401b extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public static final double f17223a = Math.cos(Math.toRadians(45.0d));

    public static float a(float f9, float f10, boolean z8) {
        if (!z8) {
            return f9;
        }
        return (float) (((1.0d - f17223a) * f10) + f9);
    }

    public static float b(float f9, float f10, boolean z8) {
        if (!z8) {
            return f9 * 1.5f;
        }
        return (float) (((1.0d - f17223a) * f10) + (f9 * 1.5f));
    }
}
