package k3;

/* loaded from: classes.dex */
public class b extends f implements p {

    /* renamed from: i, reason: collision with root package name */
    private final String f30045i;

    /* renamed from: j, reason: collision with root package name */
    private e3.a f30046j;

    b(d dVar, t3.b bVar) {
        super(dVar, bVar);
        this.f30045i = bVar.l("@actionElement");
    }

    @Override // k3.p
    public e3.a G() {
        if (this.f30046j == null && u3.g0.f34473r.i(this.f30045i)) {
            this.f30046j = O0().f().o().f(this.f30045i);
        }
        return this.f30046j;
    }

    @Override // k3.p
    public String H() {
        return u.d(this);
    }

    @Override // k3.p
    public String I() {
        return u.c(this);
    }

    @Override // k3.f
    protected String Q0() {
        return u.g(this, "@priority");
    }

    @Override // k3.f
    public int R0() {
        return 1;
    }

    @Override // k3.f
    public boolean S0() {
        return u.i(this);
    }

    @Override // k3.f
    public boolean T0() {
        return u.j(this);
    }

    @Override // k3.p
    public String c0() {
        return this.f30045i;
    }

    @Override // k3.f, k3.p
    public String getCaption() {
        return u.b(this);
    }

    @Override // k3.f, k3.p
    public p3.j getThemeClass() {
        return u.h(this);
    }

    @Override // k3.p
    public String k0() {
        return u.e(this);
    }
}
