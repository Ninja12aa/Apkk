package com.google.protobuf;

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
public final class g0 extends AbstractMap {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f11351t = 0;

    /* renamed from: a, reason: collision with root package name */
    public final int f11352a;

    /* renamed from: b, reason: collision with root package name */
    public List f11353b = Collections.EMPTY_LIST;

    /* renamed from: c, reason: collision with root package name */
    public Map f11354c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f11355d;

    /* renamed from: e, reason: collision with root package name */
    public volatile androidx.datastore.preferences.protobuf.c0 f11356e;

    /* renamed from: f, reason: collision with root package name */
    public Map f11357f;

    public g0(int i9) {
        this.f11352a = i9;
        Map map = Collections.EMPTY_MAP;
        this.f11354c = map;
        this.f11357f = map;
    }

    public final int a(Comparable comparable) {
        int i9;
        int size = this.f11353b.size();
        int i10 = size - 1;
        if (i10 >= 0) {
            int compareTo = comparable.compareTo(((k0) this.f11353b.get(i10)).f11370a);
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
            int compareTo2 = comparable.compareTo(((k0) this.f11353b.get(i12)).f11370a);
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
        if (this.f11355d) {
            throw new UnsupportedOperationException();
        }
    }

    public final Map.Entry c(int i9) {
        return (Map.Entry) this.f11353b.get(i9);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.f11353b.isEmpty()) {
            this.f11353b.clear();
        }
        if (this.f11354c.isEmpty()) {
            return;
        }
        this.f11354c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f11354c.containsKey(comparable);
    }

    public final Iterable d() {
        return this.f11354c.isEmpty() ? j0.f11369b : this.f11354c.entrySet();
    }

    public final SortedMap e() {
        b();
        if (this.f11354c.isEmpty() && !(this.f11354c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f11354c = treeMap;
            this.f11357f = treeMap.descendingMap();
        }
        return (SortedMap) this.f11354c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f11356e == null) {
            this.f11356e = new androidx.datastore.preferences.protobuf.c0(1, this);
        }
        return this.f11356e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return super.equals(obj);
        }
        g0 g0Var = (g0) obj;
        int size = size();
        if (size == g0Var.size()) {
            int size2 = this.f11353b.size();
            if (size2 != g0Var.f11353b.size()) {
                return ((AbstractSet) entrySet()).equals(g0Var.entrySet());
            }
            for (int i9 = 0; i9 < size2; i9++) {
                if (c(i9).equals(g0Var.c(i9))) {
                }
            }
            if (size2 != size) {
                return this.f11354c.equals(g0Var.f11354c);
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int a2 = a(comparable);
        if (a2 >= 0) {
            return ((k0) this.f11353b.get(a2)).setValue(obj);
        }
        b();
        boolean isEmpty = this.f11353b.isEmpty();
        int i9 = this.f11352a;
        if (isEmpty && !(this.f11353b instanceof ArrayList)) {
            this.f11353b = new ArrayList(i9);
        }
        int i10 = -(a2 + 1);
        if (i10 >= i9) {
            return e().put(comparable, obj);
        }
        if (this.f11353b.size() == i9) {
            k0 k0Var = (k0) this.f11353b.remove(i9 - 1);
            e().put(k0Var.f11370a, k0Var.f11371b);
        }
        this.f11353b.add(i10, new k0(this, comparable, obj));
        return null;
    }

    public final Object g(int i9) {
        b();
        Object obj = ((k0) this.f11353b.remove(i9)).f11371b;
        if (!this.f11354c.isEmpty()) {
            Iterator it = e().entrySet().iterator();
            List list = this.f11353b;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new k0(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int a2 = a(comparable);
        return a2 >= 0 ? ((k0) this.f11353b.get(a2)).f11371b : this.f11354c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f11353b.size();
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i9 += ((k0) this.f11353b.get(i10)).hashCode();
        }
        return this.f11354c.size() > 0 ? this.f11354c.hashCode() + i9 : i9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int a2 = a(comparable);
        if (a2 >= 0) {
            return g(a2);
        }
        if (this.f11354c.isEmpty()) {
            return null;
        }
        return this.f11354c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f11354c.size() + this.f11353b.size();
    }
}
