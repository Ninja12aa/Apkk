package m1;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.medallia.digital.mobilesdk.j3;
import java.util.ArrayList;
import java.util.List;
import k1.x;
import n1.a;
import r1.s;

/* loaded from: classes.dex */
public abstract class a implements a.b, k, e {

    /* renamed from: e, reason: collision with root package name */
    private final com.airbnb.lottie.o f30825e;

    /* renamed from: f, reason: collision with root package name */
    protected final s1.b f30826f;

    /* renamed from: h, reason: collision with root package name */
    private final float[] f30828h;

    /* renamed from: i, reason: collision with root package name */
    final Paint f30829i;

    /* renamed from: j, reason: collision with root package name */
    private final n1.a f30830j;

    /* renamed from: k, reason: collision with root package name */
    private final n1.a f30831k;

    /* renamed from: l, reason: collision with root package name */
    private final List f30832l;

    /* renamed from: m, reason: collision with root package name */
    private final n1.a f30833m;

    /* renamed from: n, reason: collision with root package name */
    private n1.a f30834n;

    /* renamed from: o, reason: collision with root package name */
    private n1.a f30835o;

    /* renamed from: p, reason: collision with root package name */
    float f30836p;

    /* renamed from: q, reason: collision with root package name */
    private n1.c f30837q;

    /* renamed from: a, reason: collision with root package name */
    private final PathMeasure f30821a = new PathMeasure();

    /* renamed from: b, reason: collision with root package name */
    private final Path f30822b = new Path();

    /* renamed from: c, reason: collision with root package name */
    private final Path f30823c = new Path();

    /* renamed from: d, reason: collision with root package name */
    private final RectF f30824d = new RectF();

    /* renamed from: g, reason: collision with root package name */
    private final List f30827g = new ArrayList();

    private static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final List f30838a;

        /* renamed from: b, reason: collision with root package name */
        private final u f30839b;

