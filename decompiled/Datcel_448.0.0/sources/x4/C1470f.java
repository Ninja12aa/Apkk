package x4;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: x4.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1470f extends u0 {

    /* renamed from: a, reason: collision with root package name */
    public final Map f17546a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC1478n f17547b;

    public C1470f(AbstractC1478n abstractC1478n, Map map) {
        this.f17547b = abstractC1478n;
        map.getClass();
        this.f17546a = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        Iterator it = iterator();
        while (true) {
            C1468d c1468d = (C1468d) it;
            if (!c1468d.hasNext()) {
                return;
            }
            c1468d.next();
            c1468d.remove();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f17546a.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        return this.f17546a.keySet().containsAll(collection);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return this == obj || this.f17546a.keySet().equals(obj);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f17546a.keySet().hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f17546a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C1468d(this, this.f17546a.entrySet().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i9;
        Collection collection = (Collection) this.f17546a.remove(obj);
        if (collection != null) {
            i9 = collection.size();
            collection.clear();
            this.f17547b.f17575e -= i9;
        } else {
            i9 = 0;
        }
        return i9 > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f17546a.size();
    }
}
