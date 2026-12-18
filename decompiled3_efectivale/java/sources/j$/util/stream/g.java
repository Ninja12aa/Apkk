package j$.util.stream;

import java.util.Iterator;

/* loaded from: classes2.dex */
public interface g extends AutoCloseable {
    boolean isParallel();

    Iterator iterator();

    g onClose(Runnable runnable);

    g parallel();

    g sequential();

    j$.util.i1 spliterator();

    g unordered();
}
