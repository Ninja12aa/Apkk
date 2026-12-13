package S0;

import java.io.IOException;

/* loaded from: classes.dex */
public final class Y implements j0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f5957a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0 f5958b;

    public Y(a0 a0Var, int i9) {
        this.f5958b = a0Var;
        this.f5957a = i9;
    }

    @Override // S0.j0
    public final void a() {
        a0 a0Var = this.f5958b;
        a0Var.f5975G[this.f5957a].w();
        int k2 = a0Var.f5999d.k(a0Var.f5984Q);
        W0.n nVar = a0Var.f6007y;
        IOException iOException = nVar.f7224c;
        if (iOException != null) {
            throw iOException;
        }
        W0.j jVar = nVar.f7223b;
        if (jVar != null) {
            if (k2 == Integer.MIN_VALUE) {
                k2 = jVar.f7209a;
            }
            IOException iOException2 = jVar.f7213e;
            if (iOException2 != null && jVar.f7214f > k2) {
                throw iOException2;
            }
        }
    }

    @Override // S0.j0
    public final boolean f() {
        a0 a0Var = this.f5958b;
        return !a0Var.G() && a0Var.f5975G[this.f5957a].u(a0Var.f5995a0);
    }

    @Override // S0.j0
    public final int g(A0.l lVar, B0.g gVar, int i9) {
        a0 a0Var = this.f5958b;
        if (a0Var.G()) {
            return -3;
        }
        int i10 = this.f5957a;
        a0Var.B(i10);
        int z8 = a0Var.f5975G[i10].z(lVar, gVar, i9, a0Var.f5995a0);
        if (z8 == -3) {
            a0Var.C(i10);
        }
        return z8;
    }

    @Override // S0.j0
    public final int h(long j9) {
        a0 a0Var = this.f5958b;
        if (a0Var.G()) {
            return 0;
        }
        int i9 = this.f5957a;
        a0Var.B(i9);
        i0 i0Var = a0Var.f5975G[i9];
        int s5 = i0Var.s(j9, a0Var.f5995a0);
        i0Var.E(s5);
        if (s5 == 0) {
            a0Var.C(i9);
        }
        return s5;
    }
}
