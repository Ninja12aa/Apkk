package ya;

import aa.g;
import aa.k;
import com.google.api.client.http.HttpStatusCodes;
import com.google.common.net.HttpHeaders;
import ha.q;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import va.b0;
import va.d0;
import va.u;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: c, reason: collision with root package name */
    public static final a f36570c = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final b0 f36571a;

    /* renamed from: b, reason: collision with root package name */
    private final d0 f36572b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final boolean a(d0 d0Var, b0 b0Var) {
            k.f(d0Var, "response");
            k.f(b0Var, "request");
            int e10 = d0Var.e();
            if (e10 != 200 && e10 != 410 && e10 != 414 && e10 != 501 && e10 != 203 && e10 != 204) {
                if (e10 != 307) {
                    if (e10 != 308 && e10 != 404 && e10 != 405) {
                        switch (e10) {
                            case HttpStatusCodes.STATUS_CODE_MULTIPLE_CHOICES /* 300 */:
                            case HttpStatusCodes.STATUS_CODE_MOVED_PERMANENTLY /* 301 */:
                                break;
                            case HttpStatusCodes.STATUS_CODE_FOUND /* 302 */:
                                break;
                            default:
                                return false;
                        }
                    }
                }
                if (d0.j(d0Var, HttpHeaders.EXPIRES, null, 2, null) == null && d0Var.b().c() == -1 && !d0Var.b().b() && !d0Var.b().a()) {
                    return false;
                }
            }
            return (d0Var.b().h() || b0Var.b().h()) ? false : true;
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private Date f36573a;

        /* renamed from: b, reason: collision with root package name */
        private String f36574b;

        /* renamed from: c, reason: collision with root package name */
        private Date f36575c;

        /* renamed from: d, reason: collision with root package name */
        private String f36576d;

        /* renamed from: e, reason: collision with root package name */
        private Date f36577e;

        /* renamed from: f, reason: collision with root package name */
        private long f36578f;

        /* renamed from: g, reason: collision with root package name */
        private long f36579g;

        /* renamed from: h, reason: collision with root package name */
        private String f36580h;

        /* renamed from: i, reason: collision with root package name */
        private int f36581i;

        /* renamed from: j, reason: collision with root package name */
        private final long f36582j;

        /* renamed from: k, reason: collision with root package name */
        private final b0 f36583k;

        /* renamed from: l, reason: collision with root package name */
        private final d0 f36584l;

        public b(long j10, b0 b0Var, d0 d0Var) {
            k.f(b0Var, "request");
            this.f36582j = j10;
            this.f36583k = b0Var;
            this.f36584l = d0Var;
            this.f36581i = -1;
            if (d0Var != null) {
                this.f36578f = d0Var.F();
                this.f36579g = d0Var.w();
                u k10 = d0Var.k();
                int size = k10.size();
                for (int i10 = 0; i10 < size; i10++) {
                    String m10 = k10.m(i10);
                    String q10 = k10.q(i10);
                    if (q.n(m10, HttpHeaders.DATE, true)) {
                        this.f36573a = bb.c.a(q10);
                        this.f36574b = q10;
                    } else if (q.n(m10, HttpHeaders.EXPIRES, true)) {
                        this.f36577e = bb.c.a(q10);
                    } else if (q.n(m10, HttpHeaders.LAST_MODIFIED, true)) {
                        this.f36575c = bb.c.a(q10);
                        this.f36576d = q10;
                    } else if (q.n(m10, HttpHeaders.ETAG, true)) {
                        this.f36580h = q10;
                    } else if (q.n(m10, HttpHeaders.AGE, true)) {
                        this.f36581i = wa.c.T(q10, -1);
                    }
                }
            }
        }

        private final long a() {
            Date date = this.f36573a;
            long max = date != null ? Math.max(0L, this.f36579g - date.getTime()) : 0L;
            int i10 = this.f36581i;
            if (i10 != -1) {
                max = Math.max(max, TimeUnit.SECONDS.toMillis(i10));
            }
            long j10 = this.f36579g;
            return max + (j10 - this.f36578f) + (this.f36582j - j10);
        }

        private final c c() {
            String str;
            if (this.f36584l == null) {
                return new c(this.f36583k, null);
            }
            if ((!this.f36583k.g() || this.f36584l.g() != null) && c.f36570c.a(this.f36584l, this.f36583k)) {
                va.d b10 = this.f36583k.b();
                if (b10.g() || e(this.f36583k)) {
                    return new c(this.f36583k, null);
                }
                va.d b11 = this.f36584l.b();
                long a10 = a();
                long d10 = d();
                if (b10.c() != -1) {
                    d10 = Math.min(d10, TimeUnit.SECONDS.toMillis(b10.c()));
                }
                long j10 = 0;
                long millis = b10.e() != -1 ? TimeUnit.SECONDS.toMillis(b10.e()) : 0L;
                if (!b11.f() && b10.d() != -1) {
                    j10 = TimeUnit.SECONDS.toMillis(b10.d());
                }
                if (!b11.g()) {
                    long j11 = millis + a10;
                    if (j11 < j10 + d10) {
                        d0.a r10 = this.f36584l.r();
                        if (j11 >= d10) {
                            r10.a(HttpHeaders.WARNING, "110 HttpURLConnection \"Response is stale\"");
                        }
                        if (a10 > 86400000 && f()) {
                            r10.a(HttpHeaders.WARNING, "113 HttpURLConnection \"Heuristic expiration\"");
                        }
                        return new c(null, r10.c());
                    }
                }
                String str2 = this.f36580h;
                if (str2 != null) {
                    str = HttpHeaders.IF_NONE_MATCH;
                } else {
                    if (this.f36575c != null) {
                        str2 = this.f36576d;
                    } else {
                        if (this.f36573a == null) {
                            return new c(this.f36583k, null);
                        }
                        str2 = this.f36574b;
                    }
                    str = HttpHeaders.IF_MODIFIED_SINCE;
                }
                u.a o10 = this.f36583k.f().o();
                k.c(str2);
                o10.c(str, str2);
                return new c(this.f36583k.i().h(o10.d()).b(), this.f36584l);
            }
            return new c(this.f36583k, null);
        }

        private final long d() {
            d0 d0Var = this.f36584l;
            k.c(d0Var);
            if (d0Var.b().c() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.c());
            }
            Date date = this.f36577e;
            if (date != null) {
                Date date2 = this.f36573a;
                long time = date.getTime() - (date2 != null ? date2.getTime() : this.f36579g);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f36575c == null || this.f36584l.C().j().n() != null) {
                return 0L;
            }
            Date date3 = this.f36573a;
            long time2 = date3 != null ? date3.getTime() : this.f36578f;
            Date date4 = this.f36575c;
            k.c(date4);
            long time3 = time2 - date4.getTime();
            if (time3 > 0) {
                return time3 / 10;
            }
            return 0L;
        }

        private final boolean e(b0 b0Var) {
            return (b0Var.d(HttpHeaders.IF_MODIFIED_SINCE) == null && b0Var.d(HttpHeaders.IF_NONE_MATCH) == null) ? false : true;
        }

        private final boolean f() {
            d0 d0Var = this.f36584l;
            k.c(d0Var);
            return d0Var.b().c() == -1 && this.f36577e == null;
        }

        public final c b() {
            c c10 = c();
            return (c10.b() == null || !this.f36583k.b().i()) ? c10 : new c(null, null);
        }
    }

    public c(b0 b0Var, d0 d0Var) {
        this.f36571a = b0Var;
        this.f36572b = d0Var;
    }

    public final d0 a() {
        return this.f36572b;
    }

    public final b0 b() {
        return this.f36571a;
    }
}
