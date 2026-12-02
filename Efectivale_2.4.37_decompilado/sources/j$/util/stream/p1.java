package j$.util.stream;

import java.util.function.DoubleConsumer;
import java.util.function.DoublePredicate;

/* loaded from: classes2.dex */
public final class p1 extends q1 implements h5 {
    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        n((Double) obj);
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return j$.com.android.tools.r8.a.f(this, doubleConsumer);
    }

    @Override // j$.util.stream.h5
    public final /* synthetic */ void n(Double d6) {
        u3.E(this, d6);
    }

    @Override // j$.util.stream.q1, j$.util.stream.k5, j$.util.stream.h5, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        if (this.f12770a) {
            return;
        }
        DoublePredicate doublePredicate = null;
        doublePredicate.test(d6);
        throw null;
    }
}
