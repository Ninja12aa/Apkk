package j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public interface e2 {
    e2 a(int i6);

    long count();

    void forEach(Consumer consumer);

    e2 j(long j6, long j7, IntFunction intFunction);

    void k(Object[] objArr, int i6);

    Object[] m(IntFunction intFunction);

    int o();

    j$.util.i1 spliterator();
}
