package L5;

import G5.i;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements Iterator, H5.a {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f1938H = 0;

    /* renamed from: L, reason: collision with root package name */
    public final int f1939L;

    /* renamed from: M, reason: collision with root package name */
    public final int f1940M;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f1941Q;

    /* renamed from: X, reason: collision with root package name */
    public int f1942X;

    public b(char c6, char c7, int i6) {
        boolean z3 = false;
        this.f1939L = i6;
        this.f1940M = c7;
        if (i6 <= 0 ? i.g(c6, c7) >= 0 : i.g(c6, c7) <= 0) {
            z3 = true;
        }
        this.f1941Q = z3;
        this.f1942X = z3 ? c6 : c7;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f1938H) {
            case 0:
                return this.f1941Q;
            default:
                return this.f1941Q;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f1938H) {
            case 0:
                int i6 = this.f1942X;
                if (i6 == this.f1940M) {
                    if (this.f1941Q) {
                        this.f1941Q = false;
                    } else {
                        throw new NoSuchElementException();
                    }
                } else {
                    this.f1942X = this.f1939L + i6;
                }
                return Character.valueOf((char) i6);
            default:
                return Integer.valueOf(nextInt());
        }
    }

    public int nextInt() {
        int i6 = this.f1942X;
        if (i6 == this.f1940M) {
            if (this.f1941Q) {
                this.f1941Q = false;
                return i6;
            }
            throw new NoSuchElementException();
        }
        this.f1942X = this.f1939L + i6;
        return i6;
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f1938H) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public b(int i6, int i7, int i8) {
        this.f1939L = i8;
        this.f1940M = i7;
        boolean z3 = false;
        if (i8 <= 0 ? i6 >= i7 : i6 <= i7) {
            z3 = true;
        }
        this.f1941Q = z3;
        this.f1942X = z3 ? i6 : i7;
    }
}
