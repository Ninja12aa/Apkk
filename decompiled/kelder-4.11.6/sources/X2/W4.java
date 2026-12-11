package X2;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class W4 extends T4 {

    /* renamed from: U, reason: collision with root package name */
    public final transient Z4 f3745U;

    /* renamed from: V, reason: collision with root package name */
    public final transient Object[] f3746V;

    /* renamed from: W, reason: collision with root package name */
    public final transient int f3747W = 1;

    public W4(Z4 z42, Object[] objArr) {
        this.f3745U = z42;
        this.f3746V = objArr;
    }

    @Override // X2.AbstractC0281l4
    public final int a(Object[] objArr) {
        S4 s42 = this.f3731T;
        if (s42 == null) {
            s42 = new V4(this);
            this.f3731T = s42;
        }
        return s42.a(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f3745U.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        S4 s42 = this.f3731T;
        if (s42 == null) {
            s42 = new V4(this);
            this.f3731T = s42;
        }
        return s42.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f3747W;
    }
}
