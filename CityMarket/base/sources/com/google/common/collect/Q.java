package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: NaturalOrdering.java */
/* JADX INFO: loaded from: classes.dex */
public final class Q extends U<Comparable<?>> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Q f20773a = new Q();

    private Q() {
    }

    @Override // com.google.common.collect.U
    public final <S extends Comparable<?>> U<S> a() {
        return Z.f20829a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        comparable2.getClass();
        return comparable.compareTo(comparable2);
    }

    public final String toString() {
        return "Ordering.natural()";
    }
}
