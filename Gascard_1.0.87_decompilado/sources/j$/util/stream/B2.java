package j$.util.stream;

import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public interface B2 extends D2, IntConsumer {
    @Override // j$.util.stream.D2, java.util.function.IntConsumer
    void accept(int i6);

    @Override // java.util.function.Consumer
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    default void accept(Integer num) {
        if (d4.f11143a) {
            d4.a(getClass(), "{0} calling Sink.OfInt.accept(Integer)");
            throw null;
        }
        accept(num.intValue());
    }
}
