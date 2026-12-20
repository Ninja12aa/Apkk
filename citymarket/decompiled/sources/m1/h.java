package m1;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import com.medallia.digital.mobilesdk.j3;
import java.util.ArrayList;
import java.util.List;
import k1.x;
import n1.a;

/* loaded from: classes.dex */
public class h implements e, a.b, k {

    /* renamed from: a, reason: collision with root package name */
    private final String f30873a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f30874b;

    /* renamed from: c, reason: collision with root package name */
    private final s1.b f30875c;

    /* renamed from: d, reason: collision with root package name */
    private final androidx.collection.d f30876d = new androidx.collection.d();

    /* renamed from: e, reason: collision with root package name */
    private final androidx.collection.d f30877e = new androidx.collection.d();

    /* renamed from: f, reason: collision with root package name */
    private final Path f30878f;

    /* renamed from: g, reason: collision with root package name */
    private final Paint f30879g;

    /* renamed from: h, reason: collision with root package name */
    private final RectF f30880h;

    /* renamed from: i, reason: collision with root package name */
    private final List f30881i;

    /* renamed from: j, reason: collision with root package name */
    private final r1.g f30882j;

    /* renamed from: k, reason: collision with root package name */
    private final n1.a f30883k;

    /* renamed from: l, reason: collision with root package name */
    private final n1.a f30884l;

    /* renamed from: m, reason: collision with root package name */
    private final n1.a f30885m;

    /* renamed from: n, reason: collision with root package name */
    private final n1.a f30886n;

    /* renamed from: o, reason: collision with root package name */
    private n1.a f30887o;

    /* renamed from: p, reason: collision with root package name */
    private n1.q f30888p;

    /* renamed from: q, reason: collision with root package name */
    private final com.airbnb.lottie.o f30889q;

    /* renamed from: r, reason: collision with root package name */
    private final int f30890r;

    /* renamed from: s, reason: collision with root package name */
    private n1.a f30891s;

    /* renamed from: t, reason: collision with root package name */
    float f30892t;

    /* renamed from: u, reason: collision with root package name */
    private n1.c f30893u;

    public h(com.airbnb.lottie.o oVar, k1.i iVar, s1.b bVar, r1.e eVar) {
        Path path = new Path();
        this.f30878f = path;
        this.f30879g = new l1.a(1);
        this.f30880h = new RectF();
        this.f30881i = new ArrayList();
        this.f30892t = 0.0f;
        this.f30875c = bVar;
        this.f30873a = eVar.f();
        this.f30874b = eVar.i();
        this.f30889q = oVar;
        this.f30882j = eVar.e();
        path.setFillType(eVar.c());
        this.f30890r = (int) (iVar.d() / 32.0f);
        n1.a a10 = eVar.d().a();
        this.f30883k = a10;
        a10.a(this);
        bVar.i(a10);
        n1.a a11 = eVar.g().a();
        this.f30884l = a11;
        a11.a(this);
        bVar.i(a11);
        n1.a a12 = eVar.h().a();
        this.f30885m = a12;
        a12.a(this);
        bVar.i(a12);
        n1.a a13 = eVar.b().a();
        this.f30886n = a13;
        a13.a(this);
        bVar.i(a13);
        if (bVar.v() != null) {
            n1.a a14 = bVar.v().a().a();
            this.f30891s = a14;
            a14.a(this);
            bVar.i(this.f30891s);
        }
        if (bVar.x() != null) {
            this.f30893u = new n1.c(this, bVar, bVar.x());
        }
    }

    private int[] d(int[] iArr) {
        n1.q qVar = this.f30888p;
        if (qVar != null) {
            Integer[] numArr = (Integer[]) qVar.h();
            int i10 = 0;
            if (iArr.length == numArr.length) {
                while (i10 < iArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i10 < numArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            }
        }
        return iArr;
    }

    private int i() {
        int round = Math.round(this.f30885m.f() * this.f30890r);
        int round2 = Math.round(this.f30886n.f() * this.f30890r);
        int round3 = Math.round(this.f30883k.f() * this.f30890r);
        int i10 = round != 0 ? 527 * round : 17;
        if (round2 != 0) {
            i10 = i10 * 31 * round2;
        }
        return round3 != 0 ? i10 * 31 * round3 : i10;
    }

    private LinearGradient j() {
        long i10 = i();
        LinearGradient linearGradient = (LinearGradient) this.f30876d.f(i10);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointF = (PointF) this.f30885m.h();
        PointF pointF2 = (PointF) this.f30886n.h();
        r1.d dVar = (r1.d) this.f30883k.h();
        LinearGradient linearGradient2 = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, d(dVar.c()), dVar.d(), Shader.TileMode.CLAMP);
        this.f30876d.j(i10, linearGradient2);
        return linearGradient2;
    }

