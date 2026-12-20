package ee;

/* loaded from: classes3.dex */
class k implements m {

    /* renamed from: a, reason: collision with root package name */
    private m f27436a;

    /* renamed from: b, reason: collision with root package name */
    private String f27437b;

    /* renamed from: c, reason: collision with root package name */
    private String f27438c;

    /* renamed from: d, reason: collision with root package name */
    private String f27439d;

    /* renamed from: e, reason: collision with root package name */
    private String f27440e;

    /* renamed from: f, reason: collision with root package name */
    private Object f27441f;

    public k(m mVar, a aVar) {
        this.f27437b = aVar.b();
        this.f27438c = aVar.g();
        this.f27441f = aVar.a();
        this.f27440e = aVar.getValue();
        this.f27439d = aVar.getName();
        this.f27436a = mVar;
    }

    @Override // ee.m
    public boolean a() {
        return false;
    }

    @Override // ee.m
    public m b(String str) {
        return null;
    }

    @Override // ee.m
    public void c() {
    }

    @Override // ee.m
    public u e() {
        return new n(this);
    }

    @Override // ee.q
    public String getName() {
        return this.f27439d;
    }

    @Override // ee.m
    public m getNext() {
        return null;
    }

    @Override // ee.m
    public x getPosition() {
        return this.f27436a.getPosition();
    }

    @Override // ee.q
    public String getValue() {
        return this.f27440e;
    }

    public String toString() {
        return String.format("attribute %s='%s'", this.f27439d, this.f27440e);
    }
}
