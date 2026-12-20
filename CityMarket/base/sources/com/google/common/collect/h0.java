package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* JADX INFO: compiled from: SortedMultisets.java */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: compiled from: SortedMultisets.java */
    public static class a<E> extends M<E> implements SortedSet<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final g0<E> f20852a;

        public a(g0<E> g0Var) {
            this.f20852a = g0Var;
        }

        @Override // com.google.common.collect.M
        public final J b() {
            return this.f20852a;
        }

        @Override // java.util.SortedSet
        public final Comparator<? super E> comparator() {
            return this.f20852a.comparator();
        }

        @Override // java.util.SortedSet
        public final E first() {
            J.a<E> aVarFirstEntry = this.f20852a.firstEntry();
            if (aVarFirstEntry != null) {
                return aVarFirstEntry.a();
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.SortedSet
        public final SortedSet<E> headSet(E e10) {
            return this.f20852a.b0(e10, BoundType.OPEN).l();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<E> iterator() {
            return new K(this.f20852a.entrySet().iterator());
        }

        @Override // java.util.SortedSet
        public final E last() {
            J.a<E> aVarLastEntry = this.f20852a.lastEntry();
            if (aVarLastEntry != null) {
                return aVarLastEntry.a();
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.SortedSet
        public final SortedSet<E> subSet(E e10, E e11) {
            return this.f20852a.Y0(e10, BoundType.CLOSED, e11, BoundType.OPEN).l();
        }

        @Override // java.util.SortedSet
        public final SortedSet<E> tailSet(E e10) {
            return this.f20852a.o0(e10, BoundType.CLOSED).l();
        }
    }

    /* JADX INFO: compiled from: SortedMultisets.java */
    public static class b<E> extends a<E> implements NavigableSet<E> {
        public b(g0<E> g0Var) {
            super(g0Var);
        }

        @Override // java.util.NavigableSet
        public final E ceiling(E e10) {
            return (E) h0.a(this.f20852a.o0(e10, BoundType.CLOSED).firstEntry());
        }

        @Override // java.util.NavigableSet
        public final Iterator<E> descendingIterator() {
            return ((a) descendingSet()).iterator();
        }

        @Override // java.util.NavigableSet
        public final NavigableSet<E> descendingSet() {
            return new b(this.f20852a.L());
        }

        @Override // java.util.NavigableSet
        public final E floor(E e10) {
            return (E) h0.a(this.f20852a.b0(e10, BoundType.CLOSED).lastEntry());
        }

        @Override // java.util.NavigableSet
        public final NavigableSet<E> headSet(E e10, boolean z10) {
            return new b(this.f20852a.b0(e10, BoundType.forBoolean(z10)));
        }

        @Override // java.util.NavigableSet
        public final E higher(E e10) {
            return (E) h0.a(this.f20852a.o0(e10, BoundType.OPEN).firstEntry());
        }

        @Override // java.util.NavigableSet
        public final E lower(E e10) {
            return (E) h0.a(this.f20852a.b0(e10, BoundType.OPEN).lastEntry());
        }

        @Override // java.util.NavigableSet
        public final E pollFirst() {
            return (E) h0.a(this.f20852a.pollFirstEntry());
        }

        @Override // java.util.NavigableSet
        public final E pollLast() {
            return (E) h0.a(this.f20852a.pollLastEntry());
        }

        @Override // java.util.NavigableSet
        public final NavigableSet<E> subSet(E e10, boolean z10, E e11, boolean z11) {
            return new b(this.f20852a.Y0(e10, BoundType.forBoolean(z10), e11, BoundType.forBoolean(z11)));
        }

        @Override // java.util.NavigableSet
        public final NavigableSet<E> tailSet(E e10, boolean z10) {
            return new b(this.f20852a.o0(e10, BoundType.forBoolean(z10)));
        }
    }

    private h0() {
    }

    public static Object a(J.a aVar) {
        if (aVar == null) {
            return null;
        }
        return aVar.a();
    }
}