    private RadialGradient k() {
        long i10 = i();
        RadialGradient radialGradient = (RadialGradient) this.f30877e.f(i10);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointF = (PointF) this.f30885m.h();
        PointF pointF2 = (PointF) this.f30886n.h();
        r1.d dVar = (r1.d) this.f30883k.h();
        int[] d10 = d(dVar.c());
        float[] d11 = dVar.d();
        float f10 = pointF.x;
        float f11 = pointF.y;
        float hypot = (float) Math.hypot(pointF2.x - f10, pointF2.y - f11);
        RadialGradient radialGradient2 = new RadialGradient(f10, f11, hypot <= 0.0f ? 0.001f : hypot, d10, d11, Shader.TileMode.CLAMP);
        this.f30877e.j(i10, radialGradient2);
        return radialGradient2;
    }

    @Override // n1.a.b
    public void a() {
        this.f30889q.invalidateSelf();
    }

    @Override // m1.c
    public void b(List list, List list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            c cVar = (c) list2.get(i10);
            if (cVar instanceof m) {
                this.f30881i.add((m) cVar);
            }
        }
    }

    @Override // m1.e
    public void c(RectF rectF, Matrix matrix, boolean z10) {
        this.f30878f.reset();
        for (int i10 = 0; i10 < this.f30881i.size(); i10++) {
            this.f30878f.addPath(((m) this.f30881i.get(i10)).getPath(), matrix);
        }
        this.f30878f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // p1.f
    public void e(p1.e eVar, int i10, List list, p1.e eVar2) {
        w1.k.k(eVar, i10, list, eVar2, this);
    }

    @Override // m1.e
    public void f(Canvas canvas, Matrix matrix, int i10) {
        if (this.f30874b) {
            return;
        }
        k1.e.b("GradientFillContent#draw");
        this.f30878f.reset();
        for (int i11 = 0; i11 < this.f30881i.size(); i11++) {
            this.f30878f.addPath(((m) this.f30881i.get(i11)).getPath(), matrix);
        }
        this.f30878f.computeBounds(this.f30880h, false);
        Shader j10 = this.f30882j == r1.g.LINEAR ? j() : k();
        j10.setLocalMatrix(matrix);
        this.f30879g.setShader(j10);
        n1.a aVar = this.f30887o;
        if (aVar != null) {
            this.f30879g.setColorFilter((ColorFilter) aVar.h());
        }
        n1.a aVar2 = this.f30891s;
        if (aVar2 != null) {
            float floatValue = ((Float) aVar2.h()).floatValue();
            if (floatValue == 0.0f) {
                this.f30879g.setMaskFilter(null);
            } else if (floatValue != this.f30892t) {
                this.f30879g.setMaskFilter(new BlurMaskFilter(floatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.f30892t = floatValue;
        }
        n1.c cVar = this.f30893u;
        if (cVar != null) {
            cVar.b(this.f30879g);
        }
        this.f30879g.setAlpha(w1.k.c((int) ((((i10 / 255.0f) * ((Integer) this.f30884l.h()).intValue()) / 100.0f) * 255.0f), 0, j3.f23711c));
        canvas.drawPath(this.f30878f, this.f30879g);
        k1.e.c("GradientFillContent#draw");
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
        if (obj != x.f30008d) {
            if (obj == x.K) {
                n1.a aVar3 = this.f30887o;
                if (aVar3 != null) {
                    this.f30875c.G(aVar3);
                }
                if (cVar == null) {
                    this.f30887o = null;
                    return;
                }
                n1.q qVar = new n1.q(cVar);
                this.f30887o = qVar;
                qVar.a(this);
                bVar = this.f30875c;
                aVar2 = this.f30887o;
            } else if (obj == x.L) {
                n1.q qVar2 = this.f30888p;
                if (qVar2 != null) {
                    this.f30875c.G(qVar2);
                }
                if (cVar == null) {
                    this.f30888p = null;
                    return;
                }
                this.f30876d.b();
                this.f30877e.b();
                n1.q qVar3 = new n1.q(cVar);
                this.f30888p = qVar3;
                qVar3.a(this);
                bVar = this.f30875c;
                aVar2 = this.f30888p;
            } else {
                if (obj != x.f30014j) {
                    if (obj == x.f30009e && (cVar6 = this.f30893u) != null) {
                        cVar6.c(cVar);
                        return;
                    }
                    if (obj == x.G && (cVar5 = this.f30893u) != null) {
                        cVar5.f(cVar);
                        return;
                    }
                    if (obj == x.H && (cVar4 = this.f30893u) != null) {
                        cVar4.d(cVar);
                        return;
                    }
                    if (obj == x.I && (cVar3 = this.f30893u) != null) {
                        cVar3.e(cVar);
                        return;
                    } else {
                        if (obj != x.J || (cVar2 = this.f30893u) == null) {
                            return;
                        }
                        cVar2.g(cVar);
                        return;
                    }
                }
                aVar = this.f30891s;
                if (aVar == null) {
                    n1.q qVar4 = new n1.q(cVar);
                    this.f30891s = qVar4;
                    qVar4.a(this);
                    bVar = this.f30875c;
                    aVar2 = this.f30891s;
                }
            }
            bVar.i(aVar2);
            return;
        }
        aVar = this.f30884l;
        aVar.n(cVar);
    }

    @Override // m1.c
    public String getName() {
        return this.f30873a;
    }
}
