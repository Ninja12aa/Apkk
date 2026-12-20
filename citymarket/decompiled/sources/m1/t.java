package m1;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import k1.x;

/* loaded from: classes.dex */
public class t extends a {

    /* renamed from: r, reason: collision with root package name */
    private final s1.b f30958r;

    /* renamed from: s, reason: collision with root package name */
    private final String f30959s;

    /* renamed from: t, reason: collision with root package name */
    private final boolean f30960t;

    /* renamed from: u, reason: collision with root package name */
    private final n1.a f30961u;

    /* renamed from: v, reason: collision with root package name */
    private n1.a f30962v;

    public t(com.airbnb.lottie.o oVar, s1.b bVar, r1.r rVar) {
        super(oVar, bVar, rVar.b().b(), rVar.e().b(), rVar.g(), rVar.i(), rVar.j(), rVar.f(), rVar.d());
        this.f30958r = bVar;
        this.f30959s = rVar.h();
        this.f30960t = rVar.k();
        n1.a a10 = rVar.c().a();
        this.f30961u = a10;
        a10.a(this);
        bVar.i(a10);
    }

    @Override // m1.a, m1.e
    public void f(Canvas canvas, Matrix matrix, int i10) {
        if (this.f30960t) {
            return;
        }
        this.f30829i.setColor(((n1.b) this.f30961u).p());
        n1.a aVar = this.f30962v;
        if (aVar != null) {
            this.f30829i.setColorFilter((ColorFilter) aVar.h());
        }
        super.f(canvas, matrix, i10);
    }

    @Override // m1.a, p1.f
    public void g(Object obj, x1.c cVar) {
        super.g(obj, cVar);
        if (obj == x.f30006b) {
            this.f30961u.n(cVar);
            return;
        }
        if (obj == x.K) {
            n1.a aVar = this.f30962v;
            if (aVar != null) {
                this.f30958r.G(aVar);
            }
            if (cVar == null) {
                this.f30962v = null;
                return;
            }
            n1.q qVar = new n1.q(cVar);
            this.f30962v = qVar;
            qVar.a(this);
            this.f30958r.i(this.f30961u);
        }
    }

    @Override // m1.c
    public String getName() {
        return this.f30959s;
    }
}
