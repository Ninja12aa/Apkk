package z4;

import java.util.Comparator;
import java.util.concurrent.atomic.AtomicInteger;
import n5.p;
import x4.i;

/* loaded from: classes.dex */
class d extends p.a {

    /* renamed from: i, reason: collision with root package name */
    static final Comparator f36729i = new b();

    /* renamed from: j, reason: collision with root package name */
    private static final AtomicInteger f36730j = new AtomicInteger(1);

    /* renamed from: b, reason: collision with root package name */
    private final int f36731b = f36730j.getAndIncrement();

    /* renamed from: c, reason: collision with root package name */
    private final z4.a f36732c;

    /* renamed from: d, reason: collision with root package name */
    private final int f36733d;

    /* renamed from: e, reason: collision with root package name */
    private final x4.d f36734e;

    /* renamed from: f, reason: collision with root package name */
    private final String f36735f;

    /* renamed from: g, reason: collision with root package name */
    private final int f36736g;

    /* renamed from: h, reason: collision with root package name */
    private final int f36737h;

    private static class b implements Comparator {
        private b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d dVar, d dVar2) {
            char c10 = dVar.f36736g == 4 ? (char) 1 : (char) 2;
            char c11 = dVar2.f36736g == 4 ? (char) 1 : (char) 2;
            if (c10 < c11) {
                return -1;
            }
            return c10 == c11 ? 0 : 1;
        }
    }

    d(z4.a aVar, int i10, x4.d dVar, String str, int i11, int i12) {
        this.f36732c = aVar;
        this.f36733d = i10;
        this.f36734e = dVar;
        this.f36735f = str;
        this.f36736g = i11;
        this.f36737h = i12;
    }

    @Override // n5.p.a
    public void f() {
        z4.a.a("Task CANCELLED -- " + toString());
        this.f36732c.c(this, this.f36735f, null);
    }

    @Override // n5.p.a
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public z4.b d() {
        z4.a.a("Task BACKGROUND_START -- " + toString());
        try {
            i g10 = this.f36734e.g(this.f36733d, this.f36736g, this.f36737h);
            if (g10.d() != 1) {
                return new z4.b(g10.g(), g10);
            }
            z4.a.a("Task BACKGROUND_FINISHED -- " + toString());
            return null;
        } finally {
            z4.a.a("Task BACKGROUND_FINISHED -- " + toString());
        }
    }

    public String l() {
        return this.f36734e.l().toString();
    }

    public int m() {
        return this.f36736g;
    }

    public int n() {
        return this.f36733d;
    }

    @Override // n5.p.a
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public void h(z4.b bVar) {
        z4.a.a("Task COMPLETED -- " + toString());
        this.f36732c.c(this, this.f36735f, bVar);
    }

    public String toString() {
        return String.format("[TASK #%s <Session=%s Type=%s URI=%s>]", Integer.valueOf(this.f36731b), Integer.valueOf(this.f36733d), Integer.valueOf(this.f36736g), this.f36734e.l().x());
    }
}
