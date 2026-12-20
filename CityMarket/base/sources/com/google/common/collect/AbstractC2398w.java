package com.google.common.collect;

import com.google.android.gms.internal.measurement.C1629eb;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: renamed from: com.google.common.collect.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImmutableSortedSet.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2398w<E> extends AbstractC2399x<E> implements NavigableSet<E>, d0<E> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f20895f = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Comparator<? super E> f20896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient AbstractC2398w<E> f20897e;

    /* JADX INFO: renamed from: com.google.common.collect.w$a */
    /* JADX INFO: compiled from: ImmutableSortedSet.java */
    public static final class a<E> extends AbstractC2397v.a<E> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Comparator<? super E> f20898f;

        public a(Comparator<? super E> comparator) {
            comparator.getClass();
            this.f20898f = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.AbstractC2397v.a
        public final AbstractC2397v.a d(Object obj) {
            super.d(obj);
            return this;
        }

        @Override // com.google.common.collect.AbstractC2397v.a
        public final /* bridge */ /* synthetic */ AbstractC2397v e() {
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void f(C1629eb c1629eb) {
            super.d(c1629eb);
        }

        public final Y g() {
            Y y10;
            Object[] objArrCopyOf = this.f20873a;
            int i10 = this.f20874b;
            Comparator<? super E> comparator = this.f20898f;
            if (i10 == 0) {
                y10 = AbstractC2398w.w(comparator);
            } else {
                int i11 = AbstractC2398w.f20895f;
                S.a(i10, objArrCopyOf);
                Arrays.sort(objArrCopyOf, 0, i10, comparator);
                int i12 = 1;
                for (int i13 = 1; i13 < i10; i13++) {
                    Object obj = objArrCopyOf[i13];
                    if (comparator.compare(obj, objArrCopyOf[i12 - 1]) != 0) {
                        objArrCopyOf[i12] = obj;
                        i12++;
                    }
                }
                Arrays.fill(objArrCopyOf, i12, i10, (Object) null);
                if (i12 < objArrCopyOf.length / 2) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, i12);
                }
                y10 = new Y(AbstractC2395t.i(i12, objArrCopyOf), comparator);
            }
            this.f20874b = y10.f20828g.size();
            this.f20875c = true;
            return y10;
        }
    }

    public AbstractC2398w(Comparator<? super E> comparator) {
        this.f20896d = comparator;
    }

    public static <E> Y<E> w(Comparator<? super E> comparator) {
        return Q.f20773a.equals(comparator) ? (Y<E>) Y.f20827h : new Y<>(V.f20803e, comparator);
    }

    public E ceiling(E e10) {
        e10.getClass();
        Iterator<E> it = z(e10, true).iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    @Override // java.util.SortedSet, com.google.common.collect.d0
    public final Comparator<? super E> comparator() {
        return this.f20896d;
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        AbstractC2398w<E> abstractC2398w = this.f20897e;
        if (abstractC2398w != null) {
            return abstractC2398w;
        }
        Y yT = t();
        this.f20897e = yT;
        yT.f20897e = this;
        return yT;
    }

    public E first() {
        return iterator().next();
    }

    public E floor(E e10) {
        e10.getClass();
        AbstractC2395t.b bVarDescendingIterator = x(e10, true).descendingIterator();
        if (bVarDescendingIterator.hasNext()) {
            return bVarDescendingIterator.next();
        }
        return null;
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z10) {
        obj.getClass();
        return x(obj, z10);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        obj.getClass();
        return x(obj, false);
    }

    public E higher(E e10) {
        e10.getClass();
        Iterator<E> it = z(e10, false).iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    @Override // com.google.common.collect.AbstractC2397v, com.google.common.collect.AbstractC2394s, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    public E last() {
        return descendingIterator().next();
    }

    public E lower(E e10) {
        e10.getClass();
        AbstractC2395t.b bVarDescendingIterator = x(e10, false).descendingIterator();
        if (bVarDescendingIterator.hasNext()) {
            return bVarDescendingIterator.next();
        }
        return null;
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final E pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final E pollLast() {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableSet
    public final NavigableSet subSet(Object obj, boolean z10, Object obj2, boolean z11) {
        obj.getClass();
        obj2.getClass();
        com.google.common.base.o.e(this.f20896d.compare(obj, obj2) <= 0);
        return y(obj, z10, obj2, z11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        com.google.common.base.o.e(this.f20896d.compare(obj, obj2) <= 0);
        return y(obj, true, obj2, false);
    }

    public abstract Y t();

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z10) {
        obj.getClass();
        return z(obj, z10);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        obj.getClass();
        return z(obj, true);
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: v */
    public abstract AbstractC2395t.b descendingIterator();

    public abstract Y x(Object obj, boolean z10);

    public abstract AbstractC2398w<E> y(E e10, boolean z10, E e11, boolean z11);

    public abstract Y z(Object obj, boolean z10);
}
