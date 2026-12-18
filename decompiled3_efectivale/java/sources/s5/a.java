package s5;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class a implements Iterator, KMappedMarker {

    /* renamed from: b, reason: collision with root package name */
    private final Object[] f14589b;

    /* renamed from: e, reason: collision with root package name */
    private int f14590e;

    public a(Object[] objArr) {
        h.f(objArr, "array");
        this.f14589b = objArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f14590e < this.f14589b.length) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public Object next() {
        try {
            Object[] objArr = this.f14589b;
            int i6 = this.f14590e;
            this.f14590e = i6 + 1;
            return objArr[i6];
        } catch (ArrayIndexOutOfBoundsException e6) {
            this.f14590e--;
            throw new NoSuchElementException(e6.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
