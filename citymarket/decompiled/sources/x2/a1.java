package x2;

/* loaded from: classes.dex */
public class a1 extends b {

    /* renamed from: h, reason: collision with root package name */
    private final Runnable f35873h;

    public a1(h1 h1Var, Runnable runnable, e3.a aVar, g gVar) {
        super(h1Var, aVar, gVar);
        this.f35873h = runnable;
    }

    @Override // x2.b
    public boolean d() {
        this.f35873h.run();
        return true;
    }

    @Override // x2.b
    public String r() {
        return "";
    }
}
