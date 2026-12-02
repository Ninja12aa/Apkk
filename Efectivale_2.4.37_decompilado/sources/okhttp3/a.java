package okhttp3;

import a6.e;
import a6.h;
import a6.i;
import a6.n;
import a6.u;
import a6.x;
import a6.y;
import g5.r;
import j$.util.DesugarCollections;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.m;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.WebSocket;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RouteDatabase;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.proxy.NullProxySelector;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.OkHostnameVerifier;
import okhttp3.internal.ws.RealWebSocket;
import s5.f;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a implements Call.Factory, WebSocket.Factory {
    public static final b H = new b(null);
    private static final List I = _UtilJvmKt.immutableListOf(x.f390i, x.f388g);
    private static final List J = _UtilJvmKt.immutableListOf(i.f286i, i.f288k);
    private final int A;
    private final int B;
    private final int C;
    private final long D;
    private final RouteDatabase E;
    private final TaskRunner F;
    private final h G;

    /* renamed from: a, reason: collision with root package name */
    private final n f14057a;

    /* renamed from: b, reason: collision with root package name */
    private final List f14058b;

    /* renamed from: c, reason: collision with root package name */
    private final List f14059c;

    /* renamed from: d, reason: collision with root package name */
    private final EventListener.Factory f14060d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f14061e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f14062f;

    /* renamed from: g, reason: collision with root package name */
    private final Authenticator f14063g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f14064h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f14065i;

    /* renamed from: j, reason: collision with root package name */
    private final CookieJar f14066j;

    /* renamed from: k, reason: collision with root package name */
    private final a6.b f14067k;

    /* renamed from: l, reason: collision with root package name */
    private final Dns f14068l;

    /* renamed from: m, reason: collision with root package name */
    private final Proxy f14069m;

    /* renamed from: n, reason: collision with root package name */
    private final ProxySelector f14070n;

    /* renamed from: o, reason: collision with root package name */
    private final Authenticator f14071o;

    /* renamed from: p, reason: collision with root package name */
    private final SocketFactory f14072p;

    /* renamed from: q, reason: collision with root package name */
    private final SSLSocketFactory f14073q;

    /* renamed from: r, reason: collision with root package name */
    private final X509TrustManager f14074r;

    /* renamed from: s, reason: collision with root package name */
    private final List f14075s;

    /* renamed from: t, reason: collision with root package name */
    private final List f14076t;

    /* renamed from: u, reason: collision with root package name */
    private final HostnameVerifier f14077u;

    /* renamed from: v, reason: collision with root package name */
    private final e f14078v;

    /* renamed from: w, reason: collision with root package name */
    private final CertificateChainCleaner f14079w;

    /* renamed from: x, reason: collision with root package name */
    private final int f14080x;

    /* renamed from: y, reason: collision with root package name */
    private final int f14081y;

    /* renamed from: z, reason: collision with root package name */
    private final int f14082z;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {
        public /* synthetic */ b(f fVar) {
            this();
        }

        public final List a() {
            return a.J;
        }

        public final List b() {
            return a.I;
        }

        private b() {
        }
    }

    public a(C0161a c0161a) {
        ProxySelector C;
        s5.h.f(c0161a, "builder");
        this.f14057a = c0161a.o();
        this.f14058b = _UtilJvmKt.toImmutableList(c0161a.v());
        this.f14059c = _UtilJvmKt.toImmutableList(c0161a.x());
        this.f14060d = c0161a.q();
        this.f14061e = c0161a.E();
        this.f14062f = c0161a.r();
        this.f14063g = c0161a.f();
        this.f14064h = c0161a.s();
        this.f14065i = c0161a.t();
        this.f14066j = c0161a.n();
        this.f14067k = c0161a.g();
        this.f14068l = c0161a.p();
        this.f14069m = c0161a.A();
        if (c0161a.A() != null) {
            C = NullProxySelector.INSTANCE;
        } else {
            C = c0161a.C();
            if (C == null && (C = ProxySelector.getDefault()) == null) {
                C = NullProxySelector.INSTANCE;
            }
        }
        this.f14070n = C;
        this.f14071o = c0161a.B();
        this.f14072p = c0161a.G();
        List m6 = c0161a.m();
        this.f14075s = m6;
        this.f14076t = c0161a.z();
        this.f14077u = c0161a.u();
        this.f14080x = c0161a.h();
        this.f14081y = c0161a.k();
        this.f14082z = c0161a.D();
        this.A = c0161a.K();
        this.B = c0161a.y();
        this.C = c0161a.J();
        this.D = c0161a.w();
        RouteDatabase F = c0161a.F();
        this.E = F == null ? new RouteDatabase() : F;
        TaskRunner I2 = c0161a.I();
        this.F = I2 == null ? TaskRunner.INSTANCE : I2;
        h l6 = c0161a.l();
        if (l6 == null) {
            l6 = new h();
            c0161a.O(l6);
        }
        this.G = l6;
        List list = m6;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((i) it.next()).f()) {
                    if (c0161a.H() != null) {
                        this.f14073q = c0161a.H();
                        CertificateChainCleaner i6 = c0161a.i();
                        s5.h.c(i6);
                        this.f14079w = i6;
                        X509TrustManager L = c0161a.L();
                        s5.h.c(L);
                        this.f14074r = L;
                        this.f14078v = c0161a.j().g(i6);
                    } else {
                        Platform.Companion companion = Platform.Companion;
                        X509TrustManager platformTrustManager = companion.get().platformTrustManager();
                        this.f14074r = platformTrustManager;
                        this.f14073q = companion.get().newSslSocketFactory(platformTrustManager);
                        CertificateChainCleaner certificateChainCleaner = CertificateChainCleaner.Companion.get(platformTrustManager);
                        this.f14079w = certificateChainCleaner;
                        this.f14078v = c0161a.j().g(certificateChainCleaner);
                    }
                    K();
                }
            }
        }
        this.f14073q = null;
        this.f14079w = null;
        this.f14074r = null;
        this.f14078v = e.f204d;
        K();
    }

    private final void K() {
        List list = this.f14058b;
        s5.h.d(list, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (!list.contains(null)) {
            List list2 = this.f14059c;
            s5.h.d(list2, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
            if (!list2.contains(null)) {
                List list3 = this.f14075s;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        if (((i) it.next()).f()) {
                            if (this.f14073q != null) {
                                if (this.f14079w != null) {
                                    if (this.f14074r != null) {
                                        return;
                                    } else {
                                        throw new IllegalStateException("x509TrustManager == null");
                                    }
                                }
                                throw new IllegalStateException("certificateChainCleaner == null");
                            }
                            throw new IllegalStateException("sslSocketFactory == null");
                        }
                    }
                }
                if (this.f14073q == null) {
                    if (this.f14079w == null) {
                        if (this.f14074r == null) {
                            if (s5.h.a(this.f14078v, e.f204d)) {
                                r rVar = r.f11914a;
                                return;
                            }
                            throw new IllegalStateException("Check failed.");
                        }
                        throw new IllegalStateException("Check failed.");
                    }
                    throw new IllegalStateException("Check failed.");
                }
                throw new IllegalStateException("Check failed.");
            }
            throw new IllegalStateException(("Null network interceptor: " + this.f14059c).toString());
        }
        throw new IllegalStateException(("Null interceptor: " + this.f14058b).toString());
    }

    public C0161a A() {
        return new C0161a(this);
    }

    public final int B() {
        return this.B;
    }

    public final List C() {
        return this.f14076t;
    }

    public final Proxy D() {
        return this.f14069m;
    }

    public final Authenticator E() {
        return this.f14071o;
    }

    public final ProxySelector F() {
        return this.f14070n;
    }

    public final int G() {
        return this.f14082z;
    }

    public final boolean H() {
        return this.f14061e;
    }

    public final SocketFactory I() {
        return this.f14072p;
    }

    public final SSLSocketFactory J() {
        SSLSocketFactory sSLSocketFactory = this.f14073q;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        throw new IllegalStateException("CLEARTEXT-only client");
    }

    public final int L() {
        return this.C;
    }

    public final int M() {
        return this.A;
    }

    public final X509TrustManager N() {
        return this.f14074r;
    }

    @Override // okhttp3.Call.Factory
    public Call a(y yVar) {
        s5.h.f(yVar, "request");
        return new RealCall(this, yVar, false);
    }

    public final a6.a e(u uVar) {
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        e eVar;
        s5.h.f(uVar, "url");
        if (uVar.i()) {
            sSLSocketFactory = J();
            hostnameVerifier = this.f14077u;
            eVar = this.f14078v;
        } else {
            sSLSocketFactory = null;
            hostnameVerifier = null;
            eVar = null;
        }
        return new a6.a(uVar.h(), uVar.m(), this.f14068l, this.f14072p, sSLSocketFactory, hostnameVerifier, eVar, this.f14071o, this.f14069m, this.f14076t, this.f14075s, this.f14070n);
    }

    public final Authenticator f() {
        return this.f14063g;
    }

    public final a6.b g() {
        return this.f14067k;
    }

    public final int h() {
        return this.f14080x;
    }

    public final CertificateChainCleaner i() {
        return this.f14079w;
    }

    public final e j() {
        return this.f14078v;
    }

    public final int k() {
        return this.f14081y;
    }

    public final h l() {
        return this.G;
    }

    public final List m() {
        return this.f14075s;
    }

    public final CookieJar n() {
        return this.f14066j;
    }

    public final n o() {
        return this.f14057a;
    }

    public final Dns p() {
        return this.f14068l;
    }

    public final EventListener.Factory q() {
        return this.f14060d;
    }

    public final boolean r() {
        return this.f14062f;
    }

    public final boolean s() {
        return this.f14064h;
    }

    public final boolean t() {
        return this.f14065i;
    }

    public final RouteDatabase u() {
        return this.E;
    }

    public final TaskRunner v() {
        return this.F;
    }

    public final HostnameVerifier w() {
        return this.f14077u;
    }

    public final List x() {
        return this.f14058b;
    }

    public final long y() {
        return this.D;
    }

    public final List z() {
        return this.f14059c;
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: okhttp3.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0161a {
        private int A;
        private int B;
        private int C;
        private int D;
        private long E;
        private RouteDatabase F;
        private TaskRunner G;

        /* renamed from: a, reason: collision with root package name */
        private n f14083a;

        /* renamed from: b, reason: collision with root package name */
        private h f14084b;

        /* renamed from: c, reason: collision with root package name */
        private final List f14085c;

        /* renamed from: d, reason: collision with root package name */
        private final List f14086d;

        /* renamed from: e, reason: collision with root package name */
        private EventListener.Factory f14087e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f14088f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f14089g;

        /* renamed from: h, reason: collision with root package name */
        private Authenticator f14090h;

        /* renamed from: i, reason: collision with root package name */
        private boolean f14091i;

        /* renamed from: j, reason: collision with root package name */
        private boolean f14092j;

        /* renamed from: k, reason: collision with root package name */
        private CookieJar f14093k;

        /* renamed from: l, reason: collision with root package name */
        private a6.b f14094l;

        /* renamed from: m, reason: collision with root package name */
        private Dns f14095m;

        /* renamed from: n, reason: collision with root package name */
        private Proxy f14096n;

        /* renamed from: o, reason: collision with root package name */
        private ProxySelector f14097o;

        /* renamed from: p, reason: collision with root package name */
        private Authenticator f14098p;

        /* renamed from: q, reason: collision with root package name */
        private SocketFactory f14099q;

        /* renamed from: r, reason: collision with root package name */
        private SSLSocketFactory f14100r;

        /* renamed from: s, reason: collision with root package name */
        private X509TrustManager f14101s;

        /* renamed from: t, reason: collision with root package name */
        private List f14102t;

        /* renamed from: u, reason: collision with root package name */
        private List f14103u;

        /* renamed from: v, reason: collision with root package name */
        private HostnameVerifier f14104v;

        /* renamed from: w, reason: collision with root package name */
        private e f14105w;

        /* renamed from: x, reason: collision with root package name */
        private CertificateChainCleaner f14106x;

        /* renamed from: y, reason: collision with root package name */
        private int f14107y;

        /* renamed from: z, reason: collision with root package name */
        private int f14108z;

        public C0161a() {
            this.f14083a = new n();
            this.f14085c = new ArrayList();
            this.f14086d = new ArrayList();
            this.f14087e = _UtilJvmKt.asFactory(EventListener.f14053b);
            this.f14088f = true;
            this.f14089g = true;
            Authenticator authenticator = Authenticator.f14043b;
            this.f14090h = authenticator;
            this.f14091i = true;
            this.f14092j = true;
            this.f14093k = CookieJar.f14047b;
            this.f14095m = Dns.f14050b;
            this.f14098p = authenticator;
            SocketFactory socketFactory = SocketFactory.getDefault();
            s5.h.e(socketFactory, "getDefault(...)");
            this.f14099q = socketFactory;
            b bVar = a.H;
            this.f14102t = bVar.a();
            this.f14103u = bVar.b();
            this.f14104v = OkHostnameVerifier.INSTANCE;
            this.f14105w = e.f204d;
            this.f14108z = 10000;
            this.A = 10000;
            this.B = 10000;
            this.D = 60000;
            this.E = RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
        }

        public final Proxy A() {
            return this.f14096n;
        }

        public final Authenticator B() {
            return this.f14098p;
        }

        public final ProxySelector C() {
            return this.f14097o;
        }

        public final int D() {
            return this.A;
        }

        public final boolean E() {
            return this.f14088f;
        }

        public final RouteDatabase F() {
            return this.F;
        }

        public final SocketFactory G() {
            return this.f14099q;
        }

        public final SSLSocketFactory H() {
            return this.f14100r;
        }

        public final TaskRunner I() {
            return this.G;
        }

        public final int J() {
            return this.D;
        }

        public final int K() {
            return this.B;
        }

        public final X509TrustManager L() {
            return this.f14101s;
        }

        public final C0161a M(List list) {
            s5.h.f(list, "protocols");
            List V = m.V(list);
            x xVar = x.f391j;
            if (!V.contains(xVar) && !V.contains(x.f388g)) {
                throw new IllegalArgumentException(("protocols must contain h2_prior_knowledge or http/1.1: " + V).toString());
            }
            if (V.contains(xVar) && V.size() > 1) {
                throw new IllegalArgumentException(("protocols containing h2_prior_knowledge cannot use other protocols: " + V).toString());
            }
            if (!V.contains(x.f387f)) {
                s5.h.d(V, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Protocol?>");
                if (!V.contains(null)) {
                    V.remove(x.f389h);
                    if (!s5.h.a(V, this.f14103u)) {
                        this.F = null;
                    }
                    List unmodifiableList = DesugarCollections.unmodifiableList(V);
                    s5.h.e(unmodifiableList, "unmodifiableList(...)");
                    this.f14103u = unmodifiableList;
                    return this;
                }
                throw new IllegalArgumentException("protocols must not contain null");
            }
            throw new IllegalArgumentException(("protocols must not contain http/1.0: " + V).toString());
        }

        public final C0161a N(long j6, TimeUnit timeUnit) {
            s5.h.f(timeUnit, "unit");
            this.A = _UtilJvmKt.checkDuration("timeout", j6, timeUnit);
            return this;
        }

        public final void O(h hVar) {
            this.f14084b = hVar;
        }

        public final C0161a P(TaskRunner taskRunner) {
            s5.h.f(taskRunner, "taskRunner");
            this.G = taskRunner;
            return this;
        }

        public final C0161a a(Interceptor interceptor) {
            s5.h.f(interceptor, "interceptor");
            this.f14085c.add(interceptor);
            return this;
        }

        public final a b() {
            return new a(this);
        }

        public final C0161a c(a6.b bVar) {
            this.f14094l = bVar;
            return this;
        }

        public final C0161a d(long j6, TimeUnit timeUnit) {
            s5.h.f(timeUnit, "unit");
            this.f14108z = _UtilJvmKt.checkDuration("timeout", j6, timeUnit);
            return this;
        }

        public final C0161a e(EventListener eventListener) {
            s5.h.f(eventListener, "eventListener");
            this.f14087e = _UtilJvmKt.asFactory(eventListener);
            return this;
        }

        public final Authenticator f() {
            return this.f14090h;
        }

        public final a6.b g() {
            return this.f14094l;
        }

        public final int h() {
            return this.f14107y;
        }

        public final CertificateChainCleaner i() {
            return this.f14106x;
        }

        public final e j() {
            return this.f14105w;
        }

        public final int k() {
            return this.f14108z;
        }

        public final h l() {
            return this.f14084b;
        }

        public final List m() {
            return this.f14102t;
        }

        public final CookieJar n() {
            return this.f14093k;
        }

        public final n o() {
            return this.f14083a;
        }

        public final Dns p() {
            return this.f14095m;
        }

        public final EventListener.Factory q() {
            return this.f14087e;
        }

        public final boolean r() {
            return this.f14089g;
        }

        public final boolean s() {
            return this.f14091i;
        }

        public final boolean t() {
            return this.f14092j;
        }

        public final HostnameVerifier u() {
            return this.f14104v;
        }

        public final List v() {
            return this.f14085c;
        }

        public final long w() {
            return this.E;
        }

        public final List x() {
            return this.f14086d;
        }

        public final int y() {
            return this.C;
        }

        public final List z() {
            return this.f14103u;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public C0161a(a aVar) {
            this();
            s5.h.f(aVar, "okHttpClient");
            this.f14083a = aVar.o();
            this.f14084b = aVar.l();
            m.w(this.f14085c, aVar.x());
            m.w(this.f14086d, aVar.z());
            this.f14087e = aVar.q();
            this.f14088f = aVar.H();
            this.f14089g = aVar.r();
            this.f14090h = aVar.f();
            this.f14091i = aVar.s();
            this.f14092j = aVar.t();
            this.f14093k = aVar.n();
            this.f14094l = aVar.g();
            this.f14095m = aVar.p();
            this.f14096n = aVar.D();
            this.f14097o = aVar.F();
            this.f14098p = aVar.E();
            this.f14099q = aVar.I();
            this.f14100r = aVar.f14073q;
            this.f14101s = aVar.N();
            this.f14102t = aVar.m();
            this.f14103u = aVar.C();
            this.f14104v = aVar.w();
            this.f14105w = aVar.j();
            this.f14106x = aVar.i();
            this.f14107y = aVar.h();
            this.f14108z = aVar.k();
            this.A = aVar.G();
            this.B = aVar.M();
            this.C = aVar.B();
            this.D = aVar.L();
            this.E = aVar.y();
            this.F = aVar.u();
            this.G = aVar.v();
        }
    }

    public a() {
        this(new C0161a());
    }
}
