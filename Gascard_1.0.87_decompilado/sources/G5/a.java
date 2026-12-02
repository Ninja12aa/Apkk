package G5;

import java.util.Iterator;
import java.util.NoSuchElementException;
import t5.AbstractC1724c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class a implements Iterator, H5.a {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f1111H = 1;

    /* renamed from: L, reason: collision with root package name */
    public int f1112L;

    /* renamed from: M, reason: collision with root package name */
    public final Object f1113M;

    public a(Object[] objArr) {
        i.f("array", objArr);
        this.f1113M = objArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f1111H) {
            case 0:
                if (this.f1112L < ((Object[]) this.f1113M).length) {
                    return true;
                }
                return false;
            default:
                if (this.f1112L < ((AbstractC1724c) this.f1113M).d()) {
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f1111H) {
            case 0:
                try {
                    Object[] objArr = (Object[]) this.f1113M;
                    int i6 = this.f1112L;
                    this.f1112L = i6 + 1;
                    return objArr[i6];
                } catch (ArrayIndexOutOfBoundsException e5) {
                    this.f1112L--;
                    throw new NoSuchElementException(e5.getMessage());
                }
            default:
                if (hasNext()) {
                    AbstractC1724c abstractC1724c = (AbstractC1724c) this.f1113M;
                    int i7 = this.f1112L;
                    this.f1112L = i7 + 1;
                    return abstractC1724c.get(i7);
                }
                throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f1111H) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public a(AbstractC1724c abstractC1724c) {
        this.f1113M = abstractC1724c;
    }
}
