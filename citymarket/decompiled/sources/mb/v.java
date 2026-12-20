package mb;

/* loaded from: classes3.dex */
public class v extends h0 implements z {

    /* renamed from: j, reason: collision with root package name */
    protected transient int f31429j;

    v(s sVar, int i10) {
        super(sVar, null);
        this.f31429j = i10;
        R0(true);
    }

    @Override // mb.z
    public final int H() {
        return this.f31429j;
    }

    @Override // mb.h0, mb.n0
    protected final void Z0() {
        T0(false);
        s sVar = (s) this.f31430e;
        boolean z10 = sVar.F;
        sVar.F = false;
        this.f31337h = sVar.R2(this.f31429j);
        m1();
        int P2 = sVar.P2(this.f31429j);
        if (P2 != -1) {
            he.m e10 = e();
            do {
                e10.f((n0) sVar.T2(P2));
                P2 = sVar.d3(P2);
            } while (P2 != -1);
        }
        sVar.F = z10;
    }

    @Override // mb.v0
    protected final void j1() {
        ((s) W0()).x3(this, this.f31429j);
    }
}
