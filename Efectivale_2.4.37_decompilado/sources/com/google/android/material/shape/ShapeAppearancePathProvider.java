package com.google.android.material.shape;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.RestrictTo;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class ShapeAppearancePathProvider {

    /* renamed from: a, reason: collision with root package name */
    private final e[] f9862a = new e[4];

    /* renamed from: b, reason: collision with root package name */
    private final Matrix[] f9863b = new Matrix[4];

    /* renamed from: c, reason: collision with root package name */
    private final Matrix[] f9864c = new Matrix[4];

    /* renamed from: d, reason: collision with root package name */
    private final PointF f9865d = new PointF();

    /* renamed from: e, reason: collision with root package name */
    private final Path f9866e = new Path();

    /* renamed from: f, reason: collision with root package name */
    private final Path f9867f = new Path();

    /* renamed from: g, reason: collision with root package name */
    private final e f9868g = new e();

    /* renamed from: h, reason: collision with root package name */
    private final float[] f9869h = new float[2];

    /* renamed from: i, reason: collision with root package name */
    private final float[] f9870i = new float[2];

    /* renamed from: j, reason: collision with root package name */
    private final Path f9871j = new Path();

    /* renamed from: k, reason: collision with root package name */
    private final Path f9872k = new Path();

    /* renamed from: l, reason: collision with root package name */
    private boolean f9873l = true;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @RestrictTo
    /* loaded from: classes.dex */
    public interface PathListener {
        void a(e eVar, Matrix matrix, int i6);

        void b(e eVar, Matrix matrix, int i6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class a {

        /* renamed from: a, reason: collision with root package name */
        static final ShapeAppearancePathProvider f9874a = new ShapeAppearancePathProvider();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final ShapeAppearanceModel f9875a;

        /* renamed from: b, reason: collision with root package name */
        public final Path f9876b;

        /* renamed from: c, reason: collision with root package name */
        public final RectF f9877c;

        /* renamed from: d, reason: collision with root package name */
        public final PathListener f9878d;

        /* renamed from: e, reason: collision with root package name */
        public final float f9879e;

        b(ShapeAppearanceModel shapeAppearanceModel, float f6, RectF rectF, PathListener pathListener, Path path) {
            this.f9878d = pathListener;
            this.f9875a = shapeAppearanceModel;
            this.f9879e = f6;
            this.f9877c = rectF;
            this.f9876b = path;
        }
    }

    public ShapeAppearancePathProvider() {
        for (int i6 = 0; i6 < 4; i6++) {
            this.f9862a[i6] = new e();
            this.f9863b[i6] = new Matrix();
            this.f9864c[i6] = new Matrix();
        }
    }

    private float a(int i6) {
        return ((i6 + 1) % 4) * 90;
    }

    private void b(b bVar, int i6) {
        this.f9869h[0] = this.f9862a[i6].k();
        this.f9869h[1] = this.f9862a[i6].l();
        this.f9863b[i6].mapPoints(this.f9869h);
        if (i6 == 0) {
            Path path = bVar.f9876b;
            float[] fArr = this.f9869h;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = bVar.f9876b;
            float[] fArr2 = this.f9869h;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.f9862a[i6].d(this.f9863b[i6], bVar.f9876b);
        PathListener pathListener = bVar.f9878d;
        if (pathListener != null) {
            pathListener.a(this.f9862a[i6], this.f9863b[i6], i6);
        }
    }

    private void c(b bVar, int i6) {
        int i7 = (i6 + 1) % 4;
        this.f9869h[0] = this.f9862a[i6].i();
        this.f9869h[1] = this.f9862a[i6].j();
        this.f9863b[i6].mapPoints(this.f9869h);
        this.f9870i[0] = this.f9862a[i7].k();
        this.f9870i[1] = this.f9862a[i7].l();
        this.f9863b[i7].mapPoints(this.f9870i);
        float f6 = this.f9869h[0];
        float[] fArr = this.f9870i;
        float max = Math.max(((float) Math.hypot(f6 - fArr[0], r1[1] - fArr[1])) - 0.001f, 0.0f);
        float i8 = i(bVar.f9877c, i6);
        this.f9868g.n(0.0f, 0.0f);
        com.google.android.material.shape.b j6 = j(i6, bVar.f9875a);
        j6.b(max, i8, bVar.f9879e, this.f9868g);
        this.f9871j.reset();
        this.f9868g.d(this.f9864c[i6], this.f9871j);
        if (this.f9873l && (j6.a() || l(this.f9871j, i6) || l(this.f9871j, i7))) {
            Path path = this.f9871j;
            path.op(path, this.f9867f, Path.Op.DIFFERENCE);
            this.f9869h[0] = this.f9868g.k();
            this.f9869h[1] = this.f9868g.l();
            this.f9864c[i6].mapPoints(this.f9869h);
            Path path2 = this.f9866e;
            float[] fArr2 = this.f9869h;
            path2.moveTo(fArr2[0], fArr2[1]);
            this.f9868g.d(this.f9864c[i6], this.f9866e);
        } else {
            this.f9868g.d(this.f9864c[i6], bVar.f9876b);
        }
        PathListener pathListener = bVar.f9878d;
        if (pathListener != null) {
            pathListener.b(this.f9868g, this.f9864c[i6], i6);
        }
    }

    private void f(int i6, RectF rectF, PointF pointF) {
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    pointF.set(rectF.right, rectF.top);
                    return;
                } else {
                    pointF.set(rectF.left, rectF.top);
                    return;
                }
            }
            pointF.set(rectF.left, rectF.bottom);
            return;
        }
        pointF.set(rectF.right, rectF.bottom);
    }

    private CornerSize g(int i6, ShapeAppearanceModel shapeAppearanceModel) {
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    return shapeAppearanceModel.t();
                }
                return shapeAppearanceModel.r();
            }
            return shapeAppearanceModel.j();
        }
        return shapeAppearanceModel.l();
    }

    private h3.c h(int i6, ShapeAppearanceModel shapeAppearanceModel) {
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    return shapeAppearanceModel.s();
                }
                return shapeAppearanceModel.q();
            }
            return shapeAppearanceModel.i();
        }
        return shapeAppearanceModel.k();
    }

    private float i(RectF rectF, int i6) {
        float[] fArr = this.f9869h;
        e eVar = this.f9862a[i6];
        fArr[0] = eVar.f9884c;
        fArr[1] = eVar.f9885d;
        this.f9863b[i6].mapPoints(fArr);
        if (i6 != 1 && i6 != 3) {
            return Math.abs(rectF.centerY() - this.f9869h[1]);
        }
        return Math.abs(rectF.centerX() - this.f9869h[0]);
    }

    private com.google.android.material.shape.b j(int i6, ShapeAppearanceModel shapeAppearanceModel) {
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    return shapeAppearanceModel.o();
                }
                return shapeAppearanceModel.p();
            }
            return shapeAppearanceModel.n();
        }
        return shapeAppearanceModel.h();
    }

    public static ShapeAppearancePathProvider k() {
        return a.f9874a;
    }

    private boolean l(Path path, int i6) {
        this.f9872k.reset();
        this.f9862a[i6].d(this.f9863b[i6], this.f9872k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f9872k.computeBounds(rectF, true);
        path.op(this.f9872k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (!rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f)) {
            return true;
        }
        return false;
    }

    private void m(b bVar, int i6) {
        h(i6, bVar.f9875a).b(this.f9862a[i6], 90.0f, bVar.f9879e, bVar.f9877c, g(i6, bVar.f9875a));
        float a7 = a(i6);
        this.f9863b[i6].reset();
        f(i6, bVar.f9877c, this.f9865d);
        Matrix matrix = this.f9863b[i6];
        PointF pointF = this.f9865d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f9863b[i6].preRotate(a7);
    }

    private void n(int i6) {
        this.f9869h[0] = this.f9862a[i6].i();
        this.f9869h[1] = this.f9862a[i6].j();
        this.f9863b[i6].mapPoints(this.f9869h);
        float a7 = a(i6);
        this.f9864c[i6].reset();
        Matrix matrix = this.f9864c[i6];
        float[] fArr = this.f9869h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f9864c[i6].preRotate(a7);
    }

    public void d(ShapeAppearanceModel shapeAppearanceModel, float f6, RectF rectF, Path path) {
        e(shapeAppearanceModel, f6, rectF, null, path);
    }

    public void e(ShapeAppearanceModel shapeAppearanceModel, float f6, RectF rectF, PathListener pathListener, Path path) {
        path.rewind();
        this.f9866e.rewind();
        this.f9867f.rewind();
        this.f9867f.addRect(rectF, Path.Direction.CW);
        b bVar = new b(shapeAppearanceModel, f6, rectF, pathListener, path);
        for (int i6 = 0; i6 < 4; i6++) {
            m(bVar, i6);
            n(i6);
        }
        for (int i7 = 0; i7 < 4; i7++) {
            b(bVar, i7);
            c(bVar, i7);
        }
        path.close();
        this.f9866e.close();
        if (!this.f9866e.isEmpty()) {
            path.op(this.f9866e, Path.Op.UNION);
        }
    }
}
