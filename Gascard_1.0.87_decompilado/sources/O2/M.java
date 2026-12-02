package O2;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class M extends H {

    /* renamed from: M, reason: collision with root package name */
    public final transient P f2487M;

    /* renamed from: Q, reason: collision with root package name */
    public final transient Object[] f2488Q;

    /* renamed from: X, reason: collision with root package name */
    public final transient int f2489X = 1;

    public M(P p6, Object[] objArr) {
        this.f2487M = p6;
        this.f2488Q = objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f2487M.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // O2.B
    public final int d(int i6, Object[] objArr) {
        G g6 = this.f2398L;
        if (g6 == null) {
            g6 = new L(this);
            this.f2398L = g6;
        }
        return g6.d(i6, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        G g6 = this.f2398L;
        if (g6 == null) {
            g6 = new L(this);
            this.f2398L = g6;
        }
        return g6.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f2489X;
    }
}
