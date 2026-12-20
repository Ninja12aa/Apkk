package mb;

/* loaded from: classes3.dex */
public class g0 extends v0 {

    /* renamed from: h, reason: collision with root package name */
    protected String f31318h;

    /* renamed from: i, reason: collision with root package name */
    protected m0 f31319i;

    public g0(i iVar, String str) {
        super(iVar);
        this.f31318h = str;
        this.f31319i = new m0(iVar);
    }

    @Override // mb.n0, he.n
    public String U() {
        if (V0()) {
            Z0();
        }
        return this.f31318h;
    }

    @Override // mb.n0, he.n
    public he.m e() {
        if (S0()) {
            j1();
        }
        return this.f31319i;
    }

    @Override // mb.v0, mb.f, mb.n0, he.n
    public he.n j(boolean z10) {
        g0 g0Var = (g0) super.j(z10);
        g0Var.f31319i = this.f31319i.b(g0Var);
        return g0Var;
    }

    @Override // mb.n0, he.n
    public short t0() {
        return (short) 21;
    }
}
