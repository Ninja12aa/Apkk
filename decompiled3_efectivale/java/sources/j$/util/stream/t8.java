package j$.util.stream;

import java.util.concurrent.CountedCompleter;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public final class t8 extends b {

    /* renamed from: j, reason: collision with root package name */
    public final a f12822j;

    /* renamed from: k, reason: collision with root package name */
    public final IntFunction f12823k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f12824l;

    /* renamed from: m, reason: collision with root package name */
    public long f12825m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f12826n;

    /* renamed from: o, reason: collision with root package name */
    public volatile boolean f12827o;

    @Override // j$.util.stream.b
    public final void f() {
        this.f12550i = true;
        if (this.f12824l && this.f12827o) {
            d(u3.j0(this.f12822j.L0()));
        }
    }

    @Override // j$.util.stream.d, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        Object f02;
        d dVar = this.f12590d;
        if (dVar != null) {
            this.f12826n = ((t8) dVar).f12826n | ((t8) this.f12591e).f12826n;
            if (this.f12824l && this.f12550i) {
                this.f12825m = 0L;
                f02 = u3.j0(this.f12822j.L0());
            } else {
                if (this.f12824l) {
                    t8 t8Var = (t8) this.f12590d;
                    if (t8Var.f12826n) {
                        this.f12825m = t8Var.f12825m;
                        f02 = (e2) t8Var.i();
                    }
                }
                t8 t8Var2 = (t8) this.f12590d;
                long j6 = t8Var2.f12825m;
                t8 t8Var3 = (t8) this.f12591e;
                this.f12825m = j6 + t8Var3.f12825m;
                if (t8Var2.f12825m == 0) {
                    f02 = (e2) t8Var3.i();
                } else if (t8Var3.f12825m == 0) {
                    f02 = (e2) t8Var2.i();
                } else {
                    f02 = u3.f0(this.f12822j.L0(), (e2) ((t8) this.f12590d).i(), (e2) ((t8) this.f12591e).i());
                }
            }
            d(f02);
        }
        this.f12827o = true;
        super.onCompletion(countedCompleter);
    }

    public t8(a aVar, u3 u3Var, j$.util.i1 i1Var, IntFunction intFunction) {
        super(u3Var, i1Var);
        this.f12822j = aVar;
        this.f12823k = intFunction;
        this.f12824l = z6.ORDERED.k(((a) u3Var).f12532m);
    }

    public t8(t8 t8Var, j$.util.i1 i1Var) {
        super(t8Var, i1Var);
        this.f12822j = t8Var.f12822j;
        this.f12823k = t8Var.f12823k;
        this.f12824l = t8Var.f12824l;
    }

    @Override // j$.util.stream.d
    public final d c(j$.util.i1 i1Var) {
        return new t8(this, i1Var);
    }

    @Override // j$.util.stream.b
    public final Object h() {
        return u3.j0(this.f12822j.L0());
    }

    @Override // j$.util.stream.d
    public final Object a() {
        w1 A0 = this.f12587a.A0(-1L, this.f12823k);
        k5 P0 = this.f12822j.P0(((a) this.f12587a).f12532m, A0);
        u3 u3Var = this.f12587a;
        boolean h02 = u3Var.h0(this.f12588b, u3Var.F0(P0));
        this.f12826n = h02;
        if (h02) {
            g();
        }
        e2 build = A0.build();
        this.f12825m = build.count();
        return build;
    }
}
