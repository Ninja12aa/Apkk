package M7;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class e implements Iterator, J7.a {

    /* renamed from: a, reason: collision with root package name */
    public final int f4414a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4415b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f4416c;

    /* renamed from: d, reason: collision with root package name */
    public int f4417d;

    public e(int i9, int i10, int i11) {
        this.f4414a = i11;
        this.f4415b = i10;
        boolean z8 = false;
        if (i11 <= 0 ? i9 >= i10 : i9 <= i10) {
            z8 = true;
        }
        this.f4416c = z8;
        this.f4417d = z8 ? i9 : i10;
    }

    public final int a() {
        int i9 = this.f4417d;
        if (i9 != this.f4415b) {
            this.f4417d = this.f4414a + i9;
            return i9;
        }
        if (!this.f4416c) {
            throw new NoSuchElementException();
        }
        this.f4416c = false;
        return i9;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4416c;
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
