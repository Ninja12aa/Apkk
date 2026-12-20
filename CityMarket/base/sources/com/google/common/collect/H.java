package com.google.common.collect;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Lists.java */
/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: compiled from: Lists.java */
    public static class a<T> extends b<T> implements RandomAccess {
        public a(List<T> list) {
            super(list);
        }
    }

    /* JADX INFO: compiled from: Lists.java */
    public static class b<T> extends AbstractList<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int f20705b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<T> f20706a;

        /* JADX INFO: compiled from: Lists.java */
        public class a implements ListIterator<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public boolean f20707a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ListIterator f20708b;

            public a(ListIterator listIterator) {
                this.f20708b = listIterator;
            }

            @Override // java.util.ListIterator
            public final void add(T t10) {
                ListIterator listIterator = this.f20708b;
                listIterator.add(t10);
                listIterator.previous();
                this.f20707a = false;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final boolean hasNext() {
                return this.f20708b.hasPrevious();
            }

            @Override // java.util.ListIterator
            public final boolean hasPrevious() {
                return this.f20708b.hasNext();
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final T next() {
                ListIterator listIterator = this.f20708b;
                if (!listIterator.hasPrevious()) {
                    throw new NoSuchElementException();
                }
                this.f20707a = true;
                return (T) listIterator.previous();
            }

            @Override // java.util.ListIterator
            public final int nextIndex() {
                int iNextIndex = this.f20708b.nextIndex();
                int i10 = b.f20705b;
                return b.this.b(iNextIndex);
            }

            @Override // java.util.ListIterator
            public final T previous() {
                ListIterator listIterator = this.f20708b;
                if (!listIterator.hasNext()) {
                    throw new NoSuchElementException();
                }
                this.f20707a = true;
                return (T) listIterator.next();
            }

            @Override // java.util.ListIterator
            public final int previousIndex() {
                return nextIndex() - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final void remove() {
                com.google.common.base.o.m("no calls to next() since the last call to remove()", this.f20707a);
                this.f20708b.remove();
                this.f20707a = false;
            }

            @Override // java.util.ListIterator
            public final void set(T t10) {
                com.google.common.base.o.n(this.f20707a);
                this.f20708b.set(t10);
            }
        }

        public b(List<T> list) {
            list.getClass();
            this.f20706a = list;
        }

        @Override // java.util.AbstractList, java.util.List
        public final void add(int i10, T t10) {
            this.f20706a.add(b(i10), t10);
        }

        public final int b(int i10) {
            int size = this.f20706a.size();
            com.google.common.base.o.j(i10, size);
            return size - i10;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final void clear() {
            this.f20706a.clear();
        }

        @Override // java.util.AbstractList, java.util.List
        public final T get(int i10) {
            List<T> list = this.f20706a;
            int size = list.size();
            com.google.common.base.o.g(i10, size);
            return list.get((size - 1) - i10);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public final Iterator<T> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public final ListIterator<T> listIterator(int i10) {
            return new a(this.f20706a.listIterator(b(i10)));
        }

        @Override // java.util.AbstractList, java.util.List
        public final T remove(int i10) {
            List<T> list = this.f20706a;
            int size = list.size();
            com.google.common.base.o.g(i10, size);
            return list.remove((size - 1) - i10);
        }

        @Override // java.util.AbstractList
        public final void removeRange(int i10, int i11) {
            subList(i10, i11).clear();
        }

        @Override // java.util.AbstractList, java.util.List
        public final T set(int i10, T t10) {
            List<T> list = this.f20706a;
            int size = list.size();
            com.google.common.base.o.g(i10, size);
            return list.set((size - 1) - i10, t10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f20706a.size();
        }

        @Override // java.util.AbstractList, java.util.List
        public final List<T> subList(int i10, int i11) {
            List<T> list = this.f20706a;
            com.google.common.base.o.k(i10, i11, list.size());
            return H.a(list.subList(b(i11), b(i10)));
        }
    }

    private H() {
    }

    public static <T> List<T> a(List<T> list) {
        if (list instanceof AbstractC2395t) {
            return ((AbstractC2395t) list).t();
        }
        if (list instanceof b) {
            return ((b) list).f20706a;
        }
        return list instanceof RandomAccess ? new a(list) : new b(list);
    }
}
