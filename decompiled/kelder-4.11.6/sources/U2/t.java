package U2;

import X2.AbstractC0232d3;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class t extends T2.g implements ListIterator {

    /* renamed from: T, reason: collision with root package name */
    public final int f3181T;

    /* renamed from: U, reason: collision with root package name */
    public int f3182U;

    /* renamed from: V, reason: collision with root package name */
    public final v f3183V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(v vVar, int i5) {
        super(1);
        int size = vVar.size();
        if (i5 < 0 || i5 > size) {
            throw new IndexOutOfBoundsException(AbstractC0232d3.c(i5, FirebaseAnalytics.Param.INDEX, size));
        }
        this.f3181T = size;
        this.f3182U = i5;
        this.f3183V = vVar;
    }

    public final Object a(int i5) {
        return this.f3183V.get(i5);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f3182U < this.f3181T;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f3182U > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f3182U;
        this.f3182U = i5 + 1;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f3182U;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f3182U - 1;
        this.f3182U = i5;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f3182U - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
