package j$.util;

import java.util.function.Consumer;

/* loaded from: classes2.dex */
public interface i1 {
    int characteristics();

    long estimateSize();

    void forEachRemaining(Consumer consumer);

    java.util.Comparator getComparator();

    long getExactSizeIfKnown();

    boolean hasCharacteristics(int i6);

    boolean tryAdvance(Consumer consumer);

    i1 trySplit();
}
