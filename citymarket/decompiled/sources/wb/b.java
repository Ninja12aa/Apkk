package wb;

/* loaded from: classes3.dex */
public class b implements lc.b {

    /* renamed from: a, reason: collision with root package name */
    protected lc.j f35486a = null;

    /* renamed from: b, reason: collision with root package name */
    protected lc.u f35487b = null;

    /* renamed from: c, reason: collision with root package name */
    protected boolean f35488c = false;

    /* renamed from: d, reason: collision with root package name */
    protected boolean f35489d = false;

    /* renamed from: e, reason: collision with root package name */
    protected org.apache.xerces.impl.dv.h f35490e = new org.apache.xerces.impl.dv.h();

    /* renamed from: f, reason: collision with root package name */
    protected lc.o f35491f = null;

    /* renamed from: g, reason: collision with root package name */
    protected short f35492g = 0;

    /* renamed from: h, reason: collision with root package name */
    protected short f35493h = 0;

    /* renamed from: i, reason: collision with root package name */
    protected String[] f35494i = null;

    /* renamed from: j, reason: collision with root package name */
    protected String f35495j = null;

    /* renamed from: k, reason: collision with root package name */
    protected e[] f35496k = null;

    /* renamed from: l, reason: collision with root package name */
    protected lc.l f35497l = null;

    @Override // lc.b
    public synchronized lc.l A() {
        try {
            if (this.f35497l == null && this.f35496k != null) {
                this.f35497l = new z(this.f35496k);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f35497l;
    }

    @Override // lc.c
    public short F() {
        return this.f35492g;
    }

    @Override // lc.b
    public boolean K() {
        return this.f35488c;
    }

    @Override // lc.c
    public lc.e O() {
        String[] strArr = this.f35494i;
        return (strArr == null || strArr.length == 0) ? bc.c.f5308d : new d(this.f35494i, true);
    }

    @Override // lc.c
    public short Q() {
        return this.f35493h;
    }

    public void a() {
        this.f35486a = null;
        this.f35487b = null;
        this.f35488c = false;
        this.f35489d = false;
        this.f35491f = null;
        this.f35492g = (short) 0;
        this.f35493h = (short) 0;
        this.f35494i = null;
        this.f35495j = null;
        this.f35490e.j();
    }

    @Override // lc.b
    public lc.o a0() {
        return this.f35491f;
    }

    @Override // lc.c
    public lc.u f() {
        return this.f35487b;
    }

    @Override // lc.c
    public lc.s h() {
        this.f35490e.h();
        return null;
    }

    @Override // lc.c
    public String j0() {
        return this.f35495j;
    }

    @Override // lc.c
    public lc.v p() {
        return this.f35490e;
    }

    @Override // lc.c
    public boolean q() {
        return this.f35489d;
    }

    @Override // lc.c
    public lc.e s() {
        String[] strArr = this.f35494i;
        return (strArr == null || strArr.length == 0) ? bc.c.f5308d : new d(this.f35494i, false);
    }

    @Override // lc.b
    public lc.j v0() {
        return this.f35486a;
    }
}
