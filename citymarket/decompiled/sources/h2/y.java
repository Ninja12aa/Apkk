package h2;

/* loaded from: classes.dex */
public abstract class y implements n0, q0 {

    /* renamed from: a, reason: collision with root package name */
    protected transient int f28598a;

    /* renamed from: b, reason: collision with root package name */
    public transient u0 f28599b;

    /* renamed from: c, reason: collision with root package name */
    protected transient s0 f28600c;

    /* renamed from: d, reason: collision with root package name */
    protected transient String f28601d;

    /* renamed from: e, reason: collision with root package name */
    protected s6.e f28602e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f28603f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f28604g;

    /* renamed from: h, reason: collision with root package name */
    private m6.x f28605h;

    public y(int i10, u0 u0Var, String str) {
        this(false, i10, u0Var, str);
    }

    public void b(int i10, Object[] objArr) {
    }

    @Override // h2.n0
    public void c() {
        new l().a(this.f28599b, this.f28598a);
    }

    public void d() {
    }

    public void e(int i10, Object[] objArr) {
        v6.d0.e(this, i10, objArr);
    }

    public void f(String str) {
    }

    protected void g() {
        if (this.f28603f) {
            try {
                b.r().e(this.f28598a);
            } catch (Exception unused) {
            }
        }
        b.f(this.f28599b, this, this.f28598a);
    }

    public y(boolean z10, int i10, u0 u0Var, String str) {
        this.f28603f = false;
        this.f28604g = false;
        this.f28605h = null;
        this.f28598a = i10;
        this.f28599b = u0Var;
        this.f28601d = str;
        if (i10 != -1) {
            this.f28605h = b.r().o(i10);
        } else {
            m6.x d10 = b.r().d(m6.t.i(u0Var.p()));
            this.f28605h = d10;
            this.f28598a = d10.d();
            c.b().j(false);
            this.f28605h.g(true);
        }
        this.f28600c = this.f28605h.e();
        this.f28602e = (s6.e) u0Var.j();
    }
}
