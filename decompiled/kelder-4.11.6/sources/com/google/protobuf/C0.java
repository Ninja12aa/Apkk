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
public final class C0 extends AbstractMap {

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ int f8252Y = 0;

    /* renamed from: S, reason: collision with root package name */
    public final int f8253S;

    /* renamed from: T, reason: collision with root package name */
    public List f8254T = Collections.EMPTY_LIST;

    /* renamed from: U, reason: collision with root package name */
    public Map f8255U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f8256V;

    /* renamed from: W, reason: collision with root package name */
    public volatile androidx.datastore.preferences.protobuf.d0 f8257W;

    /* renamed from: X, reason: collision with root package name */
    public Map f8258X;

    public C0(int i5) {
        this.f8253S = i5;
        Map map = Collections.EMPTY_MAP;
        this.f8255U = map;
        this.f8258X = map;
    }

    public final int a(Comparable comparable) {
        int i5;
        int size = this.f8254T.size();
        int i6 = size - 1;
        if (i6 >= 0) {
            int compareTo = comparable.compareTo(((G0) this.f8254T.get(i6)).f8265S);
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
            int compareTo2 = comparable.compareTo(((G0) this.f8254T.get(i8)).f8265S);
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
        if (this.f8256V) {
            throw new UnsupportedOperationException();
        }
    }

    public final Map.Entry c(int i5) {
        return (Map.Entry) this.f8254T.get(i5);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.f8254T.isEmpty()) {
            this.f8254T.clear();
        }
        if (this.f8255U.isEmpty()) {
            return;
        }
        this.f8255U.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f8255U.containsKey(comparable);
    }

    public final Iterable d() {
        return this.f8255U.isEmpty() ? F0.f8263b : this.f8255U.entrySet();
    }

    public final SortedMap e() {
        b();
        if (this.f8255U.isEmpty() && !(this.f8255U instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f8255U = treeMap;
            this.f8258X = treeMap.descendingMap();
        }
        return (SortedMap) this.f8255U;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f8257W == null) {
            this.f8257W = new androidx.datastore.preferences.protobuf.d0(4, this);
        }
        return this.f8257W;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0)) {
            return super.equals(obj);
        }
        C0 c02 = (C0) obj;
        int size = size();
        if (size == c02.size()) {
            int size2 = this.f8254T.size();
            if (size2 != c02.f8254T.size()) {
                return ((AbstractSet) entrySet()).equals(c02.entrySet());
            }
            for (int i5 = 0; i5 < size2; i5++) {
                if (c(i5).equals(c02.c(i5))) {
                }
            }
            if (size2 != size) {
                return this.f8255U.equals(c02.f8255U);
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int a3 = a(comparable);
        if (a3 >= 0) {
            return ((G0) this.f8254T.get(a3)).setValue(obj);
        }
        b();
        boolean isEmpty = this.f8254T.isEmpty();
        int i5 = this.f8253S;
        if (isEmpty && !(this.f8254T instanceof ArrayList)) {
            this.f8254T = new ArrayList(i5);
        }
        int i6 = -(a3 + 1);
        if (i6 >= i5) {
            return e().put(comparable, obj);
        }
        if (this.f8254T.size() == i5) {
            G0 g02 = (G0) this.f8254T.remove(i5 - 1);
            e().put(g02.f8265S, g02.f8266T);
        }
        this.f8254T.add(i6, new G0(this, comparable, obj));
        return null;
    }

    public final Object g(int i5) {
        b();
        Object obj = ((G0) this.f8254T.remove(i5)).f8266T;
        if (!this.f8255U.isEmpty()) {
            Iterator it = e().entrySet().iterator();
            List list = this.f8254T;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new G0(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int a3 = a(comparable);
        return a3 >= 0 ? ((G0) this.f8254T.get(a3)).f8266T : this.f8255U.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f8254T.size();
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += ((G0) this.f8254T.get(i6)).hashCode();
        }
        return this.f8255U.size() > 0 ? this.f8255U.hashCode() + i5 : i5;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int a3 = a(comparable);
        if (a3 >= 0) {
            return g(a3);
        }
        if (this.f8255U.isEmpty()) {
            return null;
        }
        return this.f8255U.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f8255U.size() + this.f8254T.size();
    }
}
