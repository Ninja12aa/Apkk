package O7;

import S7.p;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class m implements Iterator, J7.a {

    /* renamed from: a, reason: collision with root package name */
    public final Iterator f5207a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f5208b;

    public m(c cVar) {
        this.f5208b = cVar;
        this.f5207a = ((e) cVar.f5193b).iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5207a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return ((p) this.f5208b.f5194c).invoke(this.f5207a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
