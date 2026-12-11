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

/* loaded from: classes.dex */
public final class a0 extends AbstractMap {

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ int f5704X = 0;

    /* renamed from: S, reason: collision with root package name */
    public List f5705S;

    /* renamed from: T, reason: collision with root package name */
    public Map f5706T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f5707U;

    /* renamed from: V, reason: collision with root package name */
    public volatile d0 f5708V;

    /* renamed from: W, reason: collision with root package name */
    public Map f5709W;

    public static a0 f() {
        a0 a0Var = new a0();
        a0Var.f5705S = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        a0Var.f5706T = map;
        a0Var.f5709W = map;
        return a0Var;
    }

    public final int a(Comparable comparable) {
        int i5;
        int size = this.f5705S.size();
        int i6 = size - 1;
        if (i6 >= 0) {
            int compareTo = comparable.compareTo(((b0) this.f5705S.get(i6)).f5711S);
            if (compareTo > 0) {
                i5 = size + 1;
                return -i5;
            }
            if (compareTo == 0) {
                return i6;
            }
        }
        int i7 = 0;
        while (i7 <= i6) {
            int i8 = (i7 + i6) / 2;
            int compareTo2 = comparable.compareTo(((b0) this.f5705S.get(i8)).f5711S);
            if (compareTo2 < 0) {
                i6 = i8 - 1;
            } else {
                if (compareTo2 <= 0) {
                    return i8;
                }
                i7 = i8 + 1;
            }
        }
        i5 = i7 + 1;
        return -i5;
    }

    public final void b() {
        if (this.f5707U) {
            throw new UnsupportedOperationException();
        }
    }

    public final Map.Entry c(int i5) {
        return (Map.Entry) this.f5705S.get(i5);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.f5705S.isEmpty()) {
            this.f5705S.clear();
        }
        if (this.f5706T.isEmpty()) {
            return;
        }
        this.f5706T.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f5706T.containsKey(comparable);
    }

    public final Set d() {
        return this.f5706T.isEmpty() ? Collections.EMPTY_SET : this.f5706T.entrySet();
    }

    public final SortedMap e() {
        b();
        if (this.f5706T.isEmpty() && !(this.f5706T instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f5706T = treeMap;
            this.f5709W = treeMap.descendingMap();
        }
        return (SortedMap) this.f5706T;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f5708V == null) {
            this.f5708V = new d0(0, this);
        }
        return this.f5708V;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return super.equals(obj);
        }
        a0 a0Var = (a0) obj;
        int size = size();
        if (size == a0Var.size()) {
            int size2 = this.f5705S.size();
            if (size2 != a0Var.f5705S.size()) {
                return ((AbstractSet) entrySet()).equals(a0Var.entrySet());
            }
            for (int i5 = 0; i5 < size2; i5++) {
                if (c(i5).equals(a0Var.c(i5))) {
                }
            }
            if (size2 != size) {
                return this.f5706T.equals(a0Var.f5706T);
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int a3 = a(comparable);
        if (a3 >= 0) {
            return ((b0) this.f5705S.get(a3)).setValue(obj);
        }
        b();
        if (this.f5705S.isEmpty() && !(this.f5705S instanceof ArrayList)) {
            this.f5705S = new ArrayList(16);
        }
        int i5 = -(a3 + 1);
        if (i5 >= 16) {
            return e().put(comparable, obj);
        }
        if (this.f5705S.size() == 16) {
            b0 b0Var = (b0) this.f5705S.remove(15);
            e().put(b0Var.f5711S, b0Var.f5712T);
        }
        this.f5705S.add(i5, new b0(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int a3 = a(comparable);
        return a3 >= 0 ? ((b0) this.f5705S.get(a3)).f5712T : this.f5706T.get(comparable);
    }

    public final Object h(int i5) {
        b();
        Object obj = ((b0) this.f5705S.remove(i5)).f5712T;
        if (!this.f5706T.isEmpty()) {
            Iterator it = e().entrySet().iterator();
            List list = this.f5705S;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new b0(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f5705S.size();
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += ((b0) this.f5705S.get(i6)).hashCode();
        }
        return this.f5706T.size() > 0 ? this.f5706T.hashCode() + i5 : i5;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int a3 = a(comparable);
        if (a3 >= 0) {
            return h(a3);
        }
        if (this.f5706T.isEmpty()) {
            return null;
        }
        return this.f5706T.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f5706T.size() + this.f5705S.size();
    }
}
