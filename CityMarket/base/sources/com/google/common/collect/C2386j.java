package com.google.common.collect;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: renamed from: com.google.common.collect.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ComparatorOrdering.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2386j<T> extends U<T> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparator<T> f20854a;

    public C2386j(Comparator<T> comparator) {
        comparator.getClass();
        this.f20854a = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(T t10, T t11) {
        return this.f20854a.compare(t10, t11);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2386j) {
            return this.f20854a.equals(((C2386j) obj).f20854a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f20854a.hashCode();
    }

    public final String toString() {
        return this.f20854a.toString();
    }
}
