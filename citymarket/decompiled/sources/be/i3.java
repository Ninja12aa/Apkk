package be;

/* loaded from: classes3.dex */
class i3 implements w {

    /* renamed from: a, reason: collision with root package name */
    private n3 f5480a;

    /* renamed from: b, reason: collision with root package name */
    private de.d f5481b;

    /* renamed from: c, reason: collision with root package name */
    private l3 f5482c;

    /* renamed from: d, reason: collision with root package name */
    private b3 f5483d;

    /* renamed from: e, reason: collision with root package name */
    private ce.b f5484e;

    public i3(de.d dVar, l3 l3Var, b3 b3Var) {
        o3 o3Var = new o3(this, l3Var);
        this.f5484e = o3Var;
        this.f5480a = new n3(o3Var);
        this.f5481b = dVar;
        this.f5482c = l3Var;
        this.f5483d = b3Var;
    }

    private x2 m(Class cls) {
        return this.f5482c.m(cls);
    }

    @Override // be.w
    public String a(String str) {
        return this.f5480a.d(str);
    }

    @Override // be.w
    public boolean b() {
        return this.f5483d.b();
    }

    @Override // be.w
    public l3 c() {
        return this.f5482c;
    }

    @Override // be.w
    public z2 d(Class cls) {
        x2 m10 = m(cls);
        if (m10 != null) {
            return new k(m10, this);
        }
        throw new l2("Invalid schema class %s", cls);
    }

    @Override // be.w
    public String e(Class cls) {
        return this.f5482c.k(cls);
    }

    @Override // be.w
    public b3 f() {
        return this.f5483d;
    }

    @Override // be.w
    public ee.e0 g() {
        return this.f5482c.n();
    }

    @Override // be.w
    public d1 getInstance(Class cls) {
        return this.f5482c.g(cls);
    }

    @Override // be.w
    public de.g h(de.f fVar, ee.m mVar) {
        ee.u e10 = mVar.e();
        if (e10 != null) {
            return this.f5481b.a(fVar, e10, this.f5483d);
        }
        throw new l2("No attributes for %s", mVar);
    }

    @Override // be.w
    public Object i(Object obj) {
        return this.f5483d.get(obj);
    }

    @Override // be.w
    public ae.r j(Class cls) {
        return m(cls).n();
    }

    @Override // be.w
    public boolean k(Class cls) {
        return this.f5482c.q(cls);
    }

    @Override // be.w
    public Class l(de.f fVar, Object obj) {
        return obj != null ? obj.getClass() : fVar.getType();
    }
}
