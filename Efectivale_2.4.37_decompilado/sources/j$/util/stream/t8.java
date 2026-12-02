package j$.util.stream;

import java.util.concurrent.CountedCompleter;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public final class t8 extends b {

    /* renamed from: j, reason: collision with root package name */
    public final a f12825j;

    /* renamed from: k, reason: collision with root package name */
    public final IntFunction f12826k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f12827l;

    /* renamed from: m, reason: collision with root package name */
    public long f12828m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f12829n;

    /* renamed from: o, reason: collision with root package name */
    public volatile boolean f12830o;

    @Override // j$.util.stream.b
    public final void f() {
        this.f12553i = true;
        if (this.f12827l && this.f12830o) {
            d(u3.j0(this.f12825j.L0()));
        }
    }

    @Override // j$.util.stream.d, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        Object f02;
        d dVar = this.f12593d;
        if (dVar != null) {
            this.f12829n = ((t8) dVar).f12829n | ((t8) this.f12594e).f12829n;
            if (this.f12827l && this.f12553i) {
                this.f12828m = 0L;
                f02 = u3.j0(this.f12825j.L0());
            } else {
                if (this.f12827l) {
                    t8 t8Var = (t8) this.f12593d;
                    if (t8Var.f12829n) {
                        this.f12828m = t8Var.f12828m;
                        f02 = (e2) t8Var.i();
                    }
                }
                t8 t8Var2 = (t8) this.f12593d;
                long j6 = t8Var2.f12828m;
                t8 t8Var3 = (t8) this.f12594e;
                this.f12828m = j6 + t8Var3.f12828m;
                if (t8Var2.f12828m == 0) {
                    f02 = (e2) t8Var3.i();
                } else if (t8Var3.f12828m == 0) {
                    f02 = (e2) t8Var2.i();
                } else {
                    f02 = u3.f0(this.f12825j.L0(), (e2) ((t8) this.f12593d).i(), (e2) ((t8) this.f12594e).i());
                }
            }
            d(f02);
        }
        this.f12830o = true;
        super.onCompletion(countedCompleter);
    }

    public t8(a aVar, u3 u3Var, j$.util.i1 i1Var, IntFunction intFunction) {
        super(u3Var, i1Var);
        this.f12825j = aVar;
        this.f12826k = intFunction;
        this.f12827l = z6.ORDERED.k(((a) u3Var).f12535m);
    }

    public t8(t8 t8Var, j$.util.i1 i1Var) {
        super(t8Var, i1Var);
        this.f12825j = t8Var.f12825j;
        this.f12826k = t8Var.f12826k;
        this.f12827l = t8Var.f12827l;
    }

    @Override // j$.util.stream.d
    public final d c(j$.util.i1 i1Var) {
        return new t8(this, i1Var);
    }

    @Override // j$.util.stream.b
    public final Object h() {
        return u3.j0(this.f12825j.L0());
    }

    @Override // j$.util.stream.d
    public final Object a() {
        w1 A0 = this.f12590a.A0(-1L, this.f12826k);
        k5 P0 = this.f12825j.P0(((a) this.f12590a).f12535m, A0);
        u3 u3Var = this.f12590a;
        boolean h02 = u3Var.h0(this.f12591b, u3Var.F0(P0));
        this.f12829n = h02;
        if (h02) {
            g();
        }
        e2 build = A0.build();
        this.f12828m = build.count();
        return build;
    }
}
