package k3;

/* loaded from: classes.dex */
public class g extends f {

    /* renamed from: i, reason: collision with root package name */
    private final String f30063i;

    public g(d dVar, t3.b bVar) {
        super(dVar, bVar);
        this.f30063i = bVar.l("@inviteMessage");
    }

    @Override // k3.f
    public int R0() {
        return 4;
    }

    @Override // k3.f, k3.p
    public String getCaption() {
        return u3.g0.f34463h.d(this.f30063i);
    }

    @Override // k3.f, k3.p
    public p3.j getThemeClass() {
        return null;
    }
}
