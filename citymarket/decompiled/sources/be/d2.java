package be;

import java.lang.annotation.Annotation;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
class d2 implements x2 {

    /* renamed from: a, reason: collision with root package name */
    private k3 f5375a;

    /* renamed from: b, reason: collision with root package name */
    private j f5376b;

    /* renamed from: c, reason: collision with root package name */
    private j3 f5377c;

    /* renamed from: d, reason: collision with root package name */
    private l3 f5378d;

    /* renamed from: e, reason: collision with root package name */
    private d0 f5379e;

    public d2(d0 d0Var, l3 l3Var) {
        this.f5376b = new j(d0Var, l3Var);
        this.f5375a = new k3(this, d0Var, l3Var);
        this.f5378d = l3Var;
        this.f5379e = d0Var;
        w(d0Var);
    }

    private void d(d0 d0Var) {
        Class type = d0Var.getType();
        if (this.f5377c == null) {
            this.f5377c = this.f5375a.b(type);
        }
        this.f5375a = null;
    }

    private void t(d0 d0Var) {
        Iterator<E> it = this.f5378d.e(d0Var.getType(), d0Var.h()).iterator();
        while (it.hasNext()) {
            t tVar = (t) it.next();
            Annotation a10 = tVar.a();
            if (a10 != null) {
                this.f5375a.j(tVar, a10);
            }
        }
    }

    private void u(d0 d0Var) {
        Iterator<E> it = this.f5378d.j(d0Var.getType(), d0Var.h()).iterator();
        while (it.hasNext()) {
            t tVar = (t) it.next();
            Annotation a10 = tVar.a();
            if (a10 != null) {
                this.f5375a.j(tVar, a10);
            }
        }
    }

    private void v(d0 d0Var) {
        this.f5375a.a(d0Var.getType());
    }

    private void w(d0 d0Var) {
        v(d0Var);
        t(d0Var);
        u(d0Var);
        x(d0Var);
        d(d0Var);
    }

    private void x(d0 d0Var) {
        Class type = d0Var.getType();
        this.f5375a.c(type);
        this.f5375a.o(type);
    }

    @Override // be.x2
    public e3 a() {
        return this.f5376b.o();
    }

    @Override // be.x2, be.n2
    public boolean b() {
        return this.f5379e.b();
    }

    @Override // be.x2
    public h2 c() {
        return this.f5376b.j();
    }

    @Override // be.x2
    public i1 e() {
        return this.f5377c.e();
    }

    @Override // be.x2
    public i1 f() {
        return this.f5377c.d();
    }

    @Override // be.x2
    public boolean g() {
        return this.f5377c.f();
    }

    @Override // be.x2
    public String getName() {
        return this.f5379e.getName();
    }

    @Override // be.x2
    public ae.m getOrder() {
        return this.f5376b.i();
    }

    @Override // be.x2
    public Class getType() {
        return this.f5379e.getType();
    }

    @Override // be.x2
    public g1 h() {
        return this.f5377c.a();
    }

    @Override // be.x2
    public a3 i() {
        return this.f5377c.c();
    }

    @Override // be.x2
    public boolean isEmpty() {
        return this.f5376b.n() == null;
    }

    @Override // be.x2
    public b1 j() {
        return this.f5376b.m();
    }

    @Override // be.x2
    public b1 k() {
        return this.f5376b.l();
    }

    @Override // be.x2
    public a0 l() {
        return this.f5376b.g();
    }

    @Override // be.x2
    public h m(w wVar) {
        return new h(this, wVar);
    }

    @Override // be.x2
    public ae.r n() {
        return this.f5377c.b();
    }

    @Override // be.x2
    public b1 o() {
        return this.f5376b.k();
    }

    @Override // be.x2
    public b1 p() {
        return this.f5376b.q();
    }

    @Override // be.x2
    public List q() {
        return this.f5376b.p();
    }

    @Override // be.x2
    public b1 r() {
        return this.f5376b.f();
    }

    @Override // be.x2
    public b1 s() {
        return this.f5376b.e();
    }
}
