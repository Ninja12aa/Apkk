package p022b6;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: MatrixEvaluator.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements TypeEvaluator<Matrix> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f16272a = new float[9];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f16273b = new float[9];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f16274c = new Matrix();

    @Override // android.animation.TypeEvaluator
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Matrix evaluate(float f10, @NonNull Matrix matrix, @NonNull Matrix matrix2) {
        float[] fArr = this.f16272a;
        matrix.getValues(fArr);
        float[] fArr2 = this.f16273b;
        matrix2.getValues(fArr2);
        for (int i10 = 0; i10 < 9; i10++) {
            float f11 = fArr2[i10];
            float f12 = fArr[i10];
            fArr2[i10] = ((f11 - f12) * f10) + f12;
        }
        Matrix matrix3 = this.f16274c;
        matrix3.setValues(fArr2);
        return matrix3;
    }
}
