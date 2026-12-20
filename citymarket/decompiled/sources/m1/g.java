package m1;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.medallia.digital.mobilesdk.j3;
import java.util.ArrayList;
import java.util.List;
import k1.x;
import n1.a;

/* loaded from: classes.dex */
public class g implements e, a.b, k {

    /* renamed from: a, reason: collision with root package name */
    private final Path f30860a;

    /* renamed from: b, reason: collision with root package name */
    private final Paint f30861b;

    /* renamed from: c, reason: collision with root package name */
    private final s1.b f30862c;

    /* renamed from: d, reason: collision with root package name */
    private final String f30863d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f30864e;

    /* renamed from: f, reason: collision with root package name */
    private final List f30865f;

    /* renamed from: g, reason: collision with root package name */
    private final n1.a f30866g;

    /* renamed from: h, reason: collision with root package name */
    private final n1.a f30867h;

    /* renamed from: i, reason: collision with root package name */
    private n1.a f30868i;

    /* renamed from: j, reason: collision with root package name */
    private final com.airbnb.lottie.o f30869j;

    /* renamed from: k, reason: collision with root package name */
    private n1.a f30870k;

    /* renamed from: l, reason: collision with root package name */
    float f30871l;

    /* renamed from: m, reason: collision with root package name */
    private n1.c f30872m;

    public g(com.airbnb.lottie.o oVar, s1.b bVar, r1.o oVar2) {
        Path path = new Path();
        this.f30860a = path;
        this.f30861b = new l1.a(1);
        this.f30865f = new ArrayList();
        this.f30862c = bVar;
        this.f30863d = oVar2.d();
        this.f30864e = oVar2.f();
        this.f30869j = oVar;
        if (bVar.v() != null) {
            n1.a a10 = bVar.v().a().a();
            this.f30870k = a10;
            a10.a(this);
            bVar.i(this.f30870k);
        }
        if (bVar.x() != null) {
            this.f30872m = new n1.c(this, bVar, bVar.x());
        }
        if (oVar2.b() == null || oVar2.e() == null) {
            this.f30866g = null;
            this.f30867h = null;
            return;
        }
        path.setFillType(oVar2.c());
        n1.a a11 = oVar2.b().a();
        this.f30866g = a11;
        a11.a(this);
        bVar.i(a11);
        n1.a a12 = oVar2.e().a();
        this.f30867h = a12;
        a12.a(this);
        bVar.i(a12);
    }

    @Override // n1.a.b
    public void a() {
        this.f30869j.invalidateSelf();
    }

    @Override // m1.c
    public void b(List list, List list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            c cVar = (c) list2.get(i10);
            if (cVar instanceof m) {
                this.f30865f.add((m) cVar);
            }
        }
    }

    @Override // m1.e
    public void c(RectF rectF, Matrix matrix, boolean z10) {
        this.f30860a.reset();
        for (int i10 = 0; i10 < this.f30865f.size(); i10++) {
            this.f30860a.addPath(((m) this.f30865f.get(i10)).getPath(), matrix);
        }
        this.f30860a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // p1.f
    public void e(p1.e eVar, int i10, List list, p1.e eVar2) {
        w1.k.k(eVar, i10, list, eVar2, this);
    }

    @Override // m1.e
    public void f(Canvas canvas, Matrix matrix, int i10) {
        if (this.f30864e) {
            return;
        }
        k1.e.b("FillContent#draw");
        this.f30861b.setColor((w1.k.c((int) ((((i10 / 255.0f) * ((Integer) this.f30867h.h()).intValue()) / 100.0f) * 255.0f), 0, j3.f23711c) << 24) | (((n1.b) this.f30866g).p() & 16777215));
        n1.a aVar = this.f30868i;
        if (aVar != null) {
            this.f30861b.setColorFilter((ColorFilter) aVar.h());
        }
        n1.a aVar2 = this.f30870k;
        if (aVar2 != null) {
            float floatValue = ((Float) aVar2.h()).floatValue();
            if (floatValue == 0.0f) {
                this.f30861b.setMaskFilter(null);
            } else if (floatValue != this.f30871l) {
                this.f30861b.setMaskFilter(this.f30862c.w(floatValue));
            }
            this.f30871l = floatValue;
        }
        n1.c cVar = this.f30872m;
        if (cVar != null) {
            cVar.b(this.f30861b);
        }
        this.f30860a.reset();
        for (int i11 = 0; i11 < this.f30865f.size(); i11++) {
            this.f30860a.addPath(((m) this.f30865f.get(i11)).getPath(), matrix);
        }
        canvas.drawPath(this.f30860a, this.f30861b);
        k1.e.c("FillContent#draw");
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
        if (obj == x.f30005a) {
            aVar = this.f30866g;
        } else {
            if (obj != x.f30008d) {
                if (obj == x.K) {
                    n1.a aVar3 = this.f30868i;
                    if (aVar3 != null) {
                        this.f30862c.G(aVar3);
                    }
                    if (cVar == null) {
                        this.f30868i = null;
                        return;
                    }
                    n1.q qVar = new n1.q(cVar);
                    this.f30868i = qVar;
                    qVar.a(this);
                    bVar = this.f30862c;
                    aVar2 = this.f30868i;
                } else {
                    if (obj != x.f30014j) {
                        if (obj == x.f30009e && (cVar6 = this.f30872m) != null) {
                            cVar6.c(cVar);
                            return;
                        }
                        if (obj == x.G && (cVar5 = this.f30872m) != null) {
                            cVar5.f(cVar);
                            return;
                        }
                        if (obj == x.H && (cVar4 = this.f30872m) != null) {
                            cVar4.d(cVar);
                            return;
                        }
                        if (obj == x.I && (cVar3 = this.f30872m) != null) {
                            cVar3.e(cVar);
                            return;
                        } else {
                            if (obj != x.J || (cVar2 = this.f30872m) == null) {
                                return;
                            }
                            cVar2.g(cVar);
                            return;
                        }
                    }
                    aVar = this.f30870k;
                    if (aVar == null) {
                        n1.q qVar2 = new n1.q(cVar);
                        this.f30870k = qVar2;
                        qVar2.a(this);
                        bVar = this.f30862c;
                        aVar2 = this.f30870k;
                    }
                }
                bVar.i(aVar2);
                return;
            }
            aVar = this.f30867h;
        }
        aVar.n(cVar);
    }

    @Override // m1.c
    public String getName() {
        return this.f30863d;
    }
}
