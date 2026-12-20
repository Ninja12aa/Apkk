package k3;

/* loaded from: classes.dex */
public class a extends d {

    /* renamed from: g, reason: collision with root package name */
    private boolean f30044g;

    a(v vVar, t3.b bVar) {
        super(vVar, bVar);
        this.f30044g = true;
        if (bVar != null) {
            this.f30054e = bVar.i("@applicationBarsClass", "ApplicationBars");
            this.f30044g = bVar.h("@showApplicationBars", true);
        }
    }

    public boolean h() {
        return this.f30044g;
    }
}
