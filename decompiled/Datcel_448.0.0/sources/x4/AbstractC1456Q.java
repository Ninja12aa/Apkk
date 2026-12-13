package x4;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* renamed from: x4.Q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1456Q implements Map, Serializable {
    private static final long serialVersionUID = 912559;

    /* renamed from: a, reason: collision with root package name */
    public transient k0 f17506a;

    /* renamed from: b, reason: collision with root package name */
    public transient l0 f17507b;

    /* renamed from: c, reason: collision with root package name */
    public transient m0 f17508c;

    public static AbstractC1456Q a(Map map) {
        if ((map instanceof AbstractC1456Q) && !(map instanceof SortedMap)) {
            AbstractC1456Q abstractC1456Q = (AbstractC1456Q) map;
            abstractC1456Q.getClass();
            return abstractC1456Q;
        }
        Set<Map.Entry> entrySet = map.entrySet();
        D0.k kVar = new D0.k(entrySet != null ? entrySet.size() : 4, 14);
        if (entrySet != null) {
            int size = entrySet.size() * 2;
            Object[] objArr = (Object[]) kVar.f1285b;
            if (size > objArr.length) {
                kVar.f1285b = Arrays.copyOf(objArr, AbstractC1444E.e(objArr.length, size));
            }
        }
        for (Map.Entry entry : entrySet) {
            kVar.o(entry.getKey(), entry.getValue());
        }
        return kVar.f();
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // java.util.Map
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final AbstractC1461W entrySet() {
        k0 k0Var = this.f17506a;
        if (k0Var != null) {
            return k0Var;
        }
        n0 n0Var = (n0) this;
        k0 k0Var2 = new k0(n0Var, n0Var.f17578e, n0Var.f17579f);
        this.f17506a = k0Var2;
        return k0Var2;
    }

    @Override // java.util.Map
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final AbstractC1461W keySet() {
        l0 l0Var = this.f17507b;
        if (l0Var != null) {
            return l0Var;
        }
        n0 n0Var = (n0) this;
        l0 l0Var2 = new l0(n0Var, new m0(n0Var.f17578e, 0, n0Var.f17579f));
        this.f17507b = l0Var2;
        return l0Var2;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final AbstractC1445F values() {
        m0 m0Var = this.f17508c;
        if (m0Var != null) {
            return m0Var;
        }
        n0 n0Var = (n0) this;
        m0 m0Var2 = new m0(n0Var.f17578e, 1, n0Var.f17579f);
        this.f17508c = m0Var2;
        return m0Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return AbstractC1484t.f(obj, this);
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
        return AbstractC1484t.k(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((n0) this).size() == 0;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int i9 = ((n0) this).f17579f;
        AbstractC1484t.d(i9, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(i9 * 8, 1073741824L));
        sb.append('{');
        x0 it = ((k0) entrySet()).iterator();
        boolean z8 = true;
        while (true) {
            C1448I c1448i = (C1448I) it;
            if (!c1448i.hasNext()) {
                sb.append('}');
                return sb.toString();
            }
            Map.Entry entry = (Map.Entry) c1448i.next();
            if (!z8) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z8 = false;
        }
    }

    public Object writeReplace() {
        return new C1455P(this);
    }
}
