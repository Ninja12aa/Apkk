package be;

/* loaded from: classes3.dex */
class e0 {

    /* renamed from: a, reason: collision with root package name */
    private final ge.a f5386a;

    /* renamed from: b, reason: collision with root package name */
    private final ge.a f5387b;

    /* renamed from: c, reason: collision with root package name */
    private final ge.a f5388c;

    /* renamed from: d, reason: collision with root package name */
    private final ae.c f5389d;

    /* renamed from: e, reason: collision with root package name */
    private final l3 f5390e;

    public e0(l3 l3Var) {
        this(l3Var, null);
    }

    private u c(Class cls, d0 d0Var) {
        a1 a1Var = new a1(d0Var, this.f5390e);
        if (d0Var != null) {
            this.f5387b.b(cls, a1Var);
        }
        return a1Var;
    }

    private u e(Class cls, d0 d0Var) {
        t1 t1Var = new t1(d0Var, this.f5390e);
        if (d0Var != null) {
            this.f5386a.b(cls, t1Var);
        }
        return t1Var;
    }

    public d0 a(Class cls) {
        d0 d0Var = (d0) this.f5388c.a(cls);
        if (d0Var != null) {
            return d0Var;
        }
        f0 f0Var = new f0(cls, this.f5389d);
        this.f5388c.b(cls, f0Var);
        return f0Var;
    }

    public u b(Class cls) {
        d0 a10;
        u uVar = (u) this.f5387b.a(cls);
        return (uVar != null || (a10 = a(cls)) == null) ? uVar : c(cls, a10);
    }

    public u d(Class cls) {
        d0 a10;
        u uVar = (u) this.f5386a.a(cls);
        return (uVar != null || (a10 = a(cls)) == null) ? uVar : e(cls, a10);
    }

    public e0(l3 l3Var, ae.c cVar) {
        this.f5386a = new ge.b();
        this.f5387b = new ge.b();
        this.f5388c = new ge.b();
        this.f5389d = cVar;
        this.f5390e = l3Var;
    }
}
