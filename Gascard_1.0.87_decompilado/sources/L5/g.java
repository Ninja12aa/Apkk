package L5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g implements Iterator, H5.a {

    /* renamed from: H, reason: collision with root package name */
    public final long f1950H;

    /* renamed from: L, reason: collision with root package name */
    public final long f1951L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f1952M;

    /* renamed from: Q, reason: collision with root package name */
    public long f1953Q;

    public g(long j, long j6, long j7) {
        this.f1950H = j7;
        this.f1951L = j6;
        boolean z3 = false;
        if (j7 <= 0 ? j >= j6 : j <= j6) {
            z3 = true;
        }
        this.f1952M = z3;
        this.f1953Q = z3 ? j : j6;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1952M;
    }

    @Override // java.util.Iterator
    public final Object next() {
        long j = this.f1953Q;
        if (j == this.f1951L) {
            if (this.f1952M) {
                this.f1952M = false;
            } else {
                throw new NoSuchElementException();
            }
        } else {
            this.f1953Q = this.f1950H + j;
        }
        return Long.valueOf(j);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
