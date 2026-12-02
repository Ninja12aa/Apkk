package j$.util;

import java.util.ListIterator;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class p implements ListIterator, a0 {

    /* renamed from: a, reason: collision with root package name */
    public final ListIterator f12521a;

    public p(q qVar, int i6) {
        this.f12521a = qVar.f12523b.listIterator(i6);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f12521a.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return this.f12521a.next();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f12521a.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return this.f12521a.previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f12521a.nextIndex();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f12521a.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, j$.util.a0
    public final void forEachRemaining(Consumer consumer) {
        c.u(this.f12521a, consumer);
    }
}
