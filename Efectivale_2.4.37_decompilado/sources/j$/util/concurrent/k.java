package j$.util.concurrent;

import java.util.Map;

/* loaded from: classes2.dex */
public final class k implements Map.Entry {

    /* renamed from: a, reason: collision with root package name */
    public final Object f12403a;

    /* renamed from: b, reason: collision with root package name */
    public Object f12404b;

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f12405c;

    public k(Object obj, Object obj2, ConcurrentHashMap concurrentHashMap) {
        this.f12403a = obj;
        this.f12404b = obj2;
        this.f12405c = concurrentHashMap;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f12403a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f12404b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f12403a.hashCode() ^ this.f12404b.hashCode();
    }

    public final String toString() {
        return j$.com.android.tools.r8.a.G(this.f12403a, this.f12404b);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry;
        Object key;
        Object value;
        if (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || (value = entry.getValue()) == null) {
            return false;
        }
        Object obj2 = this.f12403a;
        if (key != obj2 && !key.equals(obj2)) {
            return false;
        }
        Object obj3 = this.f12404b;
        return value == obj3 || value.equals(obj3);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        obj.getClass();
        Object obj2 = this.f12404b;
        this.f12404b = obj;
        this.f12405c.put(this.f12403a, obj);
        return obj2;
    }
}
