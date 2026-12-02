package u2;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class g implements TypeEvaluator {

    /* renamed from: a, reason: collision with root package name */
    private final float[] f15247a = new float[9];

    /* renamed from: b, reason: collision with root package name */
    private final float[] f15248b = new float[9];

    /* renamed from: c, reason: collision with root package name */
    private final Matrix f15249c = new Matrix();

    public Matrix a(float f6, Matrix matrix, Matrix matrix2) {
        matrix.getValues(this.f15247a);
        matrix2.getValues(this.f15248b);
        for (int i6 = 0; i6 < 9; i6++) {
            float[] fArr = this.f15248b;
            float f7 = fArr[i6];
            float f8 = this.f15247a[i6];
            fArr[i6] = f8 + ((f7 - f8) * f6);
        }
        this.f15249c.setValues(this.f15248b);
        return this.f15249c;
    }
}
