package s5;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class a implements Iterator, KMappedMarker {

    /* renamed from: b, reason: collision with root package name */
    private final Object[] f14591b;

    /* renamed from: e, reason: collision with root package name */
    private int f14592e;

    public a(Object[] objArr) {
        h.f(objArr, "array");
        this.f14591b = objArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f14592e < this.f14591b.length) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public Object next() {
        try {
            Object[] objArr = this.f14591b;
            int i6 = this.f14592e;
            this.f14592e = i6 + 1;
            return objArr[i6];
        } catch (ArrayIndexOutOfBoundsException e6) {
            this.f14592e--;
            throw new NoSuchElementException(e6.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
