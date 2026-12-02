package j$.util.stream;

import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final class r4 extends v4 implements h5 {
    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void n(Object obj) {
        n((Double) obj);
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return j$.com.android.tools.r8.a.f(this, doubleConsumer);
    }

    @Override // j$.util.stream.h5
    public final /* synthetic */ void n(Double d6) {
        u3.E(this, d6);
    }

    @Override // j$.util.stream.q4, java.util.function.Supplier
    public final Object get() {
        return Long.valueOf(this.f12861b);
    }

    @Override // j$.util.stream.p4
    public final void i(p4 p4Var) {
        this.f12861b += ((v4) p4Var).f12861b;
    }

    @Override // j$.util.stream.v4, j$.util.stream.k5, j$.util.stream.h5, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        this.f12861b++;
    }
}
