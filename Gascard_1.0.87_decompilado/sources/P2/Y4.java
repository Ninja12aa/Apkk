package P2;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Y4 extends V4 {

    /* renamed from: M, reason: collision with root package name */
    public final transient O2.P f3505M;

    /* renamed from: Q, reason: collision with root package name */
    public final transient Object[] f3506Q;

    /* renamed from: X, reason: collision with root package name */
    public final transient int f3507X = 1;

    public Y4(O2.P p6, Object[] objArr) {
        this.f3505M = p6;
        this.f3506Q = objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f3505M.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // P2.AbstractC0503m4
    public final int d(Object[] objArr) {
        U4 u42 = this.f3491L;
        if (u42 == null) {
            u42 = new X4(this);
            this.f3491L = u42;
        }
        return u42.d(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        U4 u42 = this.f3491L;
        if (u42 == null) {
            u42 = new X4(this);
            this.f3491L = u42;
        }
        return u42.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f3507X;
    }
}
