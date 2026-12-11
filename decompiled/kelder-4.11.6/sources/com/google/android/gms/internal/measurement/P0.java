package com.google.android.gms.internal.measurement;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class P0 extends AbstractMap {

    /* renamed from: S, reason: collision with root package name */
    public Object[] f7065S;

    /* renamed from: T, reason: collision with root package name */
    public int f7066T;

    /* renamed from: U, reason: collision with root package name */
    public Map f7067U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f7068V;

    /* renamed from: W, reason: collision with root package name */
    public volatile androidx.datastore.preferences.protobuf.d0 f7069W;

    /* renamed from: X, reason: collision with root package name */
    public Map f7070X;

    public P0() {
        Map map = Collections.EMPTY_MAP;
        this.f7067U = map;
        this.f7070X = map;
    }

    public final Q0 a(int i5) {
        if (i5 < this.f7066T) {
            return (Q0) this.f7065S[i5];
        }
        throw new ArrayIndexOutOfBoundsException(i5);
    }

    public final Set b() {
        return this.f7067U.isEmpty() ? Collections.EMPTY_SET : this.f7067U.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        f();
        int e6 = e(comparable);
        if (e6 >= 0) {
            return ((Q0) this.f7065S[e6]).setValue(obj);
        }
        f();
        if (this.f7065S == null) {
            this.f7065S = new Object[16];
        }
        int i5 = -(e6 + 1);
        if (i5 >= 16) {
            return g().put(comparable, obj);
        }
        if (this.f7066T == 16) {
            Q0 q0 = (Q0) this.f7065S[15];
            this.f7066T = 15;
            g().put(q0.f7085S, q0.f7086T);
        }
        Object[] objArr = this.f7065S;
        int length = objArr.length;
        System.arraycopy(objArr, i5, objArr, i5 + 1, 15 - i5);
        this.f7065S[i5] = new Q0(this, comparable, obj);
        this.f7066T++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        f();
        if (this.f7066T != 0) {
            this.f7065S = null;
            this.f7066T = 0;
        }
        if (this.f7067U.isEmpty()) {
            return;
        }
        this.f7067U.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return e(comparable) >= 0 || this.f7067U.containsKey(comparable);
    }

    public final Object d(int i5) {
        f();
        Object[] objArr = this.f7065S;
        Object obj = ((Q0) objArr[i5]).f7086T;
        System.arraycopy(objArr, i5 + 1, objArr, i5, (this.f7066T - i5) - 1);
        this.f7066T--;
        if (!this.f7067U.isEmpty()) {
            Iterator it = g().entrySet().iterator();
            Object[] objArr2 = this.f7065S;
            int i6 = this.f7066T;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i6] = new Q0(this, (Comparable) entry.getKey(), entry.getValue());
            this.f7066T++;
            it.remove();
        }
        return obj;
    }

    public final int e(Comparable comparable) {
        int i5 = this.f7066T;
        int i6 = i5 - 1;
        int i7 = 0;
        if (i6 >= 0) {
            int compareTo = comparable.compareTo(((Q0) this.f7065S[i6]).f7085S);
            if (compareTo > 0) {
                return -(i5 + 1);
            }
            if (compareTo == 0) {
                return i6;
            }
        }
        while (i7 <= i6) {
            int i8 = (i7 + i6) / 2;
            int compareTo2 = comparable.compareTo(((Q0) this.f7065S[i8]).f7085S);
            if (compareTo2 < 0) {
                i6 = i8 - 1;
            } else {
                if (compareTo2 <= 0) {
                    return i8;
                }
                i7 = i8 + 1;
            }
        }
        return -(i7 + 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f7069W == null) {
            this.f7069W = new androidx.datastore.preferences.protobuf.d0(1, this);
        }
        return this.f7069W;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P0)) {
            return super.equals(obj);
        }
        P0 p0 = (P0) obj;
        int size = size();
        if (size == p0.size()) {
            int i5 = this.f7066T;
            if (i5 != p0.f7066T) {
                return entrySet().equals(p0.entrySet());
            }
            for (int i6 = 0; i6 < i5; i6++) {
                if (a(i6).equals(p0.a(i6))) {
                }
            }
            if (i5 != size) {
                return this.f7067U.equals(p0.f7067U);
            }
            return true;
        }
        return false;
    }

    public final void f() {
        if (this.f7068V) {
            throw new UnsupportedOperationException();
        }
    }

    public final SortedMap g() {
        f();
        if (this.f7067U.isEmpty() && !(this.f7067U instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f7067U = treeMap;
            this.f7070X = treeMap.descendingMap();
        }
        return (SortedMap) this.f7067U;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int e6 = e(comparable);
        return e6 >= 0 ? ((Q0) this.f7065S[e6]).f7086T : this.f7067U.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i5 = this.f7066T;
        int i6 = 0;
        for (int i7 = 0; i7 < i5; i7++) {
            i6 += this.f7065S[i7].hashCode();
        }
        return this.f7067U.size() > 0 ? this.f7067U.hashCode() + i6 : i6;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        f();
        Comparable comparable = (Comparable) obj;
        int e6 = e(comparable);
        if (e6 >= 0) {
            return d(e6);
        }
        if (this.f7067U.isEmpty()) {
            return null;
        }
        return this.f7067U.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f7067U.size() + this.f7066T;
    }
}
