package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.CountedCompleter;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public final class s4 extends AbstractC1236d {
    public final AbstractC1231c j;

    /* renamed from: k, reason: collision with root package name */
    public final IntFunction f11267k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f11268l;

    /* renamed from: m, reason: collision with root package name */
    public long f11269m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f11270n;

    /* renamed from: o, reason: collision with root package name */
    public volatile boolean f11271o;

    @Override // j$.util.stream.AbstractC1236d
    public final void f() {
        this.f11136i = true;
        if (this.f11268l && this.f11271o) {
            d(N1.r(this.j.T()));
        }
    }

    @Override // j$.util.stream.AbstractC1246f, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        Object n6;
        AbstractC1246f abstractC1246f = this.f11163d;
        if (abstractC1246f != null) {
            this.f11270n = ((s4) abstractC1246f).f11270n | ((s4) this.f11164e).f11270n;
            if (this.f11268l && this.f11136i) {
                this.f11269m = 0L;
                n6 = N1.r(this.j.T());
            } else {
                if (this.f11268l) {
                    s4 s4Var = (s4) this.f11163d;
                    if (s4Var.f11270n) {
                        this.f11269m = s4Var.f11269m;
                        n6 = (W0) s4Var.i();
                    }
                }
                s4 s4Var2 = (s4) this.f11163d;
                long j = s4Var2.f11269m;
                s4 s4Var3 = (s4) this.f11164e;
                this.f11269m = j + s4Var3.f11269m;
                if (s4Var2.f11269m == 0) {
                    n6 = (W0) s4Var3.i();
                } else if (s4Var3.f11269m == 0) {
                    n6 = (W0) s4Var2.i();
                } else {
                    n6 = N1.n(this.j.T(), (W0) ((s4) this.f11163d).i(), (W0) ((s4) this.f11164e).i());
                }
            }
            d(n6);
        }
        this.f11271o = true;
        super.onCompletion(countedCompleter);
    }

    public s4(AbstractC1231c abstractC1231c, N1 n12, Spliterator spliterator, IntFunction intFunction) {
        super(n12, spliterator);
        this.j = abstractC1231c;
        this.f11267k = intFunction;
        this.f11268l = EnumC1324u3.ORDERED.I(((AbstractC1231c) n12).f11123m);
    }

    public s4(s4 s4Var, Spliterator spliterator) {
        super(s4Var, spliterator);
        this.j = s4Var.j;
        this.f11267k = s4Var.f11267k;
        this.f11268l = s4Var.f11268l;
    }

    @Override // j$.util.stream.AbstractC1246f
    public final AbstractC1246f c(Spliterator spliterator) {
        return new s4(this, spliterator);
    }

    @Override // j$.util.stream.AbstractC1236d
    public final Object h() {
        return N1.r(this.j.T());
    }

    @Override // j$.util.stream.AbstractC1246f
    public final Object a() {
        O0 I4 = this.f11160a.I(-1L, this.f11267k);
        D2 X6 = this.j.X(((AbstractC1231c) this.f11160a).f11123m, I4);
        N1 n12 = this.f11160a;
        boolean p6 = n12.p(this.f11161b, n12.N(X6));
        this.f11270n = p6;
        if (p6) {
            g();
        }
        W0 build = I4.build();
        this.f11269m = build.count();
        return build;
    }
}
