package mb;

/* loaded from: classes3.dex */
public final class o extends b implements z {

    /* renamed from: h, reason: collision with root package name */
    protected transient int f31386h;

    o(s sVar, int i10) {
        super(sVar, null);
        this.f31386h = i10;
        T0(true);
        R0(true);
    }

    @Override // mb.z
    public int H() {
        return this.f31386h;
    }

    @Override // mb.n0
    protected void Z0() {
        T0(false);
        s sVar = (s) W0();
        String R2 = sVar.R2(this.f31386h);
        this.f31295d = R2;
        int indexOf = R2.indexOf(58);
        this.f31299g = indexOf < 0 ? this.f31295d : this.f31295d.substring(indexOf + 1);
        int P2 = sVar.P2(this.f31386h);
        P0((P2 & 32) != 0);
        G0((P2 & 512) != 0);
        this.f31298f = sVar.W2(this.f31386h);
        this.f31296e = sVar.h3(sVar.N2(this.f31386h));
    }

    @Override // mb.a
    protected void k1() {
        ((s) W0()).w3(this, this.f31386h);
    }
}
