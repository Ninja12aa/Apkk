package be;

/* loaded from: classes3.dex */
class k implements z2 {

    /* renamed from: a, reason: collision with root package name */
    private final g1 f5528a;

    /* renamed from: b, reason: collision with root package name */
    private final a0 f5529b;

    /* renamed from: c, reason: collision with root package name */
    private final a3 f5530c;

    /* renamed from: d, reason: collision with root package name */
    private final ae.r f5531d;

    /* renamed from: e, reason: collision with root package name */
    private final h f5532e;

    /* renamed from: f, reason: collision with root package name */
    private final i1 f5533f;

    /* renamed from: g, reason: collision with root package name */
    private final i1 f5534g;

    /* renamed from: h, reason: collision with root package name */
    private final Class f5535h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f5536i;

    public k(x2 x2Var, w wVar) {
        this.f5532e = x2Var.m(wVar);
        this.f5528a = x2Var.h();
        this.f5531d = x2Var.n();
        this.f5529b = x2Var.l();
        this.f5536i = x2Var.g();
        this.f5533f = x2Var.e();
        this.f5530c = x2Var.i();
        this.f5534g = x2Var.f();
        this.f5535h = x2Var.getType();
    }

    @Override // be.z2
    public h a() {
        return this.f5532e;
    }

    @Override // be.z2
    public i1 e() {
        return this.f5533f;
    }

    @Override // be.z2
    public g1 h() {
        return this.f5528a;
    }

    @Override // be.z2
    public a3 i() {
        return this.f5530c;
    }

    public String toString() {
        return String.format("schema for %s", this.f5535h);
    }
}
