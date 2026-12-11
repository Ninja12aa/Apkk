package Y2;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: Y2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0392d implements Iterator {

    /* renamed from: S, reason: collision with root package name */
    public Map.Entry f4684S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Iterator f4685T;

    public C0392d(C0365a c0365a, Iterator it) {
        this.f4685T = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4685T.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry entry = (Map.Entry) this.f4685T.next();
        this.f4684S = entry;
        return entry.getKey();
    }

    @Override // java.util.Iterator
    public final void remove() {
        Map.Entry entry = this.f4684S;
        if (!(entry != null)) {
            throw new IllegalStateException("no calls to next() since the last call to remove()");
        }
        Collection collection = (Collection) entry.getValue();
        this.f4685T.remove();
        collection.size();
        collection.clear();
        this.f4684S = null;
    }
}
