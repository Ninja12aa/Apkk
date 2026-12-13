package C6;

import A6.m;
import C0.Z;
import C0.t0;
import C0.u0;
import C0.v0;
import D0.o;
import S0.J;
import S0.j0;
import v0.AbstractC1352O;
import v0.C1372o;
import y0.AbstractC1506a;
import y0.C1523r;

/* loaded from: classes.dex */
public final class d implements t0, u0 {

    /* renamed from: a, reason: collision with root package name */
    public int f1150a;

    /* renamed from: b, reason: collision with root package name */
    public j0 f1151b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1152c;

    /* renamed from: d, reason: collision with root package name */
    public long f1153d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f1154e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f1155f;

    public d(e eVar) {
        this.f1155f = eVar;
    }

    @Override // C0.t0
    public final Z C() {
        return null;
    }

    @Override // C0.t0
    public final void a() {
        AbstractC1506a.i(this.f1150a == 0);
    }

    @Override // C0.t0
    public final boolean b() {
        return true;
    }

    @Override // C0.t0
    public final void c(long j9, long j10) {
        if (j9 == this.f1153d) {
            this.f1154e++;
        } else {
            if (this.f1154e >= 3) {
                this.f1155f.P.post(new m(this, 5));
            }
            this.f1154e = 0;
        }
        this.f1153d = j9;
    }

    @Override // C0.t0
    public final void d() {
        AbstractC1506a.i(this.f1150a == 1);
        this.f1150a = 0;
        this.f1151b = null;
        this.f1152c = false;
    }

    @Override // C0.u0
    public final int e(C1372o c1372o) {
        return u0.A(0, 0, 0, 0);
    }

    @Override // C0.t0
    public final boolean f() {
        return true;
    }

    @Override // C0.t0, C0.u0
    public final int g() {
        return -2;
    }

    @Override // C0.t0, C0.u0
    public final String getName() {
        return "ObserverRenderer";
    }

    @Override // C0.t0
    public final int getState() {
        return this.f1150a;
    }

    @Override // C0.t0
    public final boolean i() {
        return true;
    }

    @Override // C0.t0
    public final void n(v0 v0Var, C1372o[] c1372oArr, j0 j0Var, boolean z8, boolean z9, long j9, long j10, J j11) {
        AbstractC1506a.i(this.f1150a == 0);
        this.f1150a = 1;
        u(c1372oArr, j0Var, j9, j10, j11);
    }

    @Override // C0.u0
    public final int o() {
        return 0;
    }

    @Override // C0.t0
    public final j0 r() {
        return this.f1151b;
    }

    @Override // C0.t0
    public final void start() {
        AbstractC1506a.i(this.f1150a == 1);
        this.f1150a = 2;
    }

    @Override // C0.t0
    public final void stop() {
        AbstractC1506a.i(this.f1150a == 2);
        this.f1150a = 1;
    }

    @Override // C0.t0
    public final void t() {
        this.f1152c = true;
    }

    @Override // C0.t0
    public final void u(C1372o[] c1372oArr, j0 j0Var, long j9, long j10, J j11) {
        AbstractC1506a.i(!this.f1152c);
        this.f1151b = j0Var;
    }

    @Override // C0.t0
    public final long w() {
        return Long.MIN_VALUE;
    }

    @Override // C0.t0
    public final void x(long j9) {
        this.f1152c = false;
    }

    @Override // C0.t0
    public final boolean y() {
        return this.f1152c;
    }

    @Override // C0.t0
    public final u0 E() {
        return this;
    }

    @Override // C0.t0
    public final void v() {
    }

    @Override // C0.t0
    public final void l(AbstractC1352O abstractC1352O) {
    }

    @Override // C0.p0
    public final void q(int i9, Object obj) {
    }

    @Override // C0.t0
    public final void B(int i9, o oVar, C1523r c1523r) {
    }
}
