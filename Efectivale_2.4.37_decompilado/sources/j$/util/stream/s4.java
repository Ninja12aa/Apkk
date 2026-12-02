package j$.util.stream;

import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final class s4 extends v4 implements i5 {
    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void n(Object obj) {
        d((Integer) obj);
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return j$.com.android.tools.r8.a.g(this, intConsumer);
    }

    @Override // j$.util.stream.i5
    public final /* synthetic */ void d(Integer num) {
        u3.G(this, num);
    }

    @Override // j$.util.stream.q4, java.util.function.Supplier
    public final Object get() {
        return Long.valueOf(this.f12861b);
    }

    @Override // j$.util.stream.p4
    public final void i(p4 p4Var) {
        this.f12861b += ((v4) p4Var).f12861b;
    }

    @Override // j$.util.stream.v4, j$.util.stream.k5
    public final void accept(int i6) {
        this.f12861b++;
    }
}
