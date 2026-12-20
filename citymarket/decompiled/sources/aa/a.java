package aa;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
final class a implements Iterator, ba.a {

    /* renamed from: a, reason: collision with root package name */
    private final Object[] f521a;

    /* renamed from: b, reason: collision with root package name */
    private int f522b;

    public a(Object[] objArr) {
        k.f(objArr, "array");
        this.f521a = objArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f522b < this.f521a.length;
    }

    @Override // java.util.Iterator
    public Object next() {
        try {
            Object[] objArr = this.f521a;
            int i10 = this.f522b;
            this.f522b = i10 + 1;
            return objArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f522b--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
