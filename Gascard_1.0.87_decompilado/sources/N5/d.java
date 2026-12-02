package N5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements Iterator, H5.a {

    /* renamed from: H, reason: collision with root package name */
    public Object f2266H;

    /* renamed from: L, reason: collision with root package name */
    public int f2267L = -2;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ C5.d f2268M;

    public d(C5.d dVar) {
        this.f2268M = dVar;
    }

    public final void a() {
        Object invoke;
        int i6;
        if (this.f2267L == -2) {
            invoke = Integer.valueOf(J5.e.f1593L.c(2147418112) + 65536);
        } else {
            h hVar = (h) this.f2268M.f732b;
            Object obj = this.f2266H;
            G5.i.c(obj);
            invoke = hVar.invoke(obj);
        }
        this.f2266H = invoke;
        if (invoke == null) {
            i6 = 0;
        } else {
            i6 = 1;
        }
        this.f2267L = i6;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f2267L < 0) {
            a();
        }
        if (this.f2267L == 1) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f2267L < 0) {
            a();
        }
        if (this.f2267L != 0) {
            Object obj = this.f2266H;
            G5.i.d("null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence", obj);
            this.f2267L = -1;
            return obj;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
