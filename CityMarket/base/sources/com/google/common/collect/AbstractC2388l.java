package com.google.common.collect;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DescendingMultiset.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2388l<E> extends AbstractC2391o<E> implements g0<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient U f20861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient h0.b f20862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient C2387k f20863c;

    @Override // com.google.common.collect.g0
    public final g0<E> L() {
        return v();
    }

    @Override // com.google.common.collect.g0
    public final g0<E> Y0(E e10, BoundType boundType, E e11, BoundType boundType2) {
        return v().Y0(e11, boundType2, e10, boundType).L();
    }

    @Override // com.google.common.collect.g0
    public final g0<E> b0(E e10, BoundType boundType) {
        return ((AbstractC2383g) ((TreeMultiset) v()).o0(e10, boundType)).L();
    }

    @Override // com.google.common.collect.g0, com.google.common.collect.d0
    public final Comparator<? super E> comparator() {
        U u10 = this.f20861a;
        if (u10 != null) {
            return u10;
        }
        Comparator<? super E> comparator = v().comparator();
        U uA = (comparator instanceof U ? (U) comparator : new C2386j(comparator)).a();
        this.f20861a = uA;
        return uA;
    }

    @Override // com.google.common.collect.AbstractC2391o, com.google.common.collect.AbstractC2390n, com.google.common.collect.AbstractC2392p
    public final Object d() {
        return v();
    }

    @Override // com.google.common.collect.AbstractC2391o, com.google.common.collect.J
    public final Set<J.a<E>> entrySet() {
        C2387k c2387k = this.f20863c;
        if (c2387k != null) {
            return c2387k;
        }
        C2387k c2387k2 = new C2387k(this);
        this.f20863c = c2387k2;
        return c2387k2;
    }

    @Override // com.google.common.collect.AbstractC2391o, com.google.common.collect.AbstractC2390n
    /* JADX INFO: renamed from: f */
    public final Collection d() {
        return v();
    }

    @Override // com.google.common.collect.g0
    public final J.a<E> firstEntry() {
        return v().lastEntry();
    }

    @Override // com.google.common.collect.AbstractC2390n, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return new P(this, entrySet().iterator());
    }

    @Override // com.google.common.collect.AbstractC2391o, com.google.common.collect.J
    public final NavigableSet<E> l() {
        h0.b bVar = this.f20862b;
        if (bVar != null) {
            return bVar;
        }
        h0.b bVar2 = new h0.b(this);
        this.f20862b = bVar2;
        return bVar2;
    }

    @Override // com.google.common.collect.g0
    public final J.a<E> lastEntry() {
        return v().firstEntry();
    }

    @Override // com.google.common.collect.g0
    public final g0<E> o0(E e10, BoundType boundType) {
        return ((AbstractC2383g) ((TreeMultiset) v()).b0(e10, boundType)).L();
    }

    @Override // com.google.common.collect.g0
    public final J.a<E> pollFirstEntry() {
        return v().pollLastEntry();
    }

    @Override // com.google.common.collect.g0
    public final J.a<E> pollLastEntry() {
        return v().pollFirstEntry();
    }

    @Override // com.google.common.collect.AbstractC2391o
    /* JADX INFO: renamed from: q */
    public final g0 d() {
        return v();
    }

    public abstract Iterator<J.a<E>> t();

    @Override // com.google.common.collect.AbstractC2390n, java.util.Collection
    public final Object[] toArray() {
        return toArray(new Object[size()]);
    }

    @Override // com.google.common.collect.AbstractC2390n, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        int size = size();
        if (tArr.length < size) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
        }
        Iterator<E> it = iterator();
        int i10 = 0;
        while (it.hasNext()) {
            tArr[i10] = it.next();
            i10++;
        }
        if (tArr.length > size) {
            tArr[size] = null;
        }
        return tArr;
    }

    @Override // com.google.common.collect.AbstractC2392p
    public final String toString() {
        return entrySet().toString();
    }

    public abstract AbstractC2383g v();
}
