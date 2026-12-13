package S0;

import C0.z0;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class C implements H, G {

    /* renamed from: a, reason: collision with root package name */
    public final J f5879a;

    /* renamed from: b, reason: collision with root package name */
    public final long f5880b;

    /* renamed from: c, reason: collision with root package name */
    public final W0.e f5881c;

    /* renamed from: d, reason: collision with root package name */
    public AbstractC0251a f5882d;

    /* renamed from: e, reason: collision with root package name */
    public H f5883e;

    /* renamed from: f, reason: collision with root package name */
    public G f5884f;

    /* renamed from: t, reason: collision with root package name */
    public long f5885t = -9223372036854775807L;

    public C(J j9, W0.e eVar, long j10) {
        this.f5879a = j9;
        this.f5881c = eVar;
        this.f5880b = j10;
    }

    public final void a(J j9) {
        long j10 = this.f5885t;
        if (j10 == -9223372036854775807L) {
            j10 = this.f5880b;
        }
        AbstractC0251a abstractC0251a = this.f5882d;
        abstractC0251a.getClass();
        H b9 = abstractC0251a.b(j9, this.f5881c, j10);
        this.f5883e = b9;
        if (this.f5884f != null) {
            b9.k(this, j10);
        }
    }

    @Override // S0.H
    public final long b(long j9, z0 z0Var) {
        H h9 = this.f5883e;
        String str = AbstractC1527v.f17731a;
        return h9.b(j9, z0Var);
    }

    @Override // S0.l0
    public final boolean c() {
        H h9 = this.f5883e;
        return h9 != null && h9.c();
    }

    @Override // S0.G
    public final void f(H h9) {
        G g2 = this.f5884f;
        String str = AbstractC1527v.f17731a;
        g2.f(this);
    }

    @Override // S0.k0
    public final void i(l0 l0Var) {
        G g2 = this.f5884f;
        String str = AbstractC1527v.f17731a;
        g2.i(this);
    }

    @Override // S0.H
    public final void k(G g2, long j9) {
        this.f5884f = g2;
        H h9 = this.f5883e;
        if (h9 != null) {
            long j10 = this.f5885t;
            if (j10 == -9223372036854775807L) {
                j10 = this.f5880b;
            }
            h9.k(this, j10);
        }
    }

    @Override // S0.l0
    public final long l() {
        H h9 = this.f5883e;
        String str = AbstractC1527v.f17731a;
        return h9.l();
    }

    @Override // S0.H
    public final long m() {
        H h9 = this.f5883e;
        String str = AbstractC1527v.f17731a;
        return h9.m();
    }

    @Override // S0.H
    public final t0 n() {
        H h9 = this.f5883e;
        String str = AbstractC1527v.f17731a;
        return h9.n();
    }

    @Override // S0.l0
    public final boolean o(C0.Y y8) {
        H h9 = this.f5883e;
        return h9 != null && h9.o(y8);
    }

    @Override // S0.H
    public final long q(V0.r[] rVarArr, boolean[] zArr, j0[] j0VarArr, boolean[] zArr2, long j9) {
        long j10 = this.f5885t;
        long j11 = (j10 == -9223372036854775807L || j9 != this.f5880b) ? j9 : j10;
        this.f5885t = -9223372036854775807L;
        H h9 = this.f5883e;
        String str = AbstractC1527v.f17731a;
        return h9.q(rVarArr, zArr, j0VarArr, zArr2, j11);
    }

    @Override // S0.l0
    public final long s() {
        H h9 = this.f5883e;
        String str = AbstractC1527v.f17731a;
        return h9.s();
    }

    @Override // S0.H
    public final void t() {
        H h9 = this.f5883e;
        if (h9 != null) {
            h9.t();
            return;
        }
        AbstractC0251a abstractC0251a = this.f5882d;
        if (abstractC0251a != null) {
            abstractC0251a.l();
        }
    }

    @Override // S0.H
    public final long u(long j9) {
        H h9 = this.f5883e;
        String str = AbstractC1527v.f17731a;
        return h9.u(j9);
    }

    @Override // S0.H
    public final void v(long j9) {
        H h9 = this.f5883e;
        String str = AbstractC1527v.f17731a;
        h9.v(j9);
    }

    @Override // S0.l0
    public final void x(long j9) {
        H h9 = this.f5883e;
        String str = AbstractC1527v.f17731a;
        h9.x(j9);
    }
}
