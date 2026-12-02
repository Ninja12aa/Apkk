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

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class h extends AbstractMap implements Serializable {

    /* renamed from: k, reason: collision with root package name */
    private static final Comparator f13269k = new a();

    /* renamed from: b, reason: collision with root package name */
    Comparator f13270b;

    /* renamed from: e, reason: collision with root package name */
    e f13271e;

    /* renamed from: f, reason: collision with root package name */
    int f13272f;

    /* renamed from: g, reason: collision with root package name */
    int f13273g;

    /* renamed from: h, reason: collision with root package name */
    final e f13274h;

    /* renamed from: i, reason: collision with root package name */
    private b f13275i;

    /* renamed from: j, reason: collision with root package name */
    private c f13276j;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b extends AbstractSet {

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
            return h.this.f13272f;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    final class c extends AbstractSet {

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a extends d {
            a() {
                super();
            }

            @Override // java.util.Iterator
            public Object next() {
                return a().f13290i;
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
            return h.this.f13272f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public abstract class d implements Iterator {

        /* renamed from: b, reason: collision with root package name */
        e f13281b;

        /* renamed from: e, reason: collision with root package name */
        e f13282e = null;

        /* renamed from: f, reason: collision with root package name */
        int f13283f;

        d() {
            this.f13281b = h.this.f13274h.f13288g;
            this.f13283f = h.this.f13273g;
        }

        final e a() {
            e eVar = this.f13281b;
            h hVar = h.this;
            if (eVar != hVar.f13274h) {
                if (hVar.f13273g == this.f13283f) {
                    this.f13281b = eVar.f13288g;
                    this.f13282e = eVar;
                    return eVar;
                }
                throw new ConcurrentModificationException();
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f13281b != h.this.f13274h) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final void remove() {
            e eVar = this.f13282e;
            if (eVar != null) {
                h.this.f(eVar, true);
                this.f13282e = null;
                this.f13283f = h.this.f13273g;
                return;
            }
            throw new IllegalStateException();
        }
    }

    public h() {
        this(f13269k);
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
            e eVar2 = eVar.f13286e;
            e eVar3 = eVar.f13287f;
            int i10 = 0;
            if (eVar2 != null) {
                i6 = eVar2.f13292k;
            } else {
                i6 = 0;
            }
            if (eVar3 != null) {
                i7 = eVar3.f13292k;
            } else {
                i7 = 0;
            }
            int i11 = i6 - i7;
            if (i11 == -2) {
                e eVar4 = eVar3.f13286e;
                e eVar5 = eVar3.f13287f;
                if (eVar5 != null) {
                    i9 = eVar5.f13292k;
                } else {
                    i9 = 0;
                }
                if (eVar4 != null) {
                    i10 = eVar4.f13292k;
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
                e eVar6 = eVar2.f13286e;
                e eVar7 = eVar2.f13287f;
                if (eVar7 != null) {
                    i8 = eVar7.f13292k;
                } else {
                    i8 = 0;
                }
                if (eVar6 != null) {
                    i10 = eVar6.f13292k;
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
                eVar.f13292k = i6 + 1;
                if (z6) {
                    return;
                }
            } else {
                eVar.f13292k = Math.max(i6, i7) + 1;
                if (!z6) {
                    return;
                }
            }
            eVar = eVar.f13285b;
        }
    }

    private void h(e eVar, e eVar2) {
        e eVar3 = eVar.f13285b;
        eVar.f13285b = null;
        if (eVar2 != null) {
            eVar2.f13285b = eVar3;
        }
        if (eVar3 != null) {
            if (eVar3.f13286e == eVar) {
                eVar3.f13286e = eVar2;
                return;
            } else {
                eVar3.f13287f = eVar2;
                return;
            }
        }
        this.f13271e = eVar2;
    }

    private void i(e eVar) {
        int i6;
        int i7;
        e eVar2 = eVar.f13286e;
        e eVar3 = eVar.f13287f;
        e eVar4 = eVar3.f13286e;
        e eVar5 = eVar3.f13287f;
        eVar.f13287f = eVar4;
        if (eVar4 != null) {
            eVar4.f13285b = eVar;
        }
        h(eVar, eVar3);
        eVar3.f13286e = eVar;
        eVar.f13285b = eVar3;
        int i8 = 0;
        if (eVar2 != null) {
            i6 = eVar2.f13292k;
        } else {
            i6 = 0;
        }
        if (eVar4 != null) {
            i7 = eVar4.f13292k;
        } else {
            i7 = 0;
        }
        int max = Math.max(i6, i7) + 1;
        eVar.f13292k = max;
        if (eVar5 != null) {
            i8 = eVar5.f13292k;
        }
        eVar3.f13292k = Math.max(max, i8) + 1;
    }

    private void j(e eVar) {
        int i6;
        int i7;
        e eVar2 = eVar.f13286e;
        e eVar3 = eVar.f13287f;
        e eVar4 = eVar2.f13286e;
        e eVar5 = eVar2.f13287f;
        eVar.f13286e = eVar5;
        if (eVar5 != null) {
            eVar5.f13285b = eVar;
        }
        h(eVar, eVar2);
        eVar2.f13287f = eVar;
        eVar.f13285b = eVar2;
        int i8 = 0;
        if (eVar3 != null) {
            i6 = eVar3.f13292k;
        } else {
            i6 = 0;
        }
        if (eVar5 != null) {
            i7 = eVar5.f13292k;
        } else {
            i7 = 0;
        }
        int max = Math.max(i6, i7) + 1;
        eVar.f13292k = max;
        if (eVar4 != null) {
            i8 = eVar4.f13292k;
        }
        eVar2.f13292k = Math.max(max, i8) + 1;
    }

    e b(Object obj, boolean z6) {
        int i6;
        e eVar;
        Comparable comparable;
        e eVar2;
        Comparator comparator = this.f13270b;
        e eVar3 = this.f13271e;
        if (eVar3 != null) {
            if (comparator == f13269k) {
                comparable = (Comparable) obj;
            } else {
                comparable = null;
            }
            while (true) {
                if (comparable != null) {
                    i6 = comparable.compareTo(eVar3.f13290i);
                } else {
                    i6 = comparator.compare(obj, eVar3.f13290i);
                }
                if (i6 == 0) {
                    return eVar3;
                }
                if (i6 < 0) {
                    eVar2 = eVar3.f13286e;
                } else {
                    eVar2 = eVar3.f13287f;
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
        e eVar4 = this.f13274h;
        if (eVar3 == null) {
            if (comparator == f13269k && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName() + " is not Comparable");
            }
            eVar = new e(eVar3, obj, eVar4, eVar4.f13289h);
            this.f13271e = eVar;
        } else {
            eVar = new e(eVar3, obj, eVar4, eVar4.f13289h);
            if (i6 < 0) {
                eVar3.f13286e = eVar;
            } else {
                eVar3.f13287f = eVar;
            }
            e(eVar3, true);
        }
        this.f13272f++;
        this.f13273g++;
        return eVar;
    }

    e c(Map.Entry entry) {
        e d6 = d(entry.getKey());
        if (d6 != null && a(d6.f13291j, entry.getValue())) {
            return d6;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f13271e = null;
        this.f13272f = 0;
        this.f13273g++;
        e eVar = this.f13274h;
        eVar.f13289h = eVar;
        eVar.f13288g = eVar;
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
        b bVar = this.f13275i;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        this.f13275i = bVar2;
        return bVar2;
    }

    void f(e eVar, boolean z6) {
        e a7;
        int i6;
        if (z6) {
            e eVar2 = eVar.f13289h;
            eVar2.f13288g = eVar.f13288g;
            eVar.f13288g.f13289h = eVar2;
        }
        e eVar3 = eVar.f13286e;
        e eVar4 = eVar.f13287f;
        e eVar5 = eVar.f13285b;
        int i7 = 0;
        if (eVar3 != null && eVar4 != null) {
            if (eVar3.f13292k > eVar4.f13292k) {
                a7 = eVar3.b();
            } else {
                a7 = eVar4.a();
            }
            f(a7, false);
            e eVar6 = eVar.f13286e;
            if (eVar6 != null) {
                i6 = eVar6.f13292k;
                a7.f13286e = eVar6;
                eVar6.f13285b = a7;
                eVar.f13286e = null;
            } else {
                i6 = 0;
            }
            e eVar7 = eVar.f13287f;
            if (eVar7 != null) {
                i7 = eVar7.f13292k;
                a7.f13287f = eVar7;
                eVar7.f13285b = a7;
                eVar.f13287f = null;
            }
            a7.f13292k = Math.max(i6, i7) + 1;
            h(eVar, a7);
            return;
        }
        if (eVar3 != null) {
            h(eVar, eVar3);
            eVar.f13286e = null;
        } else if (eVar4 != null) {
            h(eVar, eVar4);
            eVar.f13287f = null;
        } else {
            h(eVar, null);
        }
        e(eVar5, false);
        this.f13272f--;
        this.f13273g++;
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
            return d6.f13291j;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        c cVar = this.f13276j;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        this.f13276j = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        if (obj != null) {
            e b7 = b(obj, true);
            Object obj3 = b7.f13291j;
            b7.f13291j = obj2;
            return obj3;
        }
        throw new NullPointerException("key == null");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        e g6 = g(obj);
        if (g6 != null) {
            return g6.f13291j;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f13272f;
    }

    public h(Comparator comparator) {
        this.f13272f = 0;
        this.f13273g = 0;
        this.f13274h = new e();
        this.f13270b = comparator == null ? f13269k : comparator;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class e implements Map.Entry {

        /* renamed from: b, reason: collision with root package name */
        e f13285b;

        /* renamed from: e, reason: collision with root package name */
        e f13286e;

        /* renamed from: f, reason: collision with root package name */
        e f13287f;

        /* renamed from: g, reason: collision with root package name */
        e f13288g;

        /* renamed from: h, reason: collision with root package name */
        e f13289h;

        /* renamed from: i, reason: collision with root package name */
        final Object f13290i;

        /* renamed from: j, reason: collision with root package name */
        Object f13291j;

        /* renamed from: k, reason: collision with root package name */
        int f13292k;

        e() {
            this.f13290i = null;
            this.f13289h = this;
            this.f13288g = this;
        }

        public e a() {
            e eVar = this;
            for (e eVar2 = this.f13286e; eVar2 != null; eVar2 = eVar2.f13286e) {
                eVar = eVar2;
            }
            return eVar;
        }

        public e b() {
            e eVar = this;
            for (e eVar2 = this.f13287f; eVar2 != null; eVar2 = eVar2.f13287f) {
                eVar = eVar2;
            }
            return eVar;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = this.f13290i;
                if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                    Object obj3 = this.f13291j;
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
            return this.f13290i;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f13291j;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            int hashCode;
            Object obj = this.f13290i;
            int i6 = 0;
            if (obj == null) {
                hashCode = 0;
            } else {
                hashCode = obj.hashCode();
            }
            Object obj2 = this.f13291j;
            if (obj2 != null) {
                i6 = obj2.hashCode();
            }
            return hashCode ^ i6;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Object obj2 = this.f13291j;
            this.f13291j = obj;
            return obj2;
        }

        public String toString() {
            return this.f13290i + "=" + this.f13291j;
        }

        e(e eVar, Object obj, e eVar2, e eVar3) {
            this.f13285b = eVar;
            this.f13290i = obj;
            this.f13292k = 1;
            this.f13288g = eVar2;
            this.f13289h = eVar3;
            eVar3.f13288g = this;
            eVar2.f13289h = this;
        }
    }
}
