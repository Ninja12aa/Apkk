package S0;

import C0.z0;
import v0.AbstractC1341D;
import v0.C1372o;
import y0.AbstractC1527v;

/* renamed from: S0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0254d implements H, G {

    /* renamed from: a, reason: collision with root package name */
    public final H f6029a;

    /* renamed from: b, reason: collision with root package name */
    public G f6030b;

    /* renamed from: c, reason: collision with root package name */
    public C0253c[] f6031c = new C0253c[0];

    /* renamed from: d, reason: collision with root package name */
    public long f6032d;

    /* renamed from: e, reason: collision with root package name */
    public long f6033e;

    /* renamed from: f, reason: collision with root package name */
    public long f6034f;

    /* renamed from: t, reason: collision with root package name */
    public C0257g f6035t;

    public C0254d(H h9, boolean z8, long j9, long j10) {
        this.f6029a = h9;
        this.f6032d = z8 ? j9 : -9223372036854775807L;
        this.f6033e = j9;
        this.f6034f = j10;
    }

    public final boolean a() {
        return this.f6032d != -9223372036854775807L;
    }

    @Override // S0.H
    public final long b(long j9, z0 z0Var) {
        long j10 = this.f6033e;
        if (j9 == j10) {
            return j10;
        }
        long j11 = AbstractC1527v.j(z0Var.f1044a, 0L, j9 - j10);
        long j12 = this.f6034f;
        long j13 = AbstractC1527v.j(z0Var.f1045b, 0L, j12 == Long.MIN_VALUE ? Long.MAX_VALUE : j12 - j9);
        if (j11 != z0Var.f1044a || j13 != z0Var.f1045b) {
            z0Var = new z0(j11, j13);
        }
        return this.f6029a.b(j9, z0Var);
    }

    @Override // S0.l0
    public final boolean c() {
        return this.f6029a.c();
    }

    @Override // S0.G
    public final void f(H h9) {
        if (this.f6035t != null) {
            return;
        }
        G g2 = this.f6030b;
        g2.getClass();
        g2.f(this);
    }

    @Override // S0.k0
    public final void i(l0 l0Var) {
        G g2 = this.f6030b;
        g2.getClass();
        g2.i(this);
    }

    @Override // S0.H
    public final void k(G g2, long j9) {
        this.f6030b = g2;
        this.f6029a.k(this, j9);
    }

    @Override // S0.l0
    public final long l() {
        long l = this.f6029a.l();
        if (l != Long.MIN_VALUE) {
            long j9 = this.f6034f;
            if (j9 == Long.MIN_VALUE || l < j9) {
                return l;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // S0.H
    public final long m() {
        if (a()) {
            long j9 = this.f6032d;
            this.f6032d = -9223372036854775807L;
            long m = m();
            return m != -9223372036854775807L ? m : j9;
        }
        long m2 = this.f6029a.m();
        if (m2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j10 = this.f6033e;
        long j11 = this.f6034f;
        long max = Math.max(m2, j10);
        return j11 != Long.MIN_VALUE ? Math.min(max, j11) : max;
    }

    @Override // S0.H
    public final t0 n() {
        return this.f6029a.n();
    }

    @Override // S0.l0
    public final boolean o(C0.Y y8) {
        return this.f6029a.o(y8);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0079  */
    @Override // S0.H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long q(V0.r[] rVarArr, boolean[] zArr, j0[] j0VarArr, boolean[] zArr2, long j9) {
        long j10;
        int i9;
        this.f6031c = new C0253c[j0VarArr.length];
        j0[] j0VarArr2 = new j0[j0VarArr.length];
        for (int i10 = 0; i10 < j0VarArr.length; i10++) {
            C0253c[] c0253cArr = this.f6031c;
            C0253c c0253c = (C0253c) j0VarArr[i10];
            c0253cArr[i10] = c0253c;
            j0VarArr2[i10] = c0253c != null ? c0253c.f6014a : null;
        }
        long q4 = this.f6029a.q(rVarArr, zArr, j0VarArr2, zArr2, j9);
        long j11 = this.f6034f;
        long max = Math.max(q4, j9);
        if (j11 != Long.MIN_VALUE) {
            max = Math.min(max, j11);
        }
        if (a()) {
            if (q4 >= j9) {
                if (q4 != 0) {
                    for (V0.r rVar : rVarArr) {
                        if (rVar != null) {
                            C1372o j12 = rVar.j();
                            if (!AbstractC1341D.a(j12.f16970n, j12.f16969k)) {
                            }
                        }
                    }
                }
            }
            j10 = max;
            this.f6032d = j10;
            for (i9 = 0; i9 < j0VarArr.length; i9++) {
                j0 j0Var = j0VarArr2[i9];
                if (j0Var == null) {
                    this.f6031c[i9] = null;
                } else {
                    C0253c[] c0253cArr2 = this.f6031c;
                    C0253c c0253c2 = c0253cArr2[i9];
                    if (c0253c2 == null || c0253c2.f6014a != j0Var) {
                        c0253cArr2[i9] = new C0253c(this, j0Var);
                    }
                }
                j0VarArr[i9] = this.f6031c[i9];
            }
            return max;
        }
        j10 = -9223372036854775807L;
        this.f6032d = j10;
        while (i9 < j0VarArr.length) {
        }
        return max;
    }

    @Override // S0.l0
    public final long s() {
        long s5 = this.f6029a.s();
        if (s5 != Long.MIN_VALUE) {
            long j9 = this.f6034f;
            if (j9 == Long.MIN_VALUE || s5 < j9) {
                return s5;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // S0.H
    public final void t() {
        C0257g c0257g = this.f6035t;
        if (c0257g != null) {
            throw c0257g;
        }
        this.f6029a.t();
    }

    @Override // S0.H
    public final long u(long j9) {
        this.f6032d = -9223372036854775807L;
        for (C0253c c0253c : this.f6031c) {
            if (c0253c != null) {
                c0253c.f6015b = false;
            }
        }
        long u6 = this.f6029a.u(j9);
        long j10 = this.f6033e;
        long j11 = this.f6034f;
        long max = Math.max(u6, j10);
        return j11 != Long.MIN_VALUE ? Math.min(max, j11) : max;
    }

    @Override // S0.H
    public final void v(long j9) {
        this.f6029a.v(j9);
    }

    @Override // S0.l0
    public final void x(long j9) {
        this.f6029a.x(j9);
    }
}
