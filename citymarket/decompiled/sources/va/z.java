package va;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import fb.m;
import ib.c;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import org.apache.commons.io.FileUtils;
import va.e;
import va.r;

/* loaded from: classes3.dex */
public class z implements Cloneable, e.a {
    private final int A;
    private final int B;
    private final long C;
    private final ab.i D;

    /* renamed from: a, reason: collision with root package name */
    private final p f35150a;

    /* renamed from: b, reason: collision with root package name */
    private final k f35151b;

    /* renamed from: c, reason: collision with root package name */
    private final List f35152c;

    /* renamed from: d, reason: collision with root package name */
    private final List f35153d;

    /* renamed from: e, reason: collision with root package name */
    private final r.c f35154e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f35155f;

    /* renamed from: g, reason: collision with root package name */
    private final va.b f35156g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f35157h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f35158i;

    /* renamed from: j, reason: collision with root package name */
    private final n f35159j;

    /* renamed from: k, reason: collision with root package name */
    private final c f35160k;

    /* renamed from: l, reason: collision with root package name */
    private final q f35161l;

    /* renamed from: m, reason: collision with root package name */
    private final Proxy f35162m;

    /* renamed from: n, reason: collision with root package name */
    private final ProxySelector f35163n;

    /* renamed from: o, reason: collision with root package name */
    private final va.b f35164o;

    /* renamed from: p, reason: collision with root package name */
    private final SocketFactory f35165p;

    /* renamed from: q, reason: collision with root package name */
    private final SSLSocketFactory f35166q;

    /* renamed from: r, reason: collision with root package name */
    private final X509TrustManager f35167r;

    /* renamed from: s, reason: collision with root package name */
    private final List f35168s;

    /* renamed from: t, reason: collision with root package name */
    private final List f35169t;

    /* renamed from: u, reason: collision with root package name */
    private final HostnameVerifier f35170u;

    /* renamed from: v, reason: collision with root package name */
    private final g f35171v;

    /* renamed from: w, reason: collision with root package name */
    private final ib.c f35172w;

    /* renamed from: x, reason: collision with root package name */
    private final int f35173x;

    /* renamed from: y, reason: collision with root package name */
    private final int f35174y;

    /* renamed from: z, reason: collision with root package name */
    private final int f35175z;
    public static final b G = new b(null);
    private static final List E = wa.c.t(a0.HTTP_2, a0.HTTP_1_1);
    private static final List F = wa.c.t(l.f35054h, l.f35056j);

    public static final class a {
        private int A;
        private int B;
        private long C;
        private ab.i D;

        /* renamed from: a, reason: collision with root package name */
        private p f35176a;

        /* renamed from: b, reason: collision with root package name */
        private k f35177b;

        /* renamed from: c, reason: collision with root package name */
        private final List f35178c;

        /* renamed from: d, reason: collision with root package name */
        private final List f35179d;

        /* renamed from: e, reason: collision with root package name */
        private r.c f35180e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f35181f;

        /* renamed from: g, reason: collision with root package name */
        private va.b f35182g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f35183h;

        /* renamed from: i, reason: collision with root package name */
        private boolean f35184i;

        /* renamed from: j, reason: collision with root package name */
        private n f35185j;

        /* renamed from: k, reason: collision with root package name */
        private c f35186k;

        /* renamed from: l, reason: collision with root package name */
        private q f35187l;

        /* renamed from: m, reason: collision with root package name */
        private Proxy f35188m;

        /* renamed from: n, reason: collision with root package name */
        private ProxySelector f35189n;

        /* renamed from: o, reason: collision with root package name */
        private va.b f35190o;

        /* renamed from: p, reason: collision with root package name */
        private SocketFactory f35191p;

        /* renamed from: q, reason: collision with root package name */
        private SSLSocketFactory f35192q;

        /* renamed from: r, reason: collision with root package name */
        private X509TrustManager f35193r;

        /* renamed from: s, reason: collision with root package name */
        private List f35194s;

        /* renamed from: t, reason: collision with root package name */
        private List f35195t;

        /* renamed from: u, reason: collision with root package name */
        private HostnameVerifier f35196u;

        /* renamed from: v, reason: collision with root package name */
        private g f35197v;

        /* renamed from: w, reason: collision with root package name */
        private ib.c f35198w;

        /* renamed from: x, reason: collision with root package name */
        private int f35199x;

        /* renamed from: y, reason: collision with root package name */
        private int f35200y;

        /* renamed from: z, reason: collision with root package name */
        private int f35201z;

