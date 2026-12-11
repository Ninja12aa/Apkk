package androidx.datastore.preferences.protobuf;

import java.util.Map;

/* loaded from: classes.dex */
public final class b0 implements Map.Entry, Comparable {

    /* renamed from: S, reason: collision with root package name */
    public final Comparable f5711S;

    /* renamed from: T, reason: collision with root package name */
    public Object f5712T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ a0 f5713U;

    public b0(a0 a0Var, Comparable comparable, Object obj) {
        this.f5713U = a0Var;
        this.f5711S = comparable;
        this.f5712T = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f5711S.compareTo(((b0) obj).f5711S);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f5711S;
                if (comparable == null ? key == null : comparable.equals(key)) {
                    Object obj2 = this.f5712T;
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
        return this.f5711S;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f5712T;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f5711S;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f5712T;
        return (obj != null ? obj.hashCode() : 0) ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f5713U.b();
        Object obj2 = this.f5712T;
        this.f5712T = obj;
        return obj2;
    }

    public final String toString() {
        return this.f5711S + "=" + this.f5712T;
    }
}
