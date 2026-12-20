package p174kotlin.reflect.jvm.internal.impl.protobuf;

import com.huawei.hms.framework.common.ContainerUtils;
import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: SmallSortedMap.java */
/* JADX INFO: loaded from: classes3.dex */
public class u<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f32509f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<u<K, V>.b> f32511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<K, V> f32512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile u<K, V>.d f32514e;

    /* JADX INFO: compiled from: SmallSortedMap.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0406a f32515a = new C0406a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f32516b = new b();

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SmallSortedMap.java */
        public static class C0406a implements Iterator<Object> {
            @Override // java.util.Iterator
            public final boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public final Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public final void remove() {
                throw new UnsupportedOperationException();
            }
        }

        /* JADX INFO: compiled from: SmallSortedMap.java */
        public static class b implements Iterable<Object> {
            @Override // java.lang.Iterable
            public final Iterator<Object> iterator() {
                return a.f32515a;
            }
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    public class b implements Comparable<u<K, V>.b>, Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f32517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public V f32518b;

        public b(K k10, V v10) {
            this.f32517a = k10;
            this.f32518b = v10;
        }

        public b(u uVar, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f32517a.compareTo(((b) obj).f32517a);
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
            K k10 = this.f32517a;
            if (k10 == null) {
                zEquals = key == null;
            } else {
                zEquals = k10.equals(key);
            }
            if (zEquals) {
                V v10 = this.f32518b;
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
            return this.f32517a;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f32518b;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K k10 = this.f32517a;
            int iHashCode = k10 == null ? 0 : k10.hashCode();
            V v10 = this.f32518b;
            return (v10 != null ? v10.hashCode() : 0) ^ iHashCode;
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v10) {
            int i10 = u.f32509f;
            u.this.b();
            V v11 = this.f32518b;
            this.f32518b = v10;
            return v11;
        }

        public final String toString() {
            String strValueOf = String.valueOf(this.f32517a);
            String strValueOf2 = String.valueOf(this.f32518b);
            return Dc.a.m(new StringBuilder(strValueOf2.length() + strValueOf.length() + 1), strValueOf, ContainerUtils.KEY_VALUE_DELIMITER, strValueOf2);
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    public class c implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f32520a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f32521b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Iterator<Map.Entry<K, V>> f32522c;

        private c() {
            this.f32520a = -1;
        }

        public /* synthetic */ c(u uVar, t tVar) {
            this();
        }

        public final Iterator<Map.Entry<K, V>> a() {
            if (this.f32522c == null) {
                this.f32522c = u.this.f32512c.entrySet().iterator();
            }
            return this.f32522c;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f32520a + 1 < u.this.f32511b.size() || a().hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            this.f32521b = true;
            int i10 = this.f32520a + 1;
            this.f32520a = i10;
            u uVar = u.this;
            return i10 < uVar.f32511b.size() ? uVar.f32511b.get(this.f32520a) : a().next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.f32521b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f32521b = false;
            int i10 = u.f32509f;
            u uVar = u.this;
            uVar.b();
            if (this.f32520a >= uVar.f32511b.size()) {
                a().remove();
                return;
            }
            int i11 = this.f32520a;
            this.f32520a = i11 - 1;
            uVar.h(i11);
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    public class d extends AbstractSet<Map.Entry<K, V>> {
        private d() {
        }

        public /* synthetic */ d(u uVar, t tVar) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (contains(entry)) {
                return false;
            }
            u.this.put((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            u.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = u.this.get(entry.getKey());
            Object value = entry.getValue();
            return obj2 == value || (obj2 != null && obj2.equals(value));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new c(u.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            u.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return u.this.size();
        }
    }

    private u(int i10) {
        this.f32510a = i10;
        this.f32511b = Collections.emptyList();
        this.f32512c = Collections.emptyMap();
    }

    public /* synthetic */ u(int i10, t tVar) {
        this(i10);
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
        int size = this.f32511b.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i10 = 0;
            while (i10 <= i13) {
                i12 = (i10 + i13) / 2;
                iCompareTo = k10.compareTo(this.f32511b.get(i12).f32517a);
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
            int iCompareTo2 = k10.compareTo(this.f32511b.get(i13).f32517a);
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i10 = 0;
                while (i10 <= i13) {
                    i12 = (i10 + i13) / 2;
                    iCompareTo = k10.compareTo(this.f32511b.get(i12).f32517a);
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
        if (this.f32513d) {
            throw new UnsupportedOperationException();
        }
    }

    public final Iterable<Map.Entry<K, V>> c() {
        return this.f32512c.isEmpty() ? a.f32516b : this.f32512c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.f32511b.isEmpty()) {
            this.f32511b.clear();
        }
        if (this.f32512c.isEmpty()) {
            return;
        }
        this.f32512c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f32512c.containsKey(comparable);
    }

    public final SortedMap<K, V> d() {
        b();
        if (this.f32512c.isEmpty() && !(this.f32512c instanceof TreeMap)) {
            this.f32512c = new TreeMap();
        }
        return (SortedMap) this.f32512c;
    }

    public void e() {
        if (this.f32513d) {
            return;
        }
        this.f32512c = this.f32512c.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f32512c);
        this.f32513d = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.f32514e == null) {
            this.f32514e = new d(this, null);
        }
        return this.f32514e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final V put(K k10, V v10) {
        b();
        int iA = a(k10);
        if (iA >= 0) {
            return this.f32511b.get(iA).setValue(v10);
        }
        b();
        boolean zIsEmpty = this.f32511b.isEmpty();
        int i10 = this.f32510a;
        if (zIsEmpty && !(this.f32511b instanceof ArrayList)) {
            this.f32511b = new ArrayList(i10);
        }
        int i11 = -(iA + 1);
        if (i11 >= i10) {
            return d().put(k10, v10);
        }
        if (this.f32511b.size() == i10) {
            u<K, V>.b bVarRemove = this.f32511b.remove(i10 - 1);
            d().put(bVarRemove.f32517a, bVarRemove.f32518b);
        }
        this.f32511b.add(i11, new b(k10, v10));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? this.f32511b.get(iA).f32518b : this.f32512c.get(comparable);
    }

    public final V h(int i10) {
        b();
        V v10 = this.f32511b.remove(i10).f32518b;
        if (!this.f32512c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = d().entrySet().iterator();
            this.f32511b.add(new b(this, it.next()));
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
            return h(iA);
        }
        if (this.f32512c.isEmpty()) {
            return null;
        }
        return this.f32512c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f32512c.size() + this.f32511b.size();
    }
}
