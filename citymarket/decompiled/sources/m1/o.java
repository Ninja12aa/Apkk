package m1;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.List;
import k1.x;
import n1.a;
import r1.s;

/* loaded from: classes.dex */
public class o implements a.b, k, m {

    /* renamed from: c, reason: collision with root package name */
    private final String f30928c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f30929d;

    /* renamed from: e, reason: collision with root package name */
    private final com.airbnb.lottie.o f30930e;

    /* renamed from: f, reason: collision with root package name */
    private final n1.a f30931f;

    /* renamed from: g, reason: collision with root package name */
    private final n1.a f30932g;

    /* renamed from: h, reason: collision with root package name */
    private final n1.a f30933h;

    /* renamed from: k, reason: collision with root package name */
    private boolean f30936k;

    /* renamed from: a, reason: collision with root package name */
    private final Path f30926a = new Path();

    /* renamed from: b, reason: collision with root package name */
    private final RectF f30927b = new RectF();

    /* renamed from: i, reason: collision with root package name */
    private final b f30934i = new b();

    /* renamed from: j, reason: collision with root package name */
    private n1.a f30935j = null;

    public o(com.airbnb.lottie.o oVar, s1.b bVar, r1.k kVar) {
        this.f30928c = kVar.c();
        this.f30929d = kVar.f();
        this.f30930e = oVar;
        n1.a a10 = kVar.d().a();
        this.f30931f = a10;
        n1.a a11 = kVar.e().a();
        this.f30932g = a11;
        n1.a a12 = kVar.b().a();
        this.f30933h = a12;
        bVar.i(a10);
        bVar.i(a11);
        bVar.i(a12);
        a10.a(this);
        a11.a(this);
        a12.a(this);
    }

    private void d() {
        this.f30936k = false;
        this.f30930e.invalidateSelf();
    }

    @Override // n1.a.b
    public void a() {
        d();
    }

    @Override // m1.c
    public void b(List list, List list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVar = (c) list.get(i10);
            if (cVar instanceof u) {
                u uVar = (u) cVar;
                if (uVar.j() == s.a.SIMULTANEOUSLY) {
                    this.f30934i.a(uVar);
                    uVar.d(this);
                }
            }
            if (cVar instanceof q) {
                this.f30935j = ((q) cVar).g();
            }
        }
    }

    @Override // p1.f
    public void e(p1.e eVar, int i10, List list, p1.e eVar2) {
        w1.k.k(eVar, i10, list, eVar2, this);
    }

    @Override // p1.f
    public void g(Object obj, x1.c cVar) {
        n1.a aVar;
        if (obj == x.f30016l) {
            aVar = this.f30932g;
        } else if (obj == x.f30018n) {
            aVar = this.f30931f;
        } else if (obj != x.f30017m) {
            return;
        } else {
            aVar = this.f30933h;
        }
        aVar.n(cVar);
    }

    @Override // m1.c
    public String getName() {
        return this.f30928c;
    }

    @Override // m1.m
    public Path getPath() {
        n1.a aVar;
        if (this.f30936k) {
            return this.f30926a;
        }
        this.f30926a.reset();
        if (!this.f30929d) {
            PointF pointF = (PointF) this.f30932g.h();
            float f10 = pointF.x / 2.0f;
            float f11 = pointF.y / 2.0f;
            n1.a aVar2 = this.f30933h;
            float p10 = aVar2 == null ? 0.0f : ((n1.d) aVar2).p();
            if (p10 == 0.0f && (aVar = this.f30935j) != null) {
                p10 = Math.min(((Float) aVar.h()).floatValue(), Math.min(f10, f11));
            }
            float min = Math.min(f10, f11);
            if (p10 > min) {
                p10 = min;
            }
            PointF pointF2 = (PointF) this.f30931f.h();
            this.f30926a.moveTo(pointF2.x + f10, (pointF2.y - f11) + p10);
            this.f30926a.lineTo(pointF2.x + f10, (pointF2.y + f11) - p10);
            if (p10 > 0.0f) {
                RectF rectF = this.f30927b;
                float f12 = pointF2.x;
                float f13 = p10 * 2.0f;
                float f14 = pointF2.y;
                rectF.set((f12 + f10) - f13, (f14 + f11) - f13, f12 + f10, f14 + f11);
                this.f30926a.arcTo(this.f30927b, 0.0f, 90.0f, false);
            }
            this.f30926a.lineTo((pointF2.x - f10) + p10, pointF2.y + f11);
            if (p10 > 0.0f) {
                RectF rectF2 = this.f30927b;
                float f15 = pointF2.x;
                float f16 = pointF2.y;
                float f17 = p10 * 2.0f;
                rectF2.set(f15 - f10, (f16 + f11) - f17, (f15 - f10) + f17, f16 + f11);
                this.f30926a.arcTo(this.f30927b, 90.0f, 90.0f, false);
            }
            this.f30926a.lineTo(pointF2.x - f10, (pointF2.y - f11) + p10);
            if (p10 > 0.0f) {
                RectF rectF3 = this.f30927b;
                float f18 = pointF2.x;
                float f19 = pointF2.y;
                float f20 = p10 * 2.0f;
                rectF3.set(f18 - f10, f19 - f11, (f18 - f10) + f20, (f19 - f11) + f20);
                this.f30926a.arcTo(this.f30927b, 180.0f, 90.0f, false);
            }
            this.f30926a.lineTo((pointF2.x + f10) - p10, pointF2.y - f11);
            if (p10 > 0.0f) {
                RectF rectF4 = this.f30927b;
                float f21 = pointF2.x;
                float f22 = p10 * 2.0f;
                float f23 = pointF2.y;
                rectF4.set((f21 + f10) - f22, f23 - f11, f21 + f10, (f23 - f11) + f22);
                this.f30926a.arcTo(this.f30927b, 270.0f, 90.0f, false);
            }
            this.f30926a.close();
            this.f30934i.b(this.f30926a);
        }
        this.f30936k = true;
        return this.f30926a;
    }
}
