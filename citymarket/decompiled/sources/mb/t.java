package mb;

/* loaded from: classes3.dex */
public class t extends f0 implements z {

    /* renamed from: q, reason: collision with root package name */
    protected transient int f31415q;

    t(s sVar, int i10) {
        super(sVar, null);
        this.f31415q = i10;
        T0(true);
        R0(true);
    }

    @Override // mb.z
    public int H() {
        return this.f31415q;
    }

    @Override // mb.n0
    protected void Z0() {
        T0(false);
        s sVar = (s) this.f31430e;
        this.f31309h = sVar.R2(this.f31415q);
        this.f31313l = sVar.Y2(this.f31415q);
        this.f31314m = sVar.W2(this.f31415q);
        this.f31315n = sVar.Y2(sVar.P2(this.f31415q));
    }

    @Override // mb.v0
    protected void j1() {
        m0 m0Var;
        boolean A1 = W0().A1();
        W0().U1(false);
        R0(false);
        s sVar = (s) this.f31430e;
        this.f31310i = new m0(this);
        this.f31311j = new m0(this);
        this.f31312k = new m0(this);
        z zVar = null;
        for (int N2 = sVar.N2(this.f31415q); N2 != -1; N2 = sVar.d3(N2)) {
            z T2 = sVar.T2(N2);
            short t02 = T2.t0();
            if (t02 != 1) {
                if (t02 == 6) {
                    m0Var = this.f31310i;
                } else if (t02 != 12) {
                    if (t02 == 21) {
                        m0Var = this.f31312k;
                    }
                    System.out.println("DeferredDocumentTypeImpl#synchronizeInfo: node.getNodeType() = " + ((int) T2.t0()) + ", class = " + T2.getClass().getName());
                } else {
                    m0Var = this.f31311j;
                }
                m0Var.f(T2);
            } else {
                if (((e0) r0()).f31352t) {
                    k0(T2, zVar);
                    zVar = T2;
                }
                System.out.println("DeferredDocumentTypeImpl#synchronizeInfo: node.getNodeType() = " + ((int) T2.t0()) + ", class = " + T2.getClass().getName());
            }
        }
        W0().U1(A1);
        Y0(true, false);
    }
}
