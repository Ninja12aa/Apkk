package i4;

import android.graphics.Matrix;
import android.graphics.Path;

/* loaded from: classes.dex */
public final class q extends r {

    /* renamed from: b, reason: collision with root package name */
    public float f12543b;

    /* renamed from: c, reason: collision with root package name */
    public float f12544c;

    @Override // i4.r
    public final void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f12545a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        path.lineTo(this.f12543b, this.f12544c);
        path.transform(matrix);
    }
}
