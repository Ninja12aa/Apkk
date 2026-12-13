package kotlin.jvm.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;
import y7.AbstractC1547c;

/* loaded from: classes.dex */
public class a implements Iterator, J7.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13719a = 1;

    /* renamed from: b, reason: collision with root package name */
    public int f13720b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f13721c;

    public a(Object[] array) {
        k.f(array, "array");
        this.f13721c = array;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f13719a) {
            case 0:
                if (this.f13720b < ((Object[]) this.f13721c).length) {
                }
                break;
            default:
                if (this.f13720b < ((AbstractC1547c) this.f13721c).v()) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f13719a) {
            case 0:
                try {
                    Object[] objArr = (Object[]) this.f13721c;
                    int i9 = this.f13720b;
                    this.f13720b = i9 + 1;
                    return objArr[i9];
                } catch (ArrayIndexOutOfBoundsException e9) {
                    this.f13720b--;
                    throw new NoSuchElementException(e9.getMessage());
                }
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i10 = this.f13720b;
                this.f13720b = i10 + 1;
                return ((AbstractC1547c) this.f13721c).get(i10);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f13719a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public a(AbstractC1547c abstractC1547c) {
        this.f13721c = abstractC1547c;
    }
}
