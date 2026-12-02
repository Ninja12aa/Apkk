package Y;

import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f extends k implements Map {

    /* renamed from: Q, reason: collision with root package name */
    public a f5239Q;

    /* renamed from: X, reason: collision with root package name */
    public c f5240X;

    /* renamed from: Y, reason: collision with root package name */
    public e f5241Y;

    @Override // java.util.Map
    public final Set entrySet() {
        a aVar = this.f5239Q;
        if (aVar == null) {
            a aVar2 = new a(this, 0);
            this.f5239Q = aVar2;
            return aVar2;
        }
        return aVar;
    }

    public final boolean i(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean j(Collection collection) {
        int i6 = this.f5259M;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        if (i6 != this.f5259M) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        c cVar = this.f5240X;
        if (cVar == null) {
            c cVar2 = new c(this);
            this.f5240X = cVar2;
            return cVar2;
        }
        return cVar;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.f5259M;
        int i6 = this.f5259M;
        int[] iArr = this.f5257H;
        if (iArr.length < size) {
            int[] copyOf = Arrays.copyOf(iArr, size);
            G5.i.e("copyOf(this, newSize)", copyOf);
            this.f5257H = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f5258L, size * 2);
            G5.i.e("copyOf(this, newSize)", copyOf2);
            this.f5258L = copyOf2;
        }
        if (this.f5259M == i6) {
            for (Map.Entry entry : map.entrySet()) {
                put(entry.getKey(), entry.getValue());
            }
            return;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Map
    public final Collection values() {
        e eVar = this.f5241Y;
        if (eVar == null) {
            e eVar2 = new e(this);
            this.f5241Y = eVar2;
            return eVar2;
        }
        return eVar;
    }
}
