package j$.util;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public interface B extends E {
    boolean tryAdvance(LongConsumer longConsumer);

    @Override // j$.util.E, j$.util.Spliterator
    B trySplit();

    @Override // j$.util.E
    default void forEachRemaining(LongConsumer longConsumer) {
        do {
        } while (tryAdvance(longConsumer));
    }

    @Override // j$.util.Spliterator
    default boolean tryAdvance(Consumer consumer) {
        if (consumer instanceof LongConsumer) {
            return tryAdvance((LongConsumer) consumer);
        }
        if (V.f10808a) {
            V.a(getClass(), "{0} calling Spliterator.OfLong.tryAdvance((LongConsumer) action::accept)");
            throw null;
        }
        Objects.requireNonNull(consumer);
        return tryAdvance((LongConsumer) new C1218p(consumer));
    }

    @Override // j$.util.Spliterator
    default void forEachRemaining(Consumer consumer) {
        if (consumer instanceof LongConsumer) {
            forEachRemaining((LongConsumer) consumer);
        } else {
            if (V.f10808a) {
                V.a(getClass(), "{0} calling Spliterator.OfLong.forEachRemaining((LongConsumer) action::accept)");
                throw null;
            }
            Objects.requireNonNull(consumer);
            forEachRemaining((LongConsumer) new C1218p(consumer));
        }
    }
}
