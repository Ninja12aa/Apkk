package ga;

import java.util.Iterator;

/* loaded from: classes3.dex */
public final class b implements d, c {

    /* renamed from: a, reason: collision with root package name */
    private final d f28209a;

    /* renamed from: b, reason: collision with root package name */
    private final int f28210b;

    public static final class a implements Iterator, ba.a {

        /* renamed from: a, reason: collision with root package name */
        private final Iterator f28211a;

        /* renamed from: b, reason: collision with root package name */
        private int f28212b;

        a(b bVar) {
            this.f28211a = bVar.f28209a.iterator();
            this.f28212b = bVar.f28210b;
        }

        private final void a() {
            while (this.f28212b > 0 && this.f28211a.hasNext()) {
                this.f28211a.next();
                this.f28212b--;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.f28211a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            a();
            return this.f28211a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public b(d dVar, int i10) {
        aa.k.f(dVar, "sequence");
        this.f28209a = dVar;
        this.f28210b = i10;
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i10 + '.').toString());
    }

    @Override // ga.c
    public d a(int i10) {
        int i11 = this.f28210b + i10;
        return i11 < 0 ? new b(this, i10) : new b(this.f28209a, i11);
    }

    @Override // ga.d
    public Iterator iterator() {
        return new a(this);
    }
}
