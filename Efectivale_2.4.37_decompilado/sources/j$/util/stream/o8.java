package j$.util.stream;

import java.util.function.DoublePredicate;

/* loaded from: classes2.dex */
public final class o8 extends d5 {

    /* renamed from: b, reason: collision with root package name */
    public final boolean f12754b;

    public o8(c6 c6Var, k5 k5Var) {
        super(k5Var);
        this.f12754b = true;
    }

    @Override // j$.util.stream.d5, j$.util.stream.k5
    public final void c(long j6) {
        this.f12602a.c(-1L);
    }

    @Override // j$.util.stream.h5, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        if (this.f12754b) {
            DoublePredicate doublePredicate = null;
            doublePredicate.test(d6);
            throw null;
        }
    }

    @Override // j$.util.stream.d5, j$.util.stream.k5
    public final boolean e() {
        return !this.f12754b || this.f12602a.e();
    }
}
