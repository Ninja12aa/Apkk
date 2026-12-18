package u2;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class g implements TypeEvaluator {

    /* renamed from: a, reason: collision with root package name */
    private final float[] f15235a = new float[9];

    /* renamed from: b, reason: collision with root package name */
    private final float[] f15236b = new float[9];

    /* renamed from: c, reason: collision with root package name */
    private final Matrix f15237c = new Matrix();

    public Matrix a(float f6, Matrix matrix, Matrix matrix2) {
        matrix.getValues(this.f15235a);
        matrix2.getValues(this.f15236b);
        for (int i6 = 0; i6 < 9; i6++) {
            float[] fArr = this.f15236b;
            float f7 = fArr[i6];
            float f8 = this.f15235a[i6];
            fArr[i6] = f8 + ((f7 - f8) * f6);
        }
        this.f15237c.setValues(this.f15236b);
        return this.f15237c;
    }
}
