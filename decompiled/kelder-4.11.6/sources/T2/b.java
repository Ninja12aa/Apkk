package T2;

import X2.Y2;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class b extends g implements ListIterator {

    /* renamed from: T, reason: collision with root package name */
    public final int f3079T;

    /* renamed from: U, reason: collision with root package name */
    public int f3080U;

    /* renamed from: V, reason: collision with root package name */
    public final e f3081V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e eVar, int i5) {
        super(0);
        int size = eVar.size();
        if (i5 < 0 || i5 > size) {
            throw new IndexOutOfBoundsException(Y2.c(i5, FirebaseAnalytics.Param.INDEX, size));
        }
        this.f3079T = size;
        this.f3080U = i5;
        this.f3081V = eVar;
    }

    public final Object a(int i5) {
        return this.f3081V.get(i5);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f3080U < this.f3079T;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f3080U > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f3080U;
        this.f3080U = i5 + 1;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f3080U;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f3080U - 1;
        this.f3080U = i5;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f3080U - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
