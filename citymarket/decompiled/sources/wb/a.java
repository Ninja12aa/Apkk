package wb;

/* loaded from: classes3.dex */
public class a implements lc.a {

    /* renamed from: a, reason: collision with root package name */
    protected lc.g f35472a = null;

    /* renamed from: b, reason: collision with root package name */
    protected lc.u f35473b = null;

    /* renamed from: c, reason: collision with root package name */
    protected boolean f35474c = false;

    /* renamed from: d, reason: collision with root package name */
    protected org.apache.xerces.impl.dv.h f35475d = new org.apache.xerces.impl.dv.h();

    /* renamed from: e, reason: collision with root package name */
    protected short f35476e = 0;

    /* renamed from: f, reason: collision with root package name */
    protected short f35477f = 0;

    /* renamed from: g, reason: collision with root package name */
    protected String[] f35478g = null;

    /* renamed from: h, reason: collision with root package name */
    protected String f35479h = null;

    @Override // lc.c
    public short F() {
        return this.f35476e;
    }

    @Override // lc.c
    public lc.e O() {
        String[] strArr = this.f35478g;
        return (strArr == null || strArr.length == 0) ? bc.c.f5308d : new d(this.f35478g, true);
    }

    @Override // lc.c
    public short Q() {
        return this.f35477f;
    }

    @Override // lc.c
    public short Z() {
        return this.f35475d.d();
    }

    public void a() {
        this.f35475d.j();
        this.f35472a = null;
        this.f35473b = null;
        this.f35474c = false;
        this.f35476e = (short) 0;
        this.f35477f = (short) 0;
        this.f35478g = null;
        this.f35479h = null;
    }

    @Override // lc.c
    public lc.u f() {
        return this.f35473b;
    }

    @Override // lc.c
    public lc.s h() {
        this.f35475d.h();
        return null;
    }

    @Override // lc.a
    public lc.g i() {
        return this.f35472a;
    }

    @Override // lc.c
    public String j0() {
        return this.f35479h;
    }

    @Override // lc.c
    public Object o() {
        return this.f35475d.b();
    }

    @Override // lc.c
    public lc.v p() {
        return this.f35475d;
    }

    @Override // lc.c
    public boolean q() {
        return this.f35474c;
    }

    @Override // lc.c
    public lc.e s() {
        String[] strArr = this.f35478g;
        return (strArr == null || strArr.length == 0) ? bc.c.f5308d : new d(this.f35478g, false);
    }

    @Override // lc.c
    public lc.d u0() {
        return this.f35475d.c();
    }
}
