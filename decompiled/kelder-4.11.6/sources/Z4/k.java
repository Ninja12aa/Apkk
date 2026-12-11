package Z4;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class k implements Iterator, S4.a {

    /* renamed from: S, reason: collision with root package name */
    public final Iterator f5115S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ c f5116T;

    public k(c cVar) {
        this.f5116T = cVar;
        this.f5115S = ((e) cVar.f5107b).iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5115S.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f5116T.f5108c.invoke(this.f5115S.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
