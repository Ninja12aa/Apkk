package j$.util.stream;

import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public interface A2 extends D2, DoubleConsumer {
    @Override // j$.util.stream.D2, java.util.function.DoubleConsumer
    void accept(double d6);

    @Override // java.util.function.Consumer
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    default void accept(Double d6) {
        if (d4.f11143a) {
            d4.a(getClass(), "{0} calling Sink.OfDouble.accept(Double)");
            throw null;
        }
        accept(d6.doubleValue());
    }
}
