package be;

/* loaded from: classes3.dex */
class y2 {

    /* renamed from: a, reason: collision with root package name */
    private final ge.a f5666a = new ge.b();

    /* renamed from: b, reason: collision with root package name */
    private final l3 f5667b;

    public y2(l3 l3Var) {
        this.f5667b = l3Var;
    }

    public x2 a(Class cls) {
        x2 d2Var;
        x2 x2Var = (x2) this.f5666a.a(cls);
        if (x2Var == null) {
            d0 c10 = this.f5667b.c(cls);
            if (this.f5667b.q(cls)) {
                d2Var = new q2(c10);
            } else {
                d2Var = new d2(c10, this.f5667b);
                if (d2Var.g() && !this.f5667b.p(cls)) {
                    d2Var = new c0(c10, this.f5667b);
                }
            }
            x2Var = d2Var;
            this.f5666a.b(cls, x2Var);
        }
        return x2Var;
    }
}
