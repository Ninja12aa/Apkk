package androidx.datastore.preferences.protobuf;

import java.util.Map;

/* loaded from: classes.dex */
public final class a0 implements Map.Entry, Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final Comparable f8928a;

    /* renamed from: b, reason: collision with root package name */
    public Object f8929b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Z f8930c;

    public a0(Z z8, Comparable comparable, Object obj) {
        this.f8930c = z8;
        this.f8928a = comparable;
        this.f8929b = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f8928a.compareTo(((a0) obj).f8928a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f8928a;
                if (comparable == null ? key == null : comparable.equals(key)) {
                    Object obj2 = this.f8929b;
                    Object value = entry.getValue();
                    if (obj2 == null ? value == null : obj2.equals(value)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f8928a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f8929b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f8928a;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f8929b;
        return (obj != null ? obj.hashCode() : 0) ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f8930c.b();
        Object obj2 = this.f8929b;
        this.f8929b = obj;
        return obj2;
    }

    public final String toString() {
        return this.f8928a + "=" + this.f8929b;
    }
}
