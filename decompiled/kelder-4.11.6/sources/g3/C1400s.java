package g3;

import java.util.Iterator;

/* renamed from: g3.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1400s implements Iterator {

    /* renamed from: S, reason: collision with root package name */
    public final Iterator f9756S;

    public C1400s(C1403t c1403t) {
        this.f9756S = c1403t.f9763S.keySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f9756S.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return (String) this.f9756S.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
