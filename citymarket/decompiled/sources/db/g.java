package db;

import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kb.e0;
import va.a0;
import va.b0;
import va.d0;
import va.u;
import va.z;

/* loaded from: classes3.dex */
public final class g implements bb.d {

    /* renamed from: a, reason: collision with root package name */
    private volatile i f26364a;

    /* renamed from: b, reason: collision with root package name */
    private final a0 f26365b;

    /* renamed from: c, reason: collision with root package name */
    private volatile boolean f26366c;

    /* renamed from: d, reason: collision with root package name */
    private final ab.f f26367d;

    /* renamed from: e, reason: collision with root package name */
    private final bb.g f26368e;

    /* renamed from: f, reason: collision with root package name */
    private final f f26369f;

    /* renamed from: i, reason: collision with root package name */
    public static final a f26363i = new a(null);

    /* renamed from: g, reason: collision with root package name */
    private static final List f26361g = wa.c.t("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* renamed from: h, reason: collision with root package name */
    private static final List f26362h = wa.c.t("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final List a(b0 b0Var) {
            aa.k.f(b0Var, "request");
            u f10 = b0Var.f();
            ArrayList arrayList = new ArrayList(f10.size() + 4);
            arrayList.add(new c(c.f26223f, b0Var.h()));
            arrayList.add(new c(c.f26224g, bb.i.f5293a.c(b0Var.j())));
            String d10 = b0Var.d(HttpHeaders.HOST);
            if (d10 != null) {
                arrayList.add(new c(c.f26226i, d10));
            }
            arrayList.add(new c(c.f26225h, b0Var.j().q()));
            int size = f10.size();
            for (int i10 = 0; i10 < size; i10++) {
                String m10 = f10.m(i10);
                Locale locale = Locale.US;
                aa.k.e(locale, "Locale.US");
                if (m10 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                String lowerCase = m10.toLowerCase(locale);
                aa.k.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                if (!g.f26361g.contains(lowerCase) || (aa.k.a(lowerCase, "te") && aa.k.a(f10.q(i10), "trailers"))) {
                    arrayList.add(new c(lowerCase, f10.q(i10)));
                }
            }
            return arrayList;
        }

        public final d0.a b(u uVar, a0 a0Var) {
            aa.k.f(uVar, "headerBlock");
            aa.k.f(a0Var, "protocol");
            u.a aVar = new u.a();
            int size = uVar.size();
            bb.k kVar = null;
            for (int i10 = 0; i10 < size; i10++) {
                String m10 = uVar.m(i10);
                String q10 = uVar.q(i10);
                if (aa.k.a(m10, ":status")) {
                    kVar = bb.k.f5296d.a("HTTP/1.1 " + q10);
                } else if (!g.f26362h.contains(m10)) {
                    aVar.c(m10, q10);
                }
            }
            if (kVar != null) {
                return new d0.a().p(a0Var).g(kVar.f5298b).m(kVar.f5299c).k(aVar.d());
            }
            throw new ProtocolException("Expected ':status' header not present");
        }
    }

    public g(z zVar, ab.f fVar, bb.g gVar, f fVar2) {
        aa.k.f(zVar, "client");
        aa.k.f(fVar, "connection");
        aa.k.f(gVar, "chain");
        aa.k.f(fVar2, "http2Connection");
        this.f26367d = fVar;
        this.f26368e = gVar;
        this.f26369f = fVar2;
        List A = zVar.A();
        a0 a0Var = a0.H2_PRIOR_KNOWLEDGE;
        this.f26365b = A.contains(a0Var) ? a0Var : a0.HTTP_2;
    }

    @Override // bb.d
    public void a() {
        i iVar = this.f26364a;
        aa.k.c(iVar);
        iVar.n().close();
    }

    @Override // bb.d
    public void b(b0 b0Var) {
        aa.k.f(b0Var, "request");
        if (this.f26364a != null) {
            return;
        }
        this.f26364a = this.f26369f.u0(f26363i.a(b0Var), b0Var.a() != null);
        if (this.f26366c) {
            i iVar = this.f26364a;
            aa.k.c(iVar);
            iVar.f(b.CANCEL);
            throw new IOException("Canceled");
        }
        i iVar2 = this.f26364a;
        aa.k.c(iVar2);
        e0 v10 = iVar2.v();
        long h10 = this.f26368e.h();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        v10.g(h10, timeUnit);
        i iVar3 = this.f26364a;
        aa.k.c(iVar3);
        iVar3.E().g(this.f26368e.j(), timeUnit);
    }

    @Override // bb.d
    public d0.a c(boolean z10) {
        i iVar = this.f26364a;
        aa.k.c(iVar);
        d0.a b10 = f26363i.b(iVar.C(), this.f26365b);
        if (z10 && b10.h() == 100) {
            return null;
        }
        return b10;
    }

    @Override // bb.d
    public void cancel() {
        this.f26366c = true;
        i iVar = this.f26364a;
        if (iVar != null) {
            iVar.f(b.CANCEL);
        }
    }

    @Override // bb.d
    public kb.b0 d(b0 b0Var, long j10) {
        aa.k.f(b0Var, "request");
        i iVar = this.f26364a;
        aa.k.c(iVar);
        return iVar.n();
    }

    @Override // bb.d
    public kb.d0 e(d0 d0Var) {
        aa.k.f(d0Var, "response");
        i iVar = this.f26364a;
        aa.k.c(iVar);
        return iVar.p();
    }

    @Override // bb.d
    public long f(d0 d0Var) {
        aa.k.f(d0Var, "response");
        if (bb.e.b(d0Var)) {
            return wa.c.s(d0Var);
        }
        return 0L;
    }

    @Override // bb.d
    public void g() {
        this.f26369f.flush();
    }

    @Override // bb.d
    public ab.f getConnection() {
        return this.f26367d;
    }
}
