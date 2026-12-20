package mb;

/* loaded from: classes3.dex */
public class q extends g implements z {

    /* renamed from: g, reason: collision with root package name */
    protected transient int f31397g;

    q(s sVar, int i10) {
        super(sVar, null);
        this.f31397g = i10;
        T0(true);
    }

    @Override // mb.z
    public int H() {
        return this.f31397g;
    }

    @Override // mb.n0
    protected void Z0() {
        T0(false);
        this.f31303e = ((s) W0()).a3(this.f31397g);
    }
}
