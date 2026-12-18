package k4;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class h extends AbstractMap implements Serializable {

    /* renamed from: k, reason: collision with root package name */
    private static final Comparator f13266k = new a();

    /* renamed from: b, reason: collision with root package name */
    Comparator f13267b;

    /* renamed from: e, reason: collision with root package name */
    e f13268e;

    /* renamed from: f, reason: collision with root package name */
    int f13269f;

    /* renamed from: g, reason: collision with root package name */
    int f13270g;

    /* renamed from: h, reason: collision with root package name */
    final e f13271h;

    /* renamed from: i, reason: collision with root package name */
    private b f13272i;

    /* renamed from: j, reason: collision with root package name */
    private c f13273j;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    class b extends AbstractSet {

        /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
        /* loaded from: classes.dex */
        class a extends d {
            a() {
                super();
            }

            @Override // java.util.Iterator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                return a();
            }
        }

        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if ((obj instanceof Map.Entry) && h.this.c((Map.Entry) obj) != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            e c7;
            if (!(obj instanceof Map.Entry) || (c7 = h.this.c((Map.Entry) obj)) == null) {
                return false;
            }
            h.this.f(c7, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h.this.f13269f;
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    final class c extends AbstractSet {

        /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
        /* loaded from: classes.dex */
        class a extends d {
            a() {
                super();
            }

            @Override // java.util.Iterator
            public Object next() {
                return a().f13287i;
            }
        }

        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return h.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (h.this.g(obj) != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h.this.f13269f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public abstract class d implements Iterator {

        /* renamed from: b, reason: collision with root package name */
        e f13278b;

        /* renamed from: e, reason: collision with root package name */
        e f13279e = null;

        /* renamed from: f, reason: collision with root package name */
        int f13280f;

        d() {
            this.f13278b = h.this.f13271h.f13285g;
            this.f13280f = h.this.f13270g;
        }

        final e a() {
            e eVar = this.f13278b;
            h hVar = h.this;
            if (eVar != hVar.f13271h) {
                if (hVar.f13270g == this.f13280f) {
                    this.f13278b = eVar.f13285g;
                    this.f13279e = eVar;
                    return eVar;
                }
                throw new ConcurrentModificationException();
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f13278b != h.this.f13271h) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final void remove() {
            e eVar = this.f13279e;
            if (eVar != null) {
                h.this.f(eVar, true);
                this.f13279e = null;
                this.f13280f = h.this.f13270g;
                return;
            }
            throw new IllegalStateException();
        }
    }

    public h() {
        this(f13266k);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj == null || !obj.equals(obj2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    private void e(e eVar, boolean z6) {
        int i6;
        int i7;
        int i8;
        int i9;
        while (eVar != null) {
            e eVar2 = eVar.f13283e;
            e eVar3 = eVar.f13284f;
            int i10 = 0;
            if (eVar2 != null) {
                i6 = eVar2.f13289k;
            } else {
                i6 = 0;
            }
            if (eVar3 != null) {
                i7 = eVar3.f13289k;
            } else {
                i7 = 0;
            }
            int i11 = i6 - i7;
            if (i11 == -2) {
                e eVar4 = eVar3.f13283e;
                e eVar5 = eVar3.f13284f;
                if (eVar5 != null) {
                    i9 = eVar5.f13289k;
                } else {
                    i9 = 0;
                }
                if (eVar4 != null) {
                    i10 = eVar4.f13289k;
                }
                int i12 = i10 - i9;
                if (i12 != -1 && (i12 != 0 || z6)) {
                    j(eVar3);
                    i(eVar);
                } else {
                    i(eVar);
                }
                if (z6) {
                    return;
                }
            } else if (i11 == 2) {
                e eVar6 = eVar2.f13283e;
                e eVar7 = eVar2.f13284f;
                if (eVar7 != null) {
                    i8 = eVar7.f13289k;
                } else {
                    i8 = 0;
                }
                if (eVar6 != null) {
                    i10 = eVar6.f13289k;
                }
                int i13 = i10 - i8;
                if (i13 != 1 && (i13 != 0 || z6)) {
                    i(eVar2);
                    j(eVar);
                } else {
                    j(eVar);
                }
                if (z6) {
                    return;
                }
            } else if (i11 == 0) {
                eVar.f13289k = i6 + 1;
                if (z6) {
                    return;
                }
            } else {
                eVar.f13289k = Math.max(i6, i7) + 1;
                if (!z6) {
                    return;
                }
            }
            eVar = eVar.f13282b;
        }
    }

    private void h(e eVar, e eVar2) {
        e eVar3 = eVar.f13282b;
        eVar.f13282b = null;
        if (eVar2 != null) {
            eVar2.f13282b = eVar3;
        }
        if (eVar3 != null) {
            if (eVar3.f13283e == eVar) {
                eVar3.f13283e = eVar2;
                return;
            } else {
                eVar3.f13284f = eVar2;
                return;
            }
        }
        this.f13268e = eVar2;
    }

    private void i(e eVar) {
        int i6;
        int i7;
        e eVar2 = eVar.f13283e;
        e eVar3 = eVar.f13284f;
        e eVar4 = eVar3.f13283e;
        e eVar5 = eVar3.f13284f;
        eVar.f13284f = eVar4;
        if (eVar4 != null) {
            eVar4.f13282b = eVar;
        }
        h(eVar, eVar3);
        eVar3.f13283e = eVar;
        eVar.f13282b = eVar3;
        int i8 = 0;
        if (eVar2 != null) {
            i6 = eVar2.f13289k;
        } else {
            i6 = 0;
        }
        if (eVar4 != null) {
            i7 = eVar4.f13289k;
        } else {
            i7 = 0;
        }
        int max = Math.max(i6, i7) + 1;
        eVar.f13289k = max;
        if (eVar5 != null) {
            i8 = eVar5.f13289k;
        }
        eVar3.f13289k = Math.max(max, i8) + 1;
    }

    private void j(e eVar) {
        int i6;
        int i7;
        e eVar2 = eVar.f13283e;
        e eVar3 = eVar.f13284f;
        e eVar4 = eVar2.f13283e;
        e eVar5 = eVar2.f13284f;
        eVar.f13283e = eVar5;
        if (eVar5 != null) {
            eVar5.f13282b = eVar;
        }
        h(eVar, eVar2);
        eVar2.f13284f = eVar;
        eVar.f13282b = eVar2;
        int i8 = 0;
        if (eVar3 != null) {
            i6 = eVar3.f13289k;
        } else {
            i6 = 0;
        }
        if (eVar5 != null) {
            i7 = eVar5.f13289k;
        } else {
            i7 = 0;
        }
        int max = Math.max(i6, i7) + 1;
        eVar.f13289k = max;
        if (eVar4 != null) {
            i8 = eVar4.f13289k;
        }
        eVar2.f13289k = Math.max(max, i8) + 1;
    }

    e b(Object obj, boolean z6) {
        int i6;
        e eVar;
        Comparable comparable;
        e eVar2;
        Comparator comparator = this.f13267b;
        e eVar3 = this.f13268e;
        if (eVar3 != null) {
            if (comparator == f13266k) {
                comparable = (Comparable) obj;
            } else {
                comparable = null;
            }
            while (true) {
                if (comparable != null) {
                    i6 = comparable.compareTo(eVar3.f13287i);
                } else {
                    i6 = comparator.compare(obj, eVar3.f13287i);
                }
                if (i6 == 0) {
                    return eVar3;
                }
                if (i6 < 0) {
                    eVar2 = eVar3.f13283e;
                } else {
                    eVar2 = eVar3.f13284f;
                }
                if (eVar2 == null) {
                    break;
                }
                eVar3 = eVar2;
            }
        } else {
            i6 = 0;
        }
        if (!z6) {
            return null;
        }
        e eVar4 = this.f13271h;
        if (eVar3 == null) {
            if (comparator == f13266k && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName() + " is not Comparable");
            }
            eVar = new e(eVar3, obj, eVar4, eVar4.f13286h);
            this.f13268e = eVar;
        } else {
            eVar = new e(eVar3, obj, eVar4, eVar4.f13286h);
            if (i6 < 0) {
                eVar3.f13283e = eVar;
            } else {
                eVar3.f13284f = eVar;
            }
            e(eVar3, true);
        }
        this.f13269f++;
        this.f13270g++;
        return eVar;
    }

    e c(Map.Entry entry) {
        e d6 = d(entry.getKey());
        if (d6 != null && a(d6.f13288j, entry.getValue())) {
            return d6;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f13268e = null;
        this.f13269f = 0;
        this.f13270g++;
        e eVar = this.f13271h;
        eVar.f13286h = eVar;
        eVar.f13285g = eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (d(obj) != null) {
            return true;
        }
        return false;
    }

    e d(Object obj) {
        if (obj != null) {
            try {
                return b(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        b bVar = this.f13272i;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        this.f13272i = bVar2;
        return bVar2;
    }

    void f(e eVar, boolean z6) {
        e a7;
        int i6;
        if (z6) {
            e eVar2 = eVar.f13286h;
            eVar2.f13285g = eVar.f13285g;
            eVar.f13285g.f13286h = eVar2;
        }
        e eVar3 = eVar.f13283e;
        e eVar4 = eVar.f13284f;
        e eVar5 = eVar.f13282b;
        int i7 = 0;
        if (eVar3 != null && eVar4 != null) {
            if (eVar3.f13289k > eVar4.f13289k) {
                a7 = eVar3.b();
            } else {
                a7 = eVar4.a();
            }
            f(a7, false);
            e eVar6 = eVar.f13283e;
            if (eVar6 != null) {
                i6 = eVar6.f13289k;
                a7.f13283e = eVar6;
                eVar6.f13282b = a7;
                eVar.f13283e = null;
            } else {
                i6 = 0;
            }
            e eVar7 = eVar.f13284f;
            if (eVar7 != null) {
                i7 = eVar7.f13289k;
                a7.f13284f = eVar7;
                eVar7.f13282b = a7;
                eVar.f13284f = null;
            }
            a7.f13289k = Math.max(i6, i7) + 1;
            h(eVar, a7);
            return;
        }
        if (eVar3 != null) {
            h(eVar, eVar3);
            eVar.f13283e = null;
        } else if (eVar4 != null) {
            h(eVar, eVar4);
            eVar.f13284f = null;
        } else {
            h(eVar, null);
        }
        e(eVar5, false);
        this.f13269f--;
        this.f13270g++;
    }

    e g(Object obj) {
        e d6 = d(obj);
        if (d6 != null) {
            f(d6, true);
        }
        return d6;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        e d6 = d(obj);
        if (d6 != null) {
            return d6.f13288j;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        c cVar = this.f13273j;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        this.f13273j = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        if (obj != null) {
            e b7 = b(obj, true);
            Object obj3 = b7.f13288j;
            b7.f13288j = obj2;
            return obj3;
        }
        throw new NullPointerException("key == null");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        e g6 = g(obj);
        if (g6 != null) {
            return g6.f13288j;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f13269f;
    }

    public h(Comparator comparator) {
        this.f13269f = 0;
        this.f13270g = 0;
        this.f13271h = new e();
        this.f13267b = comparator == null ? f13266k : comparator;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static final class e implements Map.Entry {

        /* renamed from: b, reason: collision with root package name */
        e f13282b;

        /* renamed from: e, reason: collision with root package name */
        e f13283e;

        /* renamed from: f, reason: collision with root package name */
        e f13284f;

        /* renamed from: g, reason: collision with root package name */
        e f13285g;

        /* renamed from: h, reason: collision with root package name */
        e f13286h;

        /* renamed from: i, reason: collision with root package name */
        final Object f13287i;

        /* renamed from: j, reason: collision with root package name */
        Object f13288j;

        /* renamed from: k, reason: collision with root package name */
        int f13289k;

        e() {
            this.f13287i = null;
            this.f13286h = this;
            this.f13285g = this;
        }

        public e a() {
            e eVar = this;
            for (e eVar2 = this.f13283e; eVar2 != null; eVar2 = eVar2.f13283e) {
                eVar = eVar2;
            }
            return eVar;
        }

        public e b() {
            e eVar = this;
            for (e eVar2 = this.f13284f; eVar2 != null; eVar2 = eVar2.f13284f) {
                eVar = eVar2;
            }
            return eVar;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = this.f13287i;
                if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                    Object obj3 = this.f13288j;
                    if (obj3 == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (obj3.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f13287i;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f13288j;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            int hashCode;
            Object obj = this.f13287i;
            int i6 = 0;
            if (obj == null) {
                hashCode = 0;
            } else {
                hashCode = obj.hashCode();
            }
            Object obj2 = this.f13288j;
            if (obj2 != null) {
                i6 = obj2.hashCode();
            }
            return hashCode ^ i6;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Object obj2 = this.f13288j;
            this.f13288j = obj;
            return obj2;
        }

        public String toString() {
            return this.f13287i + "=" + this.f13288j;
        }

        e(e eVar, Object obj, e eVar2, e eVar3) {
            this.f13282b = eVar;
            this.f13287i = obj;
            this.f13289k = 1;
            this.f13285g = eVar2;
            this.f13286h = eVar3;
            eVar3.f13285g = this;
            eVar2.f13286h = this;
        }
    }
}
