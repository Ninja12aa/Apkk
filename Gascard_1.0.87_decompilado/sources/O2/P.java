package O2;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class P implements Map, Serializable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f2542H;

    /* renamed from: L, reason: collision with root package name */
    public final transient Object[] f2543L;

    /* renamed from: M, reason: collision with root package name */
    public transient AbstractCollection f2544M;

    /* renamed from: Q, reason: collision with root package name */
    public transient AbstractCollection f2545Q;

    /* renamed from: X, reason: collision with root package name */
    public transient AbstractCollection f2546X;

    public /* synthetic */ P(int i6, Object[] objArr) {
        this.f2542H = i6;
        this.f2543L = objArr;
    }

    @Override // java.util.Map
    public final void clear() {
        switch (this.f2542H) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        switch (this.f2542H) {
            case 0:
                if (get(obj) != null) {
                    return true;
                }
                return false;
            default:
                if (get(obj) != null) {
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        switch (this.f2542H) {
            case 0:
                O o6 = (O) this.f2546X;
                if (o6 == null) {
                    o6 = new O(1, this.f2543L);
                    this.f2546X = o6;
                }
                return o6.contains(obj);
            default:
                P2.a5 a5Var = (P2.a5) this.f2546X;
                if (a5Var == null) {
                    a5Var = new P2.a5(1, this.f2543L);
                    this.f2546X = a5Var;
                }
                return a5Var.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.f2542H) {
            case 0:
                M m6 = (M) this.f2544M;
                if (m6 == null) {
                    M m7 = new M(this, this.f2543L);
                    this.f2544M = m7;
                    return m7;
                }
                return m6;
            default:
                P2.Y4 y42 = (P2.Y4) this.f2544M;
                if (y42 == null) {
                    P2.Y4 y43 = new P2.Y4(this, this.f2543L);
                    this.f2544M = y43;
                    return y43;
                }
                return y42;
        }
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        switch (this.f2542H) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Map)) {
                    return false;
                }
                return entrySet().equals(((Map) obj).entrySet());
            default:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Map)) {
                    return false;
                }
                return entrySet().equals(((Map) obj).entrySet());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(Object obj) {
        Object obj2;
        Object obj3;
        switch (this.f2542H) {
            case 0:
                if (obj != null) {
                    Object[] objArr = this.f2543L;
                    Object obj4 = objArr[0];
                    Objects.requireNonNull(obj4);
                    if (obj4.equals(obj)) {
                        obj2 = objArr[1];
                        Objects.requireNonNull(obj2);
                        if (obj2 != null) {
                            return null;
                        }
                        return obj2;
                    }
                }
                obj2 = null;
                if (obj2 != null) {
                }
            default:
                if (obj != null) {
                    Object[] objArr2 = this.f2543L;
                    Object obj5 = objArr2[0];
                    obj5.getClass();
                    if (obj5.equals(obj)) {
                        obj3 = objArr2[1];
                        obj3.getClass();
                        if (obj3 != null) {
                            return null;
                        }
                        return obj3;
                    }
                }
                obj3 = null;
                if (obj3 != null) {
                }
        }
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        switch (this.f2542H) {
            case 0:
                Object obj3 = get(obj);
                if (obj3 != null) {
                    return obj3;
                }
                return obj2;
            default:
                Object obj4 = get(obj);
                if (obj4 != null) {
                    return obj4;
                }
                return obj2;
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        int i6;
        switch (this.f2542H) {
            case 0:
                M m6 = (M) this.f2544M;
                if (m6 == null) {
                    m6 = new M(this, this.f2543L);
                    this.f2544M = m6;
                }
                return AbstractC0290n5.a(m6);
            default:
                P2.Y4 y42 = (P2.Y4) this.f2544M;
                if (y42 == null) {
                    y42 = new P2.Y4(this, this.f2543L);
                    this.f2544M = y42;
                }
                int i7 = 0;
                for (Object obj : y42) {
                    if (obj != null) {
                        i6 = obj.hashCode();
                    } else {
                        i6 = 0;
                    }
                    i7 += i6;
                }
                return i7;
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        switch (this.f2542H) {
            case 0:
                return false;
            default:
                return false;
        }
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.f2542H) {
            case 0:
                N n6 = (N) this.f2545Q;
                if (n6 == null) {
                    N n7 = new N(this, new O(0, this.f2543L));
                    this.f2545Q = n7;
                    return n7;
                }
                return n6;
            default:
                P2.Z4 z4 = (P2.Z4) this.f2545Q;
                if (z4 == null) {
                    P2.Z4 z42 = new P2.Z4(this, new P2.a5(0, this.f2543L));
                    this.f2545Q = z42;
                    return z42;
                }
                return z4;
        }
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        switch (this.f2542H) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        switch (this.f2542H) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        switch (this.f2542H) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final int size() {
        switch (this.f2542H) {
            case 0:
                return 1;
            default:
                return 1;
        }
    }

    public final String toString() {
        switch (this.f2542H) {
            case 0:
                boolean z3 = true;
                StringBuilder sb = new StringBuilder((int) Math.min(1 * 8, 1073741824L));
                sb.append('{');
                Iterator it = ((M) entrySet()).iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!z3) {
                        sb.append(", ");
                    }
                    sb.append(entry.getKey());
                    sb.append('=');
                    sb.append(entry.getValue());
                    z3 = false;
                }
                sb.append('}');
                return sb.toString();
            default:
                boolean z4 = true;
                StringBuilder sb2 = new StringBuilder((int) Math.min(1 * 8, 1073741824L));
                sb2.append('{');
                Iterator it2 = ((P2.Y4) entrySet()).iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it2.next();
                    if (!z4) {
                        sb2.append(", ");
                    }
                    sb2.append(entry2.getKey());
                    sb2.append('=');
                    sb2.append(entry2.getValue());
                    z4 = false;
                }
                sb2.append('}');
                return sb2.toString();
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        switch (this.f2542H) {
            case 0:
                O o6 = (O) this.f2546X;
                if (o6 == null) {
                    O o7 = new O(1, this.f2543L);
                    this.f2546X = o7;
                    return o7;
                }
                return o6;
            default:
                P2.a5 a5Var = (P2.a5) this.f2546X;
                if (a5Var == null) {
                    P2.a5 a5Var2 = new P2.a5(1, this.f2543L);
                    this.f2546X = a5Var2;
                    return a5Var2;
                }
                return a5Var;
        }
    }
}
