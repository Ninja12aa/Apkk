package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.common.collect.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractSequentialIterator.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2381e<T> extends l0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T f20846a;

    public AbstractC2381e(T t10) {
        this.f20846a = t10;
    }

    public abstract com.google.common.cache.j a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f20846a != null;
    }

    @Override // java.util.Iterator
    public final T next() {
        T t10 = this.f20846a;
        if (t10 == null) {
            throw new NoSuchElementException();
        }
        this.f20846a = (T) a(t10);
        return t10;
    }
}
