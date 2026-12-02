package N5;

import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j implements Iterator, H5.a {

    /* renamed from: H, reason: collision with root package name */
    public final Iterator f2271H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ c f2272L;

    public j(c cVar) {
        this.f2272L = cVar;
        this.f2271H = cVar.f2264b.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2271H.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return ((B1.c) this.f2272L.f2265c).invoke(this.f2271H.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
