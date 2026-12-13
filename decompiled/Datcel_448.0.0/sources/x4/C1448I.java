package x4;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* renamed from: x4.I, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1448I extends x0 implements ListIterator {

    /* renamed from: a, reason: collision with root package name */
    public final int f17492a;

    /* renamed from: b, reason: collision with root package name */
    public int f17493b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC1451L f17494c;

    public C1448I(AbstractC1451L abstractC1451L, int i9) {
        int size = abstractC1451L.size();
        u2.i.k(i9, size);
        this.f17492a = size;
        this.f17493b = i9;
        this.f17494c = abstractC1451L;
    }

    public final Object a(int i9) {
        return this.f17494c.get(i9);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f17493b < this.f17492a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f17493b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i9 = this.f17493b;
        this.f17493b = i9 + 1;
        return a(i9);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f17493b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i9 = this.f17493b - 1;
        this.f17493b = i9;
        return a(i9);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f17493b - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
