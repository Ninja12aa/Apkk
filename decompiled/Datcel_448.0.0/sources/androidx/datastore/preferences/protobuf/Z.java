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
public final class Z extends AbstractMap {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f8922f = 0;

    /* renamed from: a, reason: collision with root package name */
    public List f8923a;

    /* renamed from: b, reason: collision with root package name */
    public Map f8924b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f8925c;

    /* renamed from: d, reason: collision with root package name */
    public volatile c0 f8926d;

    /* renamed from: e, reason: collision with root package name */
    public Map f8927e;

    public static Z f() {
        Z z8 = new Z();
        z8.f8923a = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        z8.f8924b = map;
        z8.f8927e = map;
        return z8;
    }

    public final int a(Comparable comparable) {
        int i9;
        int size = this.f8923a.size();
        int i10 = size - 1;
        if (i10 >= 0) {
            int compareTo = comparable.compareTo(((a0) this.f8923a.get(i10)).f8928a);
            if (compareTo > 0) {
                i9 = size + 1;
                return -i9;
            }
            if (compareTo == 0) {
                return i10;
            }
        }
        int i11 = 0;
        while (i11 <= i10) {
            int i12 = (i11 + i10) / 2;
            int compareTo2 = comparable.compareTo(((a0) this.f8923a.get(i12)).f8928a);
            if (compareTo2 < 0) {
                i10 = i12 - 1;
            } else {
                if (compareTo2 <= 0) {
                    return i12;
                }
                i11 = i12 + 1;
            }
        }
        i9 = i11 + 1;
        return -i9;
    }

    public final void b() {
        if (this.f8925c) {
            throw new UnsupportedOperationException();
        }
    }

    public final Map.Entry c(int i9) {
        return (Map.Entry) this.f8923a.get(i9);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.f8923a.isEmpty()) {
            this.f8923a.clear();
        }
        if (this.f8924b.isEmpty()) {
            return;
        }
        this.f8924b.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f8924b.containsKey(comparable);
    }

    public final Set d() {
        return this.f8924b.isEmpty() ? Collections.EMPTY_SET : this.f8924b.entrySet();
    }

    public final SortedMap e() {
        b();
        if (this.f8924b.isEmpty() && !(this.f8924b instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f8924b = treeMap;
            this.f8927e = treeMap.descendingMap();
        }
        return (SortedMap) this.f8924b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f8926d == null) {
            this.f8926d = new c0(0, this);
        }
        return this.f8926d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z)) {
            return super.equals(obj);
        }
        Z z8 = (Z) obj;
        int size = size();
        if (size == z8.size()) {
            int size2 = this.f8923a.size();
            if (size2 != z8.f8923a.size()) {
                return ((AbstractSet) entrySet()).equals(z8.entrySet());
            }
            for (int i9 = 0; i9 < size2; i9++) {
                if (c(i9).equals(z8.c(i9))) {
                }
            }
            if (size2 != size) {
                return this.f8924b.equals(z8.f8924b);
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int a2 = a(comparable);
        if (a2 >= 0) {
            return ((a0) this.f8923a.get(a2)).setValue(obj);
        }
        b();
        if (this.f8923a.isEmpty() && !(this.f8923a instanceof ArrayList)) {
            this.f8923a = new ArrayList(16);
        }
        int i9 = -(a2 + 1);
        if (i9 >= 16) {
            return e().put(comparable, obj);
        }
        if (this.f8923a.size() == 16) {
            a0 a0Var = (a0) this.f8923a.remove(15);
            e().put(a0Var.f8928a, a0Var.f8929b);
        }
        this.f8923a.add(i9, new a0(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int a2 = a(comparable);
        return a2 >= 0 ? ((a0) this.f8923a.get(a2)).f8929b : this.f8924b.get(comparable);
    }

    public final Object h(int i9) {
        b();
        Object obj = ((a0) this.f8923a.remove(i9)).f8929b;
        if (!this.f8924b.isEmpty()) {
            Iterator it = e().entrySet().iterator();
            List list = this.f8923a;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new a0(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f8923a.size();
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i9 += ((a0) this.f8923a.get(i10)).hashCode();
        }
        return this.f8924b.size() > 0 ? this.f8924b.hashCode() + i9 : i9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int a2 = a(comparable);
        if (a2 >= 0) {
            return h(a2);
        }
        if (this.f8924b.isEmpty()) {
            return null;
        }
        return this.f8924b.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f8924b.size() + this.f8923a.size();
    }
}
