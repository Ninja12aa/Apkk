package mb;

/* loaded from: classes3.dex */
public class w extends i0 implements z {

    /* renamed from: m, reason: collision with root package name */
    protected transient int f31433m;

    w(s sVar, int i10) {
        super(sVar, null);
        this.f31433m = i10;
        R0(true);
    }

    @Override // mb.z
    public final int H() {
        return this.f31433m;
    }

    @Override // mb.h0, mb.n0
    protected final void Z0() {
        boolean z10 = false;
        T0(false);
        s sVar = (s) this.f31430e;
        boolean z11 = sVar.F;
        sVar.F = false;
        String R2 = sVar.R2(this.f31433m);
        this.f31337h = R2;
        int indexOf = R2.indexOf(58);
        this.f31359k = indexOf < 0 ? this.f31337h : this.f31337h.substring(indexOf + 1);
        this.f31358j = sVar.W2(this.f31433m);
        this.f31360l = (lc.u) sVar.h3(this.f31433m);
        m1();
        int P2 = sVar.P2(this.f31433m);
        if (P2 != -1) {
            he.m e10 = e();
            do {
                a aVar = (a) sVar.T2(P2);
                if (aVar.r() || (!z10 && (aVar.P() == null || aVar.P() == ic.b.f29467b || aVar.getName().indexOf(58) >= 0))) {
                    e10.f(aVar);
                } else {
                    e10.e(aVar);
                    z10 = true;
                }
                P2 = sVar.d3(P2);
            } while (P2 != -1);
        }
        sVar.F = z11;
    }

    @Override // mb.v0
    protected final void j1() {
        ((s) W0()).x3(this, this.f31433m);
    }
}
