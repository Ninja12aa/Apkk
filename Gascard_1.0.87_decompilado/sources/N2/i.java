package N2;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i extends f {

    /* renamed from: M, reason: collision with root package name */
    public final transient l f2221M;

    /* renamed from: Q, reason: collision with root package name */
    public final transient Object[] f2222Q;

    /* renamed from: X, reason: collision with root package name */
    public final transient int f2223X;

    public i(l lVar, Object[] objArr, int i6) {
        this.f2221M = lVar;
        this.f2222Q = objArr;
        this.f2223X = i6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f2221M.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // N2.a
    public final int d(Object[] objArr) {
        d dVar = this.f2216L;
        if (dVar == null) {
            dVar = new h(this);
            this.f2216L = dVar;
        }
        return dVar.d(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        d dVar = this.f2216L;
        if (dVar == null) {
            dVar = new h(this);
            this.f2216L = dVar;
        }
        return dVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f2223X;
    }
}
