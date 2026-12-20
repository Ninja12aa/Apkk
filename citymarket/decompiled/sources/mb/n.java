package mb;

/* loaded from: classes3.dex */
public final class n extends a implements z {

    /* renamed from: f, reason: collision with root package name */
    protected transient int f31383f;

    n(s sVar, int i10) {
        super(sVar, null);
        this.f31383f = i10;
        T0(true);
        R0(true);
    }

    @Override // mb.z
    public int H() {
        return this.f31383f;
    }

    @Override // mb.n0
    protected void Z0() {
        T0(false);
        s sVar = (s) W0();
        this.f31295d = sVar.R2(this.f31383f);
        int P2 = sVar.P2(this.f31383f);
        P0((P2 & 32) != 0);
        G0((P2 & 512) != 0);
        this.f31296e = sVar.h3(sVar.N2(this.f31383f));
    }

    @Override // mb.a
    protected void k1() {
        ((s) W0()).w3(this, this.f31383f);
    }
}
