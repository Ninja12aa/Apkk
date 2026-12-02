package L0;

import android.view.animation.Interpolator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: L0.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class InterpolatorC0127n implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f2) {
        float f6 = f2 - 1.0f;
        return (f6 * f6 * f6 * f6 * f6) + 1.0f;
    }
}
