package m1;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;
import k1.x;
import n1.a;
import r1.s;

/* loaded from: classes.dex */
public class f implements m, a.b, k {

    /* renamed from: b, reason: collision with root package name */
    private final String f30853b;

    /* renamed from: c, reason: collision with root package name */
    private final com.airbnb.lottie.o f30854c;

    /* renamed from: d, reason: collision with root package name */
    private final n1.a f30855d;

    /* renamed from: e, reason: collision with root package name */
    private final n1.a f30856e;

    /* renamed from: f, reason: collision with root package name */
    private final r1.b f30857f;

    /* renamed from: h, reason: collision with root package name */
    private boolean f30859h;

    /* renamed from: a, reason: collision with root package name */
    private final Path f30852a = new Path();

    /* renamed from: g, reason: collision with root package name */
    private final b f30858g = new b();

    public f(com.airbnb.lottie.o oVar, s1.b bVar, r1.b bVar2) {
        this.f30853b = bVar2.b();
        this.f30854c = oVar;
        n1.a a10 = bVar2.d().a();
        this.f30855d = a10;
        n1.a a11 = bVar2.c().a();
        this.f30856e = a11;
        this.f30857f = bVar2;
        bVar.i(a10);
        bVar.i(a11);
        a10.a(this);
        a11.a(this);
    }

    private void d() {
        this.f30859h = false;
        this.f30854c.invalidateSelf();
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
                    this.f30858g.a(uVar);
                    uVar.d(this);
                }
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
        if (obj == x.f30015k) {
            aVar = this.f30855d;
        } else if (obj != x.f30018n) {
            return;
        } else {
            aVar = this.f30856e;
        }
        aVar.n(cVar);
    }

    @Override // m1.c
    public String getName() {
        return this.f30853b;
    }

    @Override // m1.m
    public Path getPath() {
        if (this.f30859h) {
            return this.f30852a;
        }
        this.f30852a.reset();
        if (!this.f30857f.e()) {
            PointF pointF = (PointF) this.f30855d.h();
            float f10 = pointF.x / 2.0f;
            float f11 = pointF.y / 2.0f;
            float f12 = f10 * 0.55228f;
            float f13 = 0.55228f * f11;
            this.f30852a.reset();
            if (this.f30857f.f()) {
                float f14 = -f11;
                this.f30852a.moveTo(0.0f, f14);
                float f15 = 0.0f - f12;
                float f16 = -f10;
                float f17 = 0.0f - f13;
                this.f30852a.cubicTo(f15, f14, f16, f17, f16, 0.0f);
                float f18 = f13 + 0.0f;
                this.f30852a.cubicTo(f16, f18, f15, f11, 0.0f, f11);
                float f19 = f12 + 0.0f;
                this.f30852a.cubicTo(f19, f11, f10, f18, f10, 0.0f);
                this.f30852a.cubicTo(f10, f17, f19, f14, 0.0f, f14);
            } else {
                float f20 = -f11;
                this.f30852a.moveTo(0.0f, f20);
                float f21 = f12 + 0.0f;
                float f22 = 0.0f - f13;
                this.f30852a.cubicTo(f21, f20, f10, f22, f10, 0.0f);
                float f23 = f13 + 0.0f;
                this.f30852a.cubicTo(f10, f23, f21, f11, 0.0f, f11);
                float f24 = 0.0f - f12;
                float f25 = -f10;
                this.f30852a.cubicTo(f24, f11, f25, f23, f25, 0.0f);
                this.f30852a.cubicTo(f25, f22, f24, f20, 0.0f, f20);
            }
            PointF pointF2 = (PointF) this.f30856e.h();
            this.f30852a.offset(pointF2.x, pointF2.y);
            this.f30852a.close();
            this.f30858g.b(this.f30852a);
        }
        this.f30859h = true;
        return this.f30852a;
    }
}
