package M7;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.k;

/* loaded from: classes.dex */
public final class b implements Iterator, J7.a {

    /* renamed from: a, reason: collision with root package name */
    public final int f4407a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4408b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f4409c;

    /* renamed from: d, reason: collision with root package name */
    public int f4410d;

    public b(char c3, char c9, int i9) {
        this.f4407a = i9;
        this.f4408b = c9;
        boolean z8 = false;
        if (i9 <= 0 ? k.h(c3, c9) >= 0 : k.h(c3, c9) <= 0) {
            z8 = true;
        }
        this.f4409c = z8;
        this.f4410d = z8 ? c3 : c9;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4409c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i9 = this.f4410d;
        if (i9 != this.f4408b) {
            this.f4410d = this.f4407a + i9;
        } else {
            if (!this.f4409c) {
                throw new NoSuchElementException();
            }
            this.f4409c = false;
        }
        return Character.valueOf((char) i9);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