        public a() {
            this.f35176a = new p();
            this.f35177b = new k();
            this.f35178c = new ArrayList();
            this.f35179d = new ArrayList();
            this.f35180e = wa.c.e(r.f35101a);
            this.f35181f = true;
            va.b bVar = va.b.f34849a;
            this.f35182g = bVar;
            this.f35183h = true;
            this.f35184i = true;
            this.f35185j = n.f35089a;
            this.f35187l = q.f35099a;
            this.f35190o = bVar;
            SocketFactory socketFactory = SocketFactory.getDefault();
            aa.k.e(socketFactory, "SocketFactory.getDefault()");
            this.f35191p = socketFactory;
            b bVar2 = z.G;
            this.f35194s = bVar2.a();
            this.f35195t = bVar2.b();
            this.f35196u = ib.d.f29465a;
            this.f35197v = g.f34958c;
            this.f35200y = ModuleDescriptor.MODULE_VERSION;
            this.f35201z = ModuleDescriptor.MODULE_VERSION;
            this.A = ModuleDescriptor.MODULE_VERSION;
            this.C = FileUtils.ONE_KB;
        }

        public final List A() {
            return this.f35179d;
        }

        public final int B() {
            return this.B;
        }

        public final List C() {
            return this.f35195t;
        }

        public final Proxy D() {
            return this.f35188m;
        }

        public final va.b E() {
            return this.f35190o;
        }

        public final ProxySelector F() {
            return this.f35189n;
        }

        public final int G() {
            return this.f35201z;
        }

        public final boolean H() {
            return this.f35181f;
        }

        public final ab.i I() {
            return this.D;
        }

        public final SocketFactory J() {
            return this.f35191p;
        }

        public final SSLSocketFactory K() {
            return this.f35192q;
        }

        public final int L() {
            return this.A;
        }

        public final X509TrustManager M() {
            return this.f35193r;
        }

        public final a N(List list) {
            aa.k.f(list, "protocols");
            List W = o9.w.W(list);
            a0 a0Var = a0.H2_PRIOR_KNOWLEDGE;
            if (!(W.contains(a0Var) || W.contains(a0.HTTP_1_1))) {
                throw new IllegalArgumentException(("protocols must contain h2_prior_knowledge or http/1.1: " + W).toString());
            }
            if (!(!W.contains(a0Var) || W.size() <= 1)) {
                throw new IllegalArgumentException(("protocols containing h2_prior_knowledge cannot use other protocols: " + W).toString());
            }
            if (!(!W.contains(a0.HTTP_1_0))) {
                throw new IllegalArgumentException(("protocols must not contain http/1.0: " + W).toString());
            }
            if (!(!W.contains(null))) {
                throw new IllegalArgumentException("protocols must not contain null".toString());
            }
            W.remove(a0.SPDY_3);
            if (!aa.k.a(W, this.f35195t)) {
                this.D = null;
            }
            List unmodifiableList = Collections.unmodifiableList(W);
            aa.k.e(unmodifiableList, "Collections.unmodifiableList(protocolsCopy)");
            this.f35195t = unmodifiableList;
            return this;
        }

        public final a O(Proxy proxy) {
            if (!aa.k.a(proxy, this.f35188m)) {
                this.D = null;
            }
            this.f35188m = proxy;
            return this;
        }

        public final a P(va.b bVar) {
            aa.k.f(bVar, "proxyAuthenticator");
            if (!aa.k.a(bVar, this.f35190o)) {
                this.D = null;
            }
            this.f35190o = bVar;
            return this;
        }

        public final a Q(long j10, TimeUnit timeUnit) {
            aa.k.f(timeUnit, "unit");
            this.f35201z = wa.c.h("timeout", j10, timeUnit);
            return this;
        }

        public final a R(long j10, TimeUnit timeUnit) {
            aa.k.f(timeUnit, "unit");
            this.A = wa.c.h("timeout", j10, timeUnit);
            return this;
        }

        public final a a(va.b bVar) {
            aa.k.f(bVar, "authenticator");
            this.f35182g = bVar;
            return this;
        }

        public final z b() {
            return new z(this);
        }

        public final a c(c cVar) {
            this.f35186k = cVar;
            return this;
        }

        public final a d(g gVar) {
            aa.k.f(gVar, "certificatePinner");
            if (!aa.k.a(gVar, this.f35197v)) {
                this.D = null;
            }
            this.f35197v = gVar;
            return this;
        }

