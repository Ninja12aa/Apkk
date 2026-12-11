package Y2;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class r extends T2.g implements ListIterator {

    /* renamed from: T, reason: collision with root package name */
    public final int f4852T;

    /* renamed from: U, reason: collision with root package name */
    public int f4853U;

    /* renamed from: V, reason: collision with root package name */
    public final AbstractC0535t f4854V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(AbstractC0535t abstractC0535t, int i5) {
        super(4);
        int size = abstractC0535t.size();
        if (i5 < 0 || i5 > size) {
            throw new IndexOutOfBoundsException(X2.C3.c(i5, FirebaseAnalytics.Param.INDEX, size));
        }
        this.f4852T = size;
        this.f4853U = i5;
        this.f4854V = abstractC0535t;
    }

    public final Object a(int i5) {
        return this.f4854V.get(i5);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f4853U < this.f4852T;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f4853U > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f4853U;
        this.f4853U = i5 + 1;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f4853U;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f4853U - 1;
        this.f4853U = i5;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f4853U - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
