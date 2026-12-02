package j$.util.concurrent;

import java.util.Map;

/* loaded from: classes2.dex */
public final class k implements Map.Entry {

    /* renamed from: a, reason: collision with root package name */
    public final Object f10838a;

    /* renamed from: b, reason: collision with root package name */
    public Object f10839b;

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f10840c;

    public k(Object obj, Object obj2, ConcurrentHashMap concurrentHashMap) {
        this.f10838a = obj;
        this.f10839b = obj2;
        this.f10840c = concurrentHashMap;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f10838a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f10839b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f10838a.hashCode() ^ this.f10839b.hashCode();
    }

    public final String toString() {
        return j$.com.android.tools.r8.a.o(this.f10838a, this.f10839b);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry;
        Object key;
        Object value;
        if (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || (value = entry.getValue()) == null) {
            return false;
        }
        Object obj2 = this.f10838a;
        if (key != obj2 && !key.equals(obj2)) {
            return false;
        }
        Object obj3 = this.f10839b;
        return value == obj3 || value.equals(obj3);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        obj.getClass();
        Object obj2 = this.f10839b;
        this.f10839b = obj;
        this.f10840c.put(this.f10838a, obj);
        return obj2;
    }
}
