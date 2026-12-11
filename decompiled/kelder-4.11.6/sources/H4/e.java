package H4;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* loaded from: classes.dex */
public final class e implements Map.Entry, S4.a {

    /* renamed from: S, reason: collision with root package name */
    public final g f2029S;

    /* renamed from: T, reason: collision with root package name */
    public final int f2030T;

    /* renamed from: U, reason: collision with root package name */
    public final int f2031U;

    public e(g map, int i5) {
        kotlin.jvm.internal.l.f(map, "map");
        this.f2029S = map;
        this.f2030T = i5;
        this.f2031U = map.f2044Z;
    }

    public final void a() {
        if (this.f2029S.f2044Z != this.f2031U) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return kotlin.jvm.internal.l.a(entry.getKey(), getKey()) && kotlin.jvm.internal.l.a(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        a();
        return this.f2029S.f2037S[this.f2030T];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        a();
        Object[] objArr = this.f2029S.f2038T;
        kotlin.jvm.internal.l.c(objArr);
        return objArr[this.f2030T];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int hashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return hashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        a();
        g gVar = this.f2029S;
        gVar.c();
        Object[] objArr = gVar.f2038T;
        if (objArr == null) {
            int length = gVar.f2037S.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            gVar.f2038T = objArr;
        }
        int i5 = this.f2030T;
        Object obj2 = objArr[i5];
        objArr[i5] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
