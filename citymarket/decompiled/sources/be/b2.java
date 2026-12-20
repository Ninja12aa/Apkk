package be;

/* loaded from: classes3.dex */
class b2 extends p2 {
    public b2(w wVar, de.f fVar, Class cls) {
        super(wVar, fVar, cls);
    }

    @Override // be.p2
    public d1 f(ee.m mVar) {
        de.g b10 = b(mVar);
        Class c10 = c();
        if (b10 != null) {
            return new c2(this.f5655a, b10);
        }
        if (x0.e(c10)) {
            return this.f5655a.getInstance(c10);
        }
        throw new f1("Cannot instantiate %s for %s", c10, this.f5658d);
    }
}
