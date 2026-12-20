package HTTPClient;

import com.google.api.client.http.HttpMethods;
import com.google.api.client.http.HttpStatusCodes;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.Hashtable;

/* loaded from: classes.dex */
class RedirectionModule implements HTTPClientModule {

    /* renamed from: e, reason: collision with root package name */
    private static Hashtable f19e = new Hashtable();

    /* renamed from: f, reason: collision with root package name */
    private static Hashtable f20f = new Hashtable();

    /* renamed from: c, reason: collision with root package name */
    private boolean f23c;

    /* renamed from: a, reason: collision with root package name */
    private int f21a = 0;

    /* renamed from: b, reason: collision with root package name */
    private z0 f22b = null;

    /* renamed from: d, reason: collision with root package name */
    private k0 f24d = null;

    RedirectionModule() {
    }

    private z0 f(String str, p0 p0Var) {
        try {
            z0 z0Var = new z0(new z0(new z0(p0Var.getConnection().J(), p0Var.getConnection().G(), p0Var.getConnection().I(), null), p0Var.c()), str);
            if (z0Var.k() != null) {
                return z0Var;
            }
            throw new ProtocolException("Malformed URL in Location header: `" + str + "' - missing host field");
        } catch (i0 e10) {
            throw new ProtocolException("Malformed URL in Location header: `" + str + "' - exception was: " + e10.getMessage());
        }
    }

    private static void g(p0 p0Var, z0 z0Var) {
        r connection = p0Var.getConnection();
        z0 z0Var2 = null;
        try {
            z0Var2 = new z0(new z0(connection.J(), connection.G(), connection.I(), null), p0Var.c());
        } catch (i0 unused) {
        }
        if (z0Var2.equals(z0Var)) {
            return;
        }
        b1.g(f19e, connection.C()).put(z0Var2, z0Var);
    }

    @Override // HTTPClient.HTTPClientModule
    public void a(m0 m0Var, p0 p0Var) {
    }

