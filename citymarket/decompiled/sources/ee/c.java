package ee;

/* loaded from: classes3.dex */
class c implements g {

    /* renamed from: a, reason: collision with root package name */
    private t f27423a;

    /* renamed from: b, reason: collision with root package name */
    private w f27424b;

    /* renamed from: c, reason: collision with root package name */
    private f f27425c;

    private static class b extends h {
        private b() {
        }

        @Override // ee.h, ee.f
        public boolean Q0() {
            return true;
        }
    }

    /* renamed from: ee.c$c, reason: collision with other inner class name */
    private static class C0208c extends ee.d {

        /* renamed from: a, reason: collision with root package name */
        private final he.n f27426a;

        public C0208c(he.n nVar) {
            this.f27426a = nVar;
        }

        @Override // ee.a
        public Object a() {
            return this.f27426a;
        }

        @Override // ee.a
        public String b() {
            return this.f27426a.P();
        }

        @Override // ee.a
        public boolean c() {
            String g10 = g();
            return g10 != null ? g10.startsWith("xml") : getName().startsWith("xml");
        }

        @Override // ee.a
        public String g() {
            return this.f27426a.g();
        }

        @Override // ee.a
        public String getName() {
            return this.f27426a.T();
        }

        @Override // ee.a
        public String getValue() {
            return this.f27426a.D();
        }
    }

    private static class d extends ee.e {

        /* renamed from: a, reason: collision with root package name */
        private final he.j f27427a;

        public d(he.n nVar) {
            this.f27427a = (he.j) nVar;
        }

        @Override // ee.f
        public String getName() {
            return this.f27427a.T();
        }

        public he.m l() {
            return this.f27427a.e();
        }
    }

    private static class e extends h {

        /* renamed from: a, reason: collision with root package name */
        private final he.n f27428a;

        public e(he.n nVar) {
            this.f27428a = nVar;
        }

        @Override // ee.h, ee.f
        public String getValue() {
            return this.f27428a.D();
        }

        @Override // ee.h, ee.f
        public boolean j() {
            return true;
        }
    }

    public c(he.g gVar) {
        this.f27423a = new t(gVar);
        w wVar = new w();
        this.f27424b = wVar;
        wVar.l(gVar);
    }

    private C0208c a(he.n nVar) {
        return new C0208c(nVar);
    }

    private d b(d dVar) {
        he.m l10 = dVar.l();
        int length = l10.getLength();
        for (int i10 = 0; i10 < length; i10++) {
            C0208c a10 = a(l10.d(i10));
            if (!a10.c()) {
                dVar.add(a10);
            }
        }
        return dVar;
    }

    private f c(he.n nVar) {
        if (nVar.t0() != 1) {
            return h(nVar);
        }
        this.f27424b.l(nVar);
        return g(nVar);
    }

    private b d() {
        return new b();
    }

    private f e() {
        he.n nVar = (he.n) this.f27423a.peek();
        return nVar == null ? d() : f(nVar);
    }

    private f f(he.n nVar) {
        he.n z10 = nVar.z();
        he.n nVar2 = (he.n) this.f27424b.m();
        if (z10 == nVar2) {
            this.f27423a.poll();
            return c(nVar);
        }
        if (nVar2 != null) {
            this.f27424b.pop();
        }
        return d();
    }

    private d g(he.n nVar) {
        d dVar = new d(nVar);
        return dVar.isEmpty() ? b(dVar) : dVar;
    }

    private e h(he.n nVar) {
        return new e(nVar);
    }

    @Override // ee.g
    public f next() {
        f fVar = this.f27425c;
        if (fVar == null) {
            return e();
        }
        this.f27425c = null;
        return fVar;
    }

    @Override // ee.g
    public f peek() {
        if (this.f27425c == null) {
            this.f27425c = next();
        }
        return this.f27425c;
    }
}
