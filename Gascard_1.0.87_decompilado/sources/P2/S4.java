package P2;

import O2.AbstractC0389x5;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class S4 extends K2.g implements ListIterator {

    /* renamed from: L, reason: collision with root package name */
    public final int f3475L;

    /* renamed from: M, reason: collision with root package name */
    public int f3476M;

    /* renamed from: Q, reason: collision with root package name */
    public final U4 f3477Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S4(U4 u42, int i6) {
        super(4);
        int size = u42.size();
        if (i6 >= 0 && i6 <= size) {
            this.f3475L = size;
            this.f3476M = i6;
            this.f3477Q = u42;
            return;
        }
        throw new IndexOutOfBoundsException(AbstractC0389x5.c("index", i6, size));
    }

    public final Object a(int i6) {
        return this.f3477Q.get(i6);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        if (this.f3476M < this.f3475L) {
            return true;
        }
        return false;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        if (this.f3476M > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (hasNext()) {
            int i6 = this.f3476M;
            this.f3476M = i6 + 1;
            return a(i6);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f3476M;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious()) {
            int i6 = this.f3476M - 1;
            this.f3476M = i6;
            return a(i6);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f3476M - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
