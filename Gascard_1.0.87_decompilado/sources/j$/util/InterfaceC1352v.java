package j$.util;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* renamed from: j$.util.v, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public interface InterfaceC1352v extends E {
    boolean tryAdvance(DoubleConsumer doubleConsumer);

    @Override // j$.util.E, j$.util.Spliterator
    InterfaceC1352v trySplit();

    @Override // j$.util.E
    default void forEachRemaining(DoubleConsumer doubleConsumer) {
        do {
        } while (tryAdvance(doubleConsumer));
    }

    @Override // j$.util.Spliterator
    default boolean tryAdvance(Consumer consumer) {
        if (consumer instanceof DoubleConsumer) {
            return tryAdvance((DoubleConsumer) consumer);
        }
        if (V.f10808a) {
            V.a(getClass(), "{0} calling Spliterator.OfDouble.tryAdvance((DoubleConsumer) action::accept)");
            throw null;
        }
        Objects.requireNonNull(consumer);
        return tryAdvance((DoubleConsumer) new C1210h(consumer));
    }

    @Override // j$.util.Spliterator
    default void forEachRemaining(Consumer consumer) {
        if (consumer instanceof DoubleConsumer) {
            forEachRemaining((DoubleConsumer) consumer);
        } else {
            if (V.f10808a) {
                V.a(getClass(), "{0} calling Spliterator.OfDouble.forEachRemaining((DoubleConsumer) action::accept)");
                throw null;
            }
            Objects.requireNonNull(consumer);
            forEachRemaining((DoubleConsumer) new C1210h(consumer));
        }
    }
}
