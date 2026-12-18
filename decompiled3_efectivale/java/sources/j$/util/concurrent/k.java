package j$.util.concurrent;

import java.util.Map;

/* loaded from: classes2.dex */
public final class k implements Map.Entry {

    /* renamed from: a, reason: collision with root package name */
    public final Object f12400a;

    /* renamed from: b, reason: collision with root package name */
    public Object f12401b;

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f12402c;

    public k(Object obj, Object obj2, ConcurrentHashMap concurrentHashMap) {
        this.f12400a = obj;
        this.f12401b = obj2;
        this.f12402c = concurrentHashMap;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f12400a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f12401b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f12400a.hashCode() ^ this.f12401b.hashCode();
    }

    public final String toString() {
        return j$.com.android.tools.r8.a.G(this.f12400a, this.f12401b);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry;
        Object key;
        Object value;
        if (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || (value = entry.getValue()) == null) {
            return false;
        }
        Object obj2 = this.f12400a;
        if (key != obj2 && !key.equals(obj2)) {
            return false;
        }
        Object obj3 = this.f12401b;
        return value == obj3 || value.equals(obj3);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        obj.getClass();
        Object obj2 = this.f12401b;
        this.f12401b = obj;
        this.f12402c.put(this.f12400a, obj);
        return obj2;
    }
}
