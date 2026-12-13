package T1;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import java.util.ArrayList;
import x.C1427e;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: p, reason: collision with root package name */
    public static final Matrix f6473p = new Matrix();

    /* renamed from: a, reason: collision with root package name */
    public final Path f6474a;

    /* renamed from: b, reason: collision with root package name */
    public final Path f6475b;

    /* renamed from: c, reason: collision with root package name */
    public final Matrix f6476c;

    /* renamed from: d, reason: collision with root package name */
    public Paint f6477d;

    /* renamed from: e, reason: collision with root package name */
    public Paint f6478e;

    /* renamed from: f, reason: collision with root package name */
    public PathMeasure f6479f;

    /* renamed from: g, reason: collision with root package name */
    public final j f6480g;

    /* renamed from: h, reason: collision with root package name */
    public float f6481h;

    /* renamed from: i, reason: collision with root package name */
    public float f6482i;

    /* renamed from: j, reason: collision with root package name */
    public float f6483j;

    /* renamed from: k, reason: collision with root package name */
    public float f6484k;
    public int l;
    public String m;

    /* renamed from: n, reason: collision with root package name */
    public Boolean f6485n;

    /* renamed from: o, reason: collision with root package name */
    public final C1427e f6486o;

    public m() {
        this.f6476c = new Matrix();
        this.f6481h = 0.0f;
        this.f6482i = 0.0f;
        this.f6483j = 0.0f;
        this.f6484k = 0.0f;
        this.l = 255;
        this.m = null;
        this.f6485n = null;
        this.f6486o = new C1427e(0);
        this.f6480g = new j();
        this.f6474a = new Path();
        this.f6475b = new Path();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(j jVar, Matrix matrix, Canvas canvas, int i9, int i10) {
        char c3;
        float f9;
        float f10;
        int i11;
        j jVar2 = jVar;
        char c9 = 1;
        jVar2.f6459a.set(matrix);
        Matrix matrix2 = jVar2.f6459a;
        matrix2.preConcat(jVar2.f6468j);
        canvas.save();
        char c10 = 0;
        int i12 = 0;
        while (true) {
            ArrayList arrayList = jVar2.f6460b;
            if (i12 >= arrayList.size()) {
                canvas.restore();
                return;
            }
            k kVar = (k) arrayList.get(i12);
            if (kVar instanceof j) {
                a((j) kVar, matrix2, canvas, i9, i10);
            } else if (kVar instanceof l) {
                l lVar = (l) kVar;
                float f11 = i9 / this.f6483j;
                float f12 = i10 / this.f6484k;
                float min = Math.min(f11, f12);
                Matrix matrix3 = this.f6476c;
                matrix3.set(matrix2);
                matrix3.postScale(f11, f12);
                float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                matrix2.mapVectors(fArr);
                float hypot = (float) Math.hypot(fArr[c10], fArr[c9]);
                boolean z8 = c9;
                boolean z9 = c10;
                float hypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                float f13 = (fArr[z9 ? 1 : 0] * fArr[3]) - (fArr[z8 ? 1 : 0] * fArr[2]);
                float max = Math.max(hypot, hypot2);
                float abs = max > 0.0f ? Math.abs(f13) / max : 0.0f;
                if (abs != 0.0f) {
                    lVar.getClass();
                    Path path = this.f6474a;
                    path.reset();
                    L.e[] eVarArr = lVar.f6470a;
                    if (eVarArr != null) {
                        L.e.b(eVarArr, path);
                    }
                    Path path2 = this.f6475b;
                    path2.reset();
                    if (lVar instanceof h) {
                        path2.setFillType(lVar.f6472c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                        path2.addPath(path, matrix3);
                        canvas.clipPath(path2);
                    } else {
                        i iVar = (i) lVar;
                        float f14 = iVar.f6455i;
                        if (f14 != 0.0f || iVar.f6456j != 1.0f) {
                            float f15 = iVar.f6457k;
                            float f16 = (f14 + f15) % 1.0f;
                            float f17 = (iVar.f6456j + f15) % 1.0f;
                            if (this.f6479f == null) {
                                this.f6479f = new PathMeasure();
                            }
                            this.f6479f.setPath(path, z9);
                            float length = this.f6479f.getLength();
                            float f18 = f16 * length;
                            float f19 = f17 * length;
                            path.reset();
                            if (f18 > f19) {
                                this.f6479f.getSegment(f18, length, path, z8);
                                f9 = 0.0f;
                                this.f6479f.getSegment(0.0f, f19, path, z8);
                            } else {
                                f9 = 0.0f;
                                this.f6479f.getSegment(f18, f19, path, z8);
                            }
                            path.rLineTo(f9, f9);
                        }
                        path2.addPath(path, matrix3);
                        D0.k kVar2 = iVar.f6452f;
                        if ((((Shader) kVar2.f1285b) == null && kVar2.f1284a == 0) ? false : true) {
                            if (this.f6478e == null) {
                                i11 = 16777215;
                                Paint paint = new Paint(1);
                                this.f6478e = paint;
                                paint.setStyle(Paint.Style.FILL);
                            } else {
                                i11 = 16777215;
                            }
                            Paint paint2 = this.f6478e;
                            Shader shader = (Shader) kVar2.f1285b;
                            if (shader != null) {
                                shader.setLocalMatrix(matrix3);
                                paint2.setShader(shader);
                                paint2.setAlpha(Math.round(iVar.f6454h * 255.0f));
                                f10 = 255.0f;
                            } else {
                                paint2.setShader(null);
                                paint2.setAlpha(255);
                                int i13 = kVar2.f1284a;
                                float f20 = iVar.f6454h;
                                PorterDuff.Mode mode = p.f6499w;
                                f10 = 255.0f;
                                paint2.setColor((i13 & i11) | (((int) (Color.alpha(i13) * f20)) << 24));
                            }
                            paint2.setColorFilter(null);
                            path2.setFillType(iVar.f6472c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            canvas.drawPath(path2, paint2);
                        } else {
                            f10 = 255.0f;
                            i11 = 16777215;
                        }
                        D0.k kVar3 = iVar.f6450d;
                        if (((Shader) kVar3.f1285b) != null || kVar3.f1284a != 0) {
                            if (this.f6477d == null) {
                                Paint paint3 = new Paint(1);
                                this.f6477d = paint3;
                                paint3.setStyle(Paint.Style.STROKE);
                            }
                            Paint paint4 = this.f6477d;
                            Paint.Join join = iVar.m;
                            if (join != null) {
                                paint4.setStrokeJoin(join);
                            }
                            Paint.Cap cap = iVar.l;
                            if (cap != null) {
                                paint4.setStrokeCap(cap);
                            }
                            paint4.setStrokeMiter(iVar.f6458n);
                            Shader shader2 = (Shader) kVar3.f1285b;
                            if (shader2 != null) {
                                shader2.setLocalMatrix(matrix3);
                                paint4.setShader(shader2);
                                paint4.setAlpha(Math.round(iVar.f6453g * f10));
                            } else {
                                paint4.setShader(null);
                                paint4.setAlpha(255);
                                int i14 = kVar3.f1284a;
                                float f21 = iVar.f6453g;
                                PorterDuff.Mode mode2 = p.f6499w;
                                paint4.setColor((i14 & i11) | (((int) (Color.alpha(i14) * f21)) << 24));
                            }
                            paint4.setColorFilter(null);
                            paint4.setStrokeWidth(iVar.f6451e * min * abs);
                            canvas.drawPath(path2, paint4);
                        }
                    }
                }
                c3 = 1;
                i12++;
                jVar2 = jVar;
                c9 = c3;
                c10 = 0;
            }
            c3 = c9;
            i12++;
            jVar2 = jVar;
            c9 = c3;
            c10 = 0;
        }
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.l;
    }

    public void setAlpha(float f9) {
        setRootAlpha((int) (f9 * 255.0f));
    }

    public void setRootAlpha(int i9) {
        this.l = i9;
    }

    public m(m mVar) {
        this.f6476c = new Matrix();
        this.f6481h = 0.0f;
        this.f6482i = 0.0f;
        this.f6483j = 0.0f;
        this.f6484k = 0.0f;
        this.l = 255;
        this.m = null;
        this.f6485n = null;
        C1427e c1427e = new C1427e(0);
        this.f6486o = c1427e;
        this.f6480g = new j(mVar.f6480g, c1427e);
        this.f6474a = new Path(mVar.f6474a);
        this.f6475b = new Path(mVar.f6475b);
        this.f6481h = mVar.f6481h;
        this.f6482i = mVar.f6482i;
        this.f6483j = mVar.f6483j;
        this.f6484k = mVar.f6484k;
        this.l = mVar.l;
        this.m = mVar.m;
        String str = mVar.m;
        if (str != null) {
            c1427e.put(str, this);
        }
        this.f6485n = mVar.f6485n;
    }
}
