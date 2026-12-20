package mb;

/* loaded from: classes3.dex */
public class y extends k0 implements z {

    /* renamed from: j, reason: collision with root package name */
    protected transient int f31438j;

    y(s sVar, int i10) {
        super(sVar, null);
        this.f31438j = i10;
        T0(true);
    }

    @Override // mb.z
    public int H() {
        return this.f31438j;
    }

    @Override // mb.n0
    protected void Z0() {
        T0(false);
        s sVar = (s) this.f31430e;
        this.f31370h = sVar.R2(this.f31438j);
        this.f31371i = sVar.Y2(this.f31438j);
    }

    @Override // mb.k0, mb.v0
    protected void j1() {
        R0(false);
        N0(false);
        ((s) W0()).x3(this, this.f31438j);
        Y0(true, true);
    }
}