        public final a e(long j10, TimeUnit timeUnit) {
            aa.k.f(timeUnit, "unit");
            this.f35200y = wa.c.h("timeout", j10, timeUnit);
            return this;
        }

        public final a f(List list) {
            aa.k.f(list, "connectionSpecs");
            if (!aa.k.a(list, this.f35194s)) {
                this.D = null;
            }
            this.f35194s = wa.c.Q(list);
            return this;
        }

        public final a g(n nVar) {
            aa.k.f(nVar, "cookieJar");
            this.f35185j = nVar;
            return this;
        }

        public final a h(r rVar) {
            aa.k.f(rVar, "eventListener");
            this.f35180e = wa.c.e(rVar);
            return this;
        }

        public final a i(boolean z10) {
            this.f35183h = z10;
            return this;
        }

        public final va.b j() {
            return this.f35182g;
        }

        public final c k() {
            return this.f35186k;
        }

        public final int l() {
            return this.f35199x;
        }

        public final ib.c m() {
            return this.f35198w;
        }

        public final g n() {
            return this.f35197v;
        }

        public final int o() {
            return this.f35200y;
        }

        public final k p() {
            return this.f35177b;
        }

        public final List q() {
            return this.f35194s;
        }

        public final n r() {
            return this.f35185j;
        }

        public final p s() {
            return this.f35176a;
        }

        public final q t() {
            return this.f35187l;
        }

        public final r.c u() {
            return this.f35180e;
        }

        public final boolean v() {
            return this.f35183h;
        }

        public final boolean w() {
            return this.f35184i;
        }

        public final HostnameVerifier x() {
            return this.f35196u;
        }

        public final List y() {
            return this.f35178c;
        }

        public final long z() {
            return this.C;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(z zVar) {
            this();
            aa.k.f(zVar, "okHttpClient");
            this.f35176a = zVar.n();
            this.f35177b = zVar.k();
            o9.t.s(this.f35178c, zVar.u());
            o9.t.s(this.f35179d, zVar.w());
            this.f35180e = zVar.p();
            this.f35181f = zVar.F();
            this.f35182g = zVar.e();
            this.f35183h = zVar.q();
            this.f35184i = zVar.r();
            this.f35185j = zVar.m();
            this.f35186k = zVar.f();
            this.f35187l = zVar.o();
            this.f35188m = zVar.B();
            this.f35189n = zVar.D();
            this.f35190o = zVar.C();
            this.f35191p = zVar.G();
            this.f35192q = zVar.f35166q;
            this.f35193r = zVar.K();
            this.f35194s = zVar.l();
            this.f35195t = zVar.A();
            this.f35196u = zVar.t();
            this.f35197v = zVar.i();
            this.f35198w = zVar.h();
            this.f35199x = zVar.g();
            this.f35200y = zVar.j();
            this.f35201z = zVar.E();
            this.A = zVar.J();
            this.B = zVar.z();
            this.C = zVar.v();
            this.D = zVar.s();
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(aa.g gVar) {
            this();
        }

        public final List a() {
            return z.F;
        }

        public final List b() {
            return z.E;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0072, code lost:
    
        if (r0 != null) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z(a aVar) {
        ProxySelector F2;
        ib.c a10;
        g e10;
        aa.k.f(aVar, "builder");
        this.f35150a = aVar.s();
        this.f35151b = aVar.p();
        this.f35152c = wa.c.Q(aVar.y());
        this.f35153d = wa.c.Q(aVar.A());
        this.f35154e = aVar.u();
        this.f35155f = aVar.H();
        this.f35156g = aVar.j();
        this.f35157h = aVar.v();
        this.f35158i = aVar.w();
        this.f35159j = aVar.r();
        this.f35160k = aVar.k();
        this.f35161l = aVar.t();
        this.f35162m = aVar.D();
        if (aVar.D() == null) {
            F2 = aVar.F();
            F2 = F2 == null ? ProxySelector.getDefault() : F2;
        }
        F2 = hb.a.f28752a;
        this.f35163n = F2;
        this.f35164o = aVar.E();
        this.f35165p = aVar.J();
        List q10 = aVar.q();
        this.f35168s = q10;
        this.f35169t = aVar.C();
        this.f35170u = aVar.x();
        this.f35173x = aVar.l();
        this.f35174y = aVar.o();
        this.f35175z = aVar.G();
        this.A = aVar.L();
        this.B = aVar.B();
        this.C = aVar.z();
        ab.i I = aVar.I();
        this.D = I == null ? new ab.i() : I;
        List list = q10;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((l) it.next()).f()) {
                    if (aVar.K() != null) {
                        this.f35166q = aVar.K();
                        a10 = aVar.m();
                        aa.k.c(a10);
                        this.f35172w = a10;
                        X509TrustManager M = aVar.M();
                        aa.k.c(M);
                        this.f35167r = M;
                    } else {
                        m.a aVar2 = fb.m.f27882c;
                        X509TrustManager p10 = aVar2.g().p();
                        this.f35167r = p10;
                        fb.m g10 = aVar2.g();
                        aa.k.c(p10);
                        this.f35166q = g10.o(p10);
                        c.a aVar3 = ib.c.f29464a;
                        aa.k.c(p10);
                        a10 = aVar3.a(p10);
                        this.f35172w = a10;
                    }
                    g n10 = aVar.n();
                    aa.k.c(a10);
                    e10 = n10.e(a10);
                    this.f35171v = e10;
                    I();
                }
            }
        }
        this.f35166q = null;
        this.f35172w = null;
        this.f35167r = null;
        e10 = g.f34958c;
        this.f35171v = e10;
        I();
    }

