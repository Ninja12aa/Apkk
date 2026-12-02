package androidx.datastore.preferences.protobuf;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e0 extends AbstractMap {

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ int f5894Y = 0;

    /* renamed from: H, reason: collision with root package name */
    public List f5895H;

    /* renamed from: L, reason: collision with root package name */
    public Map f5896L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f5897M;

    /* renamed from: Q, reason: collision with root package name */
    public volatile Y.a f5898Q;

    /* renamed from: X, reason: collision with root package name */
    public Map f5899X;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.AbstractMap, androidx.datastore.preferences.protobuf.e0] */
    public static e0 f() {
        ?? abstractMap = new AbstractMap();
        abstractMap.f5895H = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        abstractMap.f5896L = map;
        abstractMap.f5899X = map;
        return abstractMap;
    }

    public final int a(Comparable comparable) {
        int i6;
        int size = this.f5895H.size();
        int i7 = size - 1;
        if (i7 >= 0) {
            int compareTo = comparable.compareTo(((f0) this.f5895H.get(i7)).f5902H);
            if (compareTo > 0) {
                i6 = size + 1;
                return -i6;
            }
            if (compareTo == 0) {
                return i7;
            }
        }
        int i8 = 0;
        while (i8 <= i7) {
            int i9 = (i8 + i7) / 2;
            int compareTo2 = comparable.compareTo(((f0) this.f5895H.get(i9)).f5902H);
            if (compareTo2 < 0) {
                i7 = i9 - 1;
            } else if (compareTo2 > 0) {
                i8 = i9 + 1;
            } else {
                return i9;
            }
        }
        i6 = i8 + 1;
        return -i6;
    }

    public final void b() {
        if (!this.f5897M) {
        } else {
            throw new UnsupportedOperationException();
        }
    }

    public final Map.Entry c(int i6) {
        return (Map.Entry) this.f5895H.get(i6);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.f5895H.isEmpty()) {
            this.f5895H.clear();
        }
        if (!this.f5896L.isEmpty()) {
            this.f5896L.clear();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        if (a(comparable) < 0 && !this.f5896L.containsKey(comparable)) {
            return false;
        }
        return true;
    }

    public final Set d() {
        if (this.f5896L.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        return this.f5896L.entrySet();
    }

    public final SortedMap e() {
        b();
        if (this.f5896L.isEmpty() && !(this.f5896L instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f5896L = treeMap;
            this.f5899X = treeMap.descendingMap();
        }
        return (SortedMap) this.f5896L;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f5898Q == null) {
            this.f5898Q = new Y.a(this, 1);
        }
        return this.f5898Q;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof e0)) {
                return super.equals(obj);
            }
            e0 e0Var = (e0) obj;
            int size = size();
            if (size == e0Var.size()) {
                int size2 = this.f5895H.size();
                if (size2 != e0Var.f5895H.size()) {
                    return ((AbstractSet) entrySet()).equals(e0Var.entrySet());
                }
                for (int i6 = 0; i6 < size2; i6++) {
                    if (c(i6).equals(e0Var.c(i6))) {
                    }
                }
                if (size2 != size) {
                    return this.f5896L.equals(e0Var.f5896L);
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int a6 = a(comparable);
        if (a6 >= 0) {
            return ((f0) this.f5895H.get(a6)).setValue(obj);
        }
        b();
        if (this.f5895H.isEmpty() && !(this.f5895H instanceof ArrayList)) {
            this.f5895H = new ArrayList(16);
        }
        int i6 = -(a6 + 1);
        if (i6 >= 16) {
            return e().put(comparable, obj);
        }
        if (this.f5895H.size() == 16) {
            f0 f0Var = (f0) this.f5895H.remove(15);
            e().put(f0Var.f5902H, f0Var.f5903L);
        }
        this.f5895H.add(i6, new f0(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int a6 = a(comparable);
        if (a6 >= 0) {
            return ((f0) this.f5895H.get(a6)).f5903L;
        }
        return this.f5896L.get(comparable);
    }

    public final Object h(int i6) {
        b();
        Object obj = ((f0) this.f5895H.remove(i6)).f5903L;
        if (!this.f5896L.isEmpty()) {
            Iterator it = e().entrySet().iterator();
            List list = this.f5895H;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new f0(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f5895H.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            i6 += ((f0) this.f5895H.get(i7)).hashCode();
        }
        if (this.f5896L.size() > 0) {
            return this.f5896L.hashCode() + i6;
        }
        return i6;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int a6 = a(comparable);
        if (a6 >= 0) {
            return h(a6);
        }
        if (this.f5896L.isEmpty()) {
            return null;
        }
        return this.f5896L.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f5896L.size() + this.f5895H.size();
    }
}
