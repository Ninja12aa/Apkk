package mb;

/* loaded from: classes3.dex */
public class u extends g0 implements z {

    /* renamed from: j, reason: collision with root package name */
    protected transient int f31416j;

    u(s sVar, int i10) {
        super(sVar, null);
        this.f31416j = i10;
        T0(true);
        R0(true);
    }

    @Override // mb.z
    public int H() {
        return this.f31416j;
    }

    @Override // mb.n0
    protected void Z0() {
        T0(false);
        this.f31318h = ((s) this.f31430e).R2(this.f31416j);
    }

    @Override // mb.v0
    protected void j1() {
        boolean A1 = this.f31430e.A1();
        this.f31430e.U1(false);
        R0(false);
        s sVar = (s) this.f31430e;
        this.f31319i = new m0(sVar);
        for (int N2 = sVar.N2(this.f31416j); N2 != -1; N2 = sVar.d3(N2)) {
            this.f31319i.f(sVar.T2(N2));
        }
        sVar.U1(A1);
    }
}