        private b(u uVar) {
            this.f30838a = new ArrayList();
            this.f30839b = uVar;
        }
    }

    a(com.airbnb.lottie.o oVar, s1.b bVar, Paint.Cap cap, Paint.Join join, float f10, q1.d dVar, q1.b bVar2, List list, q1.b bVar3) {
        l1.a aVar = new l1.a(1);
        this.f30829i = aVar;
        this.f30836p = 0.0f;
        this.f30825e = oVar;
        this.f30826f = bVar;
        aVar.setStyle(Paint.Style.STROKE);
        aVar.setStrokeCap(cap);
        aVar.setStrokeJoin(join);
        aVar.setStrokeMiter(f10);
        this.f30831k = dVar.a();
        this.f30830j = bVar2.a();
        this.f30833m = bVar3 == null ? null : bVar3.a();
        this.f30832l = new ArrayList(list.size());
        this.f30828h = new float[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f30832l.add(((q1.b) list.get(i10)).a());
        }
        bVar.i(this.f30831k);
        bVar.i(this.f30830j);
        for (int i11 = 0; i11 < this.f30832l.size(); i11++) {
            bVar.i((n1.a) this.f30832l.get(i11));
        }
        n1.a aVar2 = this.f30833m;
        if (aVar2 != null) {
            bVar.i(aVar2);
        }
        this.f30831k.a(this);
        this.f30830j.a(this);
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((n1.a) this.f30832l.get(i12)).a(this);
        }
        n1.a aVar3 = this.f30833m;
        if (aVar3 != null) {
            aVar3.a(this);
        }
        if (bVar.v() != null) {
            n1.a a10 = bVar.v().a().a();
            this.f30835o = a10;
            a10.a(this);
            bVar.i(this.f30835o);
        }
        if (bVar.x() != null) {
            this.f30837q = new n1.c(this, bVar, bVar.x());
        }
    }

    private void d(Matrix matrix) {
        k1.e.b("StrokeContent#applyDashPattern");
        if (this.f30832l.isEmpty()) {
            k1.e.c("StrokeContent#applyDashPattern");
            return;
        }
        float g10 = w1.l.g(matrix);
        for (int i10 = 0; i10 < this.f30832l.size(); i10++) {
            this.f30828h[i10] = ((Float) ((n1.a) this.f30832l.get(i10)).h()).floatValue();
            if (i10 % 2 == 0) {
                float[] fArr = this.f30828h;
                if (fArr[i10] < 1.0f) {
                    fArr[i10] = 1.0f;
                }
            } else {
                float[] fArr2 = this.f30828h;
                if (fArr2[i10] < 0.1f) {
                    fArr2[i10] = 0.1f;
                }
            }
            float[] fArr3 = this.f30828h;
            fArr3[i10] = fArr3[i10] * g10;
        }
        n1.a aVar = this.f30833m;
        this.f30829i.setPathEffect(new DashPathEffect(this.f30828h, aVar == null ? 0.0f : g10 * ((Float) aVar.h()).floatValue()));
        k1.e.c("StrokeContent#applyDashPattern");
    }

    private void i(Canvas canvas, b bVar, Matrix matrix) {
        float f10;
        float f11;
        k1.e.b("StrokeContent#applyTrimPath");
        if (bVar.f30839b == null) {
            k1.e.c("StrokeContent#applyTrimPath");
            return;
        }
        this.f30822b.reset();
        for (int size = bVar.f30838a.size() - 1; size >= 0; size--) {
            this.f30822b.addPath(((m) bVar.f30838a.get(size)).getPath(), matrix);
        }
        float floatValue = ((Float) bVar.f30839b.i().h()).floatValue() / 100.0f;
        float floatValue2 = ((Float) bVar.f30839b.e().h()).floatValue() / 100.0f;
        float floatValue3 = ((Float) bVar.f30839b.g().h()).floatValue() / 360.0f;
        if (floatValue < 0.01f && floatValue2 > 0.99f) {
            canvas.drawPath(this.f30822b, this.f30829i);
            k1.e.c("StrokeContent#applyTrimPath");
            return;
        }
        this.f30821a.setPath(this.f30822b, false);
        float length = this.f30821a.getLength();
        while (this.f30821a.nextContour()) {
            length += this.f30821a.getLength();
        }
        float f12 = floatValue3 * length;
        float f13 = (floatValue * length) + f12;
        float min = Math.min((floatValue2 * length) + f12, (f13 + length) - 1.0f);
        float f14 = 0.0f;
        for (int size2 = bVar.f30838a.size() - 1; size2 >= 0; size2--) {
            this.f30823c.set(((m) bVar.f30838a.get(size2)).getPath());
            this.f30823c.transform(matrix);
            this.f30821a.setPath(this.f30823c, false);
            float length2 = this.f30821a.getLength();
            if (min > length) {
                float f15 = min - length;
                if (f15 < f14 + length2 && f14 < f15) {
                    f10 = f13 > length ? (f13 - length) / length2 : 0.0f;
                    f11 = Math.min(f15 / length2, 1.0f);
                    w1.l.a(this.f30823c, f10, f11, 0.0f);
                    canvas.drawPath(this.f30823c, this.f30829i);
                    f14 += length2;
                }
            }
            float f16 = f14 + length2;
            if (f16 >= f13 && f14 <= min) {
                if (f16 > min || f13 >= f14) {
                    f10 = f13 < f14 ? 0.0f : (f13 - f14) / length2;
                    f11 = min > f16 ? 1.0f : (min - f14) / length2;
                    w1.l.a(this.f30823c, f10, f11, 0.0f);
                }
                canvas.drawPath(this.f30823c, this.f30829i);
            }
            f14 += length2;
        }
        k1.e.c("StrokeContent#applyTrimPath");
    }

    @Override // n1.a.b
    public void a() {
        this.f30825e.invalidateSelf();
    }

    @Override // m1.c
    public void b(List list, List list2) {
        u uVar = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            c cVar = (c) list.get(size);
            if (cVar instanceof u) {
                u uVar2 = (u) cVar;
                if (uVar2.j() == s.a.INDIVIDUALLY) {
                    uVar = uVar2;
                }
            }
        }
        if (uVar != null) {
            uVar.d(this);
        }
        b bVar = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            c cVar2 = (c) list2.get(size2);
            if (cVar2 instanceof u) {
                u uVar3 = (u) cVar2;
                if (uVar3.j() == s.a.INDIVIDUALLY) {
                    if (bVar != null) {
                        this.f30827g.add(bVar);
                    }
                    bVar = new b(uVar3);
                    uVar3.d(this);
                }
            }
            if (cVar2 instanceof m) {
                if (bVar == null) {
                    bVar = new b(uVar);
                }
                bVar.f30838a.add((m) cVar2);
            }
        }
        if (bVar != null) {
            this.f30827g.add(bVar);
        }
    }

    @Override // m1.e
    public void c(RectF rectF, Matrix matrix, boolean z10) {
        k1.e.b("StrokeContent#getBounds");
        this.f30822b.reset();
        for (int i10 = 0; i10 < this.f30827g.size(); i10++) {
            b bVar = (b) this.f30827g.get(i10);
            for (int i11 = 0; i11 < bVar.f30838a.size(); i11++) {
                this.f30822b.addPath(((m) bVar.f30838a.get(i11)).getPath(), matrix);
            }
        }
        this.f30822b.computeBounds(this.f30824d, false);
        float p10 = ((n1.d) this.f30830j).p();
        RectF rectF2 = this.f30824d;
        float f10 = p10 / 2.0f;
        rectF2.set(rectF2.left - f10, rectF2.top - f10, rectF2.right + f10, rectF2.bottom + f10);
        rectF.set(this.f30824d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        k1.e.c("StrokeContent#getBounds");
    }

    @Override // p1.f
    public void e(p1.e eVar, int i10, List list, p1.e eVar2) {
        w1.k.k(eVar, i10, list, eVar2, this);
    }

    @Override // m1.e
    public void f(Canvas canvas, Matrix matrix, int i10) {
        k1.e.b("StrokeContent#draw");
        if (w1.l.h(matrix)) {
            k1.e.c("StrokeContent#draw");
            return;
        }
        this.f30829i.setAlpha(w1.k.c((int) ((((i10 / 255.0f) * ((n1.f) this.f30831k).p()) / 100.0f) * 255.0f), 0, j3.f23711c));
        this.f30829i.setStrokeWidth(((n1.d) this.f30830j).p() * w1.l.g(matrix));
        if (this.f30829i.getStrokeWidth() <= 0.0f) {
            k1.e.c("StrokeContent#draw");
            return;
        }
        d(matrix);
        n1.a aVar = this.f30834n;
        if (aVar != null) {
            this.f30829i.setColorFilter((ColorFilter) aVar.h());
        }
        n1.a aVar2 = this.f30835o;
        if (aVar2 != null) {
            float floatValue = ((Float) aVar2.h()).floatValue();
            if (floatValue == 0.0f) {
                this.f30829i.setMaskFilter(null);
            } else if (floatValue != this.f30836p) {
                this.f30829i.setMaskFilter(this.f30826f.w(floatValue));
            }
            this.f30836p = floatValue;
        }
        n1.c cVar = this.f30837q;
        if (cVar != null) {
            cVar.b(this.f30829i);
        }
        for (int i11 = 0; i11 < this.f30827g.size(); i11++) {
            b bVar = (b) this.f30827g.get(i11);
            if (bVar.f30839b != null) {
                i(canvas, bVar, matrix);
            } else {
                k1.e.b("StrokeContent#buildPath");
                this.f30822b.reset();
                for (int size = bVar.f30838a.size() - 1; size >= 0; size--) {
                    this.f30822b.addPath(((m) bVar.f30838a.get(size)).getPath(), matrix);
                }
                k1.e.c("StrokeContent#buildPath");
                k1.e.b("StrokeContent#drawPath");
                canvas.drawPath(this.f30822b, this.f30829i);
                k1.e.c("StrokeContent#drawPath");
            }
        }
        k1.e.c("StrokeContent#draw");
    }

    @Override // p1.f
    public void g(Object obj, x1.c cVar) {
        n1.c cVar2;
        n1.c cVar3;
        n1.c cVar4;
        n1.c cVar5;
        n1.c cVar6;
        n1.a aVar;
        s1.b bVar;
        n1.a aVar2;
        if (obj == x.f30008d) {
            aVar = this.f30831k;
        } else {
            if (obj != x.f30023s) {
                if (obj == x.K) {
                    n1.a aVar3 = this.f30834n;
                    if (aVar3 != null) {
                        this.f30826f.G(aVar3);
                    }
                    if (cVar == null) {
                        this.f30834n = null;
                        return;
                    }
                    n1.q qVar = new n1.q(cVar);
                    this.f30834n = qVar;
                    qVar.a(this);
                    bVar = this.f30826f;
                    aVar2 = this.f30834n;
                } else {
                    if (obj != x.f30014j) {
                        if (obj == x.f30009e && (cVar6 = this.f30837q) != null) {
                            cVar6.c(cVar);
                            return;
                        }
                        if (obj == x.G && (cVar5 = this.f30837q) != null) {
                            cVar5.f(cVar);
                            return;
                        }
                        if (obj == x.H && (cVar4 = this.f30837q) != null) {
                            cVar4.d(cVar);
                            return;
                        }
                        if (obj == x.I && (cVar3 = this.f30837q) != null) {
                            cVar3.e(cVar);
                            return;
                        } else {
                            if (obj != x.J || (cVar2 = this.f30837q) == null) {
                                return;
                            }
                            cVar2.g(cVar);
                            return;
                        }
                    }
                    aVar = this.f30835o;
                    if (aVar == null) {
                        n1.q qVar2 = new n1.q(cVar);
                        this.f30835o = qVar2;
                        qVar2.a(this);
                        bVar = this.f30826f;
                        aVar2 = this.f30835o;
                    }
                }
                bVar.i(aVar2);
                return;
            }
            aVar = this.f30830j;
        }
        aVar.n(cVar);
    }
}
