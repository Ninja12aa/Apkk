package be;

/* loaded from: classes3.dex */
class c2 implements d1 {

    /* renamed from: a, reason: collision with root package name */
    private final w f5369a;

    /* renamed from: b, reason: collision with root package name */
    private final de.g f5370b;

    /* renamed from: c, reason: collision with root package name */
    private final Class f5371c;

    public c2(w wVar, de.g gVar) {
        this.f5371c = gVar.getType();
        this.f5369a = wVar;
        this.f5370b = gVar;
    }

    @Override // be.d1
    public boolean a() {
        return this.f5370b.a();
    }

    @Override // be.d1
    public Object b(Object obj) {
        de.g gVar = this.f5370b;
        if (gVar != null) {
            gVar.setValue(obj);
        }
        return obj;
    }

    public Object c(Class cls) {
        return this.f5369a.getInstance(cls).getInstance();
    }

    @Override // be.d1
    public Object getInstance() {
        if (this.f5370b.a()) {
            return this.f5370b.getValue();
        }
        Object c10 = c(this.f5371c);
        de.g gVar = this.f5370b;
        if (gVar != null) {
            gVar.setValue(c10);
        }
        return c10;
    }

    @Override // be.d1
    public Class getType() {
        return this.f5371c;
    }
}
