package i4;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* loaded from: classes.dex */
public final class p extends r {

    /* renamed from: h, reason: collision with root package name */
    public static final RectF f12536h = new RectF();

    /* renamed from: b, reason: collision with root package name */
    public final float f12537b;

    /* renamed from: c, reason: collision with root package name */
    public final float f12538c;

    /* renamed from: d, reason: collision with root package name */
    public final float f12539d;

    /* renamed from: e, reason: collision with root package name */
    public final float f12540e;

    /* renamed from: f, reason: collision with root package name */
    public float f12541f;

    /* renamed from: g, reason: collision with root package name */
    public float f12542g;

    public p(float f9, float f10, float f11, float f12) {
        this.f12537b = f9;
        this.f12538c = f10;
        this.f12539d = f11;
        this.f12540e = f12;
    }

    @Override // i4.r
    public final void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f12545a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        RectF rectF = f12536h;
        rectF.set(this.f12537b, this.f12538c, this.f12539d, this.f12540e);
        path.arcTo(rectF, this.f12541f, this.f12542g, false);
        path.transform(matrix);
    }
}
