package fc;

/* loaded from: classes3.dex */
public abstract class c extends m implements ic.g, ic.f, ic.e {

    /* renamed from: c, reason: collision with root package name */
    protected boolean f27925c;

    /* renamed from: d, reason: collision with root package name */
    protected kc.h f27926d;

    /* renamed from: e, reason: collision with root package name */
    protected kc.f f27927e;

    /* renamed from: f, reason: collision with root package name */
    protected kc.d f27928f;

    protected c(kc.m mVar) {
        super(mVar);
        mVar.i(this);
        mVar.c(this);
        mVar.d(this);
    }

    @Override // ic.g
    public void B(kc.h hVar) {
        this.f27926d = hVar;
    }

    public void C(ic.a aVar) {
    }

    @Override // ic.e
    public void E(short s10, ic.a aVar) {
    }

    public abstract void I(ic.c cVar, ic.d dVar, ic.a aVar);

    @Override // ic.e
    public void J(String str, ic.a aVar) {
    }

    @Override // ic.e
    public void K(ic.a aVar) {
    }

    public void L(ic.a aVar) {
    }

    @Override // ic.e
    public void R(ic.a aVar) {
    }

    @Override // ic.e
    public void U(ic.a aVar) {
    }

    public void V(short s10, ic.a aVar) {
    }

    public void X(ic.j jVar, ic.a aVar) {
    }

    public void Y(ic.c cVar, ic.d dVar, ic.a aVar) {
        I(cVar, dVar, aVar);
        y(cVar, aVar);
    }

    public void c0(String str, ic.a aVar) {
    }

    @Override // ic.e
    public void d0(short s10, ic.a aVar) {
    }

    public void e(String str, String str2, ic.a aVar) {
    }

    @Override // ic.e
    public void i(ic.a aVar) {
    }

    @Override // ic.e
    public void k(ic.a aVar) {
    }

    @Override // ic.f
    public void o(kc.f fVar) {
        this.f27927e = fVar;
    }

    @Override // fc.m
    protected void r() {
        super.r();
        this.f27925c = false;
    }

    @Override // ic.e
    public void s(kc.d dVar) {
        this.f27928f = dVar;
    }

    @Override // ic.e
    public void t(ic.a aVar) {
    }

    public void v(ic.h hVar, ic.a aVar) {
        this.f27925c = true;
    }

    @Override // ic.e
    public void x(String str, ic.a aVar) {
    }

    public abstract void y(ic.c cVar, ic.a aVar);
}
