package j$.util.stream;

import j$.util.Spliterator;
import java.util.Objects;
import java.util.function.IntFunction;
import java.util.function.Supplier;

/* renamed from: j$.util.stream.c, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1231c extends N1 implements InterfaceC1261i {

    /* renamed from: h, reason: collision with root package name */
    public final AbstractC1231c f11119h;

    /* renamed from: i, reason: collision with root package name */
    public final AbstractC1231c f11120i;
    public final int j;

    /* renamed from: k, reason: collision with root package name */
    public final AbstractC1231c f11121k;

    /* renamed from: l, reason: collision with root package name */
    public int f11122l;

    /* renamed from: m, reason: collision with root package name */
    public int f11123m;

    /* renamed from: n, reason: collision with root package name */
    public j$.util.E f11124n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f11125o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f11126p;

    /* renamed from: q, reason: collision with root package name */
    public Runnable f11127q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f11128r;

    public abstract W0 R(AbstractC1231c abstractC1231c, Spliterator spliterator, boolean z3, IntFunction intFunction);

    public abstract boolean S(Spliterator spliterator, D2 d22);

    public abstract EnumC1329v3 T();

    public abstract boolean W();

    public abstract D2 X(int i6, D2 d22);

    public abstract Spliterator a0(AbstractC1231c abstractC1231c, Supplier supplier, boolean z3);

    public AbstractC1231c(j$.util.E e5, int i6, boolean z3) {
        this.f11120i = null;
        this.f11124n = e5;
        this.f11119h = this;
        int i7 = EnumC1324u3.f11283g & i6;
        this.j = i7;
        this.f11123m = (~(i7 << 1)) & EnumC1324u3.f11287l;
        this.f11122l = 0;
        this.f11128r = z3;
    }

    public AbstractC1231c(AbstractC1231c abstractC1231c, int i6) {
        if (abstractC1231c.f11125o) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        abstractC1231c.f11125o = true;
        abstractC1231c.f11121k = this;
        this.f11120i = abstractC1231c;
        this.j = EnumC1324u3.f11284h & i6;
        this.f11123m = EnumC1324u3.s(i6, abstractC1231c.f11123m);
        AbstractC1231c abstractC1231c2 = abstractC1231c.f11119h;
        this.f11119h = abstractC1231c2;
        if (W()) {
            abstractC1231c2.f11126p = true;
        }
        this.f11122l = abstractC1231c.f11122l + 1;
    }

    public final Object P(b4 b4Var) {
        if (this.f11125o) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        this.f11125o = true;
        if (this.f11119h.f11128r) {
            return b4Var.d(this, Y(b4Var.e()));
        }
        return b4Var.a(this, Y(b4Var.e()));
    }

    public final W0 Q(IntFunction intFunction) {
        if (this.f11125o) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        this.f11125o = true;
        if (this.f11119h.f11128r && this.f11120i != null && W()) {
            this.f11122l = 0;
            AbstractC1231c abstractC1231c = this.f11120i;
            return U(abstractC1231c, abstractC1231c.Y(0), intFunction);
        }
        return s(Y(0), true, intFunction);
    }

    public final Spliterator Z() {
        AbstractC1231c abstractC1231c = this.f11119h;
        if (this != abstractC1231c) {
            throw new IllegalStateException();
        }
        if (this.f11125o) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        this.f11125o = true;
        j$.util.E e5 = abstractC1231c.f11124n;
        if (e5 != null) {
            abstractC1231c.f11124n = null;
            return e5;
        }
        throw new IllegalStateException("source already consumed or closed");
    }

    public final InterfaceC1261i sequential() {
        this.f11119h.f11128r = false;
        return this;
    }

    public final InterfaceC1261i parallel() {
        this.f11119h.f11128r = true;
        return this;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f11125o = true;
        this.f11124n = null;
        AbstractC1231c abstractC1231c = this.f11119h;
        Runnable runnable = abstractC1231c.f11127q;
        if (runnable != null) {
            abstractC1231c.f11127q = null;
            runnable.run();
        }
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final InterfaceC1261i onClose(Runnable runnable) {
        if (this.f11125o) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        Objects.requireNonNull(runnable);
        AbstractC1231c abstractC1231c = this.f11119h;
        Runnable runnable2 = abstractC1231c.f11127q;
        if (runnable2 != null) {
            runnable = new a4(runnable2, runnable);
        }
        abstractC1231c.f11127q = runnable;
        return this;
    }

    public Spliterator spliterator() {
        if (this.f11125o) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        this.f11125o = true;
        AbstractC1231c abstractC1231c = this.f11119h;
        if (this == abstractC1231c) {
            j$.util.E e5 = abstractC1231c.f11124n;
            if (e5 != null) {
                abstractC1231c.f11124n = null;
                return e5;
            }
            throw new IllegalStateException("source already consumed or closed");
        }
        return a0(this, new C1221a(this, 0), abstractC1231c.f11128r);
    }

    @Override // j$.util.stream.InterfaceC1261i
    public final boolean isParallel() {
        return this.f11119h.f11128r;
    }

    @Override // j$.util.stream.N1
    public final W0 s(Spliterator spliterator, boolean z3, IntFunction intFunction) {
        if (this.f11119h.f11128r) {
            return R(this, spliterator, z3, intFunction);
        }
        O0 I4 = I(t(spliterator), intFunction);
        M(spliterator, I4);
        return I4.build();
    }

    public final Spliterator Y(int i6) {
        int i7;
        int i8;
        AbstractC1231c abstractC1231c = this.f11119h;
        Spliterator spliterator = abstractC1231c.f11124n;
        if (spliterator != null) {
            abstractC1231c.f11124n = null;
            if (abstractC1231c.f11128r && abstractC1231c.f11126p) {
                AbstractC1231c abstractC1231c2 = abstractC1231c.f11121k;
                int i9 = 1;
                while (abstractC1231c != this) {
                    int i10 = abstractC1231c2.j;
                    if (abstractC1231c2.W()) {
                        if (EnumC1324u3.SHORT_CIRCUIT.I(i10)) {
                            i10 &= ~EnumC1324u3.f11296u;
                        }
                        spliterator = abstractC1231c2.V(abstractC1231c, spliterator);
                        if (spliterator.hasCharacteristics(64)) {
                            i7 = (~EnumC1324u3.f11295t) & i10;
                            i8 = EnumC1324u3.f11294s;
                        } else {
                            i7 = (~EnumC1324u3.f11294s) & i10;
                            i8 = EnumC1324u3.f11295t;
                        }
                        i10 = i7 | i8;
                        i9 = 0;
                    }
                    int i11 = i9 + 1;
                    abstractC1231c2.f11122l = i9;
                    abstractC1231c2.f11123m = EnumC1324u3.s(i10, abstractC1231c.f11123m);
                    AbstractC1231c abstractC1231c3 = abstractC1231c2;
                    abstractC1231c2 = abstractC1231c2.f11121k;
                    abstractC1231c = abstractC1231c3;
                    i9 = i11;
                }
            }
            if (i6 != 0) {
                this.f11123m = EnumC1324u3.s(i6, this.f11123m);
            }
            return spliterator;
        }
        throw new IllegalStateException("source already consumed or closed");
    }

    @Override // j$.util.stream.N1
    public final long t(Spliterator spliterator) {
        if (EnumC1324u3.SIZED.I(this.f11123m)) {
            return spliterator.getExactSizeIfKnown();
        }
        return -1L;
    }

    @Override // j$.util.stream.N1
    public final D2 M(Spliterator spliterator, D2 d22) {
        Objects.requireNonNull(d22);
        o(spliterator, N(d22));
        return d22;
    }

    @Override // j$.util.stream.N1
    public final void o(Spliterator spliterator, D2 d22) {
        Objects.requireNonNull(d22);
        if (!EnumC1324u3.SHORT_CIRCUIT.I(this.f11123m)) {
            d22.f(spliterator.getExactSizeIfKnown());
            spliterator.forEachRemaining(d22);
            d22.end();
            return;
        }
        p(spliterator, d22);
    }

    @Override // j$.util.stream.N1
    public final boolean p(Spliterator spliterator, D2 d22) {
        AbstractC1231c abstractC1231c = this;
        while (abstractC1231c.f11122l > 0) {
            abstractC1231c = abstractC1231c.f11120i;
        }
        d22.f(spliterator.getExactSizeIfKnown());
        boolean S2 = abstractC1231c.S(spliterator, d22);
        d22.end();
        return S2;
    }

    @Override // j$.util.stream.N1
    public final D2 N(D2 d22) {
        Objects.requireNonNull(d22);
        for (AbstractC1231c abstractC1231c = this; abstractC1231c.f11122l > 0; abstractC1231c = abstractC1231c.f11120i) {
            d22 = abstractC1231c.X(abstractC1231c.f11120i.f11123m, d22);
        }
        return d22;
    }

    @Override // j$.util.stream.N1
    public final Spliterator O(Spliterator spliterator) {
        return this.f11122l == 0 ? spliterator : a0(this, new C1221a(spliterator, 1), this.f11119h.f11128r);
    }

    public W0 U(N1 n12, Spliterator spliterator, IntFunction intFunction) {
        throw new UnsupportedOperationException("Parallel evaluation is not supported");
    }

    public Spliterator V(AbstractC1231c abstractC1231c, Spliterator spliterator) {
        return U(abstractC1231c, spliterator, new C1226b(0)).spliterator();
    }
}
