package j$.util;

import j$.util.stream.x6;
import java.util.function.Consumer;
import java.util.function.Predicate;

/* loaded from: classes2.dex */
public interface d {
    void forEach(Consumer consumer);

    x6 parallelStream();

    boolean removeIf(Predicate predicate);

    i1 spliterator();

    x6 stream();
}
