package W2;

import X2.AbstractC0292n3;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class b extends T2.g implements ListIterator {

    /* renamed from: T, reason: collision with root package name */
    public final int f3571T;

    /* renamed from: U, reason: collision with root package name */
    public int f3572U;

    /* renamed from: V, reason: collision with root package name */
    public final d f3573V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, int i5) {
        super(2);
        int size = dVar.size();
        AbstractC0292n3.b(i5, size);
        this.f3571T = size;
        this.f3572U = i5;
        this.f3573V = dVar;
    }

    public final Object a(int i5) {
        return this.f3573V.get(i5);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f3572U < this.f3571T;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f3572U > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f3572U;
        this.f3572U = i5 + 1;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f3572U;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f3572U - 1;
        this.f3572U = i5;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f3572U - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
