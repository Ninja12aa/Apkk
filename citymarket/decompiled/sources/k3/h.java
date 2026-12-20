package k3;

/* loaded from: classes.dex */
public class h extends f implements p {

    /* renamed from: i, reason: collision with root package name */
    private final d f30064i;

    public h(d dVar, t3.b bVar) {
        super(dVar, bVar);
        this.f30064i = new d(dVar.f(), bVar);
    }

    @Override // k3.p
    public e3.a G() {
        return null;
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
    public int R0() {
        return 3;
    }

    public d V0() {
        return this.f30064i;
    }

    @Override // k3.p
    public String c0() {
        return null;
    }

    @Override // k3.f, k3.p
    public String getCaption() {
        String b10 = u.b(this);
        return b10 == null ? this.f30064i.getName() : b10;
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
