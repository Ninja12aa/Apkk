package J5;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class D5 implements Map, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient E5 f3441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient E5 f3442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient C4 f3443c;

    public abstract J5 a();

    public abstract H5 b();

    public abstract I5 c();

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        C4 c4A = this.f3443c;
        if (c4A == null) {
            c4A = a();
            this.f3443c = c4A;
        }
        return c4A.contains(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        E5 e10 = this.f3441a;
        if (e10 != null) {
            return e10;
        }
        H5 h5B = b();
        this.f3441a = h5B;
        return h5B;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        E5 e5B = this.f3441a;
        if (e5B == null) {
            e5B = b();
            this.f3441a = e5B;
        }
        Iterator it = e5B.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        E5 e10 = this.f3442b;
        if (e10 != null) {
            return e10;
        }
        I5 i5C = c();
        this.f3442b = i5C;
        return i5C;
    }

    @Override // java.util.Map
    @Deprecated
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        if (size < 0) {
            throw new IllegalArgumentException(Dc.a.k(size, "size cannot be negative but was: "));
        }
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb2.append('{');
        boolean z10 = true;
        for (Map.Entry entry : entrySet()) {
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
            z10 = false;
        }
        sb2.append('}');
        return sb2.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        C4 c10 = this.f3443c;
        if (c10 != null) {
            return c10;
        }
        J5 j5A = a();
        this.f3443c = j5A;
        return j5A;
    }
}
