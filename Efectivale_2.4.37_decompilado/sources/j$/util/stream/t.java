package j$.util.stream;

import j$.util.Objects;
import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final class t extends d5 {

    /* renamed from: b, reason: collision with root package name */
    public boolean f12813b;

    /* renamed from: c, reason: collision with root package name */
    public final j$.util.g0 f12814c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f12815d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, k5 k5Var) {
        super(k5Var);
        this.f12815d = uVar;
        k5 k5Var2 = this.f12602a;
        Objects.requireNonNull(k5Var2);
        this.f12814c = new j$.util.g0(k5Var2, 1);
    }

    @Override // j$.util.stream.d5, j$.util.stream.k5
    public final void c(long j6) {
        this.f12602a.c(-1L);
    }

    @Override // j$.util.stream.h5, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        b0 b0Var = (b0) ((j$.util.r) this.f12815d.f12832t).apply(d6);
        if (b0Var != null) {
            try {
                boolean z6 = this.f12813b;
                j$.util.g0 g0Var = this.f12814c;
                if (!z6) {
                    b0Var.sequential().forEach(g0Var);
                } else {
                    j$.util.w0 spliterator = b0Var.sequential().spliterator();
                    while (!this.f12602a.e() && spliterator.tryAdvance((DoubleConsumer) g0Var)) {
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
        this.f12813b = true;
        return this.f12602a.e();
    }
}
