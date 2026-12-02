package j$.util.stream;

import java.util.function.LongPredicate;

/* loaded from: classes2.dex */
public final class m8 extends f5 {

    /* renamed from: b, reason: collision with root package name */
    public final boolean f12731b;

    public m8(e6 e6Var, k5 k5Var) {
        super(k5Var);
        this.f12731b = true;
    }

    @Override // j$.util.stream.f5, j$.util.stream.k5
    public final void c(long j6) {
        this.f12622a.c(-1L);
    }

    @Override // j$.util.stream.j5, j$.util.stream.k5, java.util.function.LongConsumer
    public final void accept(long j6) {
        if (this.f12731b) {
            LongPredicate longPredicate = null;
            longPredicate.test(j6);
            throw null;
        }
    }

    @Override // j$.util.stream.f5, j$.util.stream.k5
    public final boolean e() {
        return !this.f12731b || this.f12622a.e();
    }
}
