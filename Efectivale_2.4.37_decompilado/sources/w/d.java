package w;

import android.view.animation.Interpolator;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
abstract class d implements Interpolator {

    /* renamed from: a, reason: collision with root package name */
    private final float[] f15355a;

    /* renamed from: b, reason: collision with root package name */
    private final float f15356b;

    /* JADX INFO: Access modifiers changed from: protected */
    public d(float[] fArr) {
        this.f15355a = fArr;
        this.f15356b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f6) {
        if (f6 >= 1.0f) {
            return 1.0f;
        }
        if (f6 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f15355a;
        int min = Math.min((int) ((fArr.length - 1) * f6), fArr.length - 2);
        float f7 = this.f15356b;
        float f8 = (f6 - (min * f7)) / f7;
        float[] fArr2 = this.f15355a;
        float f9 = fArr2[min];
        return f9 + (f8 * (fArr2[min + 1] - f9));
    }
}
