package mb;

/* loaded from: classes3.dex */
public class x extends j0 implements z {

    /* renamed from: p, reason: collision with root package name */
    protected transient int f31435p;

    x(s sVar, int i10) {
        super(sVar, null);
        this.f31435p = i10;
        T0(true);
        R0(true);
    }

    @Override // mb.z
    public int H() {
        return this.f31435p;
    }

    @Override // mb.n0
    protected void Z0() {
        T0(false);
        s sVar = (s) this.f31430e;
        this.f31362h = sVar.R2(this.f31435p);
        this.f31363i = sVar.Y2(this.f31435p);
        this.f31364j = sVar.W2(this.f31435p);
        int P2 = sVar.P2(this.f31435p);
        sVar.U2(P2);
        this.f31368n = sVar.R2(P2);
        this.f31367m = sVar.Y2(P2);
        this.f31365k = sVar.W2(P2);
        int P22 = sVar.P2(P2);
        this.f31369o = sVar.R2(P22);
        this.f31366l = sVar.Y2(P22);
    }

    @Override // mb.v0
    protected void j1() {
        R0(false);
        N0(false);
        ((s) W0()).x3(this, this.f31435p);
        Y0(true, true);
    }
}
