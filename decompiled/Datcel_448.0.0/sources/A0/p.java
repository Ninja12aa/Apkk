package A0;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import x4.AbstractC1484t;
import x4.s0;

/* loaded from: classes.dex */
public final class p implements Map {

    /* renamed from: a, reason: collision with root package name */
    public final Map f69a;

    public p(Map map) {
        this.f69a = map;
    }

    @Override // java.util.Map
    public final void clear() {
        this.f69a.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return obj != null && this.f69a.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        Iterator it = ((s0) entrySet()).iterator();
        it.getClass();
        if (obj == null) {
            while (it.hasNext()) {
                if (((Map.Entry) it.next()).getValue() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(((Map.Entry) it.next()).getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return AbstractC1484t.h(this.f69a.entrySet(), new o(0));
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return obj != null && AbstractC1484t.f(obj, this);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        return (List) this.f69a.get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return AbstractC1484t.k(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        Map map = this.f69a;
        return map.isEmpty() || (map.size() == 1 && map.containsKey(null));
    }

    @Override // java.util.Map
    public final Set keySet() {
        return AbstractC1484t.h(this.f69a.keySet(), new o(1));
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        return this.f69a.put(obj, obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        this.f69a.putAll(map);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        return this.f69a.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        Map map = this.f69a;
        return map.size() - (map.containsKey(null) ? 1 : 0);
    }

    public final String toString() {
        return this.f69a.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f69a.values();
    }
}
