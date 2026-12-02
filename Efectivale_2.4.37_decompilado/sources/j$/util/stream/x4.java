package j$.util.stream;

import j$.util.Objects;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class x4 extends g5 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12879b = 0;

    /* renamed from: c, reason: collision with root package name */
    public boolean f12880c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f12881d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f12882e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4(t0 t0Var, k5 k5Var) {
        super(k5Var);
        this.f12882e = t0Var;
        k5 k5Var2 = this.f12633a;
        Objects.requireNonNull(k5Var2);
        this.f12881d = new j$.util.k0(k5Var2, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4(u uVar, k5 k5Var) {
        super(k5Var);
        this.f12882e = uVar;
        k5 k5Var2 = this.f12633a;
        Objects.requireNonNull(k5Var2);
        this.f12881d = new j$.util.g0(k5Var2, 1);
    }

    @Override // j$.util.stream.g5, j$.util.stream.k5
    public final void c(long j6) {
        switch (this.f12879b) {
            case 0:
                this.f12633a.c(-1L);
                return;
            case 1:
                this.f12633a.c(-1L);
                return;
            default:
                this.f12633a.c(-1L);
                return;
        }
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void n(Object obj) {
        switch (this.f12879b) {
            case 0:
                j$.util.o0 o0Var = (j$.util.o0) this.f12881d;
                k1 k1Var = (k1) ((j$.util.r) ((d1) this.f12882e).f12599t).apply((j$.util.r) obj);
                if (k1Var != null) {
                    try {
                        if (!this.f12880c) {
                            k1Var.sequential().forEach(o0Var);
                        } else {
                            j$.util.c1 spliterator = k1Var.sequential().spliterator();
                            while (!this.f12633a.e() && spliterator.tryAdvance((LongConsumer) o0Var)) {
                            }
                        }
                    } catch (Throwable th) {
                        try {
                            k1Var.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                if (k1Var != null) {
                    k1Var.close();
                    return;
                }
                return;
            case 1:
                j$.util.k0 k0Var = (j$.util.k0) this.f12881d;
                IntStream intStream = (IntStream) ((j$.util.r) ((t0) this.f12882e).f12817t).apply((j$.util.r) obj);
                if (intStream != null) {
                    try {
                        if (!this.f12880c) {
                            intStream.sequential().forEach(k0Var);
                        } else {
                            j$.util.z0 spliterator2 = intStream.sequential().spliterator();
                            while (!this.f12633a.e() && spliterator2.tryAdvance((IntConsumer) k0Var)) {
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            intStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                }
                if (intStream != null) {
                    intStream.close();
                    return;
                }
                return;
            default:
                j$.util.g0 g0Var = (j$.util.g0) this.f12881d;
                b0 b0Var = (b0) ((j$.util.r) ((u) this.f12882e).f12832t).apply((j$.util.r) obj);
                if (b0Var != null) {
                    try {
                        if (!this.f12880c) {
                            b0Var.sequential().forEach(g0Var);
                        } else {
                            j$.util.w0 spliterator3 = b0Var.sequential().spliterator();
                            while (!this.f12633a.e() && spliterator3.tryAdvance((DoubleConsumer) g0Var)) {
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            b0Var.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                        throw th5;
                    }
                }
                if (b0Var != null) {
                    b0Var.close();
                    return;
                }
                return;
        }
    }

    @Override // j$.util.stream.g5, j$.util.stream.k5
    public final boolean e() {
        switch (this.f12879b) {
            case 0:
                this.f12880c = true;
                return this.f12633a.e();
            case 1:
                this.f12880c = true;
                return this.f12633a.e();
            default:
                this.f12880c = true;
                return this.f12633a.e();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4(d1 d1Var, k5 k5Var) {
        super(k5Var);
        this.f12882e = d1Var;
        k5 k5Var2 = this.f12633a;
        Objects.requireNonNull(k5Var2);
        this.f12881d = new j$.util.o0(k5Var2, 1);
    }
}
