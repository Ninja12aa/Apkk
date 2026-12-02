package com.google.crypto.tink.shaded.protobuf;

import java.util.ListIterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class n0 implements ListIterator {

    /* renamed from: H, reason: collision with root package name */
    public ListIterator f7054H;

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f7054H.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f7054H.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return (String) this.f7054H.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f7054H.nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return (String) this.f7054H.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f7054H.previousIndex();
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
