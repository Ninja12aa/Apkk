package be;

import java.lang.annotation.Annotation;

/* loaded from: classes3.dex */
class z3 implements i1 {

    /* renamed from: a, reason: collision with root package name */
    private final Object f5675a;

    /* renamed from: b, reason: collision with root package name */
    private final i1 f5676b;

    private static class a implements s2 {

        /* renamed from: a, reason: collision with root package name */
        private final x f5677a;

        /* renamed from: b, reason: collision with root package name */
        private final Object f5678b;

        /* renamed from: c, reason: collision with root package name */
        private final i1 f5679c;

        public a(x xVar, i1 i1Var, Object obj) {
            this.f5677a = xVar;
            this.f5678b = obj;
            this.f5679c = i1Var;
        }

        @Override // be.s2, be.x
        public Object a(ee.m mVar, Object obj) {
            ee.x position = mVar.getPosition();
            String name = mVar.getName();
            x xVar = this.f5677a;
            if (xVar instanceof s2) {
                return ((s2) xVar).a(mVar, obj);
            }
            throw new l2("Element '%s' is already used with %s at %s", name, this.f5679c, position);
        }

        @Override // be.x
        public Object b(ee.m mVar) {
            return a(mVar, this.f5678b);
        }
    }

    public z3(i1 i1Var, Object obj) {
        this.f5676b = i1Var;
        this.f5675a = obj;
    }

    @Override // be.i1
    public Annotation a() {
        return this.f5676b.a();
    }

    public Object b() {
        return this.f5675a;
    }

    @Override // be.i1
    public v0 c() {
        return this.f5676b.c();
    }

    @Override // be.i1
    public boolean d() {
        return this.f5676b.d();
    }

    @Override // be.i1
    public boolean e() {
        return this.f5676b.e();
    }

    @Override // be.i1
    public String getEntry() {
        return this.f5676b.getEntry();
    }

    @Override // be.i1
    public Object getKey() {
        return this.f5676b.getKey();
    }

    @Override // be.i1
    public String getName() {
        return this.f5676b.getName();
    }

    @Override // be.i1
    public String getPath() {
        return this.f5676b.getPath();
    }

    @Override // be.i1
    public Class getType() {
        return this.f5676b.getType();
    }

    @Override // be.i1
    public String h() {
        return this.f5676b.h();
    }

    @Override // be.i1
    public boolean i() {
        return this.f5676b.i();
    }

    @Override // be.i1
    public boolean isInline() {
        return this.f5676b.isInline();
    }

    @Override // be.i1
    public boolean j() {
        return this.f5676b.j();
    }

    @Override // be.i1
    public de.f k() {
        return this.f5676b.k();
    }

    @Override // be.i1
    public a0 l() {
        return this.f5676b.l();
    }

    @Override // be.i1
    public String[] m() {
        return this.f5676b.m();
    }

    @Override // be.i1
    public t n() {
        return this.f5676b.n();
    }

    @Override // be.i1
    public String[] o() {
        return this.f5676b.o();
    }

    @Override // be.i1
    public Object p(w wVar) {
        return this.f5676b.p(wVar);
    }

    @Override // be.i1
    public x q(w wVar) {
        x q10 = this.f5676b.q(wVar);
        return q10 instanceof a ? q10 : new a(q10, this.f5676b, this.f5675a);
    }

    @Override // be.i1
    public boolean r() {
        return this.f5676b.r();
    }

    @Override // be.i1
    public boolean s() {
        return this.f5676b.s();
    }

    @Override // be.i1
    public boolean t() {
        return this.f5676b.t();
    }

    public String toString() {
        return this.f5676b.toString();
    }
}
