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

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
    private final n f14054a;

    /* renamed from: b, reason: collision with root package name */
    private final List f14055b;

    /* renamed from: c, reason: collision with root package name */
    private final List f14056c;

    /* renamed from: d, reason: collision with root package name */
    private final EventListener.Factory f14057d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f14058e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f14059f;

    /* renamed from: g, reason: collision with root package name */
    private final Authenticator f14060g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f14061h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f14062i;

    /* renamed from: j, reason: collision with root package name */
    private final CookieJar f14063j;

    /* renamed from: k, reason: collision with root package name */
    private final a6.b f14064k;

    /* renamed from: l, reason: collision with root package name */
    private final Dns f14065l;

    /* renamed from: m, reason: collision with root package name */
    private final Proxy f14066m;

    /* renamed from: n, reason: collision with root package name */
    private final ProxySelector f14067n;

    /* renamed from: o, reason: collision with root package name */
    private final Authenticator f14068o;

    /* renamed from: p, reason: collision with root package name */
    private final SocketFactory f14069p;

    /* renamed from: q, reason: collision with root package name */
    private final SSLSocketFactory f14070q;

    /* renamed from: r, reason: collision with root package name */
    private final X509TrustManager f14071r;

    /* renamed from: s, reason: collision with root package name */
    private final List f14072s;

    /* renamed from: t, reason: collision with root package name */
    private final List f14073t;

    /* renamed from: u, reason: collision with root package name */
    private final HostnameVerifier f14074u;

    /* renamed from: v, reason: collision with root package name */
    private final e f14075v;

    /* renamed from: w, reason: collision with root package name */
    private final CertificateChainCleaner f14076w;

    /* renamed from: x, reason: collision with root package name */
    private final int f14077x;

    /* renamed from: y, reason: collision with root package name */
    private final int f14078y;

    /* renamed from: z, reason: collision with root package name */
    private final int f14079z;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
        this.f14054a = c0161a.o();
        this.f14055b = _UtilJvmKt.toImmutableList(c0161a.v());
        this.f14056c = _UtilJvmKt.toImmutableList(c0161a.x());
        this.f14057d = c0161a.q();
        this.f14058e = c0161a.E();
        this.f14059f = c0161a.r();
        this.f14060g = c0161a.f();
        this.f14061h = c0161a.s();
        this.f14062i = c0161a.t();
        this.f14063j = c0161a.n();
        this.f14064k = c0161a.g();
        this.f14065l = c0161a.p();
        this.f14066m = c0161a.A();
        if (c0161a.A() != null) {
            C = NullProxySelector.INSTANCE;
        } else {
            C = c0161a.C();
            if (C == null && (C = ProxySelector.getDefault()) == null) {
                C = NullProxySelector.INSTANCE;
            }
        }
        this.f14067n = C;
        this.f14068o = c0161a.B();
        this.f14069p = c0161a.G();
        List m6 = c0161a.m();
        this.f14072s = m6;
        this.f14073t = c0161a.z();
        this.f14074u = c0161a.u();
        this.f14077x = c0161a.h();
        this.f14078y = c0161a.k();
        this.f14079z = c0161a.D();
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
                        this.f14070q = c0161a.H();
                        CertificateChainCleaner i6 = c0161a.i();
                        s5.h.c(i6);
                        this.f14076w = i6;
                        X509TrustManager L = c0161a.L();
                        s5.h.c(L);
                        this.f14071r = L;
                        this.f14075v = c0161a.j().g(i6);
                    } else {
                        Platform.Companion companion = Platform.Companion;
                        X509TrustManager platformTrustManager = companion.get().platformTrustManager();
                        this.f14071r = platformTrustManager;
                        this.f14070q = companion.get().newSslSocketFactory(platformTrustManager);
                        CertificateChainCleaner certificateChainCleaner = CertificateChainCleaner.Companion.get(platformTrustManager);
                        this.f14076w = certificateChainCleaner;
                        this.f14075v = c0161a.j().g(certificateChainCleaner);
                    }
                    K();
                }
            }
        }
        this.f14070q = null;
        this.f14076w = null;
        this.f14071r = null;
        this.f14075v = e.f204d;
        K();
    }

    private final void K() {
        List list = this.f14055b;
        s5.h.d(list, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (!list.contains(null)) {
            List list2 = this.f14056c;
            s5.h.d(list2, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
            if (!list2.contains(null)) {
                List list3 = this.f14072s;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        if (((i) it.next()).f()) {
                            if (this.f14070q != null) {
                                if (this.f14076w != null) {
                                    if (this.f14071r != null) {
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
                if (this.f14070q == null) {
                    if (this.f14076w == null) {
                        if (this.f14071r == null) {
                            if (s5.h.a(this.f14075v, e.f204d)) {
                                r rVar = r.f11911a;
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
            throw new IllegalStateException(("Null network interceptor: " + this.f14056c).toString());
        }
        throw new IllegalStateException(("Null interceptor: " + this.f14055b).toString());
    }

    public C0161a A() {
        return new C0161a(this);
    }

    public final int B() {
        return this.B;
    }

    public final List C() {
        return this.f14073t;
    }

    public final Proxy D() {
        return this.f14066m;
    }

    public final Authenticator E() {
        return this.f14068o;
    }

    public final ProxySelector F() {
        return this.f14067n;
    }

    public final int G() {
        return this.f14079z;
    }

    public final boolean H() {
        return this.f14058e;
    }

    public final SocketFactory I() {
        return this.f14069p;
    }

    public final SSLSocketFactory J() {
        SSLSocketFactory sSLSocketFactory = this.f14070q;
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
        return this.f14071r;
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
            hostnameVerifier = this.f14074u;
            eVar = this.f14075v;
        } else {
            sSLSocketFactory = null;
            hostnameVerifier = null;
            eVar = null;
        }
        return new a6.a(uVar.h(), uVar.m(), this.f14065l, this.f14069p, sSLSocketFactory, hostnameVerifier, eVar, this.f14068o, this.f14066m, this.f14073t, this.f14072s, this.f14067n);
    }

    public final Authenticator f() {
        return this.f14060g;
    }

    public final a6.b g() {
        return this.f14064k;
    }

    public final int h() {
        return this.f14077x;
    }

    public final CertificateChainCleaner i() {
        return this.f14076w;
    }

    public final e j() {
        return this.f14075v;
    }

    public final int k() {
        return this.f14078y;
    }

    public final h l() {
        return this.G;
    }

    public final List m() {
        return this.f14072s;
    }

    public final CookieJar n() {
        return this.f14063j;
    }

    public final n o() {
        return this.f14054a;
    }

    public final Dns p() {
        return this.f14065l;
    }

    public final EventListener.Factory q() {
        return this.f14057d;
    }

    public final boolean r() {
        return this.f14059f;
    }

    public final boolean s() {
        return this.f14061h;
    }

    public final boolean t() {
        return this.f14062i;
    }

    public final RouteDatabase u() {
        return this.E;
    }

    public final TaskRunner v() {
        return this.F;
    }

    public final HostnameVerifier w() {
        return this.f14074u;
    }

    public final List x() {
        return this.f14055b;
    }

    public final long y() {
        return this.D;
    }

    public final List z() {
        return this.f14056c;
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
        private n f14080a;

        /* renamed from: b, reason: collision with root package name */
        private h f14081b;

        /* renamed from: c, reason: collision with root package name */
        private final List f14082c;

        /* renamed from: d, reason: collision with root package name */
        private final List f14083d;

        /* renamed from: e, reason: collision with root package name */
        private EventListener.Factory f14084e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f14085f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f14086g;

        /* renamed from: h, reason: collision with root package name */
        private Authenticator f14087h;

        /* renamed from: i, reason: collision with root package name */
        private boolean f14088i;

        /* renamed from: j, reason: collision with root package name */
        private boolean f14089j;

        /* renamed from: k, reason: collision with root package name */
        private CookieJar f14090k;

        /* renamed from: l, reason: collision with root package name */
        private a6.b f14091l;

        /* renamed from: m, reason: collision with root package name */
        private Dns f14092m;

        /* renamed from: n, reason: collision with root package name */
        private Proxy f14093n;

        /* renamed from: o, reason: collision with root package name */
        private ProxySelector f14094o;

        /* renamed from: p, reason: collision with root package name */
        private Authenticator f14095p;

        /* renamed from: q, reason: collision with root package name */
        private SocketFactory f14096q;

        /* renamed from: r, reason: collision with root package name */
        private SSLSocketFactory f14097r;

        /* renamed from: s, reason: collision with root package name */
        private X509TrustManager f14098s;

        /* renamed from: t, reason: collision with root package name */
        private List f14099t;

        /* renamed from: u, reason: collision with root package name */
        private List f14100u;

        /* renamed from: v, reason: collision with root package name */
        private HostnameVerifier f14101v;

        /* renamed from: w, reason: collision with root package name */
        private e f14102w;

        /* renamed from: x, reason: collision with root package name */
        private CertificateChainCleaner f14103x;

        /* renamed from: y, reason: collision with root package name */
        private int f14104y;

        /* renamed from: z, reason: collision with root package name */
        private int f14105z;

        public C0161a() {
            this.f14080a = new n();
            this.f14082c = new ArrayList();
            this.f14083d = new ArrayList();
            this.f14084e = _UtilJvmKt.asFactory(EventListener.f14050b);
            this.f14085f = true;
            this.f14086g = true;
            Authenticator authenticator = Authenticator.f14040b;
            this.f14087h = authenticator;
            this.f14088i = true;
            this.f14089j = true;
            this.f14090k = CookieJar.f14044b;
            this.f14092m = Dns.f14047b;
            this.f14095p = authenticator;
            SocketFactory socketFactory = SocketFactory.getDefault();
            s5.h.e(socketFactory, "getDefault(...)");
            this.f14096q = socketFactory;
            b bVar = a.H;
            this.f14099t = bVar.a();
            this.f14100u = bVar.b();
            this.f14101v = OkHostnameVerifier.INSTANCE;
            this.f14102w = e.f204d;
            this.f14105z = 10000;
            this.A = 10000;
            this.B = 10000;
            this.D = 60000;
            this.E = RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
        }

        public final Proxy A() {
            return this.f14093n;
        }

        public final Authenticator B() {
            return this.f14095p;
        }

        public final ProxySelector C() {
            return this.f14094o;
        }

        public final int D() {
            return this.A;
        }

        public final boolean E() {
            return this.f14085f;
        }

        public final RouteDatabase F() {
            return this.F;
        }

        public final SocketFactory G() {
            return this.f14096q;
        }

        public final SSLSocketFactory H() {
            return this.f14097r;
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
            return this.f14098s;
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
                    if (!s5.h.a(V, this.f14100u)) {
                        this.F = null;
                    }
                    List unmodifiableList = DesugarCollections.unmodifiableList(V);
                    s5.h.e(unmodifiableList, "unmodifiableList(...)");
                    this.f14100u = unmodifiableList;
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
            this.f14081b = hVar;
        }

        public final C0161a P(TaskRunner taskRunner) {
            s5.h.f(taskRunner, "taskRunner");
            this.G = taskRunner;
            return this;
        }

        public final C0161a a(Interceptor interceptor) {
            s5.h.f(interceptor, "interceptor");
            this.f14082c.add(interceptor);
            return this;
        }

        public final a b() {
            return new a(this);
        }

        public final C0161a c(a6.b bVar) {
            this.f14091l = bVar;
            return this;
        }

        public final C0161a d(long j6, TimeUnit timeUnit) {
            s5.h.f(timeUnit, "unit");
            this.f14105z = _UtilJvmKt.checkDuration("timeout", j6, timeUnit);
            return this;
        }

        public final C0161a e(EventListener eventListener) {
            s5.h.f(eventListener, "eventListener");
            this.f14084e = _UtilJvmKt.asFactory(eventListener);
            return this;
        }

        public final Authenticator f() {
            return this.f14087h;
        }

        public final a6.b g() {
            return this.f14091l;
        }

        public final int h() {
            return this.f14104y;
        }

        public final CertificateChainCleaner i() {
            return this.f14103x;
        }

        public final e j() {
            return this.f14102w;
        }

        public final int k() {
            return this.f14105z;
        }

        public final h l() {
            return this.f14081b;
        }

        public final List m() {
            return this.f14099t;
        }

        public final CookieJar n() {
            return this.f14090k;
        }

        public final n o() {
            return this.f14080a;
        }

        public final Dns p() {
            return this.f14092m;
        }

        public final EventListener.Factory q() {
            return this.f14084e;
        }

        public final boolean r() {
            return this.f14086g;
        }

        public final boolean s() {
            return this.f14088i;
        }

        public final boolean t() {
            return this.f14089j;
        }

        public final HostnameVerifier u() {
            return this.f14101v;
        }

        public final List v() {
            return this.f14082c;
        }

        public final long w() {
            return this.E;
        }

        public final List x() {
            return this.f14083d;
        }

        public final int y() {
            return this.C;
        }

        public final List z() {
            return this.f14100u;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public C0161a(a aVar) {
            this();
            s5.h.f(aVar, "okHttpClient");
            this.f14080a = aVar.o();
            this.f14081b = aVar.l();
            m.w(this.f14082c, aVar.x());
            m.w(this.f14083d, aVar.z());
            this.f14084e = aVar.q();
            this.f14085f = aVar.H();
            this.f14086g = aVar.r();
            this.f14087h = aVar.f();
            this.f14088i = aVar.s();
            this.f14089j = aVar.t();
            this.f14090k = aVar.n();
            this.f14091l = aVar.g();
            this.f14092m = aVar.p();
            this.f14093n = aVar.D();
            this.f14094o = aVar.F();
            this.f14095p = aVar.E();
            this.f14096q = aVar.I();
            this.f14097r = aVar.f14070q;
            this.f14098s = aVar.N();
            this.f14099t = aVar.m();
            this.f14100u = aVar.C();
            this.f14101v = aVar.w();
            this.f14102w = aVar.j();
            this.f14103x = aVar.i();
            this.f14104y = aVar.h();
            this.f14105z = aVar.k();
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
