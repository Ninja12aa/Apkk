package j$.util.stream;

import j$.util.Objects;
import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final class t extends d5 {

    /* renamed from: b, reason: collision with root package name */
    public boolean f12810b;

    /* renamed from: c, reason: collision with root package name */
    public final j$.util.g0 f12811c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f12812d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, k5 k5Var) {
        super(k5Var);
        this.f12812d = uVar;
        k5 k5Var2 = this.f12599a;
        Objects.requireNonNull(k5Var2);
        this.f12811c = new j$.util.g0(k5Var2, 1);
    }

    @Override // j$.util.stream.d5, j$.util.stream.k5
    public final void c(long j6) {
        this.f12599a.c(-1L);
    }

    @Override // j$.util.stream.h5, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        b0 b0Var = (b0) ((j$.util.r) this.f12812d.f12829t).apply(d6);
        if (b0Var != null) {
            try {
                boolean z6 = this.f12810b;
                j$.util.g0 g0Var = this.f12811c;
                if (!z6) {
                    b0Var.sequential().forEach(g0Var);
                } else {
                    j$.util.w0 spliterator = b0Var.sequential().spliterator();
                    while (!this.f12599a.e() && spliterator.tryAdvance((DoubleConsumer) g0Var)) {
                    }
                }
            } catch (Throwable th) {
                try {
                    b0Var.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (b0Var != null) {
            b0Var.close();
        }
    }

    @Override // j$.util.stream.d5, j$.util.stream.k5
    public final boolean e() {
        this.f12810b = true;
        return this.f12599a.e();
    }
}
