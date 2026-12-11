package Y2;

import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class F implements Iterator {

    /* renamed from: S, reason: collision with root package name */
    public final Iterator f4474S;

    public F(Iterator it) {
        it.getClass();
        this.f4474S = it;
    }

    public abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4474S.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return a(this.f4474S.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f4474S.remove();
    }
}
