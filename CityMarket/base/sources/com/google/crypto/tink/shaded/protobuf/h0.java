package com.google.crypto.tink.shaded.protobuf;

import com.huawei.hms.framework.common.ContainerUtils;
import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: SmallSortedMap.java */
/* JADX INFO: loaded from: classes.dex */
public class h0<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f21286g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f21287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<K, V> f21289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f21290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile h0<K, V>.e f21291e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<K, V> f21292f;

    /* JADX INFO: compiled from: SmallSortedMap.java */
    public class a implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f21293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Iterator<Map.Entry<K, V>> f21294b;

        private a() {
            this.f21293a = h0.this.f21288b;
        }

        public /* synthetic */ a(h0 h0Var, int i10) {
            this();
        }

        public final Iterator<Map.Entry<K, V>> a() {
            if (this.f21294b == null) {
                this.f21294b = h0.this.f21292f.entrySet().iterator();
            }
            return this.f21294b;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i10 = this.f21293a;
            return (i10 > 0 && i10 <= h0.this.f21288b) || a().hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (a().hasNext()) {
                return a().next();
            }
            Object[] objArr = h0.this.f21287a;
            int i10 = this.f21293a - 1;
            this.f21293a = i10;
            return (c) objArr[i10];
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    public class b extends h0<K, V>.e {
        private b() {
            super(h0.this, 0);
        }

        public /* synthetic */ b(h0 h0Var, int i10) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h0.e, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new a(h0.this, 0);
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    public class c implements Map.Entry<K, V>, Comparable<h0<K, V>.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f21297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public V f21298b;

        public c(K k10, V v10) {
            this.f21297a = k10;
            this.f21298b = v10;
        }

        public c(h0 h0Var, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f21297a.compareTo(((c) obj).f21297a);
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            boolean zEquals;
            boolean zEquals2;
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            K k10 = this.f21297a;
            if (k10 == null) {
                zEquals = key == null;
            } else {
                zEquals = k10.equals(key);
            }
            if (zEquals) {
                V v10 = this.f21298b;
                Object value = entry.getValue();
                if (v10 == null) {
                    zEquals2 = value == null;
                } else {
                    zEquals2 = v10.equals(value);
                }
                if (zEquals2) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public final Object getKey() {
            return this.f21297a;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f21298b;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K k10 = this.f21297a;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v10 = this.f21298b;
            return (v10 != null ? v10.hashCode() : 0) ^ iHashCode;
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v10) {
            int i10 = h0.f21286g;
            h0.this.b();
            V v11 = this.f21298b;
            this.f21298b = v10;
            return v11;
        }

        public final String toString() {
            return Dc.a.l(String.valueOf(this.f21297a), ContainerUtils.KEY_VALUE_DELIMITER, String.valueOf(this.f21298b));
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    public class d implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f21300a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f21301b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Iterator<Map.Entry<K, V>> f21302c;

        private d() {
            this.f21300a = -1;
        }

        public /* synthetic */ d(h0 h0Var, int i10) {
            this();
        }

        public final Iterator<Map.Entry<K, V>> a() {
            if (this.f21302c == null) {
                this.f21302c = h0.this.f21289c.entrySet().iterator();
            }
            return this.f21302c;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i10 = this.f21300a + 1;
            h0 h0Var = h0.this;
            if (i10 >= h0Var.f21288b) {
                return !h0Var.f21289c.isEmpty() && a().hasNext();
            }
            return true;
        }

        @Override // java.util.Iterator
        public final Object next() {
            this.f21301b = true;
            int i10 = this.f21300a + 1;
            this.f21300a = i10;
            h0 h0Var = h0.this;
            return i10 < h0Var.f21288b ? (c) h0Var.f21287a[i10] : a().next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.f21301b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f21301b = false;
            int i10 = h0.f21286g;
            h0 h0Var = h0.this;
            h0Var.b();
            int i11 = this.f21300a;
            if (i11 >= h0Var.f21288b) {
                a().remove();
            } else {
                this.f21300a = i11 - 1;
                h0Var.i(i11);
            }
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    public class e extends AbstractSet<Map.Entry<K, V>> {
        private e() {
        }

        public /* synthetic */ e(h0 h0Var, int i10) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (contains(entry)) {
                return false;
            }
            h0.this.put((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            h0.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = h0.this.get(entry.getKey());
            Object value = entry.getValue();
            return obj2 == value || (obj2 != null && obj2.equals(value));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new d(h0.this, 0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            h0.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return h0.this.size();
        }
    }

    private h0() {
        this.f21289c = Collections.emptyMap();
        this.f21292f = Collections.emptyMap();
    }

    public /* synthetic */ h0(int i10) {
        this();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0036  */
    /* JADX WARN: Code duplicated, block: B:21:0x0034 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x003a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0030 A[SYNTHETIC] */
    public final int a(K k10) {
        int i10;
        int i11;
        int i12;
        int iCompareTo;
        int i13 = this.f21288b;
        int i14 = i13 - 1;
        if (i14 < 0) {
            i10 = 0;
            while (i10 <= i14) {
                i12 = (i10 + i14) / 2;
                iCompareTo = k10.compareTo(((c) this.f21287a[i12]).f21297a);
                if (iCompareTo < 0) {
                    i14 = i12 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i12;
                    }
                    i10 = i12 + 1;
                }
            }
            i11 = i10 + 1;
        } else {
            int iCompareTo2 = k10.compareTo(((c) this.f21287a[i14]).f21297a);
            if (iCompareTo2 > 0) {
                i11 = i13 + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i14;
                }
                i10 = 0;
                while (i10 <= i14) {
                    i12 = (i10 + i14) / 2;
                    iCompareTo = k10.compareTo(((c) this.f21287a[i12]).f21297a);
                    if (iCompareTo < 0) {
                        i14 = i12 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i12;
                        }
                        i10 = i12 + 1;
                    }
                }
                i11 = i10 + 1;
            }
        }
        return -i11;
    }

    public final void b() {
        if (this.f21290d) {
            throw new UnsupportedOperationException();
        }
    }

    public final c c(int i10) {
        if (i10 < this.f21288b) {
            return (c) this.f21287a[i10];
        }
        throw new ArrayIndexOutOfBoundsException(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (this.f21288b != 0) {
            this.f21287a = null;
            this.f21288b = 0;
        }
        if (this.f21289c.isEmpty()) {
            return;
        }
        this.f21289c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f21289c.containsKey(comparable);
    }

    public final Set d() {
        return this.f21289c.isEmpty() ? Collections.emptySet() : this.f21289c.entrySet();
    }

    public final SortedMap<K, V> e() {
        b();
        if (this.f21289c.isEmpty() && !(this.f21289c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f21289c = treeMap;
            this.f21292f = treeMap.descendingMap();
        }
        return (SortedMap) this.f21289c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.f21291e == null) {
            this.f21291e = new e(this, 0);
        }
        return this.f21291e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return super.equals(obj);
        }
        h0 h0Var = (h0) obj;
        int size = size();
        if (size != h0Var.size()) {
            return false;
        }
        int i10 = this.f21288b;
        if (i10 != h0Var.f21288b) {
            return ((AbstractSet) entrySet()).equals(h0Var.entrySet());
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (!c(i11).equals(h0Var.c(i11))) {
                return false;
            }
        }
        if (i10 != size) {
            return this.f21289c.equals(h0Var.f21289c);
        }
        return true;
    }

    public void g() {
        if (this.f21290d) {
            return;
        }
        this.f21289c = this.f21289c.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f21289c);
        this.f21292f = this.f21292f.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f21292f);
        this.f21290d = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? ((c) this.f21287a[iA]).f21298b : this.f21289c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final V put(K k10, V v10) {
        b();
        int iA = a(k10);
        if (iA >= 0) {
            return (V) ((c) this.f21287a[iA]).setValue(v10);
        }
        b();
        if (this.f21287a == null) {
            this.f21287a = new Object[16];
        }
        int i10 = -(iA + 1);
        if (i10 >= 16) {
            return e().put(k10, v10);
        }
        int i11 = this.f21288b;
        if (i11 == 16) {
            c cVar = (c) this.f21287a[15];
            this.f21288b = i11 - 1;
            e().put(cVar.f21297a, cVar.f21298b);
        }
        Object[] objArr = this.f21287a;
        System.arraycopy(objArr, i10, objArr, i10 + 1, (objArr.length - i10) - 1);
        this.f21287a[i10] = new c(k10, v10);
        this.f21288b++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i10 = this.f21288b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += this.f21287a[i11].hashCode();
        }
        return this.f21289c.size() > 0 ? iHashCode + this.f21289c.hashCode() : iHashCode;
    }

    public final V i(int i10) {
        b();
        Object[] objArr = this.f21287a;
        V v10 = ((c) objArr[i10]).f21298b;
        System.arraycopy(objArr, i10 + 1, objArr, i10, (this.f21288b - i10) - 1);
        this.f21288b--;
        if (!this.f21289c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = e().entrySet().iterator();
            this.f21287a[this.f21288b] = new c(this, it.next());
            this.f21288b++;
            it.remove();
        }
        return v10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return i(iA);
        }
        if (this.f21289c.isEmpty()) {
            return null;
        }
        return this.f21289c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f21289c.size() + this.f21288b;
    }
}
