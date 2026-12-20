package androidx.datastore.preferences.protobuf;

import com.huawei.hms.framework.common.ContainerUtils;
import java.lang.Comparable;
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

/* JADX INFO: compiled from: SmallSortedMap.java */
/* JADX INFO: loaded from: classes.dex */
public class i0<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f14725g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<i0<K, V>.c> f14726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<K, V> f14727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile i0<K, V>.e f14729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<K, V> f14730e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile i0<K, V>.b f14731f;

    /* JADX INFO: compiled from: SmallSortedMap.java */
    public class a implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Iterator<Map.Entry<K, V>> f14733b;

        private a() {
            this.f14732a = i0.this.f14726a.size();
        }

        public /* synthetic */ a(i0 i0Var, h0 h0Var) {
            this();
        }

        public final Iterator<Map.Entry<K, V>> a() {
            if (this.f14733b == null) {
                this.f14733b = i0.this.f14730e.entrySet().iterator();
            }
            return this.f14733b;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i10 = this.f14732a;
            return (i10 > 0 && i10 <= i0.this.f14726a.size()) || a().hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (a().hasNext()) {
                return a().next();
            }
            List<i0<K, V>.c> list = i0.this.f14726a;
            int i10 = this.f14732a - 1;
            this.f14732a = i10;
            return list.get(i10);
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    public class b extends i0<K, V>.e {
        private b() {
            super(i0.this, null);
        }

        public /* synthetic */ b(i0 i0Var, h0 h0Var) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new a(i0.this, null);
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    public class c implements Map.Entry<K, V>, Comparable<i0<K, V>.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f14736a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public V f14737b;

        public c(K k10, V v10) {
            this.f14736a = k10;
            this.f14737b = v10;
        }

        public c(i0 i0Var, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f14736a.compareTo(((c) obj).f14736a);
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
            K k10 = this.f14736a;
            if (k10 == null) {
                zEquals = key == null;
            } else {
                zEquals = k10.equals(key);
            }
            if (zEquals) {
                V v10 = this.f14737b;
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
            return this.f14736a;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f14737b;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K k10 = this.f14736a;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v10 = this.f14737b;
            return (v10 != null ? v10.hashCode() : 0) ^ iHashCode;
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v10) {
            int i10 = i0.f14725g;
            i0.this.b();
            V v11 = this.f14737b;
            this.f14737b = v10;
            return v11;
        }

        public final String toString() {
            return this.f14736a + ContainerUtils.KEY_VALUE_DELIMITER + this.f14737b;
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    public class d implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f14740b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Iterator<Map.Entry<K, V>> f14741c;

        private d() {
            this.f14739a = -1;
        }

        public /* synthetic */ d(i0 i0Var, h0 h0Var) {
            this();
        }

        public final Iterator<Map.Entry<K, V>> a() {
            if (this.f14741c == null) {
                this.f14741c = i0.this.f14727b.entrySet().iterator();
            }
            return this.f14741c;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i10 = this.f14739a + 1;
            i0 i0Var = i0.this;
            if (i10 >= i0Var.f14726a.size()) {
                return !i0Var.f14727b.isEmpty() && a().hasNext();
            }
            return true;
        }

        @Override // java.util.Iterator
        public final Object next() {
            this.f14740b = true;
            int i10 = this.f14739a + 1;
            this.f14739a = i10;
            i0 i0Var = i0.this;
            return i10 < i0Var.f14726a.size() ? i0Var.f14726a.get(this.f14739a) : a().next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.f14740b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f14740b = false;
            int i10 = i0.f14725g;
            i0 i0Var = i0.this;
            i0Var.b();
            if (this.f14739a >= i0Var.f14726a.size()) {
                a().remove();
                return;
            }
            int i11 = this.f14739a;
            this.f14739a = i11 - 1;
            i0Var.i(i11);
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    public class e extends AbstractSet<Map.Entry<K, V>> {
        private e() {
        }

        public /* synthetic */ e(i0 i0Var, h0 h0Var) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (contains(entry)) {
                return false;
            }
            i0.this.put((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            i0.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = i0.this.get(entry.getKey());
            Object value = entry.getValue();
            return obj2 == value || (obj2 != null && obj2.equals(value));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new d(i0.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            i0.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return i0.this.size();
        }
    }

    private i0() {
        this.f14726a = Collections.emptyList();
        this.f14727b = Collections.emptyMap();
        this.f14730e = Collections.emptyMap();
    }

    public /* synthetic */ i0(h0 h0Var) {
        this();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0038 A[SYNTHETIC] */
    public final int a(K k10) {
        int i10;
        int i11;
        int i12;
        int iCompareTo;
        int size = this.f14726a.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i10 = 0;
            while (i10 <= i13) {
                i12 = (i10 + i13) / 2;
                iCompareTo = k10.compareTo(this.f14726a.get(i12).f14736a);
                if (iCompareTo < 0) {
                    i13 = i12 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i12;
                    }
                    i10 = i12 + 1;
                }
            }
            i11 = i10 + 1;
        } else {
            int iCompareTo2 = k10.compareTo(this.f14726a.get(i13).f14736a);
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i10 = 0;
                while (i10 <= i13) {
                    i12 = (i10 + i13) / 2;
                    iCompareTo = k10.compareTo(this.f14726a.get(i12).f14736a);
                    if (iCompareTo < 0) {
                        i13 = i12 - 1;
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
        if (this.f14728c) {
            throw new UnsupportedOperationException();
        }
    }

    public final Map.Entry<K, V> c(int i10) {
        return this.f14726a.get(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.f14726a.isEmpty()) {
            this.f14726a.clear();
        }
        if (this.f14727b.isEmpty()) {
            return;
        }
        this.f14727b.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f14727b.containsKey(comparable);
    }

    public final Set d() {
        return this.f14727b.isEmpty() ? Collections.emptySet() : this.f14727b.entrySet();
    }

    public final SortedMap<K, V> e() {
        b();
        if (this.f14727b.isEmpty() && !(this.f14727b instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f14727b = treeMap;
            this.f14730e = treeMap.descendingMap();
        }
        return (SortedMap) this.f14727b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.f14729d == null) {
            this.f14729d = new e(this, null);
        }
        return this.f14729d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return super.equals(obj);
        }
        i0 i0Var = (i0) obj;
        int size = size();
        if (size != i0Var.size()) {
            return false;
        }
        int size2 = this.f14726a.size();
        if (size2 != i0Var.f14726a.size()) {
            return entrySet().equals(i0Var.entrySet());
        }
        for (int i10 = 0; i10 < size2; i10++) {
            if (!c(i10).equals(i0Var.c(i10))) {
                return false;
            }
        }
        if (size2 != size) {
            return this.f14727b.equals(i0Var.f14727b);
        }
        return true;
    }

    public void g() {
        if (this.f14728c) {
            return;
        }
        this.f14727b = this.f14727b.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f14727b);
        this.f14730e = this.f14730e.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f14730e);
        this.f14728c = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? this.f14726a.get(iA).f14737b : this.f14727b.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final V put(K k10, V v10) {
        b();
        int iA = a(k10);
        if (iA >= 0) {
            return this.f14726a.get(iA).setValue(v10);
        }
        b();
        if (this.f14726a.isEmpty() && !(this.f14726a instanceof ArrayList)) {
            this.f14726a = new ArrayList(16);
        }
        int i10 = -(iA + 1);
        if (i10 >= 16) {
            return e().put(k10, v10);
        }
        if (this.f14726a.size() == 16) {
            i0<K, V>.c cVarRemove = this.f14726a.remove(15);
            e().put(cVarRemove.f14736a, cVarRemove.f14737b);
        }
        this.f14726a.add(i10, new c(k10, v10));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f14726a.size();
        int iHashCode = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iHashCode += this.f14726a.get(i10).hashCode();
        }
        return this.f14727b.size() > 0 ? iHashCode + this.f14727b.hashCode() : iHashCode;
    }

    public final V i(int i10) {
        b();
        V v10 = this.f14726a.remove(i10).f14737b;
        if (!this.f14727b.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = e().entrySet().iterator();
            this.f14726a.add(new c(this, it.next()));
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
        if (this.f14727b.isEmpty()) {
            return null;
        }
        return this.f14727b.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f14727b.size() + this.f14726a.size();
    }
}
