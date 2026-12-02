package j$.util.stream;

import java.util.concurrent.CountedCompleter;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public final class u5 extends b {

    /* renamed from: j, reason: collision with root package name */
    public final a f12841j;

    /* renamed from: k, reason: collision with root package name */
    public final IntFunction f12842k;

    /* renamed from: l, reason: collision with root package name */
    public final long f12843l;

    /* renamed from: m, reason: collision with root package name */
    public final long f12844m;

    /* renamed from: n, reason: collision with root package name */
    public long f12845n;

    /* renamed from: o, reason: collision with root package name */
    public volatile boolean f12846o;

    @Override // j$.util.stream.b
    public final void f() {
        this.f12553i = true;
        if (this.f12846o) {
            d(u3.j0(this.f12841j.L0()));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e7, code lost:
    
        if (r2 >= r0) goto L49;
     */
    @Override // j$.util.stream.d, java.util.concurrent.CountedCompleter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCompletion(CountedCompleter countedCompleter) {
        u5 u5Var;
        e2 j02;
        d dVar = this.f12593d;
        if (dVar != null) {
            this.f12845n = ((u5) dVar).f12845n + ((u5) this.f12594e).f12845n;
            if (this.f12553i) {
                this.f12845n = 0L;
                j02 = u3.j0(this.f12841j.L0());
            } else {
                j02 = this.f12845n == 0 ? u3.j0(this.f12841j.L0()) : ((u5) this.f12593d).f12845n == 0 ? (e2) ((u5) this.f12594e).i() : u3.f0(this.f12841j.L0(), (e2) ((u5) this.f12593d).i(), (e2) ((u5) this.f12594e).i());
            }
            e2 e2Var = j02;
            if (b()) {
                e2Var = e2Var.j(this.f12843l, this.f12844m >= 0 ? Math.min(e2Var.count(), this.f12843l + this.f12844m) : this.f12845n, this.f12842k);
            }
            d(e2Var);
            this.f12846o = true;
        }
        if (this.f12844m >= 0 && !b()) {
            long j6 = this.f12843l + this.f12844m;
            long j7 = this.f12846o ? this.f12845n : j(j6);
            if (j7 < j6) {
                u5 u5Var2 = (u5) ((d) getCompleter());
                u5 u5Var3 = this;
                while (true) {
                    if (u5Var2 != null) {
                        if (u5Var3 == u5Var2.f12594e && (u5Var = (u5) u5Var2.f12593d) != null) {
                            long j8 = u5Var.j(j6) + j7;
                            if (j8 >= j6) {
                                break;
                            } else {
                                j7 = j8;
                            }
                        }
                        u5Var3 = u5Var2;
                        u5Var2 = (u5) ((d) u5Var2.getCompleter());
                    }
                }
            }
            g();
        }
        super.onCompletion(countedCompleter);
    }

    public u5(a aVar, u3 u3Var, j$.util.i1 i1Var, IntFunction intFunction, long j6, long j7) {
        super(u3Var, i1Var);
        this.f12841j = aVar;
        this.f12842k = intFunction;
        this.f12843l = j6;
        this.f12844m = j7;
    }

    public u5(u5 u5Var, j$.util.i1 i1Var) {
        super(u5Var, i1Var);
        this.f12841j = u5Var.f12841j;
        this.f12842k = u5Var.f12842k;
        this.f12843l = u5Var.f12843l;
        this.f12844m = u5Var.f12844m;
    }

    @Override // j$.util.stream.d
    public final d c(j$.util.i1 i1Var) {
        return new u5(this, i1Var);
    }

    @Override // j$.util.stream.b
    public final Object h() {
        return u3.j0(this.f12841j.L0());
    }

    @Override // j$.util.stream.d
    public final Object a() {
        if (b()) {
            z6 z6Var = z6.SIZED;
            a aVar = this.f12841j;
            int i6 = aVar.f12532j;
            int i7 = z6Var.f12926e;
            w1 A0 = this.f12841j.A0((i6 & i7) == i7 ? aVar.l0(this.f12591b) : -1L, this.f12842k);
            k5 P0 = this.f12841j.P0(((a) this.f12590a).f12535m, A0);
            u3 u3Var = this.f12590a;
            u3Var.h0(this.f12591b, u3Var.F0(P0));
            return A0.build();
        }
        w1 A02 = this.f12841j.A0(-1L, this.f12842k);
        if (this.f12843l == 0) {
            k5 P02 = this.f12841j.P0(((a) this.f12590a).f12535m, A02);
            u3 u3Var2 = this.f12590a;
            u3Var2.h0(this.f12591b, u3Var2.F0(P02));
        } else {
            this.f12590a.E0(this.f12591b, A02);
        }
        e2 build = A02.build();
        this.f12845n = build.count();
        this.f12846o = true;
        this.f12591b = null;
        return build;
    }

    public final long j(long j6) {
        if (this.f12846o) {
            return this.f12845n;
        }
        u5 u5Var = (u5) this.f12593d;
        u5 u5Var2 = (u5) this.f12594e;
        if (u5Var == null || u5Var2 == null) {
            return this.f12845n;
        }
        long j7 = u5Var.j(j6);
        return j7 >= j6 ? j7 : u5Var2.j(j6) + j7;
    }
}
