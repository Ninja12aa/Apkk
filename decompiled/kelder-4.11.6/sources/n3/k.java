package n3;

import Y2.Q;
import Y2.X;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class k implements Map, Serializable {
    private static final long serialVersionUID = 912559;

    /* renamed from: S, reason: collision with root package name */
    public transient y f11361S;

    /* renamed from: T, reason: collision with root package name */
    public transient z f11362T;

    /* renamed from: U, reason: collision with root package name */
    public transient C1644A f11363U;

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // java.util.Map
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final m entrySet() {
        y yVar = this.f11361S;
        if (yVar != null) {
            return yVar;
        }
        C1645B c1645b = (C1645B) this;
        y yVar2 = new y(c1645b, c1645b.f11331W, c1645b.f11332X);
        this.f11361S = yVar2;
        return yVar2;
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
        C1644A c1644a = this.f11363U;
        if (c1644a == null) {
            C1645B c1645b = (C1645B) this;
            C1644A c1644a2 = new C1644A(c1645b.f11331W, 1, c1645b.f11332X);
            this.f11363U = c1644a2;
            c1644a = c1644a2;
        }
        return c1644a.contains(obj);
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
        return X.a(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((C1645B) this).size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        z zVar = this.f11362T;
        if (zVar != null) {
            return zVar;
        }
        C1645B c1645b = (C1645B) this;
        z zVar2 = new z(c1645b, new C1644A(c1645b.f11331W, 0, c1645b.f11332X));
        this.f11362T = zVar2;
        return zVar2;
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
        int i5 = ((C1645B) this).f11332X;
        Q.b(i5, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(i5 * 8, 1073741824L));
        sb.append('{');
        T2.g it = ((y) entrySet()).iterator();
        boolean z2 = true;
        while (true) {
            C1653d c1653d = (C1653d) it;
            if (!c1653d.hasNext()) {
                sb.append('}');
                return sb.toString();
            }
            Map.Entry entry = (Map.Entry) c1653d.next();
            if (!z2) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z2 = false;
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        C1644A c1644a = this.f11363U;
        if (c1644a != null) {
            return c1644a;
        }
        C1645B c1645b = (C1645B) this;
        C1644A c1644a2 = new C1644A(c1645b.f11331W, 1, c1645b.f11332X);
        this.f11363U = c1644a2;
        return c1644a2;
    }

    public Object writeReplace() {
        return new j(this);
    }
}