    @Override // HTTPClient.HTTPClientModule
    public void b(m0 m0Var, p0 p0Var) {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02a4  */
    @Override // HTTPClient.HTTPClientModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int c(m0 m0Var, k0 k0Var) {
        int i10;
        String str;
        r rVar;
        String u10;
        String str2;
        r rVar2;
        String str3;
        StringBuilder sb2;
        int statusCode = m0Var.getStatusCode();
        switch (statusCode) {
            case HttpStatusCodes.STATUS_CODE_MOVED_PERMANENTLY /* 301 */:
            case HttpStatusCodes.STATUS_CODE_SEE_OTHER /* 303 */:
            case HttpStatusCodes.STATUS_CODE_TEMPORARY_REDIRECT /* 307 */:
                b0.c(32, "RdirM: Handling status: " + statusCode + " " + m0Var.i());
                if (!k0Var.getMethod().equals(HttpMethods.GET) && !k0Var.getMethod().equals(HttpMethods.HEAD) && statusCode != 303) {
                    b0.c(32, "RdirM: not redirected because method is neither HEAD nor GET");
                    if (statusCode == 301 && m0Var.a(HttpHeaders.LOCATION) != null) {
                        g(k0Var, f(m0Var.a(HttpHeaders.LOCATION), k0Var));
                    }
                    m0Var.t(this.f22b);
                    return 10;
                }
                if (statusCode != 305 || statusCode == 306) {
                    b0.c(32, "RdirM: Handling status: " + statusCode + " " + m0Var.i());
                }
                if (statusCode != 305 && k0Var.getConnection().K() != null) {
                    b0.c(32, "RdirM: 305 ignored because a proxy is already in use");
                    m0Var.t(this.f22b);
                    return 10;
                }
                if (this.f21a < 15 || m0Var.a(HttpHeaders.LOCATION) == null) {
                    if (this.f21a >= 15) {
                        str = "RdirM: not redirected because of too many levels of redirection";
                        i10 = 32;
                    } else {
                        i10 = 32;
                        str = "RdirM: not redirected because no Location header was present";
                    }
                    b0.c(i10, str);
                    m0Var.t(this.f22b);
                    return 10;
                }
                this.f21a++;
                z0 f10 = f(m0Var.a(HttpHeaders.LOCATION), k0Var);
                int i11 = 0;
                this.f23c = false;
                if (statusCode == 305) {
                    rVar2 = new r(k0Var.getConnection().J(), k0Var.getConnection().G(), k0Var.getConnection().I());
                    rVar2.U(f10.k(), f10.n());
                    rVar2.T(k0Var.getConnection().C());
                    this.f23c = true;
                    str3 = k0Var.c();
                    k0Var.h(HttpMethods.GET);
                    k0Var.f(null);
                    k0Var.j(null);
                } else {
                    if (statusCode == 306) {
                        return 10;
                    }
                    if (k0Var.getConnection().P(f10)) {
                        rVar = k0Var.getConnection();
                        str2 = f10.m();
                    } else {
                        try {
                            rVar = new r(f10);
                            u10 = f10.m();
                        } catch (Exception unused) {
                            if (k0Var.getConnection().K() == null || !f10.p().equalsIgnoreCase("ftp")) {
                                return 10;
                            }
                            rVar = new r("http", k0Var.getConnection().K(), k0Var.getConnection().L());
                            rVar.U(null, 0);
                            u10 = f10.u();
                        }
                        rVar.T(k0Var.getConnection().C());
                        this.f23c = true;
                        str2 = u10;
                    }
                    if (statusCode == 303) {
                        if (!k0Var.getMethod().equals(HttpMethods.HEAD)) {
                            k0Var.h(HttpMethods.GET);
                        }
                        k0Var.f(null);
                        k0Var.j(null);
                    } else {
                        k0Var.getStream();
                        if (statusCode == 301) {
                            try {
                                g(k0Var, new z0(f10, str2));
                            } catch (i0 e10) {
                                throw new Error("HTTPClient Internal Error: unexpected exception '" + e10 + "'");
                            }
                        }
                    }
                    h0[] a10 = k0Var.a();
                    while (true) {
                        if (i11 < a10.length) {
                            if (a10[i11].a().equalsIgnoreCase(HttpHeaders.REFERER)) {
                                a10[i11] = new h0(HttpHeaders.REFERER, k0Var.getConnection() + k0Var.c());
                            } else {
                                i11++;
                            }
                        }
                    }
                    rVar2 = rVar;
                    str3 = str2;
                }
                k0Var.e(rVar2);
                k0Var.i(str3);
                try {
                    m0Var.h().close();
                } catch (IOException unused2) {
                }
                if (statusCode == 305 || statusCode == 306) {
                    sb2 = new StringBuilder();
                    sb2.append("RdirM: resending request using proxy ");
                    sb2.append(rVar2.K());
                    sb2.append(":");
                    sb2.append(rVar2.L());
                } else {
                    try {
                        this.f22b = new z0(f10, str3);
                    } catch (i0 unused3) {
                    }
                    sb2 = new StringBuilder();
                    sb2.append("RdirM: request redirected to ");
                    sb2.append(this.f22b.u());
                    sb2.append(" using method ");
                    sb2.append(k0Var.getMethod());
                }
                b0.c(32, sb2.toString());
                k0Var.getStream();
                return this.f23c ? 15 : 13;
            case HttpStatusCodes.STATUS_CODE_FOUND /* 302 */:
                if (k0Var.getMethod().equals(HttpMethods.POST) || k0Var.getMethod().equals(HttpMethods.PUT)) {
                    b0.c(32, "RdirM: Received status: " + statusCode + " " + m0Var.i() + " - treating as 303");
                    statusCode = HttpStatusCodes.STATUS_CODE_SEE_OTHER;
                }
                b0.c(32, "RdirM: Handling status: " + statusCode + " " + m0Var.i());
                if (!k0Var.getMethod().equals(HttpMethods.GET)) {
                    b0.c(32, "RdirM: not redirected because method is neither HEAD nor GET");
                    if (statusCode == 301) {
                        g(k0Var, f(m0Var.a(HttpHeaders.LOCATION), k0Var));
                        break;
                    }
                    m0Var.t(this.f22b);
                    return 10;
                }
                if (statusCode != 305) {
                }
                b0.c(32, "RdirM: Handling status: " + statusCode + " " + m0Var.i());
                if (statusCode != 305) {
                    break;
                }
                if (this.f21a < 15) {
                    break;
                }
                if (this.f21a >= 15) {
                }
                b0.c(i10, str);
                m0Var.t(this.f22b);
                return 10;
            case HttpStatusCodes.STATUS_CODE_NOT_MODIFIED /* 304 */:
            default:
                return 10;
            case 305:
            case 306:
                if (statusCode != 305) {
                }
                b0.c(32, "RdirM: Handling status: " + statusCode + " " + m0Var.i());
                if (statusCode != 305) {
                }
                if (this.f21a < 15) {
                }
                if (this.f21a >= 15) {
                }
                b0.c(i10, str);
                m0Var.t(this.f22b);
                return 10;
        }
    }

    @Override // HTTPClient.HTTPClientModule
    public int d(k0 k0Var, m0[] m0VarArr) {
        r connection = k0Var.getConnection();
        k0Var.getStream();
        try {
            z0 z0Var = (z0) b1.g(f19e, k0Var.getConnection().C()).get(new z0(new z0(connection.J(), connection.G(), connection.I(), null), k0Var.c()));
            if (z0Var == null) {
                return 0;
            }
            String m10 = z0Var.m();
            k0Var.i(m10);
            try {
                this.f22b = new z0(z0Var, m10);
            } catch (i0 unused) {
            }
            b0.c(32, "RdirM: matched request in permanent redirection list - redoing request to " + this.f22b.u());
            if (connection.P(z0Var)) {
                return 1;
            }
            try {
                r rVar = new r(z0Var);
                rVar.T(k0Var.getConnection().C());
                k0Var.e(rVar);
                return 5;
            } catch (Exception e10) {
                throw new Error("HTTPClient Internal Error: unexpected exception '" + e10 + "'");
            }
        } catch (i0 e11) {
            throw new Error("HTTPClient Internal Error: unexpected exception '" + e11 + "'");
        }
    }

    @Override // HTTPClient.HTTPClientModule
    public void e(m0 m0Var, p0 p0Var) {
        z0 z0Var;
        int statusCode = m0Var.getStatusCode();
        if ((statusCode < 301 || statusCode > 307 || statusCode == 304) && (z0Var = this.f22b) != null) {
            m0Var.t(z0Var);
        }
    }
}
