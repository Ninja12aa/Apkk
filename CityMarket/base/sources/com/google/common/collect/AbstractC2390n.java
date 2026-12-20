package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.common.collect.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ForwardingCollection.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2390n<E> extends AbstractC2392p implements Collection<E> {
    @Override // java.util.Collection
    public final boolean add(E e10) {
        return d().add(e10);
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection<? extends E> collection) {
        return d().addAll(collection);
    }

    @Override // java.util.Collection
    public final void clear() {
        d().clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return d().contains(obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection<?> collection) {
        return d().containsAll(collection);
    }

    @Override // com.google.common.collect.AbstractC2392p
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public abstract Collection<E> d();

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return d().isEmpty();
    }

    public Iterator<E> iterator() {
        return d().iterator();
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        return d().remove(obj);
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        return d().removeAll(collection);
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        return d().retainAll(collection);
    }

    @Override // java.util.Collection
    public final int size() {
        return d().size();
    }

    public Object[] toArray() {
        return d().toArray();
    }

    public <T> T[] toArray(T[] tArr) {
        return (T[]) d().toArray(tArr);
    }
}
