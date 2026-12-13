package Q7;

/* loaded from: classes.dex */
public final class n0 extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public final u0 f5586e;

    /* renamed from: f, reason: collision with root package name */
    public final o0 f5587f;

    /* renamed from: t, reason: collision with root package name */
    public final C0238q f5588t;

    /* renamed from: u, reason: collision with root package name */
    public final Object f5589u;

    public n0(u0 u0Var, o0 o0Var, C0238q c0238q, Object obj) {
        this.f5586e = u0Var;
        this.f5587f = o0Var;
        this.f5588t = c0238q;
        this.f5589u = obj;
    }

    @Override // Q7.InterfaceC0222e0
    public final void b(Throwable th) {
        C0238q c0238q = this.f5588t;
        u0 u0Var = this.f5586e;
        u0Var.getClass();
        C0238q F5 = u0.F(c0238q);
        o0 o0Var = this.f5587f;
        Object obj = this.f5589u;
        if (F5 != null) {
            while (E.m(F5.f5599e, false, new n0(u0Var, o0Var, F5, obj), 1) == w0.f5617a) {
                F5 = u0.F(F5);
                if (F5 == null) {
                }
            }
            return;
        }
        u0Var.g(u0Var.q(o0Var, obj));
    }
}
