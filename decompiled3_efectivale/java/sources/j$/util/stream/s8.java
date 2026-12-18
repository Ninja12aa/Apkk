package j$.util.stream;

import java.util.concurrent.CountedCompleter;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public final class s8 extends d {

    /* renamed from: h, reason: collision with root package name */
    public final a f12805h;

    /* renamed from: i, reason: collision with root package name */
    public final IntFunction f12806i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f12807j;

    /* renamed from: k, reason: collision with root package name */
    public long f12808k;

    /* renamed from: l, reason: collision with root package name */
    public long f12809l;

    @Override // j$.util.stream.d, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        d dVar = this.f12590d;
        if (dVar != null) {
            if (this.f12807j) {
                s8 s8Var = (s8) dVar;
                long j6 = s8Var.f12809l;
                this.f12809l = j6;
                if (j6 == s8Var.f12808k) {
                    this.f12809l = j6 + ((s8) this.f12591e).f12809l;
                }
            }
            s8 s8Var2 = (s8) dVar;
            long j7 = s8Var2.f12808k;
            s8 s8Var3 = (s8) this.f12591e;
            this.f12808k = j7 + s8Var3.f12808k;
            e2 f02 = s8Var2.f12808k == 0 ? (e2) s8Var3.f12592f : s8Var3.f12808k == 0 ? (e2) s8Var2.f12592f : u3.f0(this.f12805h.L0(), (e2) ((s8) this.f12590d).f12592f, (e2) ((s8) this.f12591e).f12592f);
            if (b() && this.f12807j) {
                f02 = f02.j(this.f12809l, f02.count(), this.f12806i);
            }
            this.f12592f = f02;
        }
        super.onCompletion(countedCompleter);
    }

    public s8(a aVar, u3 u3Var, j$.util.i1 i1Var, IntFunction intFunction) {
        super(u3Var, i1Var);
        this.f12805h = aVar;
        this.f12806i = intFunction;
        this.f12807j = z6.ORDERED.k(((a) u3Var).f12532m);
    }

    public s8(s8 s8Var, j$.util.i1 i1Var) {
        super(s8Var, i1Var);
        this.f12805h = s8Var.f12805h;
        this.f12806i = s8Var.f12806i;
        this.f12807j = s8Var.f12807j;
    }

    @Override // j$.util.stream.d
    public final d c(j$.util.i1 i1Var) {
        return new s8(this, i1Var);
    }

    @Override // j$.util.stream.d
    public final Object a() {
        long j6;
        boolean b7 = b();
        if (!b7 && this.f12807j) {
            z6 z6Var = z6.SIZED;
            a aVar = this.f12805h;
            int i6 = aVar.f12529j;
            int i7 = z6Var.f12923e;
            if ((i6 & i7) == i7) {
                j6 = aVar.l0(this.f12588b);
                w1 A0 = this.f12587a.A0(j6, this.f12806i);
                r8 i8 = ((q8) this.f12805h).i(A0, (this.f12807j || b7) ? false : true);
                this.f12587a.E0(this.f12588b, i8);
                e2 build = A0.build();
                this.f12808k = build.count();
                this.f12809l = i8.h();
                return build;
            }
        }
        j6 = -1;
        w1 A02 = this.f12587a.A0(j6, this.f12806i);
        r8 i82 = ((q8) this.f12805h).i(A02, (this.f12807j || b7) ? false : true);
        this.f12587a.E0(this.f12588b, i82);
        e2 build2 = A02.build();
        this.f12808k = build2.count();
        this.f12809l = i82.h();
        return build2;
    }
}
