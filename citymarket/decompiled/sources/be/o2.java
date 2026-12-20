package be;

/* loaded from: classes3.dex */
class o2 implements x {

    /* renamed from: a, reason: collision with root package name */
    private final p2 f5593a;

    /* renamed from: b, reason: collision with root package name */
    private final w f5594b;

    /* renamed from: c, reason: collision with root package name */
    private final String f5595c;

    /* renamed from: d, reason: collision with root package name */
    private final Class f5596d;

    /* renamed from: e, reason: collision with root package name */
    private final de.f f5597e;

    public o2(w wVar, de.f fVar) {
        this(wVar, fVar, null);
    }

    private Object d(ee.m mVar) {
        d1 f10 = this.f5593a.f(mVar);
        return !f10.a() ? e(mVar, f10) : f10.getInstance();
    }

    private Object e(ee.m mVar, d1 d1Var) {
        Object c10 = c(mVar, this.f5596d);
        if (d1Var != null) {
            d1Var.b(c10);
        }
        return c10;
    }

    private Object f(String str, Class cls) {
        String a10 = this.f5594b.a(str);
        if (a10 != null) {
            return this.f5593a.g(a10, cls);
        }
        return null;
    }

    @Override // be.x
    public Object a(ee.m mVar, Object obj) {
        if (obj == null) {
            return b(mVar);
        }
        throw new l2("Can not read existing %s for %s", this.f5596d, this.f5597e);
    }

    @Override // be.x
    public Object b(ee.m mVar) {
        return mVar.a() ? d(mVar) : c(mVar, this.f5596d);
    }

    public Object c(ee.m mVar, Class cls) {
        String value = mVar.getValue();
        if (value == null) {
            return null;
        }
        String str = this.f5595c;
        return (str == null || !value.equals(str)) ? f(value, cls) : this.f5595c;
    }

    public o2(w wVar, de.f fVar, String str) {
        this.f5593a = new p2(wVar, fVar);
        this.f5596d = fVar.getType();
        this.f5594b = wVar;
        this.f5595c = str;
        this.f5597e = fVar;
    }
}
