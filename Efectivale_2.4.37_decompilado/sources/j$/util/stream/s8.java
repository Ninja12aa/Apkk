package j$.util.stream;

import java.util.concurrent.CountedCompleter;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public final class s8 extends d {

    /* renamed from: h, reason: collision with root package name */
    public final a f12808h;

    /* renamed from: i, reason: collision with root package name */
    public final IntFunction f12809i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f12810j;

    /* renamed from: k, reason: collision with root package name */
    public long f12811k;

    /* renamed from: l, reason: collision with root package name */
    public long f12812l;

    @Override // j$.util.stream.d, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        d dVar = this.f12593d;
        if (dVar != null) {
            if (this.f12810j) {
                s8 s8Var = (s8) dVar;
                long j6 = s8Var.f12812l;
                this.f12812l = j6;
                if (j6 == s8Var.f12811k) {
                    this.f12812l = j6 + ((s8) this.f12594e).f12812l;
                }
            }
            s8 s8Var2 = (s8) dVar;
            long j7 = s8Var2.f12811k;
            s8 s8Var3 = (s8) this.f12594e;
            this.f12811k = j7 + s8Var3.f12811k;
            e2 f02 = s8Var2.f12811k == 0 ? (e2) s8Var3.f12595f : s8Var3.f12811k == 0 ? (e2) s8Var2.f12595f : u3.f0(this.f12808h.L0(), (e2) ((s8) this.f12593d).f12595f, (e2) ((s8) this.f12594e).f12595f);
            if (b() && this.f12810j) {
                f02 = f02.j(this.f12812l, f02.count(), this.f12809i);
            }
            this.f12595f = f02;
        }
        super.onCompletion(countedCompleter);
    }

    public s8(a aVar, u3 u3Var, j$.util.i1 i1Var, IntFunction intFunction) {
        super(u3Var, i1Var);
        this.f12808h = aVar;
        this.f12809i = intFunction;
        this.f12810j = z6.ORDERED.k(((a) u3Var).f12535m);
    }

    public s8(s8 s8Var, j$.util.i1 i1Var) {
        super(s8Var, i1Var);
        this.f12808h = s8Var.f12808h;
        this.f12809i = s8Var.f12809i;
        this.f12810j = s8Var.f12810j;
    }

    @Override // j$.util.stream.d
    public final d c(j$.util.i1 i1Var) {
        return new s8(this, i1Var);
    }

    @Override // j$.util.stream.d
    public final Object a() {
        long j6;
        boolean b7 = b();
        if (!b7 && this.f12810j) {
            z6 z6Var = z6.SIZED;
            a aVar = this.f12808h;
            int i6 = aVar.f12532j;
            int i7 = z6Var.f12926e;
            if ((i6 & i7) == i7) {
                j6 = aVar.l0(this.f12591b);
                w1 A0 = this.f12590a.A0(j6, this.f12809i);
                r8 i8 = ((q8) this.f12808h).i(A0, (this.f12810j || b7) ? false : true);
                this.f12590a.E0(this.f12591b, i8);
                e2 build = A0.build();
                this.f12811k = build.count();
                this.f12812l = i8.h();
                return build;
            }
        }
        j6 = -1;
        w1 A02 = this.f12590a.A0(j6, this.f12809i);
        r8 i82 = ((q8) this.f12808h).i(A02, (this.f12810j || b7) ? false : true);
        this.f12590a.E0(this.f12591b, i82);
        e2 build2 = A02.build();
        this.f12811k = build2.count();
        this.f12812l = i82.h();
        return build2;
    }
}
