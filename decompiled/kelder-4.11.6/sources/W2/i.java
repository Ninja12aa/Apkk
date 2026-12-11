package W2;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class i extends f {

    /* renamed from: U, reason: collision with root package name */
    public final transient l f3586U;

    /* renamed from: V, reason: collision with root package name */
    public final transient Object[] f3587V;

    /* renamed from: W, reason: collision with root package name */
    public final transient int f3588W;

    public i(l lVar, Object[] objArr, int i5) {
        this.f3586U = lVar;
        this.f3587V = objArr;
        this.f3588W = i5;
    }

    @Override // W2.a
    public final int a(Object[] objArr) {
        d dVar = this.f3581T;
        if (dVar == null) {
            dVar = new h(this);
            this.f3581T = dVar;
        }
        return dVar.a(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f3586U.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        d dVar = this.f3581T;
        if (dVar == null) {
            dVar = new h(this);
            this.f3581T = dVar;
        }
        return dVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f3588W;
    }
}
