package com.google.protobuf;

import java.util.ListIterator;

/* loaded from: classes.dex */
public final class K0 implements ListIterator {

    /* renamed from: S, reason: collision with root package name */
    public ListIterator f8285S;

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f8285S.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f8285S.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return (String) this.f8285S.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f8285S.nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return (String) this.f8285S.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f8285S.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
