package j$.util;

import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public interface z0 extends f1 {
    void forEachRemaining(IntConsumer intConsumer);

    boolean tryAdvance(IntConsumer intConsumer);

    @Override // j$.util.f1, j$.util.i1
    z0 trySplit();
}
