package x4;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* renamed from: x4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1466b implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final Iterator f17527a;

    /* renamed from: b, reason: collision with root package name */
    public Object f17528b = null;

    /* renamed from: c, reason: collision with root package name */
    public Collection f17529c = null;

    /* renamed from: d, reason: collision with root package name */
    public Iterator f17530d = EnumC1463Y.f17521a;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractC1478n f17531e;

    public C1466b(AbstractC1478n abstractC1478n) {
        this.f17531e = abstractC1478n;
        this.f17527a = abstractC1478n.f17574d.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f17527a.hasNext() || this.f17530d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f17530d.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f17527a.next();
            this.f17528b = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.f17529c = collection;
            this.f17530d = collection.iterator();
        }
        return this.f17530d.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f17530d.remove();
        Collection collection = this.f17529c;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.f17527a.remove();
        }
        AbstractC1478n abstractC1478n = this.f17531e;
        abstractC1478n.f17575e--;
    }
}
