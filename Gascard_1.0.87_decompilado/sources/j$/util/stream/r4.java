package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.CountedCompleter;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public final class r4 extends AbstractC1246f {

    /* renamed from: h, reason: collision with root package name */
    public final AbstractC1231c f11257h;

    /* renamed from: i, reason: collision with root package name */
    public final IntFunction f11258i;
    public final boolean j;

    /* renamed from: k, reason: collision with root package name */
    public long f11259k;

    /* renamed from: l, reason: collision with root package name */
    public long f11260l;

    @Override // j$.util.stream.AbstractC1246f, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        AbstractC1246f abstractC1246f = this.f11163d;
        if (abstractC1246f != null) {
            if (this.j) {
                r4 r4Var = (r4) abstractC1246f;
                long j = r4Var.f11260l;
                this.f11260l = j;
                if (j == r4Var.f11259k) {
                    this.f11260l = j + ((r4) this.f11164e).f11260l;
                }
            }
            r4 r4Var2 = (r4) abstractC1246f;
            long j6 = r4Var2.f11259k;
            r4 r4Var3 = (r4) this.f11164e;
            this.f11259k = j6 + r4Var3.f11259k;
            W0 n6 = r4Var2.f11259k == 0 ? (W0) r4Var3.f11165f : r4Var3.f11259k == 0 ? (W0) r4Var2.f11165f : N1.n(this.f11257h.T(), (W0) ((r4) this.f11163d).f11165f, (W0) ((r4) this.f11164e).f11165f);
            if (b() && this.j) {
                n6 = n6.a(this.f11260l, n6.count(), this.f11258i);
            }
            this.f11165f = n6;
        }
        super.onCompletion(countedCompleter);
    }

    public r4(AbstractC1231c abstractC1231c, N1 n12, Spliterator spliterator, IntFunction intFunction) {
        super(n12, spliterator);
        this.f11257h = abstractC1231c;
        this.f11258i = intFunction;
        this.j = EnumC1324u3.ORDERED.I(((AbstractC1231c) n12).f11123m);
    }

    public r4(r4 r4Var, Spliterator spliterator) {
        super(r4Var, spliterator);
        this.f11257h = r4Var.f11257h;
        this.f11258i = r4Var.f11258i;
        this.j = r4Var.j;
    }

    @Override // j$.util.stream.AbstractC1246f
    public final AbstractC1246f c(Spliterator spliterator) {
        return new r4(this, spliterator);
    }

    @Override // j$.util.stream.AbstractC1246f
    public final Object a() {
        long j;
        boolean b6 = b();
        if (!b6 && this.j) {
            EnumC1324u3 enumC1324u3 = EnumC1324u3.SIZED;
            AbstractC1231c abstractC1231c = this.f11257h;
            int i6 = abstractC1231c.j;
            int i7 = enumC1324u3.f11302e;
            if ((i6 & i7) == i7) {
                j = abstractC1231c.t(this.f11161b);
                O0 I4 = this.f11160a.I(j, this.f11258i);
                q4 c6 = ((p4) this.f11257h).c(I4, (this.j || b6) ? false : true);
                this.f11160a.M(this.f11161b, c6);
                W0 build = I4.build();
                this.f11259k = build.count();
                this.f11260l = c6.k();
                return build;
            }
        }
        j = -1;
        O0 I42 = this.f11160a.I(j, this.f11258i);
        q4 c62 = ((p4) this.f11257h).c(I42, (this.j || b6) ? false : true);
        this.f11160a.M(this.f11161b, c62);
        W0 build2 = I42.build();
        this.f11259k = build2.count();
        this.f11260l = c62.k();
        return build2;
    }
}
