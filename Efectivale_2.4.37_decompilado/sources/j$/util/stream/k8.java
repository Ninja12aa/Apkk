package j$.util.stream;

import java.util.function.IntPredicate;

/* loaded from: classes2.dex */
public final class k8 extends e5 {

    /* renamed from: b, reason: collision with root package name */
    public final boolean f12698b;

    public k8(d6 d6Var, k5 k5Var) {
        super(k5Var);
        this.f12698b = true;
    }

    @Override // j$.util.stream.e5, j$.util.stream.k5
    public final void c(long j6) {
        this.f12610a.c(-1L);
    }

    @Override // j$.util.stream.i5, j$.util.stream.k5
    public final void accept(int i6) {
        if (this.f12698b) {
            IntPredicate intPredicate = null;
            intPredicate.test(i6);
            throw null;
        }
    }

    @Override // j$.util.stream.e5, j$.util.stream.k5
    public final boolean e() {
        return !this.f12698b || this.f12610a.e();
    }
}
