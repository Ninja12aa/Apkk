package a6;

import a6.t;
import com.onesignal.OneSignalDbContract;
import java.io.Closeable;
import java.util.List;
import okhttp3.TrailersSource;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.http.HttpHeaders;
import okio.Socket;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a0 implements Closeable {

    /* renamed from: b, reason: collision with root package name */
    private final y f92b;

    /* renamed from: e, reason: collision with root package name */
    private final x f93e;

    /* renamed from: f, reason: collision with root package name */
    private final String f94f;

    /* renamed from: g, reason: collision with root package name */
    private final int f95g;

    /* renamed from: h, reason: collision with root package name */
    private final s f96h;

    /* renamed from: i, reason: collision with root package name */
    private final t f97i;

    /* renamed from: j, reason: collision with root package name */
    private final b0 f98j;

    /* renamed from: k, reason: collision with root package name */
    private final Socket f99k;

    /* renamed from: l, reason: collision with root package name */
    private final a0 f100l;

    /* renamed from: m, reason: collision with root package name */
    private final a0 f101m;

    /* renamed from: n, reason: collision with root package name */
    private final a0 f102n;

    /* renamed from: o, reason: collision with root package name */
    private final long f103o;

    /* renamed from: p, reason: collision with root package name */
    private final long f104p;

    /* renamed from: q, reason: collision with root package name */
    private final Exchange f105q;

    /* renamed from: r, reason: collision with root package name */
    private TrailersSource f106r;

    /* renamed from: s, reason: collision with root package name */
    private c f107s;

    /* renamed from: t, reason: collision with root package name */
    private final boolean f108t;

    /* renamed from: u, reason: collision with root package name */
    private final boolean f109u;

    public a0(y yVar, x xVar, String str, int i6, s sVar, t tVar, b0 b0Var, Socket socket, a0 a0Var, a0 a0Var2, a0 a0Var3, long j6, long j7, Exchange exchange, TrailersSource trailersSource) {
        boolean z6;
        s5.h.f(yVar, "request");
        s5.h.f(xVar, "protocol");
        s5.h.f(str, OneSignalDbContract.NotificationTable.COLUMN_NAME_MESSAGE);
        s5.h.f(tVar, "headers");
        s5.h.f(b0Var, "body");
        s5.h.f(trailersSource, "trailersSource");
        this.f92b = yVar;
        this.f93e = xVar;
        this.f94f = str;
        this.f95g = i6;
        this.f96h = sVar;
        this.f97i = tVar;
        this.f98j = b0Var;
        this.f99k = socket;
        this.f100l = a0Var;
        this.f101m = a0Var2;
        this.f102n = a0Var3;
        this.f103o = j6;
        this.f104p = j7;
        this.f105q = exchange;
        this.f106r = trailersSource;
        boolean z7 = true;
        if (200 <= i6 && i6 < 300) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.f108t = z6;
        if (i6 != 307 && i6 != 308) {
            switch (i6) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    z7 = false;
                    break;
            }
        }
        this.f109u = z7;
    }

    public static /* synthetic */ String W(a0 a0Var, String str, String str2, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            str2 = null;
        }
        return a0Var.T(str, str2);
    }

    public final int B() {
        return this.f95g;
    }

    public final Exchange R() {
        return this.f105q;
    }

    public final s S() {
        return this.f96h;
    }

    public final String T(String str, String str2) {
        s5.h.f(str, "name");
        String a7 = this.f97i.a(str);
        if (a7 == null) {
            return str2;
        }
        return a7;
    }

    public final t b0() {
        return this.f97i;
    }

    public final b0 c() {
        return this.f98j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f98j.close();
    }

    public final boolean d0() {
        return this.f108t;
    }

    public final String f0() {
        return this.f94f;
    }

    public final c j() {
        c cVar = this.f107s;
        if (cVar == null) {
            c a7 = c.f164n.a(this.f97i);
            this.f107s = a7;
            return a7;
        }
        return cVar;
    }

    public final a0 m() {
        return this.f101m;
    }

    public final a0 m0() {
        return this.f100l;
    }

    public final a t0() {
        return new a(this);
    }

    public String toString() {
        return "Response{protocol=" + this.f93e + ", code=" + this.f95g + ", message=" + this.f94f + ", url=" + this.f92b.m() + '}';
    }

    public final a0 u0() {
        return this.f102n;
    }

    public final x v0() {
        return this.f93e;
    }

    public final long w0() {
        return this.f104p;
    }

    public final y x0() {
        return this.f92b;
    }

    public final List y() {
        String str;
        t tVar = this.f97i;
        int i6 = this.f95g;
        if (i6 != 401) {
            if (i6 != 407) {
                return kotlin.collections.m.j();
            }
            str = "Proxy-Authenticate";
        } else {
            str = "WWW-Authenticate";
        }
        return HttpHeaders.parseChallenges(tVar, str);
    }

    public final long y0() {
        return this.f103o;
    }

    public final Socket z0() {
        return this.f99k;
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private y f110a;

        /* renamed from: b, reason: collision with root package name */
        private x f111b;

        /* renamed from: c, reason: collision with root package name */
        private int f112c;

        /* renamed from: d, reason: collision with root package name */
        private String f113d;

        /* renamed from: e, reason: collision with root package name */
        private s f114e;

        /* renamed from: f, reason: collision with root package name */
        private t.a f115f;

        /* renamed from: g, reason: collision with root package name */
        private b0 f116g;

        /* renamed from: h, reason: collision with root package name */
        private Socket f117h;

        /* renamed from: i, reason: collision with root package name */
        private a0 f118i;

        /* renamed from: j, reason: collision with root package name */
        private a0 f119j;

        /* renamed from: k, reason: collision with root package name */
        private a0 f120k;

        /* renamed from: l, reason: collision with root package name */
        private long f121l;

        /* renamed from: m, reason: collision with root package name */
        private long f122m;

        /* renamed from: n, reason: collision with root package name */
        private Exchange f123n;

        /* renamed from: o, reason: collision with root package name */
        private TrailersSource f124o;

        public a() {
            this.f112c = -1;
            this.f116g = b0.EMPTY;
            this.f124o = TrailersSource.f14055b;
            this.f115f = new t.a();
        }

        private final void e(String str, a0 a0Var) {
            if (a0Var != null) {
                if (a0Var.m0() == null) {
                    if (a0Var.m() == null) {
                        if (a0Var.u0() == null) {
                            return;
                        }
                        throw new IllegalArgumentException((str + ".priorResponse != null").toString());
                    }
                    throw new IllegalArgumentException((str + ".cacheResponse != null").toString());
                }
                throw new IllegalArgumentException((str + ".networkResponse != null").toString());
            }
        }

        public a a(String str, String str2) {
            s5.h.f(str, "name");
            s5.h.f(str2, "value");
            this.f115f.a(str, str2);
            return this;
        }

        public a b(b0 b0Var) {
            s5.h.f(b0Var, "body");
            this.f116g = b0Var;
            return this;
        }

        public a0 c() {
            int i6 = this.f112c;
            if (i6 >= 0) {
                y yVar = this.f110a;
                if (yVar != null) {
                    x xVar = this.f111b;
                    if (xVar != null) {
                        String str = this.f113d;
                        if (str != null) {
                            return new a0(yVar, xVar, str, i6, this.f114e, this.f115f.e(), this.f116g, this.f117h, this.f118i, this.f119j, this.f120k, this.f121l, this.f122m, this.f123n, this.f124o);
                        }
                        throw new IllegalStateException("message == null");
                    }
                    throw new IllegalStateException("protocol == null");
                }
                throw new IllegalStateException("request == null");
            }
            throw new IllegalStateException(("code < 0: " + this.f112c).toString());
        }

        public a d(a0 a0Var) {
            e("cacheResponse", a0Var);
            this.f119j = a0Var;
            return this;
        }

        public a f(int i6) {
            this.f112c = i6;
            return this;
        }

        public final int g() {
            return this.f112c;
        }

        public a h(s sVar) {
            this.f114e = sVar;
            return this;
        }

        public a i(String str, String str2) {
            s5.h.f(str, "name");
            s5.h.f(str2, "value");
            this.f115f.i(str, str2);
            return this;
        }

        public a j(t tVar) {
            s5.h.f(tVar, "headers");
            this.f115f = tVar.d();
            return this;
        }

        public final void k(Exchange exchange) {
            s5.h.f(exchange, "exchange");
            this.f123n = exchange;
        }

        public a l(String str) {
            s5.h.f(str, OneSignalDbContract.NotificationTable.COLUMN_NAME_MESSAGE);
            this.f113d = str;
            return this;
        }

        public a m(a0 a0Var) {
            e("networkResponse", a0Var);
            this.f118i = a0Var;
            return this;
        }

        public a n(a0 a0Var) {
            this.f120k = a0Var;
            return this;
        }

        public a o(x xVar) {
            s5.h.f(xVar, "protocol");
            this.f111b = xVar;
            return this;
        }

        public a p(long j6) {
            this.f122m = j6;
            return this;
        }

        public a q(y yVar) {
            s5.h.f(yVar, "request");
            this.f110a = yVar;
            return this;
        }

        public a r(long j6) {
            this.f121l = j6;
            return this;
        }

        public a s(Socket socket) {
            s5.h.f(socket, "socket");
            this.f117h = socket;
            return this;
        }

        public a t(TrailersSource trailersSource) {
            s5.h.f(trailersSource, "trailersSource");
            this.f124o = trailersSource;
            return this;
        }

        public a(a0 a0Var) {
            s5.h.f(a0Var, "response");
            this.f112c = -1;
            this.f116g = b0.EMPTY;
            this.f124o = TrailersSource.f14055b;
            this.f110a = a0Var.x0();
            this.f111b = a0Var.v0();
            this.f112c = a0Var.B();
            this.f113d = a0Var.f0();
            this.f114e = a0Var.S();
            this.f115f = a0Var.b0().d();
            this.f116g = a0Var.c();
            this.f117h = a0Var.z0();
            this.f118i = a0Var.m0();
            this.f119j = a0Var.m();
            this.f120k = a0Var.u0();
            this.f121l = a0Var.y0();
            this.f122m = a0Var.w0();
            this.f123n = a0Var.R();
            this.f124o = a0Var.f106r;
        }
    }
}
