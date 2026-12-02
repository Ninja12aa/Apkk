package j$.util.stream;

import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public interface C2 extends D2, LongConsumer {
    @Override // j$.util.stream.D2, java.util.function.LongConsumer
    void accept(long j);

    @Override // java.util.function.Consumer
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    default void accept(Long l4) {
        if (d4.f11143a) {
            d4.a(getClass(), "{0} calling Sink.OfLong.accept(Long)");
            throw null;
        }
        accept(l4.longValue());
    }
}
