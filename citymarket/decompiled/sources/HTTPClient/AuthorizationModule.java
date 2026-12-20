package HTTPClient;

import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.Hashtable;
import java.util.Vector;

/* loaded from: classes.dex */
class AuthorizationModule implements HTTPClientModule {

    /* renamed from: m, reason: collision with root package name */
    private static Hashtable f0m = new Hashtable();

    /* renamed from: n, reason: collision with root package name */
    private static Hashtable f1n = new Hashtable();

    /* renamed from: j, reason: collision with root package name */
    private boolean f11j = false;

    /* renamed from: a, reason: collision with root package name */
    private int f2a = 0;

    /* renamed from: b, reason: collision with root package name */
    private int f3b = 0;

    /* renamed from: c, reason: collision with root package name */
    private int f4c = 0;

    /* renamed from: d, reason: collision with root package name */
    private int f5d = 0;

    /* renamed from: e, reason: collision with root package name */
    private c f6e = null;

    /* renamed from: f, reason: collision with root package name */
    private c f7f = null;

    /* renamed from: g, reason: collision with root package name */
    private boolean f8g = false;

    /* renamed from: h, reason: collision with root package name */
    private boolean f9h = false;

    /* renamed from: i, reason: collision with root package name */
    private int f10i = 0;

    /* renamed from: k, reason: collision with root package name */
    private k0 f12k = null;

    /* renamed from: l, reason: collision with root package name */
    private m0 f13l = null;

    AuthorizationModule() {
    }

    private void f(k0 k0Var) {
        h0[] a10 = k0Var.a();
        int i10 = 0;
        while (i10 < a10.length && !a10[i10].a().equalsIgnoreCase(HttpHeaders.CONNECTION)) {
            i10++;
        }
        if (i10 >= a10.length) {
            h0[] u10 = b1.u(a10, a10.length + 1);
            u10[i10] = new h0(HttpHeaders.CONNECTION, "close");
            k0Var.g(u10);
        } else {
            try {
                Vector l10 = b1.l(a10[i10].b());
                l10.addElement(new u("close"));
                a10[i10] = new h0(HttpHeaders.CONNECTION, b1.a(l10));
            } catch (i0 e10) {
                throw new ProtocolException(e10.toString());
            }
        }
    }

    private void g(k0 k0Var, m0 m0Var) {
        int[] iArr = {this.f2a, this.f4c};
        c i10 = i(m0Var.a(HttpHeaders.WWW_AUTHENTICATE), k0Var, m0Var, HttpHeaders.AUTHORIZATION, false, iArr, this.f6e);
        this.f6e = i10;
        if (i10 != null) {
            this.f8g = true;
            this.f2a = iArr[0];
            this.f4c = iArr[1];
        } else {
            this.f2a = 0;
            this.f4c = 0;
        }
        iArr[0] = this.f3b;
        iArr[1] = this.f5d;
        c i11 = i(m0Var.a(HttpHeaders.PROXY_AUTHENTICATE), k0Var, m0Var, HttpHeaders.PROXY_AUTHORIZATION, true, iArr, this.f7f);
        this.f7f = i11;
        if (i11 != null) {
            this.f9h = true;
            this.f3b = iArr[0];
            this.f5d = iArr[1];
        } else {
            this.f3b = 0;
            this.f5d = 0;
        }
        if (i11 != null) {
            r connection = k0Var.getConnection();
            b1.g(f0m, connection.C()).put(connection.K() + ":" + connection.L(), this.f7f);
        }
        if (this.f6e == null && this.f7f == null && m0Var.a(HttpHeaders.WWW_AUTHENTICATE) == null && m0Var.a(HttpHeaders.PROXY_AUTHENTICATE) == null) {
            if (m0Var.getStatusCode() != 401) {
                throw new ProtocolException("Missing Proxy-Authenticate header");
            }
            if (l6.v.f30575w && m0Var.getStatusCode() == 401) {
                throw new ProtocolException("Missing WWW-Authenticate header");
            }
        }
    }

