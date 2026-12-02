package j$.util.stream;

import j$.util.Objects;
import java.util.function.IntFunction;
import java.util.function.Supplier;

/* loaded from: classes2.dex */
public abstract class a extends u3 implements g {

    /* renamed from: h, reason: collision with root package name */
    public final a f12530h;

    /* renamed from: i, reason: collision with root package name */
    public final a f12531i;

    /* renamed from: j, reason: collision with root package name */
    public final int f12532j;

    /* renamed from: k, reason: collision with root package name */
    public final a f12533k;

    /* renamed from: l, reason: collision with root package name */
    public int f12534l;

    /* renamed from: m, reason: collision with root package name */
    public int f12535m;

    /* renamed from: n, reason: collision with root package name */
    public j$.util.i1 f12536n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f12537o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f12538p;

    /* renamed from: q, reason: collision with root package name */
    public Runnable f12539q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f12540r;

    public abstract e2 J0(a aVar, j$.util.i1 i1Var, boolean z6, IntFunction intFunction);

    public abstract boolean K0(j$.util.i1 i1Var, k5 k5Var);

    public abstract a7 L0();

    public abstract boolean O0();

    public abstract k5 P0(int i6, k5 k5Var);

    public abstract j$.util.i1 S0(a aVar, Supplier supplier, boolean z6);

    public a(j$.util.i1 i1Var, int i6, boolean z6) {
        this.f12531i = null;
        this.f12536n = i1Var;
        this.f12530h = this;
        int i7 = z6.f12906g & i6;
        this.f12532j = i7;
        this.f12535m = (~(i7 << 1)) & z6.f12911l;
        this.f12534l = 0;
        this.f12540r = z6;
    }

    public a(a aVar, int i6) {
        if (aVar.f12537o) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        aVar.f12537o = true;
        aVar.f12533k = this;
        this.f12531i = aVar;
        this.f12532j = z6.f12907h & i6;
        this.f12535m = z6.h(i6, aVar.f12535m);
        a aVar2 = aVar.f12530h;
        this.f12530h = aVar2;
        if (O0()) {
            aVar2.f12538p = true;
        }
        this.f12534l = aVar.f12534l + 1;
    }

    public final Object H0(f8 f8Var) {
        if (this.f12537o) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        this.f12537o = true;
        if (this.f12530h.f12540r) {
            return f8Var.j(this, Q0(f8Var.w()));
        }
        return f8Var.f(this, Q0(f8Var.w()));
    }

    public final e2 I0(IntFunction intFunction) {
        if (this.f12537o) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        this.f12537o = true;
        if (this.f12530h.f12540r && this.f12531i != null && O0()) {
            this.f12534l = 0;
            a aVar = this.f12531i;
            return M0(aVar, aVar.Q0(0), intFunction);
        }
        return k0(Q0(0), true, intFunction);
    }

    public final j$.util.i1 R0() {
        a aVar = this.f12530h;
        if (this != aVar) {
            throw new IllegalStateException();
        }
        if (this.f12537o) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        this.f12537o = true;
        j$.util.i1 i1Var = aVar.f12536n;
        if (i1Var != null) {
            aVar.f12536n = null;
            return i1Var;
        }
        throw new IllegalStateException("source already consumed or closed");
    }

    @Override // j$.util.stream.g
    public final g sequential() {
        this.f12530h.f12540r = false;
        return this;
    }

    @Override // j$.util.stream.g
    public final g parallel() {
        this.f12530h.f12540r = true;
        return this;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f12537o = true;
        this.f12536n = null;
        a aVar = this.f12530h;
        Runnable runnable = aVar.f12539q;
        if (runnable != null) {
            aVar.f12539q = null;
            runnable.run();
        }
    }

    @Override // j$.util.stream.g
    public final g onClose(Runnable runnable) {
        if (this.f12537o) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        Objects.requireNonNull(runnable);
        a aVar = this.f12530h;
        Runnable runnable2 = aVar.f12539q;
        if (runnable2 != null) {
            runnable = new e8(runnable2, runnable);
        }
        aVar.f12539q = runnable;
        return this;
    }

    @Override // j$.util.stream.g
    public j$.util.i1 spliterator() {
        if (this.f12537o) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        this.f12537o = true;
        a aVar = this.f12530h;
        if (this == aVar) {
            j$.util.i1 i1Var = aVar.f12536n;
            if (i1Var != null) {
                aVar.f12536n = null;
                return i1Var;
            }
            throw new IllegalStateException("source already consumed or closed");
        }
        return S0(this, new j$.util.r(2, this), aVar.f12540r);
    }