    private final void I() {
        if (this.f35152c == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        }
        if (!(!r0.contains(null))) {
            throw new IllegalStateException(("Null interceptor: " + this.f35152c).toString());
        }
        if (this.f35153d == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        }
        if (!(!r0.contains(null))) {
            throw new IllegalStateException(("Null network interceptor: " + this.f35153d).toString());
        }
        List list = this.f35168s;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((l) it.next()).f()) {
                    if (this.f35166q == null) {
                        throw new IllegalStateException("sslSocketFactory == null".toString());
                    }
                    if (this.f35172w == null) {
                        throw new IllegalStateException("certificateChainCleaner == null".toString());
                    }
                    if (this.f35167r == null) {
                        throw new IllegalStateException("x509TrustManager == null".toString());
                    }
                    return;
                }
            }
        }
        if (!(this.f35166q == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!(this.f35172w == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!(this.f35167r == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!aa.k.a(this.f35171v, g.f34958c)) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    public final List A() {
        return this.f35169t;
    }

    public final Proxy B() {
        return this.f35162m;
    }

    public final va.b C() {
        return this.f35164o;
    }

    public final ProxySelector D() {
        return this.f35163n;
    }

    public final int E() {
        return this.f35175z;
    }

    public final boolean F() {
        return this.f35155f;
    }

    public final SocketFactory G() {
        return this.f35165p;
    }

    public final SSLSocketFactory H() {
        SSLSocketFactory sSLSocketFactory = this.f35166q;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        throw new IllegalStateException("CLEARTEXT-only client");
    }

    public final int J() {
        return this.A;
    }

    public final X509TrustManager K() {
        return this.f35167r;
    }

    @Override // va.e.a
    public e a(b0 b0Var) {
        aa.k.f(b0Var, "request");
        return new ab.e(this, b0Var, false);
    }

    public Object clone() {
        return super.clone();
    }

    public final va.b e() {
        return this.f35156g;
    }

    public final c f() {
        return this.f35160k;
    }

    public final int g() {
        return this.f35173x;
    }

    public final ib.c h() {
        return this.f35172w;
    }

    public final g i() {
        return this.f35171v;
    }

    public final int j() {
        return this.f35174y;
    }

    public final k k() {
        return this.f35151b;
    }

    public final List l() {
        return this.f35168s;
    }

    public final n m() {
        return this.f35159j;
    }

    public final p n() {
        return this.f35150a;
    }

    public final q o() {
        return this.f35161l;
    }

    public final r.c p() {
        return this.f35154e;
    }

    public final boolean q() {
        return this.f35157h;
    }

    public final boolean r() {
        return this.f35158i;
    }

    public final ab.i s() {
        return this.D;
    }

    public final HostnameVerifier t() {
        return this.f35170u;
    }

    public final List u() {
        return this.f35152c;
    }

    public final long v() {
        return this.C;
    }

    public final List w() {
        return this.f35153d;
    }

    public a x() {
        return new a(this);
    }

    public h0 y(b0 b0Var, i0 i0Var) {
        aa.k.f(b0Var, "request");
        aa.k.f(i0Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        jb.d dVar = new jb.d(za.e.f36980h, b0Var, i0Var, new Random(), this.B, null, this.C);
        dVar.o(this);
        return dVar;
    }

    public final int z() {
        return this.B;
    }
}
