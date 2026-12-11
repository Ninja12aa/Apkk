package X2;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class Q4 extends T2.g implements ListIterator {

    /* renamed from: T, reason: collision with root package name */
    public final int f3716T;

    /* renamed from: U, reason: collision with root package name */
    public int f3717U;

    /* renamed from: V, reason: collision with root package name */
    public final S4 f3718V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q4(S4 s42, int i5) {
        super(3);
        int size = s42.size();
        if (i5 < 0 || i5 > size) {
            throw new IndexOutOfBoundsException(AbstractC0321s3.c(i5, FirebaseAnalytics.Param.INDEX, size));
        }
        this.f3716T = size;
        this.f3717U = i5;
        this.f3718V = s42;
    }

    public final Object a(int i5) {
        return this.f3718V.get(i5);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f3717U < this.f3716T;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f3717U > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f3717U;
        this.f3717U = i5 + 1;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f3717U;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f3717U - 1;
        this.f3717U = i5;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f3717U - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
