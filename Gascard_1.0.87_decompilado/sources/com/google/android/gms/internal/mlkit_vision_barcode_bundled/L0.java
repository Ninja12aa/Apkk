package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class L0 extends AbstractMap {

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ int f6740Z = 0;

    /* renamed from: H, reason: collision with root package name */
    public Object[] f6741H;

    /* renamed from: L, reason: collision with root package name */
    public int f6742L;

    /* renamed from: M, reason: collision with root package name */
    public Map f6743M;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f6744Q;

    /* renamed from: X, reason: collision with root package name */
    public volatile Y.a f6745X;

    /* renamed from: Y, reason: collision with root package name */
    public Map f6746Y;

    public L0() {
        Map map = Collections.EMPTY_MAP;
        this.f6743M = map;
        this.f6746Y = map;
    }

    public final Set a() {
        if (this.f6743M.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        return this.f6743M.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        g();
        int d6 = d(comparable);
        if (d6 >= 0) {
            return ((M0) this.f6741H[d6]).setValue(obj);
        }
        g();
        if (this.f6741H == null) {
            this.f6741H = new Object[16];
        }
        int i6 = -(d6 + 1);
        if (i6 >= 16) {
            return f().put(comparable, obj);
        }
        if (this.f6742L == 16) {
            M0 m02 = (M0) this.f6741H[15];
            this.f6742L = 15;
            f().put(m02.f6752H, m02.f6753L);
        }
        Object[] objArr = this.f6741H;
        int length = objArr.length;
        System.arraycopy(objArr, i6, objArr, i6 + 1, 15 - i6);
        this.f6741H[i6] = new M0(this, comparable, obj);
        this.f6742L++;
        return null;
    }

    public final M0 c(int i6) {
        if (i6 < this.f6742L) {
            return (M0) this.f6741H[i6];
        }
        throw new ArrayIndexOutOfBoundsException(i6);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        g();
        if (this.f6742L != 0) {
            this.f6741H = null;
            this.f6742L = 0;
        }
        if (!this.f6743M.isEmpty()) {
            this.f6743M.clear();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        if (d(comparable) < 0 && !this.f6743M.containsKey(comparable)) {
            return false;
        }
        return true;
    }

    public final int d(Comparable comparable) {
        int i6 = this.f6742L;
        int i7 = i6 - 1;
        int i8 = 0;
        if (i7 >= 0) {
            int compareTo = comparable.compareTo(((M0) this.f6741H[i7]).f6752H);
            if (compareTo > 0) {
                return -(i6 + 1);
            }
            if (compareTo == 0) {
                return i7;
            }
        }
        while (i8 <= i7) {
            int i9 = (i8 + i7) / 2;
            int compareTo2 = comparable.compareTo(((M0) this.f6741H[i9]).f6752H);
            if (compareTo2 < 0) {
                i7 = i9 - 1;
            } else if (compareTo2 > 0) {
                i8 = i9 + 1;
            } else {
                return i9;
            }
        }
        return -(i8 + 1);
    }

    public final Object e(int i6) {
        g();
        Object[] objArr = this.f6741H;
        Object obj = ((M0) objArr[i6]).f6753L;
        System.arraycopy(objArr, i6 + 1, objArr, i6, (this.f6742L - i6) - 1);
        this.f6742L--;
        if (!this.f6743M.isEmpty()) {
            Iterator it = f().entrySet().iterator();
            Object[] objArr2 = this.f6741H;
            int i7 = this.f6742L;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i7] = new M0(this, (Comparable) entry.getKey(), entry.getValue());
            this.f6742L++;
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f6745X == null) {
            this.f6745X = new Y.a(this, 2);
        }
        return this.f6745X;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof L0)) {
                return super.equals(obj);
            }
            L0 l02 = (L0) obj;
            int size = size();
            if (size == l02.size()) {
                int i6 = this.f6742L;
                if (i6 == l02.f6742L) {
                    for (int i7 = 0; i7 < i6; i7++) {
                        if (c(i7).equals(l02.c(i7))) {
                        }
                    }
                    if (i6 != size) {
                        return this.f6743M.equals(l02.f6743M);
                    }
                    return true;
                }
                return entrySet().equals(l02.entrySet());
            }
            return false;
        }
        return true;
    }

    public final SortedMap f() {
        g();
        if (this.f6743M.isEmpty() && !(this.f6743M instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f6743M = treeMap;
            this.f6746Y = treeMap.descendingMap();
        }
        return (SortedMap) this.f6743M;
    }

    public final void g() {
        if (!this.f6744Q) {
        } else {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int d6 = d(comparable);
        if (d6 >= 0) {
            return ((M0) this.f6741H[d6]).f6753L;
        }
        return this.f6743M.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i6 = this.f6742L;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            i7 += this.f6741H[i8].hashCode();
        }
        if (this.f6743M.size() > 0) {
            return this.f6743M.hashCode() + i7;
        }
        return i7;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        g();
        Comparable comparable = (Comparable) obj;
        int d6 = d(comparable);
        if (d6 >= 0) {
            return e(d6);
        }
        if (this.f6743M.isEmpty()) {
            return null;
        }
        return this.f6743M.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f6743M.size() + this.f6742L;
    }
}
