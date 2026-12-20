package com.google.common.collect;

import java.util.Comparator;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: compiled from: SortedMultiset.java */
/* JADX INFO: loaded from: classes.dex */
public interface g0<E> extends J, d0<E> {
    g0<E> L();

    g0<E> Y0(E e10, BoundType boundType, E e11, BoundType boundType2);

    g0<E> b0(E e10, BoundType boundType);

    Comparator<? super E> comparator();

    @Override // com.google.common.collect.J
    Set<J.a<E>> entrySet();

    J.a<E> firstEntry();

    @Override // com.google.common.collect.J
    NavigableSet<E> l();

    J.a<E> lastEntry();

    g0<E> o0(E e10, BoundType boundType);

    J.a<E> pollFirstEntry();

    J.a<E> pollLastEntry();
}
