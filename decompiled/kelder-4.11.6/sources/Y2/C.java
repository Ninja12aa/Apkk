package Y2;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class C extends AbstractC0544u {

    /* renamed from: U, reason: collision with root package name */
    public final transient X2.Z4 f4447U;

    /* renamed from: V, reason: collision with root package name */
    public final transient Object[] f4448V;

    /* renamed from: W, reason: collision with root package name */
    public final transient int f4449W = 1;

    public C(X2.Z4 z42, Object[] objArr) {
        this.f4447U = z42;
        this.f4448V = objArr;
    }

    @Override // Y2.AbstractC0500p
    public final int a(Object[] objArr) {
        AbstractC0535t abstractC0535t = this.f4902T;
        if (abstractC0535t == null) {
            abstractC0535t = new B(this);
            this.f4902T = abstractC0535t;
        }
        return abstractC0535t.a(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f4447U.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        AbstractC0535t abstractC0535t = this.f4902T;
        if (abstractC0535t == null) {
            abstractC0535t = new B(this);
            this.f4902T = abstractC0535t;
        }
        return abstractC0535t.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f4449W;
    }
}
