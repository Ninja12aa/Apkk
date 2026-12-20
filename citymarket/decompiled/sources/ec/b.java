package ec;

import hc.h;
import jc.c;
import jc.d;
import wb.j;

/* loaded from: classes3.dex */
public final class b extends l9.b {

    /* renamed from: a, reason: collision with root package name */
    private final j f27378a;

    /* renamed from: b, reason: collision with root package name */
    private final hc.b f27379b;

    /* renamed from: c, reason: collision with root package name */
    private final h f27380c;

    /* renamed from: d, reason: collision with root package name */
    private final a f27381d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f27382e;

    static class a implements d {

        /* renamed from: a, reason: collision with root package name */
        private d f27383a;

        a() {
        }

        @Override // jc.d
        public jc.a a(c cVar) {
            return this.f27383a.a(cVar);
        }

        @Override // jc.d
        public jc.a[] b(String str) {
            return this.f27383a.b(str);
        }

        @Override // jc.d
        public void c(String str, jc.a[] aVarArr) {
            this.f27383a.c(str, aVarArr);
        }
    }

    public b() {
        j jVar = new j();
        this.f27378a = jVar;
        h hVar = new h(ec.a.a());
        this.f27380c = hVar;
        hc.b bVar = new hc.b();
        this.f27379b = bVar;
        a aVar = new a();
        this.f27381d = aVar;
        jVar.f("http://apache.org/xml/features/validation/schema-full-checking", true);
        jVar.b("http://apache.org/xml/properties/internal/grammar-pool", aVar);
        jVar.j(bVar);
        jVar.k(hVar);
        this.f27382e = true;
    }
}
