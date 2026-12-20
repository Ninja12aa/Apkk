package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: Multiset.java */
/* JADX INFO: loaded from: classes.dex */
public interface J<E> extends Collection<E> {

    /* JADX INFO: compiled from: Multiset.java */
    public interface a<E> {
        E a();

        int getCount();
    }

    boolean M(int i10, Object obj);

    int Z0(Object obj);

    int add(int i10, Object obj);

    Set<a<E>> entrySet();

    @Override // java.util.Collection
    boolean equals(Object obj);

    int f0(Object obj);

    int g0(int i10, Object obj);

    @Override // java.util.Collection
    int hashCode();

    Set<E> l();
}
