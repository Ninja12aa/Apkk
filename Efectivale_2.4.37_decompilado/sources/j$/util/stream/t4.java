package j$.util.stream;

import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class t4 extends v4 implements j5 {
    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void n(Object obj) {
        l((Long) obj);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return j$.com.android.tools.r8.a.h(this, longConsumer);
    }

    @Override // j$.util.stream.j5
    public final /* synthetic */ void l(Long l6) {
        u3.I(this, l6);
    }

    @Override // j$.util.stream.q4, java.util.function.Supplier
    public final Object get() {
        return Long.valueOf(this.f12861b);
    }

    @Override // j$.util.stream.p4
    public final void i(p4 p4Var) {
        this.f12861b += ((v4) p4Var).f12861b;
    }

    @Override // j$.util.stream.v4, j$.util.stream.k5, java.util.function.LongConsumer
    public final void accept(long j6) {
        this.f12861b++;
    }
}
