package w;

import android.view.animation.Interpolator;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
abstract class d implements Interpolator {

    /* renamed from: a, reason: collision with root package name */
    private final float[] f15341a;

    /* renamed from: b, reason: collision with root package name */
    private final float f15342b;

    /* JADX INFO: Access modifiers changed from: protected */
    public d(float[] fArr) {
        this.f15341a = fArr;
        this.f15342b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f6) {
        if (f6 >= 1.0f) {
            return 1.0f;
        }
        if (f6 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f15341a;
        int min = Math.min((int) ((fArr.length - 1) * f6), fArr.length - 2);
        float f7 = this.f15342b;
        float f8 = (f6 - (min * f7)) / f7;
        float[] fArr2 = this.f15341a;
        float f9 = fArr2[min];
        return f9 + (f8 * (fArr2[min + 1] - f9));
    }
}
