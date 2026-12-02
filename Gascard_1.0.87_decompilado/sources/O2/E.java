package O2;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class E extends K2.g implements ListIterator {

    /* renamed from: L, reason: collision with root package name */
    public final int f2371L;

    /* renamed from: M, reason: collision with root package name */
    public int f2372M;

    /* renamed from: Q, reason: collision with root package name */
    public final G f2373Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(G g6, int i6) {
        super(3);
        int size = g6.size();
        if (i6 >= 0 && i6 <= size) {
            this.f2371L = size;
            this.f2372M = i6;
            this.f2373Q = g6;
            return;
        }
        throw new IndexOutOfBoundsException(AbstractC0236i1.d("index", i6, size));
    }

    public final Object a(int i6) {
        return this.f2373Q.get(i6);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        if (this.f2372M < this.f2371L) {
            return true;
        }
        return false;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        if (this.f2372M > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (hasNext()) {
            int i6 = this.f2372M;
            this.f2372M = i6 + 1;
            return a(i6);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f2372M;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious()) {
            int i6 = this.f2372M - 1;
            this.f2372M = i6;
            return a(i6);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f2372M - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
