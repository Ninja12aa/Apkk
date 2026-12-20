package ab;

import aa.l;
import com.google.api.client.http.HttpMethods;
import com.google.common.net.HttpHeaders;
import db.f;
import db.n;
import fb.m;
import java.io.IOException;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.UnknownServiceException;
import java.security.Principal;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import jb.d;
import kb.e0;
import kb.q;
import o9.p;
import va.a0;
import va.b0;
import va.d0;
import va.f0;
import va.r;
import va.t;
import va.v;
import va.z;

/* loaded from: classes3.dex */
public final class f extends f.d implements va.j {

    /* renamed from: t, reason: collision with root package name */
    public static final a f606t = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private Socket f607c;

    /* renamed from: d, reason: collision with root package name */
    private Socket f608d;

    /* renamed from: e, reason: collision with root package name */
    private t f609e;

    /* renamed from: f, reason: collision with root package name */
    private a0 f610f;

    /* renamed from: g, reason: collision with root package name */
    private db.f f611g;

    /* renamed from: h, reason: collision with root package name */
    private kb.h f612h;

    /* renamed from: i, reason: collision with root package name */
    private kb.g f613i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f614j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f615k;

    /* renamed from: l, reason: collision with root package name */
    private int f616l;

    /* renamed from: m, reason: collision with root package name */
    private int f617m;

    /* renamed from: n, reason: collision with root package name */
    private int f618n;

    /* renamed from: o, reason: collision with root package name */
    private int f619o;

    /* renamed from: p, reason: collision with root package name */
    private final List f620p;

    /* renamed from: q, reason: collision with root package name */
    private long f621q;

    /* renamed from: r, reason: collision with root package name */
    private final h f622r;

