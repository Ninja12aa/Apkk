package mb;

/* loaded from: classes3.dex */
public class u0 extends i0 implements lc.b {

    /* renamed from: m, reason: collision with root package name */
    protected lc.j f31417m;

    /* renamed from: n, reason: collision with root package name */
    protected lc.u f31418n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f31419o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f31420p;

    /* renamed from: q, reason: collision with root package name */
    protected org.apache.xerces.impl.dv.h f31421q;

    /* renamed from: r, reason: collision with root package name */
    protected lc.o f31422r;

    /* renamed from: s, reason: collision with root package name */
    protected short f31423s;

    /* renamed from: t, reason: collision with root package name */
    protected short f31424t;

    /* renamed from: u, reason: collision with root package name */
    protected lc.e f31425u;

    /* renamed from: v, reason: collision with root package name */
    protected lc.e f31426v;

    /* renamed from: w, reason: collision with root package name */
    protected String f31427w;

    /* renamed from: x, reason: collision with root package name */
    protected lc.l f31428x;

    public u0(i iVar, String str, String str2) {
        super(iVar, str, str2);
        this.f31417m = null;
        this.f31418n = null;
        this.f31419o = false;
        this.f31420p = true;
        this.f31421q = new org.apache.xerces.impl.dv.h();
        this.f31422r = null;
        this.f31423s = (short) 0;
        this.f31424t = (short) 0;
        this.f31425u = null;
        this.f31426v = null;
        this.f31427w = null;
        this.f31428x = null;
    }

    @Override // lc.b
    public lc.l A() {
        return this.f31428x;
    }

    @Override // lc.c
    public short F() {
        return this.f31423s;
    }

    @Override // lc.b
    public boolean K() {
        return this.f31419o;
    }

    @Override // lc.c
    public lc.e O() {
        lc.e eVar = this.f31425u;
        return eVar != null ? eVar : bc.c.f5308d;
    }

    @Override // lc.c
    public short Q() {
        return this.f31424t;
    }

    @Override // lc.b
    public lc.o a0() {
        return this.f31422r;
    }

    @Override // lc.c
    public lc.u f() {
        return this.f31418n;
    }

    @Override // lc.c
    public lc.s h() {
        this.f31421q.h();
        return null;
    }

    @Override // lc.c
    public String j0() {
        return this.f31427w;
    }

    @Override // lc.c
    public lc.v p() {
        return this.f31421q;
    }

    public void p1(lc.b bVar) {
        this.f31417m = bVar.v0();
        this.f31422r = bVar.a0();
        this.f31427w = bVar.j0();
        this.f31418n = bVar.f();
        this.f31428x = bVar.A();
        this.f31424t = bVar.Q();
        this.f31423s = bVar.F();
        this.f31425u = bVar.O();
        this.f31426v = bVar.s();
        lc.u uVar = this.f31418n;
        if ((uVar instanceof lc.i) && ((lc.i) uVar).getContentType() == 1) {
            this.f31421q.g(bVar.p());
        } else {
            this.f31421q.j();
        }
        this.f31420p = bVar.q();
        this.f31419o = bVar.K();
    }

    @Override // lc.c
    public boolean q() {
        return this.f31420p;
    }

    @Override // lc.c
    public lc.e s() {
        lc.e eVar = this.f31426v;
        return eVar != null ? eVar : bc.c.f5308d;
    }

    @Override // lc.b
    public lc.j v0() {
        return this.f31417m;
    }

    public u0(i iVar, String str, String str2, String str3) {
        super(iVar, str, str2, str3);
        this.f31417m = null;
        this.f31418n = null;
        this.f31419o = false;
        this.f31420p = true;
        this.f31421q = new org.apache.xerces.impl.dv.h();
        this.f31422r = null;
        this.f31423s = (short) 0;
        this.f31424t = (short) 0;
        this.f31425u = null;
        this.f31426v = null;
        this.f31427w = null;
        this.f31428x = null;
    }
}
