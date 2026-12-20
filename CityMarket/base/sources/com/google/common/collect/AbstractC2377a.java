package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.common.collect.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractIndexedListIterator.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2377a<E> extends m0<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20831b;

    public AbstractC2377a(int i10) {
        this(i10, 0);
    }

    public AbstractC2377a(int i10, int i11) {
        com.google.common.base.o.j(i11, i10);
        this.f20830a = i10;
        this.f20831b = i11;
    }

    public abstract E a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f20831b < this.f20830a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f20831b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f20831b;
        this.f20831b = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f20831b;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f20831b - 1;
        this.f20831b = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f20831b - 1;
    }
}
