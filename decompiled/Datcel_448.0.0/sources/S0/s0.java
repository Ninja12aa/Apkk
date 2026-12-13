package S0;

import C0.z0;

/* loaded from: classes.dex */
public final class s0 implements H, G {

    /* renamed from: a, reason: collision with root package name */
    public final H f6159a;

    /* renamed from: b, reason: collision with root package name */
    public final long f6160b;

    /* renamed from: c, reason: collision with root package name */
    public G f6161c;

    public s0(H h9, long j9) {
        this.f6159a = h9;
        this.f6160b = j9;
    }

    @Override // S0.H
    public final long b(long j9, z0 z0Var) {
        long j10 = this.f6160b;
        return this.f6159a.b(j9 - j10, z0Var) + j10;
    }

    @Override // S0.l0
    public final boolean c() {
        return this.f6159a.c();
    }

    @Override // S0.G
    public final void f(H h9) {
        G g2 = this.f6161c;
        g2.getClass();
        g2.f(this);
    }

    @Override // S0.k0
    public final void i(l0 l0Var) {
        G g2 = this.f6161c;
        g2.getClass();
        g2.i(this);
    }

    @Override // S0.H
    public final void k(G g2, long j9) {
        this.f6161c = g2;
        this.f6159a.k(this, j9 - this.f6160b);
    }

    @Override // S0.l0
    public final long l() {
        long l = this.f6159a.l();
        if (l == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return l + this.f6160b;
    }

    @Override // S0.H
    public final long m() {
        long m = this.f6159a.m();
        if (m == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return m + this.f6160b;
    }

    @Override // S0.H
    public final t0 n() {
        return this.f6159a.n();
    }

    @Override // S0.l0
    public final boolean o(C0.Y y8) {
        C0.X x8 = new C0.X();
        x8.f783b = y8.f786b;
        x8.f784c = y8.f787c;
        x8.f782a = y8.f785a - this.f6160b;
        return this.f6159a.o(new C0.Y(x8));
    }

    @Override // S0.H
    public final long q(V0.r[] rVarArr, boolean[] zArr, j0[] j0VarArr, boolean[] zArr2, long j9) {
        j0[] j0VarArr2 = new j0[j0VarArr.length];
        int i9 = 0;
        while (true) {
            j0 j0Var = null;
            if (i9 >= j0VarArr.length) {
                break;
            }
            r0 r0Var = (r0) j0VarArr[i9];
            if (r0Var != null) {
                j0Var = r0Var.f6151a;
            }
            j0VarArr2[i9] = j0Var;
            i9++;
        }
        long j10 = this.f6160b;
        long q4 = this.f6159a.q(rVarArr, zArr, j0VarArr2, zArr2, j9 - j10);
        for (int i10 = 0; i10 < j0VarArr.length; i10++) {
            j0 j0Var2 = j0VarArr2[i10];
            if (j0Var2 == null) {
                j0VarArr[i10] = null;
            } else {
                j0 j0Var3 = j0VarArr[i10];
                if (j0Var3 == null || ((r0) j0Var3).f6151a != j0Var2) {
                    j0VarArr[i10] = new r0(j0Var2, j10);
                }
            }
        }
        return q4 + j10;
    }

    @Override // S0.l0
    public final long s() {
        long s5 = this.f6159a.s();
        if (s5 == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return s5 + this.f6160b;
    }

    @Override // S0.H
    public final void t() {
        this.f6159a.t();
    }

    @Override // S0.H
    public final long u(long j9) {
        long j10 = this.f6160b;
        return this.f6159a.u(j9 - j10) + j10;
    }

    @Override // S0.H
    public final void v(long j9) {
        this.f6159a.v(j9 - this.f6160b);
    }

    @Override // S0.l0
    public final void x(long j9) {
        this.f6159a.x(j9 - this.f6160b);
    }
}
