package ga;

import java.util.Iterator;

/* loaded from: classes3.dex */
public final class m implements d {

    /* renamed from: a, reason: collision with root package name */
    private final d f28220a;

    /* renamed from: b, reason: collision with root package name */
    private final z9.l f28221b;

    public static final class a implements Iterator, ba.a {

        /* renamed from: a, reason: collision with root package name */
        private final Iterator f28222a;

        a() {
            this.f28222a = m.this.f28220a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f28222a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return m.this.f28221b.j(this.f28222a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public m(d dVar, z9.l lVar) {
        aa.k.f(dVar, "sequence");
        aa.k.f(lVar, "transformer");
        this.f28220a = dVar;
        this.f28221b = lVar;
    }

    @Override // ga.d
    public Iterator iterator() {
        return new a();
    }
}
