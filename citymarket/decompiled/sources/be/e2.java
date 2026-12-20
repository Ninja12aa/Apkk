package be;

/* loaded from: classes3.dex */
class e2 implements de.g {

    /* renamed from: a, reason: collision with root package name */
    private final de.g f5395a;

    /* renamed from: b, reason: collision with root package name */
    private final Class f5396b;

    public e2(de.g gVar, Class cls) {
        this.f5395a = gVar;
        this.f5396b = cls;
    }

    @Override // de.g
    public boolean a() {
        return this.f5395a.a();
    }

    @Override // de.g
    public Class getType() {
        return this.f5396b;
    }

    @Override // de.g
    public Object getValue() {
        return this.f5395a.getValue();
    }

    @Override // de.g
    public void setValue(Object obj) {
        this.f5395a.setValue(obj);
    }
}
