package be;

/* loaded from: classes3.dex */
class u3 {

    /* renamed from: a, reason: collision with root package name */
    private final w f5634a;

    /* renamed from: b, reason: collision with root package name */
    private final ee.e0 f5635b;

    public u3(w wVar) {
        this.f5635b = wVar.g();
        this.f5634a = wVar;
    }

    private q a(Class cls) {
        de.f c10 = c(cls);
        if (cls != null) {
            return new q(this.f5634a, c10);
        }
        throw new w2("Can not instantiate null class", new Object[0]);
    }

    private de.f c(Class cls) {
        return new l(cls);
    }

    private Object e(ee.m mVar, Class cls, Object obj) {
        if (b(cls) != null) {
            return obj;
        }
        throw new w2("Root annotation required for %s", cls);
    }

    protected String b(Class cls) {
        return this.f5635b.k(this.f5634a.e(cls));
    }

    public Object d(ee.m mVar, Class cls) {
        Object b10 = a(cls).b(mVar);
        if (b10 != null) {
            return e(mVar, b10.getClass(), b10);
        }
        return null;
    }
}
