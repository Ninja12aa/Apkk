package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.p2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public class C2308p2 extends AbstractMap {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f19284g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f19285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19286b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f19288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile C2298n2 f19289e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f19287c = Collections.emptyMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map f19290f = Collections.emptyMap();

    private C2308p2() {
    }

    public /* synthetic */ C2308p2(C2303o2 c2303o2) {
    }

    public void a() {
        if (this.f19288d) {
            return;
        }
        this.f19287c = this.f19287c.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f19287c);
        this.f19290f = this.f19290f.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f19290f);
        this.f19288d = true;
    }

    public final int b() {
        return this.f19286b;
    }

    public final Set c() {
        return this.f19287c.isEmpty() ? Collections.emptySet() : this.f19287c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        j();
        if (this.f19286b != 0) {
            this.f19285a = null;
            this.f19286b = 0;
        }
        if (this.f19287c.isEmpty()) {
            return;
        }
        this.f19287c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return g(comparable) >= 0 || this.f19287c.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        j();
        int iG = g(comparable);
        if (iG >= 0) {
            return ((C2278j2) this.f19285a[iG]).setValue(obj);
        }
        j();
        if (this.f19285a == null) {
            this.f19285a = new Object[16];
        }
        int i10 = -(iG + 1);
        if (i10 >= 16) {
            return i().put(comparable, obj);
        }
        if (this.f19286b == 16) {
            C2278j2 c2278j2 = (C2278j2) this.f19285a[15];
            this.f19286b = 15;
            i().put(c2278j2.f19255a, c2278j2.f19256b);
        }
        Object[] objArr = this.f19285a;
        int length = objArr.length;
        System.arraycopy(objArr, i10, objArr, i10 + 1, 15 - i10);
        this.f19285a[i10] = new C2278j2(this, comparable, obj);
        this.f19286b++;
        return null;
    }

    public final C2278j2 e(int i10) {
        if (i10 < this.f19286b) {
            return (C2278j2) this.f19285a[i10];
        }
        throw new ArrayIndexOutOfBoundsException(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f19289e == null) {
            this.f19289e = new C2298n2(this, null);
        }
        return this.f19289e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2308p2)) {
            return super.equals(obj);
        }
        C2308p2 c2308p2 = (C2308p2) obj;
        int size = size();
        if (size != c2308p2.size()) {
            return false;
        }
        int i10 = this.f19286b;
        if (i10 != c2308p2.f19286b) {
            return entrySet().equals(c2308p2.entrySet());
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (!e(i11).equals(c2308p2.e(i11))) {
                return false;
            }
        }
        if (i10 != size) {
            return this.f19287c.equals(c2308p2.f19287c);
        }
        return true;
    }

    public final int g(Comparable comparable) {
        int i10 = this.f19286b;
        int i11 = i10 - 1;
        int i12 = 0;
        if (i11 >= 0) {
            int iCompareTo = comparable.compareTo(((C2278j2) this.f19285a[i11]).f19255a);
            if (iCompareTo > 0) {
                return -(i10 + 1);
            }
            if (iCompareTo == 0) {
                return i11;
            }
        }
        while (i12 <= i11) {
            int i13 = (i12 + i11) / 2;
            int iCompareTo2 = comparable.compareTo(((C2278j2) this.f19285a[i13]).f19255a);
            if (iCompareTo2 < 0) {
                i11 = i13 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i13;
                }
                i12 = i13 + 1;
            }
        }
        return -(i12 + 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iG = g(comparable);
        return iG >= 0 ? ((C2278j2) this.f19285a[iG]).f19256b : this.f19287c.get(comparable);
    }

    public final Object h(int i10) {
        j();
        Object[] objArr = this.f19285a;
        Object obj = ((C2278j2) objArr[i10]).f19256b;
        System.arraycopy(objArr, i10 + 1, objArr, i10, (this.f19286b - i10) - 1);
        this.f19286b--;
        if (!this.f19287c.isEmpty()) {
            Iterator it = i().entrySet().iterator();
            Object[] objArr2 = this.f19285a;
            int i11 = this.f19286b;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i11] = new C2278j2(this, (Comparable) entry.getKey(), entry.getValue());
            this.f19286b++;
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i10 = this.f19286b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += this.f19285a[i11].hashCode();
        }
        return this.f19287c.size() > 0 ? this.f19287c.hashCode() + iHashCode : iHashCode;
    }

    public final SortedMap i() {
        j();
        if (this.f19287c.isEmpty() && !(this.f19287c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f19287c = treeMap;
            this.f19290f = treeMap.descendingMap();
        }
        return (SortedMap) this.f19287c;
    }

    public final void j() {
        if (this.f19288d) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        j();
        Comparable comparable = (Comparable) obj;
        int iG = g(comparable);
        if (iG >= 0) {
            return h(iG);
        }
        if (this.f19287c.isEmpty()) {
            return null;
        }
        return this.f19287c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f19287c.size() + this.f19286b;
    }
}
