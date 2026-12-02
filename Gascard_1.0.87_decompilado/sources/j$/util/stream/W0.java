package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public interface W0 {
    void b(Object[] objArr, int i6);

    long count();

    Object[] d(IntFunction intFunction);

    void forEach(Consumer consumer);

    default int o() {
        return 0;
    }

    Spliterator spliterator();

    default W0 c(int i6) {
        throw new IndexOutOfBoundsException();
    }

    default W0 a(long j, long j6, IntFunction intFunction) {
        if (j == 0 && j6 == count()) {
            return this;
        }
        Spliterator spliterator = spliterator();
        long j7 = j6 - j;
        O0 h6 = N1.h(j7, intFunction);
        h6.f(j7);
        for (int i6 = 0; i6 < j && spliterator.tryAdvance(new K0(0)); i6++) {
        }
        if (j6 == count()) {
            spliterator.forEachRemaining(h6);
        } else {
            for (int i7 = 0; i7 < j7 && spliterator.tryAdvance(h6); i7++) {
            }
        }
        h6.end();
        return h6.build();
    }
}
