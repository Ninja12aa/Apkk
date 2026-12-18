package j$.util;

import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public interface c1 extends f1 {
    void forEachRemaining(LongConsumer longConsumer);

    boolean tryAdvance(LongConsumer longConsumer);

    @Override // j$.util.f1, j$.util.i1
    c1 trySplit();
}
