package Tc;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: VolatileSizeArrayList.java */
/* JADX INFO: loaded from: classes3.dex */
public final class k<T> extends AtomicInteger implements List<T>, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<T> f8207a;

    public k() {
        this.f8207a = new ArrayList<>();
    }

    public k(int i10) {
        this.f8207a = new ArrayList<>(i10);
    }

    @Override // java.util.List
    public final void add(int i10, T t10) {
        ArrayList<T> arrayList = this.f8207a;
        arrayList.add(i10, t10);
        lazySet(arrayList.size());
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(T t10) {
        ArrayList<T> arrayList = this.f8207a;
        boolean zAdd = arrayList.add(t10);
        lazySet(arrayList.size());
        return zAdd;
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection<? extends T> collection) {
        ArrayList<T> arrayList = this.f8207a;
        boolean zAddAll = arrayList.addAll(i10, collection);
        lazySet(arrayList.size());
        return zAddAll;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends T> collection) {
        ArrayList<T> arrayList = this.f8207a;
        boolean zAddAll = arrayList.addAll(collection);
        lazySet(arrayList.size());
        return zAddAll;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f8207a.clear();
        lazySet(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f8207a.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection<?> collection) {
        return this.f8207a.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean equals(Object obj) {
        boolean z10 = obj instanceof k;
        ArrayList<T> arrayList = this.f8207a;
        return z10 ? arrayList.equals(((k) obj).f8207a) : arrayList.equals(obj);
    }

    @Override // java.util.List
    public final T get(int i10) {
        return this.f8207a.get(i10);
    }

    @Override // java.util.List, java.util.Collection
    public final int hashCode() {
        return this.f8207a.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.f8207a.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return get() == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<T> iterator() {
        return this.f8207a.iterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return this.f8207a.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator() {
        return this.f8207a.listIterator();
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator(int i10) {
        return this.f8207a.listIterator(i10);
    }

    @Override // java.util.List
    public final T remove(int i10) {
        ArrayList<T> arrayList = this.f8207a;
        T tRemove = arrayList.remove(i10);
        lazySet(arrayList.size());
        return tRemove;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        ArrayList<T> arrayList = this.f8207a;
        boolean zRemove = arrayList.remove(obj);
        lazySet(arrayList.size());
        return zRemove;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        ArrayList<T> arrayList = this.f8207a;
        boolean zRemoveAll = arrayList.removeAll(collection);
        lazySet(arrayList.size());
        return zRemoveAll;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        ArrayList<T> arrayList = this.f8207a;
        boolean zRetainAll = arrayList.retainAll(collection);
        lazySet(arrayList.size());
        return zRetainAll;
    }

    @Override // java.util.List
    public final T set(int i10, T t10) {
        return this.f8207a.set(i10, t10);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return get();
    }

    @Override // java.util.List
    public final List<T> subList(int i10, int i11) {
        return this.f8207a.subList(i10, i11);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return this.f8207a.toArray();
    }

    @Override // java.util.List, java.util.Collection
    public final <E> E[] toArray(E[] eArr) {
        return (E[]) this.f8207a.toArray(eArr);
    }

    @Override // java.util.concurrent.atomic.AtomicInteger
    public final String toString() {
        return this.f8207a.toString();
    }
}
