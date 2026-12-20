package va;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.common.net.HttpHeaders;
import java.io.Closeable;
import java.util.List;
import va.u;

/* loaded from: classes3.dex */
public final class d0 implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    private d f34924a;

    /* renamed from: b, reason: collision with root package name */
    private final b0 f34925b;

    /* renamed from: c, reason: collision with root package name */
    private final a0 f34926c;

    /* renamed from: d, reason: collision with root package name */
    private final String f34927d;

    /* renamed from: e, reason: collision with root package name */
    private final int f34928e;

    /* renamed from: f, reason: collision with root package name */
    private final t f34929f;

    /* renamed from: g, reason: collision with root package name */
    private final u f34930g;

    /* renamed from: h, reason: collision with root package name */
    private final e0 f34931h;

    /* renamed from: i, reason: collision with root package name */
    private final d0 f34932i;

    /* renamed from: j, reason: collision with root package name */
    private final d0 f34933j;

    /* renamed from: k, reason: collision with root package name */
    private final d0 f34934k;

    /* renamed from: l, reason: collision with root package name */
    private final long f34935l;

    /* renamed from: m, reason: collision with root package name */
    private final long f34936m;

    /* renamed from: n, reason: collision with root package name */
    private final ab.c f34937n;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private b0 f34938a;

        /* renamed from: b, reason: collision with root package name */
        private a0 f34939b;

        /* renamed from: c, reason: collision with root package name */
        private int f34940c;

        /* renamed from: d, reason: collision with root package name */
        private String f34941d;

        /* renamed from: e, reason: collision with root package name */
        private t f34942e;

        /* renamed from: f, reason: collision with root package name */
        private u.a f34943f;

        /* renamed from: g, reason: collision with root package name */
        private e0 f34944g;

        /* renamed from: h, reason: collision with root package name */
        private d0 f34945h;

        /* renamed from: i, reason: collision with root package name */
        private d0 f34946i;

        /* renamed from: j, reason: collision with root package name */
        private d0 f34947j;

        /* renamed from: k, reason: collision with root package name */
        private long f34948k;

        /* renamed from: l, reason: collision with root package name */
        private long f34949l;

        /* renamed from: m, reason: collision with root package name */
        private ab.c f34950m;

        public a() {
            this.f34940c = -1;
            this.f34943f = new u.a();
        }

        private final void e(d0 d0Var) {
            if (d0Var != null) {
                if (!(d0Var.a() == null)) {
                    throw new IllegalArgumentException("priorResponse.body != null".toString());
                }
            }
        }

        private final void f(String str, d0 d0Var) {
            if (d0Var != null) {
                if (!(d0Var.a() == null)) {
                    throw new IllegalArgumentException((str + ".body != null").toString());
                }
                if (!(d0Var.p() == null)) {
                    throw new IllegalArgumentException((str + ".networkResponse != null").toString());
                }
                if (!(d0Var.c() == null)) {
                    throw new IllegalArgumentException((str + ".cacheResponse != null").toString());
                }
                if (d0Var.u() == null) {
                    return;
                }
                throw new IllegalArgumentException((str + ".priorResponse != null").toString());
            }
        }

        public a a(String str, String str2) {
            aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
            aa.k.f(str2, "value");
            this.f34943f.a(str, str2);
            return this;
        }

        public a b(e0 e0Var) {
            this.f34944g = e0Var;
            return this;
        }

        public d0 c() {
            int i10 = this.f34940c;
            if (!(i10 >= 0)) {
                throw new IllegalStateException(("code < 0: " + this.f34940c).toString());
            }
            b0 b0Var = this.f34938a;
            if (b0Var == null) {
                throw new IllegalStateException("request == null".toString());
            }
            a0 a0Var = this.f34939b;
            if (a0Var == null) {
                throw new IllegalStateException("protocol == null".toString());
            }
            String str = this.f34941d;
            if (str != null) {
                return new d0(b0Var, a0Var, str, i10, this.f34942e, this.f34943f.d(), this.f34944g, this.f34945h, this.f34946i, this.f34947j, this.f34948k, this.f34949l, this.f34950m);
            }
            throw new IllegalStateException("message == null".toString());
        }

        public a d(d0 d0Var) {
            f("cacheResponse", d0Var);
            this.f34946i = d0Var;
            return this;
        }

        public a g(int i10) {
            this.f34940c = i10;
            return this;
        }

        public final int h() {
            return this.f34940c;
        }

        public a i(t tVar) {
            this.f34942e = tVar;
            return this;
        }

        public a j(String str, String str2) {
            aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
            aa.k.f(str2, "value");
            this.f34943f.h(str, str2);
            return this;
        }

        public a k(u uVar) {
            aa.k.f(uVar, "headers");
            this.f34943f = uVar.o();
            return this;
        }

        public final void l(ab.c cVar) {
            aa.k.f(cVar, "deferredTrailers");
            this.f34950m = cVar;
        }

        public a m(String str) {
            aa.k.f(str, "message");
            this.f34941d = str;
            return this;
        }

        public a n(d0 d0Var) {
            f("networkResponse", d0Var);
            this.f34945h = d0Var;
            return this;
        }

        public a o(d0 d0Var) {
            e(d0Var);
            this.f34947j = d0Var;
            return this;
        }

        public a p(a0 a0Var) {
            aa.k.f(a0Var, "protocol");
            this.f34939b = a0Var;
            return this;
        }

        public a q(long j10) {
            this.f34949l = j10;
            return this;
        }

        public a r(b0 b0Var) {
            aa.k.f(b0Var, "request");
            this.f34938a = b0Var;
            return this;
        }

        public a s(long j10) {
            this.f34948k = j10;
            return this;
        }

        public a(d0 d0Var) {
            aa.k.f(d0Var, "response");
            this.f34940c = -1;
            this.f34938a = d0Var.C();
            this.f34939b = d0Var.v();
            this.f34940c = d0Var.e();
            this.f34941d = d0Var.n();
            this.f34942e = d0Var.g();
            this.f34943f = d0Var.k().o();
            this.f34944g = d0Var.a();
            this.f34945h = d0Var.p();
            this.f34946i = d0Var.c();
            this.f34947j = d0Var.u();
            this.f34948k = d0Var.F();
            this.f34949l = d0Var.w();
            this.f34950m = d0Var.f();
        }
    }

    public d0(b0 b0Var, a0 a0Var, String str, int i10, t tVar, u uVar, e0 e0Var, d0 d0Var, d0 d0Var2, d0 d0Var3, long j10, long j11, ab.c cVar) {
        aa.k.f(b0Var, "request");
        aa.k.f(a0Var, "protocol");
        aa.k.f(str, "message");
        aa.k.f(uVar, "headers");
        this.f34925b = b0Var;
        this.f34926c = a0Var;
        this.f34927d = str;
        this.f34928e = i10;
        this.f34929f = tVar;
        this.f34930g = uVar;
        this.f34931h = e0Var;
        this.f34932i = d0Var;
        this.f34933j = d0Var2;
        this.f34934k = d0Var3;
        this.f34935l = j10;
        this.f34936m = j11;
        this.f34937n = cVar;
    }

    public static /* synthetic */ String j(d0 d0Var, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return d0Var.i(str, str2);
    }

    public final b0 C() {
        return this.f34925b;
    }

    public final long F() {
        return this.f34935l;
    }

    public final e0 a() {
        return this.f34931h;
    }

    public final d b() {
        d dVar = this.f34924a;
        if (dVar != null) {
            return dVar;
        }
        d b10 = d.f34902p.b(this.f34930g);
        this.f34924a = b10;
        return b10;
    }

    public final d0 c() {
        return this.f34933j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        e0 e0Var = this.f34931h;
        if (e0Var == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed".toString());
        }
        e0Var.close();
    }

    public final List d() {
        String str;
        u uVar = this.f34930g;
        int i10 = this.f34928e;
        if (i10 == 401) {
            str = HttpHeaders.WWW_AUTHENTICATE;
        } else {
            if (i10 != 407) {
                return o9.o.h();
            }
            str = HttpHeaders.PROXY_AUTHENTICATE;
        }
        return bb.e.a(uVar, str);
    }

    public final int e() {
        return this.f34928e;
    }

    public final ab.c f() {
        return this.f34937n;
    }

    public final t g() {
        return this.f34929f;
    }

    public final String h(String str) {
        return j(this, str, null, 2, null);
    }

    public final String i(String str, String str2) {
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        String l10 = this.f34930g.l(str);
        return l10 != null ? l10 : str2;
    }

    public final boolean isSuccessful() {
        int i10 = this.f34928e;
        return 200 <= i10 && 299 >= i10;
    }

    public final u k() {
        return this.f34930g;
    }

    public final String n() {
        return this.f34927d;
    }

    public final d0 p() {
        return this.f34932i;
    }

    public final a r() {
        return new a(this);
    }

    public String toString() {
        return "Response{protocol=" + this.f34926c + ", code=" + this.f34928e + ", message=" + this.f34927d + ", url=" + this.f34925b.j() + '}';
    }

    public final d0 u() {
        return this.f34934k;
    }

    public final a0 v() {
        return this.f34926c;
    }

    public final long w() {
        return this.f34936m;
    }
}