    private boolean h(k0 k0Var) {
        h0[] a10 = k0Var.a();
        int i10 = 0;
        while (i10 < a10.length && !a10[i10].a().equalsIgnoreCase(HttpHeaders.CONNECTION)) {
            i10++;
        }
        if (i10 >= a10.length) {
            return false;
        }
        try {
            Vector l10 = b1.l(a10[i10].b());
            u uVar = new u("close");
            if (!l10.removeElement(uVar)) {
                return false;
            }
            while (l10.removeElement(uVar)) {
            }
            if (l10.size() > 0) {
                a10[i10] = new h0(HttpHeaders.CONNECTION, b1.a(l10));
            } else {
                int length = a10.length - 1;
                h0[] h0VarArr = new h0[length];
                System.arraycopy(a10, 0, h0VarArr, 0, i10);
                System.arraycopy(a10, i10 + 1, h0VarArr, i10, length - i10);
                k0Var.g(h0VarArr);
            }
            return true;
        } catch (i0 e10) {
            throw new ProtocolException(e10.toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0122, code lost:
    
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0124, code lost:
    
        if (r7 >= r2.length) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0129, code lost:
    
        if (r22[1] < r2.length) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x012b, code lost:
    
        r22[1] = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x012d, code lost:
    
        r11 = HTTPClient.c.z(r2[r22[1]], r18, r19, r21);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x013b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x014d, code lost:
    
        r22[1] = r22[1] + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0152, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x013e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0142, code lost:
    
        if (r7 != (r2.length - 1)) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0144, code lost:
    
        r22[1] = r22[1] + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0149, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x014c, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private c i(String str, k0 k0Var, q0 q0Var, String str2, boolean z10, int[] iArr, c cVar) {
        int i10;
        try {
            if (b0.a(256)) {
                b0.c(256, "ExtInfo: AuthStr: " + str);
                b0.c(256, "ExtInfo: Header: " + str2);
                b0.c(256, "ExtInfo: ProxyAuth: " + z10);
            }
            if (str == null) {
                return null;
            }
            c[] x10 = c.x(str, k0Var, q0Var);
            int i11 = 0;
            if (b0.a(8)) {
                b0.c(8, "AuthM: parsed " + x10.length + " challenges:");
                for (c cVar2 : x10) {
                    b0.c(8, "AuthM: Challenge " + cVar2);
                }
            }
            if (x10.length == 0) {
                return null;
            }
            if (cVar != null && cVar.w().equalsIgnoreCase("Basic")) {
                for (int i12 = 0; i12 < x10.length; i12++) {
                    if (cVar.v().equals(x10[i12].v()) && cVar.w().equalsIgnoreCase(x10[i12].w())) {
                        c.A(cVar, k0Var.getConnection().C());
                    }
                }
            }
            b m10 = c.m();
            c cVar3 = null;
            while (true) {
                if (cVar3 != null || (i10 = iArr[0]) == -1 || i10 >= x10.length) {
                    break;
                }
                c n10 = c.n(x10[i10], k0Var, q0Var, false, z10);
                if (m10 != null && n10 != null) {
                    n10 = m10.c(n10, k0Var, x10[iArr[0]], q0Var);
                }
                cVar3 = n10;
                int i13 = iArr[0] + 1;
                iArr[0] = i13;
                if (i13 == x10.length) {
                    iArr[0] = -1;
                }
            }
            if (b0.a(256)) {
                b0.c(256, cVar3 == null ? "ExtInfo: No credentials" : "ExtInfo: Credentials: Scheme=" + cVar3.w() + " - Realm=" + cVar3.v() + " Host:" + cVar3.s() + " - Port: " + cVar3.u());
            }
            if (cVar3 == null) {
                return null;
            }
            h0[] a10 = k0Var.a();
            while (i11 < a10.length && !a10[i11].a().equalsIgnoreCase(str2)) {
                i11++;
            }
            if (i11 == a10.length) {
                a10 = b1.u(a10, i11 + 1);
                k0Var.g(a10);
            }
            a10[i11] = new h0(str2, cVar3.toString());
            if (cVar3.w().equalsIgnoreCase("NTLM") && cVar3.q().startsWith("TlRMTVNTUAAB") && h(k0Var)) {
                this.f11j = true;
            }
            return cVar3;
        } catch (a e10) {
            if (!b0.a(256)) {
                throw e10;
            }
            b0.e(256, "ExtInfo: Rethrowing exception ", e10);
            throw e10;
        } catch (ProtocolException e11) {
            if (!b0.a(256)) {
                throw e11;
            }
            b0.e(256, "ExtInfo: Rethrowing exception ", e11);
            throw e11;
        } catch (IOException e12) {
            if (!b0.a(256)) {
                throw e12;
            }
            b0.e(256, "ExtInfo: Rethrowing exception ", e12);
            throw e12;
        } catch (Throwable th) {
            if (b0.a(256)) {
                b0.e(256, "ExtInfo: Rethrowing unhandled exception ", th);
            }
            throw new IOException(th.toString());
        }
    }

    @Override // HTTPClient.HTTPClientModule
    public void a(m0 m0Var, p0 p0Var) {
    }

    @Override // HTTPClient.HTTPClientModule
    public void b(m0 m0Var, p0 p0Var) {
        b m10 = c.m();
        if (m10 != null) {
            m10.d(m0Var, p0Var, this.f6e, this.f7f);
        }
    }

    @Override // HTTPClient.HTTPClientModule
    public int c(m0 m0Var, k0 k0Var) {
        StringBuilder sb2;
        c cVar;
        b m10 = c.m();
        if (m10 != null) {
            m10.b(m0Var, k0Var, this.f6e, this.f7f);
        }
        if (this.f11j) {
            f(k0Var);
            this.f11j = false;
        }
        int statusCode = m0Var.getStatusCode();
        if (statusCode != 401 && statusCode != 407) {
            return 10;
        }
        int i10 = this.f10i + 1;
        this.f10i = i10;
        if (i10 > 10) {
            throw new ProtocolException("Bug in authorization handling: server refused the given info 10 times");
        }
        k0Var.getStream();
        b0.c(8, "AuthM: Handling status: " + statusCode + " " + m0Var.i());
        g(k0Var, m0Var);
        if (this.f6e == null && this.f7f == null) {
            k0Var.getStream();
            b0.c(8, "AuthM: No Auth Info found - status " + statusCode + " not handled");
            return 10;
        }
        try {
            m0Var.h().close();
        } catch (IOException unused) {
        }
        if (this.f6e != null) {
            sb2 = new StringBuilder();
            sb2.append("AuthM: Resending request with Authorization '");
            cVar = this.f6e;
        } else {
            sb2 = new StringBuilder();
            sb2.append("AuthM: Resending request with Proxy-Authorization '");
            cVar = this.f7f;
        }
        sb2.append(cVar);
        sb2.append("'");
        b0.c(8, sb2.toString());
        return 13;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
    
        if (r14 == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ca, code lost:
    
        if (r14 == null) goto L38;
     */
    @Override // HTTPClient.HTTPClientModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int d(k0 k0Var, m0[] m0VarArr) {
        c l10;
        r connection = k0Var.getConnection();
        b m10 = c.m();
        h0[] a10 = k0Var.a();
        k0Var.getStream();
        int i10 = -1;
        if (connection.K() != null && !this.f9h) {
            int i11 = 0;
            while (true) {
                if (i11 >= a10.length) {
                    i11 = -1;
                    break;
                }
                if (a10[i11].a().equalsIgnoreCase(HttpHeaders.PROXY_AUTHORIZATION)) {
                    break;
                }
                i11++;
            }
            c cVar = (c) b1.g(f0m, connection.C()).get(connection.K() + ":" + connection.L());
            if (cVar != null) {
                if (m10 != null) {
                    try {
                        cVar = m10.c(cVar, k0Var, null, null);
                    } catch (a unused) {
                    }
                }
                if (i11 == -1) {
                    i11 = a10.length;
                    a10 = b1.u(a10, i11 + 1);
                    k0Var.g(a10);
                }
                a10[i11] = new h0(HttpHeaders.PROXY_AUTHORIZATION, cVar.toString());
                this.f7f = cVar;
                this.f9h = false;
                b0.c(8, "AuthM: Preemptively sending Proxy-Authorization '" + cVar + "'");
            }
            i10 = i11;
        }
        if (i10 >= 0) {
            System.arraycopy(a10, i10 + 1, a10, i10, (a10.length - i10) - 1);
            a10 = b1.u(a10, a10.length - 1);
            k0Var.g(a10);
        }
        if (!this.f8g && (l10 = c.l(k0Var)) != null) {
            if (m10 != null) {
                try {
                    l10 = m10.c(l10, k0Var, null, null);
                } catch (a unused2) {
                }
            }
            int length = a10.length;
            h0[] u10 = b1.u(a10, length + 1);
            k0Var.g(u10);
            u10[length] = new h0(HttpHeaders.AUTHORIZATION, l10.toString());
            this.f6e = l10;
            this.f8g = false;
            b0.c(8, "AuthM: Preemptively sending Authorization '" + l10 + "'");
        }
        return 0;
    }

    @Override // HTTPClient.HTTPClientModule
    public void e(m0 m0Var, p0 p0Var) {
        if (m0Var.getStatusCode() != 401 && m0Var.getStatusCode() != 407) {
            c cVar = this.f6e;
            if (cVar != null && this.f8g) {
                try {
                    c.n(cVar, p0Var, m0Var, false, false).k(p0Var.c());
                } catch (a unused) {
                }
            }
            this.f10i = 0;
        }
        this.f8g = false;
        this.f9h = false;
        if (m0Var.a(HttpHeaders.WWW_AUTHENTICATE) == null) {
            this.f2a = 0;
            this.f4c = 0;
        }
        if (m0Var.a(HttpHeaders.PROXY_AUTHENTICATE) == null) {
            this.f3b = 0;
            this.f5d = 0;
        }
    }
}
