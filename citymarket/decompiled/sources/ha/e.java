package ha;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
final class e implements ga.d {

    /* renamed from: a, reason: collision with root package name */
    private final CharSequence f28731a;

    /* renamed from: b, reason: collision with root package name */
    private final int f28732b;

    /* renamed from: c, reason: collision with root package name */
    private final int f28733c;

    /* renamed from: d, reason: collision with root package name */
    private final z9.p f28734d;

    public static final class a implements Iterator, ba.a {

        /* renamed from: a, reason: collision with root package name */
        private int f28735a = -1;

        /* renamed from: b, reason: collision with root package name */
        private int f28736b;

        /* renamed from: c, reason: collision with root package name */
        private int f28737c;

        /* renamed from: d, reason: collision with root package name */
        private ea.d f28738d;

        /* renamed from: e, reason: collision with root package name */
        private int f28739e;

        a() {
            int e10;
            e10 = ea.g.e(e.this.f28732b, 0, e.this.f28731a.length());
            this.f28736b = e10;
            this.f28737c = e10;
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
        
            if (r0 < r6.f28740f.f28733c) goto L9;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final void a() {
            ea.d i10;
            ea.d dVar;
            if (this.f28737c < 0) {
                this.f28735a = 0;
                this.f28738d = null;
                return;
            }
            int i11 = -1;
            if (e.this.f28733c > 0) {
                int i12 = this.f28739e + 1;
                this.f28739e = i12;
            }
            if (this.f28737c <= e.this.f28731a.length()) {
                n9.m mVar = (n9.m) e.this.f28734d.n(e.this.f28731a, Integer.valueOf(this.f28737c));
                if (mVar == null) {
                    dVar = new ea.d(this.f28736b, r.L(e.this.f28731a));
                    this.f28738d = dVar;
                    this.f28737c = i11;
                    this.f28735a = 1;
                }
                int intValue = ((Number) mVar.a()).intValue();
                int intValue2 = ((Number) mVar.b()).intValue();
                i10 = ea.g.i(this.f28736b, intValue);
                this.f28738d = i10;
                int i13 = intValue + intValue2;
                this.f28736b = i13;
                i11 = i13 + (intValue2 == 0 ? 1 : 0);
                this.f28737c = i11;
                this.f28735a = 1;
            }
            dVar = new ea.d(this.f28736b, r.L(e.this.f28731a));
            this.f28738d = dVar;
            this.f28737c = i11;
            this.f28735a = 1;
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ea.d next() {
            if (this.f28735a == -1) {
                a();
            }
            if (this.f28735a == 0) {
                throw new NoSuchElementException();
            }
            ea.d dVar = this.f28738d;
            aa.k.d(dVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.f28738d = null;
            this.f28735a = -1;
            return dVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f28735a == -1) {
                a();
            }
            return this.f28735a == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public e(CharSequence charSequence, int i10, int i11, z9.p pVar) {
        aa.k.f(charSequence, "input");
        aa.k.f(pVar, "getNextMatch");
        this.f28731a = charSequence;
        this.f28732b = i10;
        this.f28733c = i11;
        this.f28734d = pVar;
    }

    @Override // ga.d
    public Iterator iterator() {
        return new a();
    }
}
