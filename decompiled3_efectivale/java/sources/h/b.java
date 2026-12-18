package h;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class b implements Iterable {

    /* renamed from: b, reason: collision with root package name */
    c f11913b;

    /* renamed from: e, reason: collision with root package name */
    private c f11914e;

    /* renamed from: f, reason: collision with root package name */
    private final WeakHashMap f11915f = new WeakHashMap();

    /* renamed from: g, reason: collision with root package name */
    private int f11916g = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static class a extends e {
        a(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // h.b.e
        c b(c cVar) {
            return cVar.f11920g;
        }

        @Override // h.b.e
        c c(c cVar) {
            return cVar.f11919f;
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* renamed from: h.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0137b extends e {
        C0137b(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // h.b.e
        c b(c cVar) {
            return cVar.f11919f;
        }

        @Override // h.b.e
        c c(c cVar) {
            return cVar.f11920g;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static class c implements Map.Entry {

        /* renamed from: b, reason: collision with root package name */
        final Object f11917b;

        /* renamed from: e, reason: collision with root package name */
        final Object f11918e;

        /* renamed from: f, reason: collision with root package name */
        c f11919f;

        /* renamed from: g, reason: collision with root package name */
        c f11920g;

        c(Object obj, Object obj2) {
            this.f11917b = obj;
            this.f11918e = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f11917b.equals(cVar.f11917b) && this.f11918e.equals(cVar.f11918e)) {
                return true;
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f11917b;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f11918e;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f11917b.hashCode() ^ this.f11918e.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f11917b + "=" + this.f11918e;
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public class d extends f implements Iterator {

        /* renamed from: b, reason: collision with root package name */
        private c f11921b;

        /* renamed from: e, reason: collision with root package name */
        private boolean f11922e = true;

        d() {
        }

        @Override // h.b.f
        void a(c cVar) {
            boolean z6;
            c cVar2 = this.f11921b;
            if (cVar == cVar2) {
                c cVar3 = cVar2.f11920g;
                this.f11921b = cVar3;
                if (cVar3 == null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                this.f11922e = z6;
            }
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            c cVar;
            if (this.f11922e) {
                this.f11922e = false;
                this.f11921b = b.this.f11913b;
            } else {
                c cVar2 = this.f11921b;
                if (cVar2 != null) {
                    cVar = cVar2.f11919f;
                } else {
                    cVar = null;
                }
                this.f11921b = cVar;
            }
            return this.f11921b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f11922e) {
                if (b.this.f11913b == null) {
                    return false;
                }
                return true;
            }
            c cVar = this.f11921b;
            if (cVar == null || cVar.f11919f == null) {
                return false;
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    private static abstract class e extends f implements Iterator {

        /* renamed from: b, reason: collision with root package name */
        c f11924b;

        /* renamed from: e, reason: collision with root package name */
        c f11925e;

        e(c cVar, c cVar2) {
            this.f11924b = cVar2;
            this.f11925e = cVar;
        }

        private c e() {
            c cVar = this.f11925e;
            c cVar2 = this.f11924b;
            if (cVar != cVar2 && cVar2 != null) {
                return c(cVar);
            }
            return null;
        }

        @Override // h.b.f
        public void a(c cVar) {
            if (this.f11924b == cVar && cVar == this.f11925e) {
                this.f11925e = null;
                this.f11924b = null;
            }
            c cVar2 = this.f11924b;
            if (cVar2 == cVar) {
                this.f11924b = b(cVar2);
            }
            if (this.f11925e == cVar) {
                this.f11925e = e();
            }
        }

        abstract c b(c cVar);

        abstract c c(c cVar);

        @Override // java.util.Iterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            c cVar = this.f11925e;
            this.f11925e = e();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f11925e != null) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static abstract class f {
        abstract void a(c cVar);
    }

    public Map.Entry a() {
        return this.f11913b;
    }

    protected c b(Object obj) {
        c cVar = this.f11913b;
        while (cVar != null && !cVar.f11917b.equals(obj)) {
            cVar = cVar.f11919f;
        }
        return cVar;
    }

    public d c() {
        d dVar = new d();
        this.f11915f.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public Map.Entry d() {
        return this.f11914e;
    }

    public Iterator descendingIterator() {
        C0137b c0137b = new C0137b(this.f11914e, this.f11913b);
        this.f11915f.put(c0137b, Boolean.FALSE);
        return c0137b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c e(Object obj, Object obj2) {
        c cVar = new c(obj, obj2);
        this.f11916g++;
        c cVar2 = this.f11914e;
        if (cVar2 == null) {
            this.f11913b = cVar;
            this.f11914e = cVar;
            return cVar;
        }
        cVar2.f11919f = cVar;
        cVar.f11920g = cVar2;
        this.f11914e = cVar;
        return cVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (size() != bVar.size()) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = bVar.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object next = it2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        if (!it.hasNext() && !it2.hasNext()) {
            return true;
        }
        return false;
    }

    public Object f(Object obj, Object obj2) {
        c b7 = b(obj);
        if (b7 != null) {
            return b7.f11918e;
        }
        e(obj, obj2);
        return null;
    }

    public Object g(Object obj) {
        c b7 = b(obj);
        if (b7 == null) {
            return null;
        }
        this.f11916g--;
        if (!this.f11915f.isEmpty()) {
            Iterator it = this.f11915f.keySet().iterator();
            while (it.hasNext()) {
                ((f) it.next()).a(b7);
            }
        }
        c cVar = b7.f11920g;
        if (cVar != null) {
            cVar.f11919f = b7.f11919f;
        } else {
            this.f11913b = b7.f11919f;
        }
        c cVar2 = b7.f11919f;
        if (cVar2 != null) {
            cVar2.f11920g = cVar;
        } else {
            this.f11914e = cVar;
        }
        b7.f11919f = null;
        b7.f11920g = null;
        return b7.f11918e;
    }

    public int hashCode() {
        Iterator it = iterator();
        int i6 = 0;
        while (it.hasNext()) {
            i6 += ((Map.Entry) it.next()).hashCode();
        }
        return i6;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        a aVar = new a(this.f11913b, this.f11914e);
        this.f11915f.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public int size() {
        return this.f11916g;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator it = iterator();
        while (it.hasNext()) {
            sb.append(((Map.Entry) it.next()).toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
