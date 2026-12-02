package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.CountedCompleter;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public final class N2 extends AbstractC1236d {
    public final AbstractC1231c j;

    /* renamed from: k, reason: collision with root package name */
    public final IntFunction f11004k;

    /* renamed from: l, reason: collision with root package name */
    public final long f11005l;

    /* renamed from: m, reason: collision with root package name */
    public final long f11006m;

    /* renamed from: n, reason: collision with root package name */
    public long f11007n;

    /* renamed from: o, reason: collision with root package name */
    public volatile boolean f11008o;

    @Override // j$.util.stream.AbstractC1236d
    public final void f() {
        this.f11136i = true;
        if (this.f11008o) {
            d(N1.r(this.j.T()));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e7, code lost:
    
        if (r2 >= r0) goto L49;
     */
    @Override // j$.util.stream.AbstractC1246f, java.util.concurrent.CountedCompleter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCompletion(CountedCompleter countedCompleter) {
        N2 n22;
        W0 r6;
        AbstractC1246f abstractC1246f = this.f11163d;
        if (abstractC1246f != null) {
            this.f11007n = ((N2) abstractC1246f).f11007n + ((N2) this.f11164e).f11007n;
            if (this.f11136i) {
                this.f11007n = 0L;
                r6 = N1.r(this.j.T());
            } else {
                r6 = this.f11007n == 0 ? N1.r(this.j.T()) : ((N2) this.f11163d).f11007n == 0 ? (W0) ((N2) this.f11164e).i() : N1.n(this.j.T(), (W0) ((N2) this.f11163d).i(), (W0) ((N2) this.f11164e).i());
            }
            W0 w02 = r6;
            if (b()) {
                w02 = w02.a(this.f11005l, this.f11006m >= 0 ? Math.min(w02.count(), this.f11005l + this.f11006m) : this.f11007n, this.f11004k);
            }
            d(w02);
            this.f11008o = true;
        }
        if (this.f11006m >= 0 && !b()) {
            long j = this.f11005l + this.f11006m;
            long j6 = this.f11008o ? this.f11007n : j(j);
            if (j6 < j) {
                N2 n23 = (N2) ((AbstractC1246f) getCompleter());
                N2 n24 = this;
                while (true) {
                    if (n23 != null) {
                        if (n24 == n23.f11164e && (n22 = (N2) n23.f11163d) != null) {
                            long j7 = n22.j(j) + j6;
                            if (j7 >= j) {
                                break;
                            } else {
                                j6 = j7;
                            }
                        }
                        n24 = n23;
                        n23 = (N2) ((AbstractC1246f) n23.getCompleter());
                    }
                }
            }
            g();
        }
        super.onCompletion(countedCompleter);
    }

    public N2(AbstractC1231c abstractC1231c, N1 n12, Spliterator spliterator, IntFunction intFunction, long j, long j6) {
        super(n12, spliterator);
        this.j = abstractC1231c;
        this.f11004k = intFunction;
        this.f11005l = j;
        this.f11006m = j6;
    }

    public N2(N2 n22, Spliterator spliterator) {
        super(n22, spliterator);
        this.j = n22.j;
        this.f11004k = n22.f11004k;
        this.f11005l = n22.f11005l;
        this.f11006m = n22.f11006m;
    }

    @Override // j$.util.stream.AbstractC1246f
    public final AbstractC1246f c(Spliterator spliterator) {
        return new N2(this, spliterator);
    }

    @Override // j$.util.stream.AbstractC1236d
    public final Object h() {
        return N1.r(this.j.T());
    }

    @Override // j$.util.stream.AbstractC1246f
    public final Object a() {
        if (b()) {
            EnumC1324u3 enumC1324u3 = EnumC1324u3.SIZED;
            AbstractC1231c abstractC1231c = this.j;
            int i6 = abstractC1231c.j;
            int i7 = enumC1324u3.f11302e;
            O0 I4 = this.j.I((i6 & i7) == i7 ? abstractC1231c.t(this.f11161b) : -1L, this.f11004k);
            D2 X6 = this.j.X(((AbstractC1231c) this.f11160a).f11123m, I4);
            N1 n12 = this.f11160a;
            n12.p(this.f11161b, n12.N(X6));
            return I4.build();
        }
        O0 I5 = this.j.I(-1L, this.f11004k);
        if (this.f11005l == 0) {
            D2 X7 = this.j.X(((AbstractC1231c) this.f11160a).f11123m, I5);
            N1 n13 = this.f11160a;
            n13.p(this.f11161b, n13.N(X7));
        } else {
            this.f11160a.M(this.f11161b, I5);
        }
        W0 build = I5.build();
        this.f11007n = build.count();
        this.f11008o = true;
        this.f11161b = null;
        return build;
    }

    public final long j(long j) {
        if (this.f11008o) {
            return this.f11007n;
        }
        N2 n22 = (N2) this.f11163d;
        N2 n23 = (N2) this.f11164e;
        if (n22 == null || n23 == null) {
            return this.f11007n;
        }
        long j6 = n22.j(j);
        return j6 >= j ? j6 : n23.j(j) + j6;
    }
}
