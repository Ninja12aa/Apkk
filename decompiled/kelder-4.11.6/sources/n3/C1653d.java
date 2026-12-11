package n3;

import X2.E4;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* renamed from: n3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1653d extends T2.g implements ListIterator {

    /* renamed from: T, reason: collision with root package name */
    public final int f11347T;

    /* renamed from: U, reason: collision with root package name */
    public int f11348U;

    /* renamed from: V, reason: collision with root package name */
    public final h f11349V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1653d(h hVar, int i5) {
        super(6);
        int size = hVar.size();
        E4.g(i5, size);
        this.f11347T = size;
        this.f11348U = i5;
        this.f11349V = hVar;
    }

    public final Object a(int i5) {
        return this.f11349V.get(i5);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f11348U < this.f11347T;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f11348U > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f11348U;
        this.f11348U = i5 + 1;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f11348U;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f11348U - 1;
        this.f11348U = i5;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f11348U - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
