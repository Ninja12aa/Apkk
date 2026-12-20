package mb;

/* loaded from: classes3.dex */
public class r0 extends b implements lc.a {

    /* renamed from: h, reason: collision with root package name */
    protected lc.g f31402h;

    /* renamed from: i, reason: collision with root package name */
    protected lc.u f31403i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f31404j;

    /* renamed from: k, reason: collision with root package name */
    protected org.apache.xerces.impl.dv.h f31405k;

    /* renamed from: l, reason: collision with root package name */
    protected short f31406l;

    /* renamed from: m, reason: collision with root package name */
    protected short f31407m;

    /* renamed from: n, reason: collision with root package name */
    protected lc.e f31408n;

    /* renamed from: o, reason: collision with root package name */
    protected lc.e f31409o;

    /* renamed from: p, reason: collision with root package name */
    protected String f31410p;

    public r0(i iVar, String str, String str2) {
        super(iVar, str, str2);
        this.f31402h = null;
        this.f31403i = null;
        this.f31404j = true;
        this.f31405k = new org.apache.xerces.impl.dv.h();
        this.f31406l = (short) 0;
        this.f31407m = (short) 0;
        this.f31408n = null;
        this.f31409o = null;
        this.f31410p = null;
    }

    @Override // lc.c
    public short F() {
        return this.f31406l;
    }

    @Override // lc.c
    public lc.e O() {
        lc.e eVar = this.f31408n;
        return eVar != null ? eVar : bc.c.f5308d;
    }

    @Override // lc.c
    public short Q() {
        return this.f31407m;
    }

    @Override // lc.c
    public short Z() {
        return this.f31405k.d();
    }

    @Override // lc.c
    public lc.u f() {
        return this.f31403i;
    }

    @Override // lc.c
    public lc.s h() {
        this.f31405k.h();
        return null;
    }

    @Override // lc.a
    public lc.g i() {
        return this.f31402h;
    }

    @Override // lc.c
    public String j0() {
        return this.f31410p;
    }

    public void m1(lc.a aVar) {
        this.f31402h = aVar.i();
        this.f31410p = aVar.j0();
        this.f31407m = aVar.Q();
        this.f31406l = aVar.F();
        this.f31408n = aVar.O();
        this.f31409o = aVar.s();
        this.f31405k.g(aVar.p());
        this.f31403i = aVar.f();
        this.f31404j = aVar.q();
    }

    @Override // lc.c
    public Object o() {
        return this.f31405k.b();
    }

    @Override // lc.c
    public lc.v p() {
        return this.f31405k;
    }

    @Override // lc.c
    public boolean q() {
        return this.f31404j;
    }

    @Override // lc.c
    public lc.e s() {
        lc.e eVar = this.f31409o;
        return eVar != null ? eVar : bc.c.f5308d;
    }

    @Override // lc.c
    public lc.d u0() {
        return this.f31405k.c();
    }

    public r0(i iVar, String str, String str2, String str3) {
        super(iVar, str, str2, str3);
        this.f31402h = null;
        this.f31403i = null;
        this.f31404j = true;
        this.f31405k = new org.apache.xerces.impl.dv.h();
        this.f31406l = (short) 0;
        this.f31407m = (short) 0;
        this.f31408n = null;
        this.f31409o = null;
        this.f31410p = null;
    }
}
