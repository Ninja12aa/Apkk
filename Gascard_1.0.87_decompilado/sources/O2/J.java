package O2;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class J implements Iterator {

    /* renamed from: H, reason: collision with root package name */
    public final Iterator f2437H;

    public J(Iterator it) {
        it.getClass();
        this.f2437H = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2437H.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return ((Map.Entry) this.f2437H.next()).getValue();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f2437H.remove();
    }
}
