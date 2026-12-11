package X4;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class b implements Iterator, S4.a {

    /* renamed from: S, reason: collision with root package name */
    public final int f4045S;

    /* renamed from: T, reason: collision with root package name */
    public final int f4046T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f4047U;

    /* renamed from: V, reason: collision with root package name */
    public int f4048V;

    public b(int i5, int i6, int i7) {
        this.f4045S = i7;
        this.f4046T = i6;
        boolean z2 = false;
        if (i7 <= 0 ? i5 >= i6 : i5 <= i6) {
            z2 = true;
        }
        this.f4047U = z2;
        this.f4048V = z2 ? i5 : i6;
    }

    public final int a() {
        int i5 = this.f4048V;
        if (i5 != this.f4046T) {
            this.f4048V = this.f4045S + i5;
            return i5;
        }
        if (!this.f4047U) {
            throw new NoSuchElementException();
        }
        this.f4047U = false;
        return i5;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4047U;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
