package be;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
final class b3 implements Map {

    /* renamed from: a, reason: collision with root package name */
    private final Map f5359a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final boolean f5360b;

    public b3(boolean z10) {
        this.f5360b = z10;
    }

    public Map a() {
        return this.f5359a;
    }

    public boolean b() {
        return this.f5360b;
    }

    @Override // java.util.Map
    public void clear() {
        this.f5359a.clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f5359a.containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.f5359a.containsValue(obj);
    }

    @Override // java.util.Map
    public Set entrySet() {
        return this.f5359a.entrySet();
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.f5359a.get(obj);
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f5359a.isEmpty();
    }

    @Override // java.util.Map
    public Set keySet() {
        return this.f5359a.keySet();
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        return this.f5359a.put(obj, obj2);
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        this.f5359a.putAll(map);
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        return this.f5359a.remove(obj);
    }

    @Override // java.util.Map
    public int size() {
        return this.f5359a.size();
    }

    @Override // java.util.Map
    public Collection values() {
        return this.f5359a.values();
    }
}
