package bb;

import com.google.android.gms.common.api.Api;
import com.google.api.client.http.HttpMethods;
import com.google.api.client.http.HttpStatusCodes;
import com.google.common.net.HttpHeaders;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import o9.o;
import va.b0;
import va.c0;
import va.d0;
import va.e0;
import va.f0;
import va.v;
import va.w;
import va.z;

/* loaded from: classes3.dex */
public final class j implements w {

    /* renamed from: b, reason: collision with root package name */
    public static final a f5294b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final z f5295a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public j(z zVar) {
        aa.k.f(zVar, "client");
        this.f5295a = zVar;
    }

    private final b0 b(d0 d0Var, String str) {
        String j10;
        v p10;
        c0 c0Var = null;
        if (!this.f5295a.q() || (j10 = d0.j(d0Var, HttpHeaders.LOCATION, null, 2, null)) == null || (p10 = d0Var.C().j().p(j10)) == null) {
            return null;
        }
        if (!aa.k.a(p10.q(), d0Var.C().j().q()) && !this.f5295a.r()) {
            return null;
        }
        b0.a i10 = d0Var.C().i();
        if (f.b(str)) {
            int e10 = d0Var.e();
            f fVar = f.f5280a;
            boolean z10 = fVar.d(str) || e10 == 308 || e10 == 307;
            if (fVar.c(str) && e10 != 308 && e10 != 307) {
                str = HttpMethods.GET;
            } else if (z10) {
                c0Var = d0Var.C().a();
            }
            i10.i(str, c0Var);
            if (!z10) {
                i10.l(HttpHeaders.TRANSFER_ENCODING);
                i10.l(HttpHeaders.CONTENT_LENGTH);
                i10.l(HttpHeaders.CONTENT_TYPE);
            }
        }
        if (!wa.c.g(d0Var.C().j(), p10)) {
            i10.l(HttpHeaders.AUTHORIZATION);
        }
        return i10.n(p10).b();
    }

    private final b0 c(d0 d0Var, ab.c cVar) {
        ab.f h10;
        f0 A = (cVar == null || (h10 = cVar.h()) == null) ? null : h10.A();
        int e10 = d0Var.e();
        String h11 = d0Var.C().h();
        if (e10 != 307 && e10 != 308) {
            if (e10 == 401) {
                return this.f5295a.e().a(A, d0Var);
            }
            if (e10 == 421) {
                c0 a10 = d0Var.C().a();
                if ((a10 != null && a10.e()) || cVar == null || !cVar.k()) {
                    return null;
                }
                cVar.h().y();
                return d0Var.C();
            }
            if (e10 == 503) {
                d0 u10 = d0Var.u();
                if ((u10 == null || u10.e() != 503) && g(d0Var, Api.BaseClientBuilder.API_PRIORITY_OTHER) == 0) {
                    return d0Var.C();
                }
                return null;
            }
            if (e10 == 407) {
                aa.k.c(A);
                if (A.b().type() == Proxy.Type.HTTP) {
                    return this.f5295a.C().a(A, d0Var);
                }
                throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
            }
            if (e10 == 408) {
                if (!this.f5295a.F()) {
                    return null;
                }
                c0 a11 = d0Var.C().a();
                if (a11 != null && a11.e()) {
                    return null;
                }
                d0 u11 = d0Var.u();
                if ((u11 == null || u11.e() != 408) && g(d0Var, 0) <= 0) {
                    return d0Var.C();
                }
                return null;
            }
            switch (e10) {
                case HttpStatusCodes.STATUS_CODE_MULTIPLE_CHOICES /* 300 */:
                case HttpStatusCodes.STATUS_CODE_MOVED_PERMANENTLY /* 301 */:
                case HttpStatusCodes.STATUS_CODE_FOUND /* 302 */:
                case HttpStatusCodes.STATUS_CODE_SEE_OTHER /* 303 */:
                    break;
                default:
                    return null;
            }
        }
        return b(d0Var, h11);
    }

    private final boolean d(IOException iOException, boolean z10) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z10 : (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private final boolean e(IOException iOException, ab.e eVar, b0 b0Var, boolean z10) {
        if (this.f5295a.F()) {
            return !(z10 && f(iOException, b0Var)) && d(iOException, z10) && eVar.w();
        }
        return false;
    }

    private final boolean f(IOException iOException, b0 b0Var) {
        c0 a10 = b0Var.a();
        return (a10 != null && a10.e()) || (iOException instanceof FileNotFoundException);
    }

    private final int g(d0 d0Var, int i10) {
        String j10 = d0.j(d0Var, HttpHeaders.RETRY_AFTER, null, 2, null);
        if (j10 == null) {
            return i10;
        }
        if (!new ha.f("\\d+").a(j10)) {
            return Api.BaseClientBuilder.API_PRIORITY_OTHER;
        }
        Integer valueOf = Integer.valueOf(j10);
        aa.k.e(valueOf, "Integer.valueOf(header)");
        return valueOf.intValue();
    }

    @Override // va.w
    public d0 a(w.a aVar) {
        List list;
        ab.c n10;
        b0 c10;
        aa.k.f(aVar, "chain");
        g gVar = (g) aVar;
        b0 i10 = gVar.i();
        ab.e e10 = gVar.e();
        List h10 = o.h();
        d0 d0Var = null;
        boolean z10 = true;
        int i11 = 0;
        while (true) {
            e10.h(i10, z10);
            try {
                if (e10.r()) {
                    throw new IOException("Canceled");
                }
                try {
                    d0 b10 = gVar.b(i10);
                    if (d0Var != null) {
                        b10 = b10.r().o(d0Var.r().b(null).c()).c();
                    }
                    d0Var = b10;
                    n10 = e10.n();
                    c10 = c(d0Var, n10);
                } catch (ab.j e11) {
                    if (!e(e11.c(), e10, i10, false)) {
                        throw wa.c.W(e11.b(), h10);
                    }
                    list = h10;
                    e = e11.b();
                    h10 = o9.w.L(list, e);
                    e10.i(true);
                    z10 = false;
                } catch (IOException e12) {
                    e = e12;
                    if (!e(e, e10, i10, !(e instanceof db.a))) {
                        throw wa.c.W(e, h10);
                    }
                    list = h10;
                    h10 = o9.w.L(list, e);
                    e10.i(true);
                    z10 = false;
                }
                if (c10 == null) {
                    if (n10 != null && n10.l()) {
                        e10.y();
                    }
                    e10.i(false);
                    return d0Var;
                }
                c0 a10 = c10.a();
                if (a10 != null && a10.e()) {
                    e10.i(false);
                    return d0Var;
                }
                e0 a11 = d0Var.a();
                if (a11 != null) {
                    wa.c.j(a11);
                }
                i11++;
                if (i11 > 20) {
                    throw new ProtocolException("Too many follow-up requests: " + i11);
                }
                e10.i(true);
                i10 = c10;
                z10 = true;
            } catch (Throwable th) {
                e10.i(true);
                throw th;
            }
        }
    }
}