    @Override // j$.util.stream.g
    public final boolean isParallel() {
        return this.f12530h.f12540r;
    }

    @Override // j$.util.stream.u3
    public final e2 k0(j$.util.i1 i1Var, boolean z6, IntFunction intFunction) {
        if (this.f12530h.f12540r) {
            return J0(this, i1Var, z6, intFunction);
        }
        w1 A0 = A0(l0(i1Var), intFunction);
        E0(i1Var, A0);
        return A0.build();
    }

    public final j$.util.i1 Q0(int i6) {
        int i7;
        int i8;
        a aVar = this.f12530h;
        j$.util.i1 i1Var = aVar.f12536n;
        if (i1Var != null) {
            aVar.f12536n = null;
            if (aVar.f12540r && aVar.f12538p) {
                a aVar2 = aVar.f12533k;
                int i9 = 1;
                while (aVar != this) {
                    int i10 = aVar2.f12532j;
                    if (aVar2.O0()) {
                        if (z6.SHORT_CIRCUIT.k(i10)) {
                            i10 &= ~z6.f12920u;
                        }
                        i1Var = aVar2.N0(aVar, i1Var);
                        if (i1Var.hasCharacteristics(64)) {
                            i7 = (~z6.f12919t) & i10;
                            i8 = z6.f12918s;
                        } else {
                            i7 = (~z6.f12918s) & i10;
                            i8 = z6.f12919t;
                        }
                        i10 = i7 | i8;
                        i9 = 0;
                    }
                    int i11 = i9 + 1;
                    aVar2.f12534l = i9;
                    aVar2.f12535m = z6.h(i10, aVar.f12535m);
                    a aVar3 = aVar2;
                    aVar2 = aVar2.f12533k;
                    aVar = aVar3;
                    i9 = i11;
                }
            }
            if (i6 != 0) {
                this.f12535m = z6.h(i6, this.f12535m);
            }
            return i1Var;
        }
        throw new IllegalStateException("source already consumed or closed");
    }

    @Override // j$.util.stream.u3
    public final long l0(j$.util.i1 i1Var) {
        if (z6.SIZED.k(this.f12535m)) {
            return i1Var.getExactSizeIfKnown();
        }
        return -1L;
    }

    @Override // j$.util.stream.u3
    public final k5 E0(j$.util.i1 i1Var, k5 k5Var) {
        g0(i1Var, F0((k5) Objects.requireNonNull(k5Var)));
        return k5Var;
    }

    @Override // j$.util.stream.u3
    public final void g0(j$.util.i1 i1Var, k5 k5Var) {
        Objects.requireNonNull(k5Var);
        if (!z6.SHORT_CIRCUIT.k(this.f12535m)) {
            k5Var.c(i1Var.getExactSizeIfKnown());
            i1Var.forEachRemaining(k5Var);
            k5Var.end();
            return;
        }
        h0(i1Var, k5Var);
    }

    @Override // j$.util.stream.u3
    public final boolean h0(j$.util.i1 i1Var, k5 k5Var) {
        a aVar = this;
        while (aVar.f12534l > 0) {
            aVar = aVar.f12531i;
        }
        k5Var.c(i1Var.getExactSizeIfKnown());
        boolean K0 = aVar.K0(i1Var, k5Var);
        k5Var.end();
        return K0;
    }

    @Override // j$.util.stream.u3
    public final k5 F0(k5 k5Var) {
        Objects.requireNonNull(k5Var);
        for (a aVar = this; aVar.f12534l > 0; aVar = aVar.f12531i) {
            k5Var = aVar.P0(aVar.f12531i.f12535m, k5Var);
        }
        return k5Var;
    }

    @Override // j$.util.stream.u3
    public final j$.util.i1 G0(j$.util.i1 i1Var) {
        return this.f12534l == 0 ? i1Var : S0(this, new j$.util.r(3, i1Var), this.f12530h.f12540r);
    }

    public e2 M0(u3 u3Var, j$.util.i1 i1Var, IntFunction intFunction) {
        throw new UnsupportedOperationException("Parallel evaluation is not supported");
    }

    public j$.util.i1 N0(a aVar, j$.util.i1 i1Var) {
        return M0(aVar, i1Var, new j$.time.format.a(8)).spliterator();
    }
}
