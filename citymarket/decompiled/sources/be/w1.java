package be;

/* loaded from: classes3.dex */
class w1 {

    /* renamed from: a, reason: collision with root package name */
    private final w0 f5652a;

    /* renamed from: b, reason: collision with root package name */
    private final ee.i f5653b;

    /* renamed from: c, reason: collision with root package name */
    private final d0 f5654c;

    public w1(w0 w0Var, d0 d0Var, l3 l3Var) {
        this.f5653b = l3Var.f();
        this.f5652a = w0Var;
        this.f5654c = d0Var;
    }

    private void b(v1 v1Var, ae.m mVar) {
        for (String str : mVar.attributes()) {
            v0 a10 = this.f5652a.a(str);
            if (!a10.i() && a10.y0()) {
                throw new i2("Ordered attribute '%s' references an element in %s", a10, this.f5654c);
            }
            if (a10.y0()) {
                e(v1Var, a10);
            } else {
                v1Var.F(this.f5653b.a().b(str));
            }
        }
    }

    private void c(v1 v1Var, ae.m mVar) {
        for (String str : mVar.elements()) {
            v0 a10 = this.f5652a.a(str);
            if (a10.i()) {
                throw new i2("Ordered element '%s' references an attribute in %s", a10, this.f5654c);
            }
            g(v1Var, a10);
        }
    }

    private void d(v1 v1Var, v0 v0Var) {
        String first = v0Var.getFirst();
        if (first != null) {
            v1Var.F(first);
        }
    }

    private void e(v1 v1Var, v0 v0Var) {
        String g10 = v0Var.g();
        String first = v0Var.getFirst();
        int h10 = v0Var.h();
        if (!v0Var.y0()) {
            d(v1Var, v0Var);
            return;
        }
        v1 p10 = v1Var.p(first, g10, h10);
        v0 a02 = v0Var.a0(1);
        if (p10 == null) {
            throw new i2("Element '%s' does not exist in %s", first, this.f5654c);
        }
        e(p10, a02);
    }

    private void f(v1 v1Var, v0 v0Var) {
        String g10 = v0Var.g();
        String first = v0Var.getFirst();
        int h10 = v0Var.h();
        if (h10 > 1 && v1Var.z0(first, h10 - 1) == null) {
            throw new i2("Ordered element '%s' in path '%s' is out of sequence for %s", first, v0Var, this.f5654c);
        }
        v1Var.p(first, g10, h10);
    }

    private void g(v1 v1Var, v0 v0Var) {
        String g10 = v0Var.g();
        String first = v0Var.getFirst();
        int h10 = v0Var.h();
        if (first != null) {
            v1 p10 = v1Var.p(first, g10, h10);
            v0 a02 = v0Var.a0(1);
            if (v0Var.y0()) {
                g(p10, a02);
            }
        }
        f(v1Var, v0Var);
    }

    public void a(v1 v1Var, ae.m mVar) {
        c(v1Var, mVar);
        b(v1Var, mVar);
    }
}
