package K2;

import O2.S0;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b extends g implements ListIterator {

    /* renamed from: L, reason: collision with root package name */
    public final int f1652L;

    /* renamed from: M, reason: collision with root package name */
    public int f1653M;

    /* renamed from: Q, reason: collision with root package name */
    public final e f1654Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e eVar, int i6) {
        super(0);
        int size = eVar.size();
        if (i6 >= 0 && i6 <= size) {
            this.f1652L = size;
            this.f1653M = i6;
            this.f1654Q = eVar;
            return;
        }
        throw new IndexOutOfBoundsException(S0.c("index", i6, size));
    }

    public final Object a(int i6) {
        return this.f1654Q.get(i6);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        if (this.f1653M < this.f1652L) {
            return true;
        }
        return false;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        if (this.f1653M > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (hasNext()) {
            int i6 = this.f1653M;
            this.f1653M = i6 + 1;
            return a(i6);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f1653M;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious()) {
            int i6 = this.f1653M - 1;
            this.f1653M = i6;
            return a(i6);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f1653M - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
