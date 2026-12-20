package mb;

/* loaded from: classes3.dex */
public class a0 extends p0 implements z {

    /* renamed from: g, reason: collision with root package name */
    protected transient int f31297g;

    a0(s sVar, int i10) {
        super(sVar, null);
        this.f31297g = i10;
        T0(true);
    }

    @Override // mb.z
    public int H() {
        return this.f31297g;
    }

    @Override // mb.n0
    protected void Z0() {
        T0(false);
        s sVar = (s) W0();
        this.f31393c = sVar.R2(this.f31297g);
        sVar.U2(this.f31297g);
        this.f31394d = sVar.Y2(this.f31297g);
        this.f31395e = sVar.W2(this.f31297g);
        int P2 = sVar.P2(this.f31297g);
        sVar.U2(P2);
        this.f31396f = sVar.R2(P2);
    }
}
