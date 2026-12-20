package ee;

/* loaded from: classes3.dex */
class l implements m {

    /* renamed from: a, reason: collision with root package name */
    private final n f27442a;

    /* renamed from: b, reason: collision with root package name */
    private final v f27443b;

    /* renamed from: c, reason: collision with root package name */
    private final m f27444c;

    /* renamed from: d, reason: collision with root package name */
    private final f f27445d;

    public l(m mVar, v vVar, f fVar) {
        this.f27442a = new n(this, fVar);
        this.f27443b = vVar;
        this.f27444c = mVar;
        this.f27445d = fVar;
    }

    @Override // ee.m
    public boolean a() {
        return true;
    }

    @Override // ee.m
    public m b(String str) {
        return this.f27442a.m(str);
    }

    @Override // ee.m
    public void c() {
        this.f27443b.h(this);
    }

    @Override // ee.m
    public u e() {
        return this.f27442a;
    }

    @Override // ee.q
    public String getName() {
        return this.f27445d.getName();
    }

    @Override // ee.m
    public m getNext() {
        return this.f27443b.c(this);
    }

    @Override // ee.m
    public x getPosition() {
        return new o(this.f27445d);
    }

    @Override // ee.q
    public String getValue() {
        return this.f27443b.g(this);
    }

    public String toString() {
        return String.format("element %s", getName());
    }
}
