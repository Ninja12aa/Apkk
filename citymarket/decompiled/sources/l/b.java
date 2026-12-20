package l;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class b implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    c f30436a;

    /* renamed from: b, reason: collision with root package name */
    private c f30437b;

    /* renamed from: c, reason: collision with root package name */
    private final WeakHashMap f30438c = new WeakHashMap();

    /* renamed from: d, reason: collision with root package name */
    private int f30439d = 0;

    static class a extends e {
        a(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // l.b.e
        c b(c cVar) {
            return cVar.f30443d;
        }

        @Override // l.b.e
        c c(c cVar) {
            return cVar.f30442c;
        }
    }

    /* renamed from: l.b$b, reason: collision with other inner class name */
    private static class C0250b extends e {
        C0250b(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // l.b.e
        c b(c cVar) {
            return cVar.f30442c;
        }

        @Override // l.b.e
        c c(c cVar) {
            return cVar.f30443d;
        }
    }

    static class c implements Map.Entry {

        /* renamed from: a, reason: collision with root package name */
        final Object f30440a;

        /* renamed from: b, reason: collision with root package name */
        final Object f30441b;

        /* renamed from: c, reason: collision with root package name */
        c f30442c;

        /* renamed from: d, reason: collision with root package name */
        c f30443d;

        c(Object obj, Object obj2) {
            this.f30440a = obj;
            this.f30441b = obj2;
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
            return this.f30440a.equals(cVar.f30440a) && this.f30441b.equals(cVar.f30441b);
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f30440a;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f30441b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f30440a.hashCode() ^ this.f30441b.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f30440a + "=" + this.f30441b;
        }
    }

    public class d extends f implements Iterator {

        /* renamed from: a, reason: collision with root package name */
        private c f30444a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f30445b = true;

        d() {
        }

        @Override // l.b.f
        void a(c cVar) {
            c cVar2 = this.f30444a;
            if (cVar == cVar2) {
                c cVar3 = cVar2.f30443d;
                this.f30444a = cVar3;
                this.f30445b = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            c cVar;
            if (this.f30445b) {
                this.f30445b = false;
                cVar = b.this.f30436a;
            } else {
                c cVar2 = this.f30444a;
                cVar = cVar2 != null ? cVar2.f30442c : null;
            }
            this.f30444a = cVar;
            return this.f30444a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f30445b) {
                return b.this.f30436a != null;
            }
            c cVar = this.f30444a;
            return (cVar == null || cVar.f30442c == null) ? false : true;
        }
    }

    private static abstract class e extends f implements Iterator {

        /* renamed from: a, reason: collision with root package name */
        c f30447a;

        /* renamed from: b, reason: collision with root package name */
        c f30448b;

        e(c cVar, c cVar2) {
            this.f30447a = cVar2;
            this.f30448b = cVar;
        }

        private c e() {
            c cVar = this.f30448b;
            c cVar2 = this.f30447a;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return c(cVar);
        }

        @Override // l.b.f
        public void a(c cVar) {
            if (this.f30447a == cVar && cVar == this.f30448b) {
                this.f30448b = null;
                this.f30447a = null;
            }
            c cVar2 = this.f30447a;
            if (cVar2 == cVar) {
                this.f30447a = b(cVar2);
            }
            if (this.f30448b == cVar) {
                this.f30448b = e();
            }
        }

        abstract c b(c cVar);

        abstract c c(c cVar);

        @Override // java.util.Iterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            c cVar = this.f30448b;
            this.f30448b = e();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f30448b != null;
        }
    }

    public static abstract class f {
        abstract void a(c cVar);
    }

    public Iterator descendingIterator() {
        C0250b c0250b = new C0250b(this.f30437b, this.f30436a);
        this.f30438c.put(c0250b, Boolean.FALSE);
        return c0250b;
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
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    public int hashCode() {
        Iterator it = iterator();
        int i10 = 0;
        while (it.hasNext()) {
            i10 += ((Map.Entry) it.next()).hashCode();
        }
        return i10;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        a aVar = new a(this.f30436a, this.f30437b);
        this.f30438c.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public Map.Entry l() {
        return this.f30436a;
    }

    protected c m(Object obj) {
        c cVar = this.f30436a;
        while (cVar != null && !cVar.f30440a.equals(obj)) {
            cVar = cVar.f30442c;
        }
        return cVar;
    }

    public d o() {
        d dVar = new d();
        this.f30438c.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public Map.Entry q() {
        return this.f30437b;
    }

    c s(Object obj, Object obj2) {
        c cVar = new c(obj, obj2);
        this.f30439d++;
        c cVar2 = this.f30437b;
        if (cVar2 == null) {
            this.f30436a = cVar;
        } else {
            cVar2.f30442c = cVar;
            cVar.f30443d = cVar2;
        }
        this.f30437b = cVar;
        return cVar;
    }

    public int size() {
        return this.f30439d;
    }

    public Object t(Object obj, Object obj2) {
        c m10 = m(obj);
        if (m10 != null) {
            return m10.f30441b;
        }
        s(obj, obj2);
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        Iterator it = iterator();
        while (it.hasNext()) {
            sb2.append(((Map.Entry) it.next()).toString());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    public Object u(Object obj) {
        c m10 = m(obj);
        if (m10 == null) {
            return null;
        }
        this.f30439d--;
        if (!this.f30438c.isEmpty()) {
            Iterator it = this.f30438c.keySet().iterator();
            while (it.hasNext()) {
                ((f) it.next()).a(m10);
            }
        }
        c cVar = m10.f30443d;
        c cVar2 = m10.f30442c;
        if (cVar != null) {
            cVar.f30442c = cVar2;
        } else {
            this.f30436a = cVar2;
        }
        c cVar3 = m10.f30442c;
        if (cVar3 != null) {
            cVar3.f30443d = cVar;
        } else {
            this.f30437b = cVar;
        }
        m10.f30442c = null;
        m10.f30443d = null;
        return m10.f30441b;
    }
}
