package C0;

import java.util.Objects;
import v0.AbstractC1352O;
import v0.C1371n;
import v0.C1372o;
import y0.AbstractC1506a;
import y0.C1523r;

/* renamed from: C0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0013f implements t0, u0 {

    /* renamed from: A, reason: collision with root package name */
    public boolean f848A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f849B;

    /* renamed from: D, reason: collision with root package name */
    public S0.J f851D;

    /* renamed from: E, reason: collision with root package name */
    public V0.p f852E;

    /* renamed from: b, reason: collision with root package name */
    public final int f854b;

    /* renamed from: d, reason: collision with root package name */
    public v0 f856d;

    /* renamed from: e, reason: collision with root package name */
    public int f857e;

    /* renamed from: f, reason: collision with root package name */
    public D0.o f858f;

    /* renamed from: t, reason: collision with root package name */
    public C1523r f859t;

    /* renamed from: u, reason: collision with root package name */
    public int f860u;

    /* renamed from: v, reason: collision with root package name */
    public S0.j0 f861v;

    /* renamed from: w, reason: collision with root package name */
    public C1372o[] f862w;

    /* renamed from: x, reason: collision with root package name */
    public long f863x;

    /* renamed from: y, reason: collision with root package name */
    public long f864y;

    /* renamed from: a, reason: collision with root package name */
    public final Object f853a = new Object();

    /* renamed from: c, reason: collision with root package name */
    public final A0.l f855c = new A0.l(3, false);

    /* renamed from: z, reason: collision with root package name */
    public long f865z = Long.MIN_VALUE;

    /* renamed from: C, reason: collision with root package name */
    public AbstractC1352O f850C = AbstractC1352O.f16803a;

    public AbstractC0013f(int i9) {
        this.f854b = i9;
    }

    @Override // C0.t0
    public final void B(int i9, D0.o oVar, C1523r c1523r) {
        this.f857e = i9;
        this.f858f = oVar;
        this.f859t = c1523r;
    }

    @Override // C0.t0
    public Z C() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0023p H(Exception exc, C1372o c1372o, boolean z8, int i9) {
        int i10;
        if (c1372o != null && !this.f849B) {
            this.f849B = true;
            try {
                i10 = e(c1372o) & 7;
            } catch (C0023p unused) {
            } finally {
                this.f849B = false;
            }
            return new C0023p(1, exc, i9, getName(), this.f857e, c1372o, c1372o != null ? 4 : i10, this.f851D, z8);
        }
        i10 = 4;
        return new C0023p(1, exc, i9, getName(), this.f857e, c1372o, c1372o != null ? 4 : i10, this.f851D, z8);
    }

    public abstract void I();

    public abstract void K(long j9, boolean z8);

    public final int Q(A0.l lVar, B0.g gVar, int i9) {
        S0.j0 j0Var = this.f861v;
        j0Var.getClass();
        int g2 = j0Var.g(lVar, gVar, i9);
        if (g2 == -4) {
            if (gVar.p(4)) {
                this.f865z = Long.MIN_VALUE;
                return this.f848A ? -4 : -3;
            }
            long j9 = gVar.f255t + this.f863x;
            gVar.f255t = j9;
            this.f865z = Math.max(this.f865z, j9);
            return g2;
        }
        if (g2 == -5) {
            C1372o c1372o = (C1372o) lVar.f51c;
            c1372o.getClass();
            long j10 = c1372o.f16975s;
            if (j10 != Long.MAX_VALUE) {
                C1371n a2 = c1372o.a();
                a2.f16935r = j10 + this.f863x;
                lVar.f51c = new C1372o(a2);
            }
        }
        return g2;
    }

    @Override // C0.t0
    public final void a() {
        AbstractC1506a.i(this.f860u == 0);
        this.f855c.I();
        M();
    }

    @Override // C0.t0
    public boolean b() {
        return i();
    }

    @Override // C0.t0
    public final void d() {
        AbstractC1506a.i(this.f860u == 1);
        this.f855c.I();
        this.f860u = 0;
        this.f861v = null;
        this.f862w = null;
        this.f848A = false;
        I();
        this.f851D = null;
    }

    @Override // C0.t0, C0.u0
    public final int g() {
        return this.f854b;
    }

    @Override // C0.t0
    public final int getState() {
        return this.f860u;
    }

    @Override // C0.u0
    public final void h() {
        synchronized (this.f853a) {
            this.f852E = null;
        }
    }

    @Override // C0.t0
    public final boolean i() {
        return this.f865z == Long.MIN_VALUE;
    }

    @Override // C0.u0
    public final void j(V0.p pVar) {
        synchronized (this.f853a) {
            this.f852E = pVar;
        }
    }

    @Override // C0.t0
    public final void l(AbstractC1352O abstractC1352O) {
        if (Objects.equals(this.f850C, abstractC1352O)) {
            return;
        }
        this.f850C = abstractC1352O;
    }

    @Override // C0.t0
    public final void n(v0 v0Var, C1372o[] c1372oArr, S0.j0 j0Var, boolean z8, boolean z9, long j9, long j10, S0.J j11) {
        AbstractC1506a.i(this.f860u == 0);
        this.f856d = v0Var;
        this.f851D = j11;
        this.f860u = 1;
        J(z8, z9);
        u(c1372oArr, j0Var, j9, j10, j11);
        this.f848A = false;
        this.f864y = j9;
        this.f865z = j9;
        K(j9, z8);
    }

    @Override // C0.u0
    public int o() {
        return 0;
    }

    @Override // C0.t0
    public final S0.j0 r() {
        return this.f861v;
    }

    @Override // C0.t0
    public final void release() {
        AbstractC1506a.i(this.f860u == 0);
        L();
    }

    @Override // C0.t0
    public final void start() {
        AbstractC1506a.i(this.f860u == 1);
        this.f860u = 2;
        N();
    }

    @Override // C0.t0
    public final void stop() {
        AbstractC1506a.i(this.f860u == 2);
        this.f860u = 1;
        O();
    }

    @Override // C0.t0
    public final void t() {
        this.f848A = true;
    }

    @Override // C0.t0
    public final void u(C1372o[] c1372oArr, S0.j0 j0Var, long j9, long j10, S0.J j11) {
        AbstractC1506a.i(!this.f848A);
        this.f861v = j0Var;
        this.f851D = j11;
        if (this.f865z == Long.MIN_VALUE) {
            this.f865z = j9;
        }
        this.f862w = c1372oArr;
        this.f863x = j10;
        P(c1372oArr, j9, j10, j11);
    }

    @Override // C0.t0
    public final void v() {
        S0.j0 j0Var = this.f861v;
        j0Var.getClass();
        j0Var.a();
    }

    @Override // C0.t0
    public final long w() {
        return this.f865z;
    }

    @Override // C0.t0
    public final void x(long j9) {
        this.f848A = false;
        this.f864y = j9;
        this.f865z = j9;
        K(j9, false);
    }

    @Override // C0.t0
    public final boolean y() {
        return this.f848A;
    }

    @Override // C0.t0
    public final u0 E() {
        return this;
    }

    public void L() {
    }

    public void M() {
    }

    public void N() {
    }

    public void O() {
    }

    public void J(boolean z8, boolean z9) {
    }

    @Override // C0.p0
    public void q(int i9, Object obj) {
    }

    public void P(C1372o[] c1372oArr, long j9, long j10, S0.J j11) {
    }
}
