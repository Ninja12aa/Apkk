package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.a6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1025a6 extends AbstractMap {

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ int f7796Y = 0;

    /* renamed from: S, reason: collision with root package name */
    public Object[] f7797S;

    /* renamed from: T, reason: collision with root package name */
    public int f7798T;

    /* renamed from: U, reason: collision with root package name */
    public Map f7799U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f7800V;

    /* renamed from: W, reason: collision with root package name */
    public volatile androidx.datastore.preferences.protobuf.d0 f7801W;

    /* renamed from: X, reason: collision with root package name */
    public Map f7802X;

    public C1025a6() {
        Map map = Collections.EMPTY_MAP;
        this.f7799U = map;
        this.f7802X = map;
    }

    public final Set a() {
        return this.f7799U.isEmpty() ? Collections.EMPTY_SET : this.f7799U.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        g();
        int d4 = d(comparable);
        if (d4 >= 0) {
            return ((C1033b6) this.f7797S[d4]).setValue(obj);
        }
        g();
        if (this.f7797S == null) {
            this.f7797S = new Object[16];
        }
        int i5 = -(d4 + 1);
        if (i5 >= 16) {
            return f().put(comparable, obj);
        }
        if (this.f7798T == 16) {
            C1033b6 c1033b6 = (C1033b6) this.f7797S[15];
            this.f7798T = 15;
            f().put(c1033b6.f7838S, c1033b6.f7839T);
        }
        Object[] objArr = this.f7797S;
        int length = objArr.length;
        System.arraycopy(objArr, i5, objArr, i5 + 1, 15 - i5);
        this.f7797S[i5] = new C1033b6(this, comparable, obj);
        this.f7798T++;
        return null;
    }

    public final C1033b6 c(int i5) {
        if (i5 < this.f7798T) {
            return (C1033b6) this.f7797S[i5];
        }
        throw new ArrayIndexOutOfBoundsException(i5);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        g();
        if (this.f7798T != 0) {
            this.f7797S = null;
            this.f7798T = 0;
        }
        if (this.f7799U.isEmpty()) {
            return;
        }
        this.f7799U.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return d(comparable) >= 0 || this.f7799U.containsKey(comparable);
    }

    public final int d(Comparable comparable) {
        int i5 = this.f7798T;
        int i6 = i5 - 1;
        int i7 = 0;
        if (i6 >= 0) {
            int compareTo = comparable.compareTo(((C1033b6) this.f7797S[i6]).f7838S);
            if (compareTo > 0) {
                return -(i5 + 1);
            }
            if (compareTo == 0) {
                return i6;
            }
        }
        while (i7 <= i6) {
            int i8 = (i7 + i6) / 2;
            int compareTo2 = comparable.compareTo(((C1033b6) this.f7797S[i8]).f7838S);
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

    public final Object e(int i5) {
        g();
        Object[] objArr = this.f7797S;
        Object obj = ((C1033b6) objArr[i5]).f7839T;
        System.arraycopy(objArr, i5 + 1, objArr, i5, (this.f7798T - i5) - 1);
        this.f7798T--;
        if (!this.f7799U.isEmpty()) {
            Iterator it = f().entrySet().iterator();
            Object[] objArr2 = this.f7797S;
            int i6 = this.f7798T;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i6] = new C1033b6(this, (Comparable) entry.getKey(), entry.getValue());
            this.f7798T++;
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f7801W == null) {
            this.f7801W = new androidx.datastore.preferences.protobuf.d0(3, this);
        }
        return this.f7801W;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1025a6)) {
            return super.equals(obj);
        }
        C1025a6 c1025a6 = (C1025a6) obj;
        int size = size();
        if (size == c1025a6.size()) {
            int i5 = this.f7798T;
            if (i5 != c1025a6.f7798T) {
                return entrySet().equals(c1025a6.entrySet());
            }
            for (int i6 = 0; i6 < i5; i6++) {
                if (c(i6).equals(c1025a6.c(i6))) {
                }
            }
            if (i5 != size) {
                return this.f7799U.equals(c1025a6.f7799U);
            }
            return true;
        }
        return false;
    }

    public final SortedMap f() {
        g();
        if (this.f7799U.isEmpty() && !(this.f7799U instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f7799U = treeMap;
            this.f7802X = treeMap.descendingMap();
        }
        return (SortedMap) this.f7799U;
    }

    public final void g() {
        if (this.f7800V) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int d4 = d(comparable);
        return d4 >= 0 ? ((C1033b6) this.f7797S[d4]).f7839T : this.f7799U.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i5 = this.f7798T;
        int i6 = 0;
        for (int i7 = 0; i7 < i5; i7++) {
            i6 += this.f7797S[i7].hashCode();
        }
        return this.f7799U.size() > 0 ? this.f7799U.hashCode() + i6 : i6;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        g();
        Comparable comparable = (Comparable) obj;
        int d4 = d(comparable);
        if (d4 >= 0) {
            return e(d4);
        }
        if (this.f7799U.isEmpty()) {
            return null;
        }
        return this.f7799U.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f7799U.size() + this.f7798T;
    }
}
