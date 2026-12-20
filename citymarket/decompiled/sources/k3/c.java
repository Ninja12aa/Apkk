package k3;

/* loaded from: classes.dex */
public class c extends f {

    /* renamed from: i, reason: collision with root package name */
    private final w f30049i;

    public c(d dVar, t3.b bVar) {
        super(dVar, bVar);
        w wVar = new w(dVar.f(), null);
        this.f30049i = wVar;
        wVar.K1("Data");
        wVar.D1(bVar);
    }

    @Override // k3.f
    public int R0() {
        return 2;
    }

    @Override // k3.f, k3.p
    public String getCaption() {
        return this.f30049i.getCaption();
    }

    @Override // k3.f, k3.p
    public p3.j getThemeClass() {
        return this.f30049i.getThemeClass();
    }
}
