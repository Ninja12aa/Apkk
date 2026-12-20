package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: RegularImmutableSortedSet.java */
/* JADX INFO: loaded from: classes.dex */
public final class Y<E> extends AbstractC2398w<E> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Y<Comparable> f20827h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient AbstractC2395t<E> f20828g;

    static {
        AbstractC2395t.b bVar = AbstractC2395t.f20876b;
        f20827h = new Y<>(V.f20803e, Q.f20773a);
    }

    public Y(AbstractC2395t<E> abstractC2395t, Comparator<? super E> comparator) {
        super(comparator);
        this.f20828g = abstractC2395t;
    }

    public final int A(E e10, boolean z10) {
        e10.getClass();
        int iBinarySearch = Collections.binarySearch(this.f20828g, e10, this.f20896d);
        if (iBinarySearch >= 0) {
            return z10 ? iBinarySearch + 1 : iBinarySearch;
        }
        return ~iBinarySearch;
    }

    public final int B(E e10, boolean z10) {
        e10.getClass();
        int iBinarySearch = Collections.binarySearch(this.f20828g, e10, this.f20896d);
        if (iBinarySearch >= 0) {
            return z10 ? iBinarySearch : iBinarySearch + 1;
        }
        return ~iBinarySearch;
    }

    @Override // com.google.common.collect.AbstractC2397v, com.google.common.collect.AbstractC2394s
    public final AbstractC2395t<E> b() {
        return this.f20828g;
    }

    @Override // com.google.common.collect.AbstractC2394s
    public final int c(Object[] objArr) {
        return this.f20828g.c(objArr);
    }

    @Override // com.google.common.collect.AbstractC2398w, java.util.NavigableSet
    public final E ceiling(E e10) {
        int iB = B(e10, true);
        AbstractC2395t<E> abstractC2395t = this.f20828g;
        if (iB == abstractC2395t.size()) {
            return null;
        }
        return abstractC2395t.get(iB);
    }

    @Override // com.google.common.collect.AbstractC2394s, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return Collections.binarySearch(this.f20828g, obj, this.f20896d) >= 0;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection<?> collection) {
        if (collection instanceof J) {
            collection = ((J) collection).l();
        }
        Comparator<? super E> comparator = this.f20896d;
        if (!e0.a(comparator, collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        l0<E> it = iterator();
        Iterator<?> it2 = collection.iterator();
        AbstractC2377a abstractC2377a = (AbstractC2377a) it;
        if (!abstractC2377a.hasNext()) {
            return false;
        }
        A.G.a.C0000a c0000a = (Object) it2.next();
        A.G.a.C0000a c0000a2 = (Object) abstractC2377a.next();
        while (true) {
            try {
                int iCompare = comparator.compare(c0000a2, c0000a);
                if (iCompare < 0) {
                    if (!abstractC2377a.hasNext()) {
                        return false;
                    }
                    c0000a2 = (Object) abstractC2377a.next();
                } else if (iCompare == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    c0000a = (Object) it2.next();
                } else if (iCompare > 0) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
    }

    @Override // com.google.common.collect.AbstractC2394s
    public final Object[] d() {
        return this.f20828g.d();
    }

    @Override // com.google.common.collect.AbstractC2394s
    public final int e() {
        return this.f20828g.e();
    }

    @Override // com.google.common.collect.AbstractC2397v, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        A.G.a.C0000a c0000a;
        E next;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (this.f20828g.size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        Comparator<? super E> comparator = this.f20896d;
        if (!e0.a(comparator, set)) {
            return containsAll(set);
        }
        Iterator<E> it = set.iterator();
        try {
            l0<E> it2 = iterator();
            do {
                AbstractC2377a abstractC2377a = (AbstractC2377a) it2;
                if (!abstractC2377a.hasNext()) {
                    return true;
                }
                c0000a = (Object) abstractC2377a.next();
                next = it.next();
                if (next == null) {
                    break;
                }
            } while (comparator.compare(c0000a, next) == 0);
            return false;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // com.google.common.collect.AbstractC2394s
    public final int f() {
        return this.f20828g.f();
    }

    @Override // com.google.common.collect.AbstractC2398w, java.util.SortedSet
    public final E first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f20828g.get(0);
    }

    @Override // com.google.common.collect.AbstractC2398w, java.util.NavigableSet
    public final E floor(E e10) {
        int iA = A(e10, true) - 1;
        if (iA == -1) {
            return null;
        }
        return this.f20828g.get(iA);
    }

    @Override // com.google.common.collect.AbstractC2394s
    public final boolean g() {
        return this.f20828g.g();
    }

    @Override // com.google.common.collect.AbstractC2398w, com.google.common.collect.AbstractC2397v, com.google.common.collect.AbstractC2394s, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: h */
    public final l0<E> iterator() {
        return this.f20828g.listIterator(0);
    }

    @Override // com.google.common.collect.AbstractC2398w, java.util.NavigableSet
    public final E higher(E e10) {
        int iB = B(e10, false);
        AbstractC2395t<E> abstractC2395t = this.f20828g;
        if (iB == abstractC2395t.size()) {
            return null;
        }
        return abstractC2395t.get(iB);
    }

    @Override // com.google.common.collect.AbstractC2398w, java.util.SortedSet
    public final E last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        AbstractC2395t<E> abstractC2395t = this.f20828g;
        return abstractC2395t.get(abstractC2395t.size() - 1);
    }

    @Override // com.google.common.collect.AbstractC2398w, java.util.NavigableSet
    public final E lower(E e10) {
        int iA = A(e10, false) - 1;
        if (iA == -1) {
            return null;
        }
        return this.f20828g.get(iA);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f20828g.size();
    }

    @Override // com.google.common.collect.AbstractC2398w
    public final Y t() {
        Comparator comparatorReverseOrder = Collections.reverseOrder(this.f20896d);
        return isEmpty() ? AbstractC2398w.w(comparatorReverseOrder) : new Y(this.f20828g.t(), comparatorReverseOrder);
    }

    @Override // com.google.common.collect.AbstractC2398w, java.util.NavigableSet
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public final AbstractC2395t.b descendingIterator() {
        return this.f20828g.t().listIterator(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractC2398w
    public final Y x(Object obj, boolean z10) {
        int iA = A(obj, z10);
        AbstractC2395t<E> abstractC2395t = this.f20828g;
        if (iA == abstractC2395t.size()) {
            return this;
        }
        Comparator<? super E> comparator = this.f20896d;
        return iA > 0 ? new Y(abstractC2395t.subList(0, iA), comparator) : AbstractC2398w.w(comparator);
    }

    @Override // com.google.common.collect.AbstractC2398w
    public final AbstractC2398w<E> y(E e10, boolean z10, E e11, boolean z11) {
        return z(e10, z10).x(e11, z11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractC2398w
    public final Y z(Object obj, boolean z10) {
        int iB = B(obj, z10);
        AbstractC2395t<E> abstractC2395t = this.f20828g;
        int size = abstractC2395t.size();
        if (iB == 0 && size == abstractC2395t.size()) {
            return this;
        }
        Comparator<? super E> comparator = this.f20896d;
        return iB < size ? new Y(abstractC2395t.subList(iB, size), comparator) : AbstractC2398w.w(comparator);
    }
}
