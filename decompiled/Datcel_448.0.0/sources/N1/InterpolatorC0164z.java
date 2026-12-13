package N1;

import android.view.animation.Interpolator;

/* renamed from: N1.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class InterpolatorC0164z implements Interpolator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4698a;

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f9) {
        switch (this.f4698a) {
            case 0:
                float f10 = f9 - 1.0f;
                return (f10 * f10 * f10 * f10 * f10) + 1.0f;
            default:
                float f11 = f9 - 1.0f;
                return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }
}