    /* renamed from: s, reason: collision with root package name */
    private final f0 f623s;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    static final class b extends l implements z9.a {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ va.g f624b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ t f625c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ va.a f626d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(va.g gVar, t tVar, va.a aVar) {
            super(0);
            this.f624b = gVar;
            this.f625c = tVar;
            this.f626d = aVar;
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List b() {
            ib.c d10 = this.f624b.d();
            aa.k.c(d10);
            return d10.a(this.f625c.d(), this.f626d.l().h());
        }
    }

    static final class c extends l implements z9.a {
        c() {
            super(0);
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List b() {
            t tVar = f.this.f609e;
            aa.k.c(tVar);
            List<Certificate> d10 = tVar.d();
            ArrayList arrayList = new ArrayList(p.p(d10, 10));
            for (Certificate certificate : d10) {
                if (certificate == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                }
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    public static final class d extends d.AbstractC0239d {

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ ab.c f628d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ kb.h f629e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ kb.g f630f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ab.c cVar, kb.h hVar, kb.g gVar, boolean z10, kb.h hVar2, kb.g gVar2) {
            super(z10, hVar2, gVar2);
            this.f628d = cVar;
            this.f629e = hVar;
            this.f630f = gVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f628d.a(-1L, true, true, null);
        }
    }

    public f(h hVar, f0 f0Var) {
        aa.k.f(hVar, "connectionPool");
        aa.k.f(f0Var, "route");
        this.f622r = hVar;
        this.f623s = f0Var;
        this.f619o = 1;
        this.f620p = new ArrayList();
        this.f621q = Long.MAX_VALUE;
    }

    private final boolean B(List list) {
        List<f0> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        for (f0 f0Var : list2) {
            Proxy.Type type = f0Var.b().type();
            Proxy.Type type2 = Proxy.Type.DIRECT;
            if (type == type2 && this.f623s.b().type() == type2 && aa.k.a(this.f623s.d(), f0Var.d())) {
                return true;
            }
        }
        return false;
    }

    private final void F(int i10) {
        Socket socket = this.f608d;
        aa.k.c(socket);
        kb.h hVar = this.f612h;
        aa.k.c(hVar);
        kb.g gVar = this.f613i;
        aa.k.c(gVar);
        socket.setSoTimeout(0);
        db.f a10 = new f.b(true, za.e.f36980h).m(socket, this.f623s.a().l().h(), hVar, gVar).k(this).l(i10).a();
        this.f611g = a10;
        this.f619o = db.f.D.a().d();
        db.f.Q0(a10, false, null, 3, null);
    }

    private final boolean G(v vVar) {
        t tVar;
        if (wa.c.f35467h && !Thread.holdsLock(this)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread currentThread = Thread.currentThread();
            aa.k.e(currentThread, "Thread.currentThread()");
            sb2.append(currentThread.getName());
            sb2.append(" MUST hold lock on ");
            sb2.append(this);
            throw new AssertionError(sb2.toString());
        }
        v l10 = this.f623s.a().l();
        if (vVar.m() != l10.m()) {
            return false;
        }
        if (aa.k.a(vVar.h(), l10.h())) {
            return true;
        }
        if (this.f615k || (tVar = this.f609e) == null) {
            return false;
        }
        aa.k.c(tVar);
        return e(vVar, tVar);
    }

    private final boolean e(v vVar, t tVar) {
        List d10 = tVar.d();
        if (!d10.isEmpty()) {
            ib.d dVar = ib.d.f29465a;
            String h10 = vVar.h();
            Object obj = d10.get(0);
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
            }
            if (dVar.c(h10, (X509Certificate) obj)) {
                return true;
            }
        }
        return false;
    }

    private final void h(int i10, int i11, va.e eVar, r rVar) {
        Socket socket;
        int i12;
        Proxy b10 = this.f623s.b();
        va.a a10 = this.f623s.a();
        Proxy.Type type = b10.type();
        if (type != null && ((i12 = g.f631a[type.ordinal()]) == 1 || i12 == 2)) {
            socket = a10.j().createSocket();
            aa.k.c(socket);
        } else {
            socket = new Socket(b10);
        }
        this.f607c = socket;
        rVar.j(eVar, this.f623s.d(), b10);
        socket.setSoTimeout(i11);
        try {
            m.f27882c.g().f(socket, this.f623s.d(), i10);
            try {
                this.f612h = q.d(q.l(socket));
                this.f613i = q.c(q.h(socket));
            } catch (NullPointerException e10) {
                if (aa.k.a(e10.getMessage(), "throw with null exception")) {
                    throw new IOException(e10);
                }
            }
        } catch (ConnectException e11) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f623s.d());
            connectException.initCause(e11);
            throw connectException;
        }
    }

    private final void i(ab.b bVar) {
        String e10;
        va.a a10 = this.f623s.a();
        SSLSocketFactory k10 = a10.k();
        SSLSocket sSLSocket = null;
        try {
            aa.k.c(k10);
            Socket createSocket = k10.createSocket(this.f607c, a10.l().h(), a10.l().m(), true);
            if (createSocket == null) {
                throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            }
            SSLSocket sSLSocket2 = (SSLSocket) createSocket;
            try {
                va.l a11 = bVar.a(sSLSocket2);
                if (a11.h()) {
                    m.f27882c.g().e(sSLSocket2, a10.l().h(), a10.f());
                }
                sSLSocket2.startHandshake();
                SSLSession session = sSLSocket2.getSession();
                t.a aVar = t.f35110e;
                aa.k.e(session, "sslSocketSession");
                t a12 = aVar.a(session);
                HostnameVerifier e11 = a10.e();
                aa.k.c(e11);
                if (e11.verify(a10.l().h(), session)) {
                    va.g a13 = a10.a();
                    aa.k.c(a13);
                    this.f609e = new t(a12.e(), a12.a(), a12.c(), new b(a13, a12, a10));
                    a13.b(a10.l().h(), new c());
                    String h10 = a11.h() ? m.f27882c.g().h(sSLSocket2) : null;
                    this.f608d = sSLSocket2;
                    this.f612h = q.d(q.l(sSLSocket2));
                    this.f613i = q.c(q.h(sSLSocket2));
                    this.f610f = h10 != null ? a0.f34847i.a(h10) : a0.HTTP_1_1;
                    m.f27882c.g().b(sSLSocket2);
                    return;
                }
                List d10 = a12.d();
                if (!(!d10.isEmpty())) {
                    throw new SSLPeerUnverifiedException("Hostname " + a10.l().h() + " not verified (no certificates)");
                }
                Object obj = d10.get(0);
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                }
                X509Certificate x509Certificate = (X509Certificate) obj;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("\n              |Hostname ");
                sb2.append(a10.l().h());
                sb2.append(" not verified:\n              |    certificate: ");
                sb2.append(va.g.f34959d.a(x509Certificate));
                sb2.append("\n              |    DN: ");
                Principal subjectDN = x509Certificate.getSubjectDN();
                aa.k.e(subjectDN, "cert.subjectDN");
                sb2.append(subjectDN.getName());
                sb2.append("\n              |    subjectAltNames: ");
                sb2.append(ib.d.f29465a.a(x509Certificate));
                sb2.append("\n              ");
                e10 = ha.j.e(sb2.toString(), null, 1, null);
                throw new SSLPeerUnverifiedException(e10);
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    m.f27882c.g().b(sSLSocket);
                }
                if (sSLSocket != null) {
                    wa.c.k(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final void j(int i10, int i11, int i12, va.e eVar, r rVar) {
        b0 l10 = l();
        v j10 = l10.j();
        for (int i13 = 0; i13 < 21; i13++) {
            h(i10, i11, eVar, rVar);
            l10 = k(i11, i12, l10, j10);
            if (l10 == null) {
                return;
            }
            Socket socket = this.f607c;
            if (socket != null) {
                wa.c.k(socket);
            }
            this.f607c = null;
            this.f613i = null;
            this.f612h = null;
            rVar.h(eVar, this.f623s.d(), this.f623s.b(), null);
        }
    }

    private final b0 k(int i10, int i11, b0 b0Var, v vVar) {
        String str = "CONNECT " + wa.c.O(vVar, true) + " HTTP/1.1";
        while (true) {
            kb.h hVar = this.f612h;
            aa.k.c(hVar);
            kb.g gVar = this.f613i;
            aa.k.c(gVar);
            cb.b bVar = new cb.b(null, this, hVar, gVar);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            hVar.m().g(i10, timeUnit);
            gVar.m().g(i11, timeUnit);
            bVar.z(b0Var.f(), str);
            bVar.a();
            d0.a c10 = bVar.c(false);
            aa.k.c(c10);
            d0 c11 = c10.r(b0Var).c();
            bVar.y(c11);
            int e10 = c11.e();
            if (e10 == 200) {
                if (hVar.l().K() && gVar.l().K()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (e10 != 407) {
                throw new IOException("Unexpected response code for CONNECT: " + c11.e());
            }
            b0 a10 = this.f623s.a().h().a(this.f623s, c11);
            if (a10 == null) {
                throw new IOException("Failed to authenticate with proxy");
            }
            if (ha.q.n("close", d0.j(c11, HttpHeaders.CONNECTION, null, 2, null), true)) {
                return a10;
            }
            b0Var = a10;
        }
    }

    private final b0 l() {
        b0 b10 = new b0.a().n(this.f623s.a().l()).i(HttpMethods.CONNECT, null).g(HttpHeaders.HOST, wa.c.O(this.f623s.a().l(), true)).g("Proxy-Connection", "Keep-Alive").g(HttpHeaders.USER_AGENT, "okhttp/4.9.0").b();
        b0 a10 = this.f623s.a().h().a(this.f623s, new d0.a().r(b10).p(a0.HTTP_1_1).g(407).m("Preemptive Authenticate").b(wa.c.f35462c).s(-1L).q(-1L).j(HttpHeaders.PROXY_AUTHENTICATE, "OkHttp-Preemptive").c());
        return a10 != null ? a10 : b10;
    }

    private final void m(ab.b bVar, int i10, va.e eVar, r rVar) {
        if (this.f623s.a().k() != null) {
            rVar.C(eVar);
            i(bVar);
            rVar.B(eVar, this.f609e);
            if (this.f610f == a0.HTTP_2) {
                F(i10);
                return;
            }
            return;
        }
        List f10 = this.f623s.a().f();
        a0 a0Var = a0.H2_PRIOR_KNOWLEDGE;
        if (!f10.contains(a0Var)) {
            this.f608d = this.f607c;
            this.f610f = a0.HTTP_1_1;
        } else {
            this.f608d = this.f607c;
            this.f610f = a0Var;
            F(i10);
        }
    }

    public f0 A() {
        return this.f623s;
    }

    public final void C(long j10) {
        this.f621q = j10;
    }

    public final void D(boolean z10) {
        this.f614j = z10;
    }

    public Socket E() {
        Socket socket = this.f608d;
        aa.k.c(socket);
        return socket;
    }

    public final synchronized void H(e eVar, IOException iOException) {
        int i10;
        try {
            aa.k.f(eVar, "call");
            if (iOException instanceof n) {
                if (((n) iOException).f26430a == db.b.REFUSED_STREAM) {
                    int i11 = this.f618n + 1;
                    this.f618n = i11;
                    if (i11 > 1) {
                        this.f614j = true;
                        i10 = this.f616l;
                        this.f616l = i10 + 1;
                    }
                } else if (((n) iOException).f26430a != db.b.CANCEL || !eVar.r()) {
                    this.f614j = true;
                    i10 = this.f616l;
                    this.f616l = i10 + 1;
                }
            } else if (!v() || (iOException instanceof db.a)) {
                this.f614j = true;
                if (this.f617m == 0) {
                    if (iOException != null) {
                        g(eVar.j(), this.f623s, iOException);
                    }
                    i10 = this.f616l;
                    this.f616l = i10 + 1;
                }
            }
        } finally {
        }
    }

    @Override // db.f.d
    public synchronized void a(db.f fVar, db.m mVar) {
        aa.k.f(fVar, "connection");
        aa.k.f(mVar, "settings");
        this.f619o = mVar.d();
    }

    @Override // db.f.d
    public void b(db.i iVar) {
        aa.k.f(iVar, "stream");
        iVar.d(db.b.REFUSED_STREAM, null);
    }

    public final void d() {
        Socket socket = this.f607c;
        if (socket != null) {
            wa.c.k(socket);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i10, int i11, int i12, int i13, boolean z10, va.e eVar, r rVar) {
        Socket socket;
        Socket socket2;
        aa.k.f(eVar, "call");
        aa.k.f(rVar, "eventListener");
        if (!(this.f610f == null)) {
            throw new IllegalStateException("already connected".toString());
        }
        List b10 = this.f623s.a().b();
        ab.b bVar = new ab.b(b10);
        if (this.f623s.a().k() == null) {
            if (!b10.contains(va.l.f35056j)) {
                throw new j(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String h10 = this.f623s.a().l().h();
            if (!m.f27882c.g().j(h10)) {
                throw new j(new UnknownServiceException("CLEARTEXT communication to " + h10 + " not permitted by network security policy"));
            }
        } else if (this.f623s.a().f().contains(a0.H2_PRIOR_KNOWLEDGE)) {
            throw new j(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        j jVar = null;
        do {
            try {
                try {
                    if (this.f623s.c()) {
                        j(i10, i11, i12, eVar, rVar);
                        if (this.f607c == null) {
                            if (!this.f623s.c() && this.f607c == null) {
                                throw new j(new ProtocolException("Too many tunnel connections attempted: 21"));
                            }
                            this.f621q = System.nanoTime();
                            return;
                        }
                    } else {
                        try {
                            h(i10, i11, eVar, rVar);
                        } catch (IOException e10) {
                            e = e10;
                            socket = this.f608d;
                            if (socket != null) {
                                wa.c.k(socket);
                            }
                            socket2 = this.f607c;
                            if (socket2 != null) {
                                wa.c.k(socket2);
                            }
                            this.f608d = null;
                            this.f607c = null;
                            this.f612h = null;
                            this.f613i = null;
                            this.f609e = null;
                            this.f610f = null;
                            this.f611g = null;
                            this.f619o = 1;
                            rVar.i(eVar, this.f623s.d(), this.f623s.b(), null, e);
                            if (jVar != null) {
                                jVar = new j(e);
                            } else {
                                jVar.a(e);
                            }
                            if (z10) {
                                throw jVar;
                            }
                        }
                    }
                    m(bVar, i13, eVar, rVar);
                    rVar.h(eVar, this.f623s.d(), this.f623s.b(), this.f610f);
                    if (!this.f623s.c()) {
                    }
                    this.f621q = System.nanoTime();
                    return;
                } catch (IOException e11) {
                    e = e11;
                    socket = this.f608d;
                    if (socket != null) {
                    }
                    socket2 = this.f607c;
                    if (socket2 != null) {
                    }
                    this.f608d = null;
                    this.f607c = null;
                    this.f612h = null;
                    this.f613i = null;
                    this.f609e = null;
                    this.f610f = null;
                    this.f611g = null;
                    this.f619o = 1;
                    rVar.i(eVar, this.f623s.d(), this.f623s.b(), null, e);
                    if (jVar != null) {
                    }
                    if (z10) {
                    }
                }
            } catch (IOException e12) {
                e = e12;
            }
        } while (bVar.b(e));
        throw jVar;
    }

    public final void g(z zVar, f0 f0Var, IOException iOException) {
        aa.k.f(zVar, "client");
        aa.k.f(f0Var, "failedRoute");
        aa.k.f(iOException, "failure");
        if (f0Var.b().type() != Proxy.Type.DIRECT) {
            va.a a10 = f0Var.a();
            a10.i().connectFailed(a10.l().r(), f0Var.b().address(), iOException);
        }
        zVar.s().b(f0Var);
    }

    public final List n() {
        return this.f620p;
    }

    public final long o() {
        return this.f621q;
    }

    public final boolean p() {
        return this.f614j;
    }

    public final int q() {
        return this.f616l;
    }

    public t r() {
        return this.f609e;
    }

    public final synchronized void s() {
        this.f617m++;
    }

    public final boolean t(va.a aVar, List list) {
        aa.k.f(aVar, "address");
        if (wa.c.f35467h && !Thread.holdsLock(this)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread currentThread = Thread.currentThread();
            aa.k.e(currentThread, "Thread.currentThread()");
            sb2.append(currentThread.getName());
            sb2.append(" MUST hold lock on ");
            sb2.append(this);
            throw new AssertionError(sb2.toString());
        }
        if (this.f620p.size() >= this.f619o || this.f614j || !this.f623s.a().d(aVar)) {
            return false;
        }
        if (aa.k.a(aVar.l().h(), A().a().l().h())) {
            return true;
        }
        if (this.f611g == null || list == null || !B(list) || aVar.e() != ib.d.f29465a || !G(aVar.l())) {
            return false;
        }
        try {
            va.g a10 = aVar.a();
            aa.k.c(a10);
            String h10 = aVar.l().h();
            t r10 = r();
            aa.k.c(r10);
            a10.a(h10, r10.d());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public String toString() {
        Object obj;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Connection{");
        sb2.append(this.f623s.a().l().h());
        sb2.append(':');
        sb2.append(this.f623s.a().l().m());
        sb2.append(',');
        sb2.append(" proxy=");
        sb2.append(this.f623s.b());
        sb2.append(" hostAddress=");
        sb2.append(this.f623s.d());
        sb2.append(" cipherSuite=");
        t tVar = this.f609e;
        if (tVar == null || (obj = tVar.a()) == null) {
            obj = "none";
        }
        sb2.append(obj);
        sb2.append(" protocol=");
        sb2.append(this.f610f);
        sb2.append('}');
        return sb2.toString();
    }

    public final boolean u(boolean z10) {
        long j10;
        if (wa.c.f35467h && Thread.holdsLock(this)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread currentThread = Thread.currentThread();
            aa.k.e(currentThread, "Thread.currentThread()");
            sb2.append(currentThread.getName());
            sb2.append(" MUST NOT hold lock on ");
            sb2.append(this);
            throw new AssertionError(sb2.toString());
        }
        long nanoTime = System.nanoTime();
        Socket socket = this.f607c;
        aa.k.c(socket);
        Socket socket2 = this.f608d;
        aa.k.c(socket2);
        kb.h hVar = this.f612h;
        aa.k.c(hVar);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        db.f fVar = this.f611g;
        if (fVar != null) {
            return fVar.l0(nanoTime);
        }
        synchronized (this) {
            j10 = nanoTime - this.f621q;
        }
        if (j10 < 10000000000L || !z10) {
            return true;
        }
        return wa.c.D(socket2, hVar);
    }

    public final boolean v() {
        return this.f611g != null;
    }

    public final bb.d w(z zVar, bb.g gVar) {
        aa.k.f(zVar, "client");
        aa.k.f(gVar, "chain");
        Socket socket = this.f608d;
        aa.k.c(socket);
        kb.h hVar = this.f612h;
        aa.k.c(hVar);
        kb.g gVar2 = this.f613i;
        aa.k.c(gVar2);
        db.f fVar = this.f611g;
        if (fVar != null) {
            return new db.g(zVar, this, gVar, fVar);
        }
        socket.setSoTimeout(gVar.k());
        e0 m10 = hVar.m();
        long h10 = gVar.h();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        m10.g(h10, timeUnit);
        gVar2.m().g(gVar.j(), timeUnit);
        return new cb.b(zVar, this, hVar, gVar2);
    }

    public final d.AbstractC0239d x(ab.c cVar) {
        aa.k.f(cVar, "exchange");
        Socket socket = this.f608d;
        aa.k.c(socket);
        kb.h hVar = this.f612h;
        aa.k.c(hVar);
        kb.g gVar = this.f613i;
        aa.k.c(gVar);
        socket.setSoTimeout(0);
        z();
        return new d(cVar, hVar, gVar, true, hVar, gVar);
    }

    public final synchronized void y() {
        this.f615k = true;
    }

    public final synchronized void z() {
        this.f614j = true;
    }
}
