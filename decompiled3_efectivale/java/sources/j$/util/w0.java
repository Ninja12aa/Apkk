package j$.util;

import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public interface w0 extends f1 {
    void forEachRemaining(DoubleConsumer doubleConsumer);

    boolean tryAdvance(DoubleConsumer doubleConsumer);

    @Override // j$.util.f1, j$.util.i1
    w0 trySplit();
}
