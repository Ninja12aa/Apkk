package j$.util;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public interface y extends E {
    boolean tryAdvance(IntConsumer intConsumer);

    @Override // j$.util.E, j$.util.Spliterator
    y trySplit();

    @Override // j$.util.E
    default void forEachRemaining(IntConsumer intConsumer) {
        do {
        } while (tryAdvance(intConsumer));
    }

    @Override // j$.util.Spliterator
    default boolean tryAdvance(Consumer consumer) {
        if (consumer instanceof IntConsumer) {
            return tryAdvance((IntConsumer) consumer);
        }
        if (V.f10808a) {
            V.a(getClass(), "{0} calling Spliterator.OfInt.tryAdvance((IntConsumer) action::accept)");
            throw null;
        }
        Objects.requireNonNull(consumer);
        return tryAdvance((IntConsumer) new C1214l(consumer));
    }

    @Override // j$.util.Spliterator
    default void forEachRemaining(Consumer consumer) {
        if (consumer instanceof IntConsumer) {
            forEachRemaining((IntConsumer) consumer);
        } else {
            if (V.f10808a) {
                V.a(getClass(), "{0} calling Spliterator.OfInt.forEachRemaining((IntConsumer) action::accept)");
                throw null;
            }
            Objects.requireNonNull(consumer);
            forEachRemaining((IntConsumer) new C1214l(consumer));
        }
    }
}
