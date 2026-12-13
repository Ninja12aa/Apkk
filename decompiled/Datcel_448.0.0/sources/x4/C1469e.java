package x4;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* renamed from: x4.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1469e extends AbstractMap {

    /* renamed from: a, reason: collision with root package name */
    public transient C1467c f17541a;

    /* renamed from: b, reason: collision with root package name */
    public transient C1480p f17542b;

    /* renamed from: c, reason: collision with root package name */
    public final transient Map f17543c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC1478n f17544d;

    public C1469e(AbstractC1478n abstractC1478n, Map map) {
        this.f17544d = abstractC1478n;
        this.f17543c = map;
    }

    public final C1446G a(Map.Entry entry) {
        Object key = entry.getKey();
        Collection collection = (Collection) entry.getValue();
        AbstractC1465a abstractC1465a = (AbstractC1465a) this.f17544d;
        abstractC1465a.getClass();
        List list = (List) collection;
        return new C1446G(key, list instanceof RandomAccess ? new C1473i(abstractC1465a, key, list, null) : new C1477m(abstractC1465a, key, list, null));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        AbstractC1478n abstractC1478n = this.f17544d;
        if (this.f17543c == abstractC1478n.f17574d) {
            abstractC1478n.c();
            return;
        }
        C1468d c1468d = new C1468d(this);
        while (c1468d.hasNext()) {
            c1468d.next();
            c1468d.remove();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.f17543c;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C1467c c1467c = this.f17541a;
        if (c1467c != null) {
            return c1467c;
        }
        C1467c c1467c2 = new C1467c(this);
        this.f17541a = c1467c2;
        return c1467c2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.f17543c.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Map map = this.f17543c;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        AbstractC1465a abstractC1465a = (AbstractC1465a) this.f17544d;
        abstractC1465a.getClass();
        List list = (List) collection;
        return list instanceof RandomAccess ? new C1473i(abstractC1465a, obj, list, null) : new C1477m(abstractC1465a, obj, list, null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f17543c.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        AbstractC1478n abstractC1478n = this.f17544d;
        Set set = abstractC1478n.f17590a;
        if (set != null) {
            return set;
        }
        Set f9 = abstractC1478n.f();
        abstractC1478n.f17590a = f9;
        return f9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Collection collection = (Collection) this.f17543c.remove(obj);
        if (collection == null) {
            return null;
        }
        AbstractC1478n abstractC1478n = this.f17544d;
        Collection e9 = abstractC1478n.e();
        e9.addAll(collection);
        abstractC1478n.f17575e -= collection.size();
        collection.clear();
        return e9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f17543c.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f17543c.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C1480p c1480p = this.f17542b;
        if (c1480p != null) {
            return c1480p;
        }
        C1480p c1480p2 = new C1480p(this);
        this.f17542b = c1480p2;
        return c1480p2;
    }
}
