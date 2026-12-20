package be;

/* loaded from: classes3.dex */
class j3 {

    /* renamed from: a, reason: collision with root package name */
    private final g1 f5523a;

    /* renamed from: b, reason: collision with root package name */
    private final i1 f5524b;

    /* renamed from: c, reason: collision with root package name */
    private final i1 f5525c;

    /* renamed from: d, reason: collision with root package name */
    private final v1 f5526d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f5527e;

    public j3(g1 g1Var, v1 v1Var, i1 i1Var, i1 i1Var2, boolean z10) {
        this.f5527e = z10;
        this.f5523a = g1Var;
        this.f5524b = i1Var;
        this.f5526d = v1Var;
        this.f5525c = i1Var2;
    }

    public g1 a() {
        return this.f5523a;
    }

    public ae.r b() {
        i1 i1Var = this.f5524b;
        if (i1Var != null) {
            return (ae.r) i1Var.n().getAnnotation(ae.r.class);
        }
        return null;
    }

    public a3 c() {
        return new z1(this.f5526d);
    }

    public i1 d() {
        return this.f5525c;
    }

    public i1 e() {
        return this.f5524b;
    }

    public boolean f() {
        return this.f5527e;
    }
}
