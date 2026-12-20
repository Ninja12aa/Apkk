package ya;

import aa.g;
import aa.k;
import com.genexus.android.websockets.WebSocketClient;
import com.google.common.net.HttpHeaders;
import ha.q;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kb.b0;
import kb.e0;
import kb.f;
import kb.h;
import va.a0;
import va.d0;
import va.r;
import va.u;
import va.w;
import ya.c;

/* loaded from: classes3.dex */
public final class a implements w {

    /* renamed from: b, reason: collision with root package name */
    public static final C0327a f36564b = new C0327a(null);

    /* renamed from: a, reason: collision with root package name */
    private final va.c f36565a;

    /* renamed from: ya.a$a, reason: collision with other inner class name */
    public static final class C0327a {
        private C0327a() {
        }

        public /* synthetic */ C0327a(g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final u c(u uVar, u uVar2) {
            u.a aVar = new u.a();
            int size = uVar.size();
            for (int i10 = 0; i10 < size; i10++) {
                String m10 = uVar.m(i10);
                String q10 = uVar.q(i10);
                if ((!q.n(HttpHeaders.WARNING, m10, true) || !q.B(q10, WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, false, 2, null)) && (d(m10) || !e(m10) || uVar2.l(m10) == null)) {
                    aVar.c(m10, q10);
                }
            }
            int size2 = uVar2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                String m11 = uVar2.m(i11);
                if (!d(m11) && e(m11)) {
                    aVar.c(m11, uVar2.q(i11));
                }
            }
            return aVar.d();
        }

        private final boolean d(String str) {
            return q.n(HttpHeaders.CONTENT_LENGTH, str, true) || q.n(HttpHeaders.CONTENT_ENCODING, str, true) || q.n(HttpHeaders.CONTENT_TYPE, str, true);
        }

        private final boolean e(String str) {
            return (q.n(HttpHeaders.CONNECTION, str, true) || q.n("Keep-Alive", str, true) || q.n(HttpHeaders.PROXY_AUTHENTICATE, str, true) || q.n(HttpHeaders.PROXY_AUTHORIZATION, str, true) || q.n(HttpHeaders.TE, str, true) || q.n("Trailers", str, true) || q.n(HttpHeaders.TRANSFER_ENCODING, str, true) || q.n(HttpHeaders.UPGRADE, str, true)) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final d0 f(d0 d0Var) {
            return (d0Var != null ? d0Var.a() : null) != null ? d0Var.r().b(null).c() : d0Var;
        }
    }

    public static final class b implements kb.d0 {

        /* renamed from: a, reason: collision with root package name */
        private boolean f36566a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ h f36567b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ ya.b f36568c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ kb.g f36569d;

        b(h hVar, ya.b bVar, kb.g gVar) {
            this.f36567b = hVar;
            this.f36568c = bVar;
            this.f36569d = gVar;
        }

        @Override // kb.d0
        public long G0(f fVar, long j10) {
            k.f(fVar, "sink");
            try {
                long G0 = this.f36567b.G0(fVar, j10);
                if (G0 != -1) {
                    fVar.e(this.f36569d.l(), fVar.N() - G0, G0);
                    this.f36569d.Q();
                    return G0;
                }
                if (!this.f36566a) {
                    this.f36566a = true;
                    this.f36569d.close();
                }
                return -1L;
            } catch (IOException e10) {
                if (!this.f36566a) {
                    this.f36566a = true;
                    this.f36568c.abort();
                }
                throw e10;
            }
        }

        @Override // kb.d0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.f36566a && !wa.c.p(this, 100, TimeUnit.MILLISECONDS)) {
                this.f36566a = true;
                this.f36568c.abort();
            }
            this.f36567b.close();
        }

        @Override // kb.d0
        public e0 m() {
            return this.f36567b.m();
        }
    }

    public a(va.c cVar) {
        this.f36565a = cVar;
    }

    private final d0 b(ya.b bVar, d0 d0Var) {
        if (bVar == null) {
            return d0Var;
        }
        b0 a10 = bVar.a();
        va.e0 a11 = d0Var.a();
        k.c(a11);
        b bVar2 = new b(a11.e(), bVar, kb.q.c(a10));
        return d0Var.r().b(new bb.h(d0.j(d0Var, HttpHeaders.CONTENT_TYPE, null, 2, null), d0Var.a().c(), kb.q.d(bVar2))).c();
    }

    @Override // va.w
    public d0 a(w.a aVar) {
        r rVar;
        va.e0 a10;
        va.e0 a11;
        k.f(aVar, "chain");
        va.e call = aVar.call();
        va.c cVar = this.f36565a;
        d0 b10 = cVar != null ? cVar.b(aVar.a()) : null;
        c b11 = new c.b(System.currentTimeMillis(), aVar.a(), b10).b();
        va.b0 b12 = b11.b();
        d0 a12 = b11.a();
        va.c cVar2 = this.f36565a;
        if (cVar2 != null) {
            cVar2.j(b11);
        }
        ab.e eVar = (ab.e) (call instanceof ab.e ? call : null);
        if (eVar == null || (rVar = eVar.l()) == null) {
            rVar = r.f35101a;
        }
        if (b10 != null && a12 == null && (a11 = b10.a()) != null) {
            wa.c.j(a11);
        }
        if (b12 == null && a12 == null) {
            d0 c10 = new d0.a().r(aVar.a()).p(a0.HTTP_1_1).g(504).m("Unsatisfiable Request (only-if-cached)").b(wa.c.f35462c).s(-1L).q(System.currentTimeMillis()).c();
            rVar.A(call, c10);
            return c10;
        }
        if (b12 == null) {
            k.c(a12);
            d0 c11 = a12.r().d(f36564b.f(a12)).c();
            rVar.b(call, c11);
            return c11;
        }
        if (a12 != null) {
            rVar.a(call, a12);
        } else if (this.f36565a != null) {
            rVar.c(call);
        }
        try {
            d0 b13 = aVar.b(b12);
            if (b13 == null && b10 != null && a10 != null) {
            }
            if (a12 != null) {
                if (b13 != null && b13.e() == 304) {
                    d0.a r10 = a12.r();
                    C0327a c0327a = f36564b;
                    d0 c12 = r10.k(c0327a.c(a12.k(), b13.k())).s(b13.F()).q(b13.w()).d(c0327a.f(a12)).n(c0327a.f(b13)).c();
                    va.e0 a13 = b13.a();
                    k.c(a13);
                    a13.close();
                    va.c cVar3 = this.f36565a;
                    k.c(cVar3);
                    cVar3.i();
                    this.f36565a.k(a12, c12);
                    rVar.b(call, c12);
                    return c12;
                }
                va.e0 a14 = a12.a();
                if (a14 != null) {
                    wa.c.j(a14);
                }
            }
            k.c(b13);
            d0.a r11 = b13.r();
            C0327a c0327a2 = f36564b;
            d0 c13 = r11.d(c0327a2.f(a12)).n(c0327a2.f(b13)).c();
            if (this.f36565a != null) {
                if (bb.e.b(c13) && c.f36570c.a(c13, b12)) {
                    d0 b14 = b(this.f36565a.e(c13), c13);
                    if (a12 != null) {
                        rVar.c(call);
                    }
                    return b14;
                }
                if (bb.f.f5280a.a(b12.h())) {
                    try {
                        this.f36565a.f(b12);
                    } catch (IOException unused) {
                    }
                }
            }
            return c13;
        } finally {
            if (b10 != null && (a10 = b10.a()) != null) {
                wa.c.j(a10);
            }
        }
    }
}
