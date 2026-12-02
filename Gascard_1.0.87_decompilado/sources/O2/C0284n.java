package O2;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0284n extends AbstractMap {

    /* renamed from: H, reason: collision with root package name */
    public transient C0264l f3007H;

    /* renamed from: L, reason: collision with root package name */
    public transient C0343t f3008L;

    /* renamed from: M, reason: collision with root package name */
    public final transient Map f3009M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ C0363v f3010Q;

    public C0284n(C0363v c0363v, Map map) {
        this.f3010Q = c0363v;
        this.f3009M = map;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final r get(Object obj) {
        Object obj2;
        Map map = this.f3009M;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        C0363v c0363v = this.f3010Q;
        c0363v.getClass();
        List list = (List) collection;
        if (list instanceof RandomAccess) {
            return new r(c0363v, obj, list, null);
        }
        return new r(c0363v, obj, list, null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Map map = this.f3009M;
        C0363v c0363v = this.f3010Q;
        if (map == c0363v.f3082Q) {
            c0363v.c();
            return;
        }
        C0274m c0274m = new C0274m(this);
        while (c0274m.hasNext()) {
            c0274m.next();
            c0274m.remove();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.f3009M;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C0264l c0264l = this.f3007H;
        if (c0264l == null) {
            C0264l c0264l2 = new C0264l(this);
            this.f3007H = c0264l2;
            return c0264l2;
        }
        return c0264l;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this != obj && !this.f3009M.equals(obj)) {
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f3009M.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return this.f3010Q.b();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        Collection collection = (Collection) this.f3009M.remove(obj);
        if (collection == null) {
            return null;
        }
        C0363v c0363v = this.f3010Q;
        c0363v.getClass();
        ArrayList arrayList = new ArrayList(3);
        arrayList.addAll(collection);
        c0363v.f3083X -= collection.size();
        collection.clear();
        return arrayList;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f3009M.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f3009M.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C0343t c0343t = this.f3008L;
        if (c0343t == null) {
            C0343t c0343t2 = new C0343t(this);
            this.f3008L = c0343t2;
            return c0343t2;
        }
        return c0343t;
    }
}
