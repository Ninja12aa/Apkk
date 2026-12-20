package s6;

import HTTPClient.g0;
import HTTPClient.h0;
import HTTPClient.i0;
import HTTPClient.j0;
import HTTPClient.r;
import HTTPClient.r0;
import HTTPClient.s;
import HTTPClient.z0;
import com.google.api.client.http.HttpMethods;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import s6.a;

/* loaded from: classes.dex */
public class d extends a {
    private r M = null;
    private s N;

    static {
        r.V(false);
        if (h2.g.d1()) {
            String upperCase = System.getProperty("os.name", "").trim().toUpperCase();
            if (upperCase.endsWith("95") || upperCase.endsWith("98") || upperCase.endsWith("ME")) {
                r.Z(false);
            }
        }
    }

    private String r0(String str) {
        try {
            z0 z0Var = new z0(str);
            m0(G());
            l0(b());
            n0(i());
            o0(V());
            i0(true);
            q0(str);
            StringBuilder sb2 = new StringBuilder();
            if (z0Var.l() != null) {
                sb2.append(z0Var.l());
            }
            if (z0Var.o() != null) {
                sb2.append('?');
                sb2.append(z0Var.o());
            }
            if (z0Var.j() != null) {
                sb2.append('#');
                sb2.append(z0Var.j());
            }
            return sb2.toString();
        } catch (i0 unused) {
            return str;
        }
    }

    private h0[] s0(Hashtable hashtable) {
        h0[] h0VarArr = new h0[hashtable.size()];
        Enumeration keys = hashtable.keys();
        int i10 = 0;
        while (keys.hasMoreElements()) {
            Object nextElement = keys.nextElement();
            h0VarArr[i10] = new h0((String) nextElement, (String) hashtable.get(nextElement));
            i10++;
        }
        return h0VarArr;
    }

    private void t0(Exception exc) {
        String message;
        d0(1);
        try {
            if (exc.getMessage().endsWith("because \"resp\" is null")) {
                message = "Possible fail reason: Proxy unavailable. Real error message: " + exc.getMessage();
            } else {
                message = exc.getMessage();
            }
            e0(message);
        } catch (NullPointerException unused) {
            e0("Unknown error");
        }
    }

    private void u0() {
        d0(0);
        e0("");
    }

    @Override // s6.j
    public String a(String str) {
        s sVar = this.N;
        if (sVar == null) {
            return "";
        }
        try {
            return sVar.b(str);
        } catch (g0 | IOException e10) {
            f0(e10);
            return "";
        }
    }

    @Override // s6.j
    public String c() {
        s sVar = this.N;
        if (sVar == null) {
            return "";
        }
        try {
            return sVar.g();
        } catch (g0 | IOException | Exception e10) {
            f0(e10);
            return "";
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x027f, code lost:
    
        if (K() != false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x028e, code lost:
    
        if (K() == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0253, code lost:
    
        if (K() != false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0255, code lost:
    
        g(P());
        k(O());
        e(Q());
        f(R());
        i0(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0291, code lost:
    
        a0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0294, code lost:
    
        return;
     */
    @Override // s6.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(String str, String str2) {
        s c10;
        u0();
        String r02 = r0(str2);
        try {
            try {
                if (H()) {
                    r rVar = this.M;
                    if (rVar != null) {
                        rVar.h0();
                    }
                    if (V() == 1 && i() == 80) {
                        e(443);
                    }
                    this.M = new r(V() == 0 ? "http" : "https", G(), i());
                    if (V() != 0) {
                        this.M.b0(r0.a());
                    }
                    this.M.e0(W());
                    this.M.X(I());
                }
                this.M.f0(X() * 1000);
                if (S()) {
                    this.M.U(T(), U());
                }
                if (H() || y()) {
                    Enumeration elements = A().elements();
                    while (elements.hasMoreElements()) {
                        a.C0287a c0287a = (a.C0287a) elements.nextElement();
                        this.M.q(c0287a.f33902a, c0287a.f33903b, c0287a.f33904c);
                    }
                    Enumeration elements2 = E().elements();
                    while (elements2.hasMoreElements()) {
                        a.C0287a c0287a2 = (a.C0287a) elements2.nextElement();
                        this.M.s(c0287a2.f33902a, c0287a2.f33903b, c0287a2.f33904c);
                    }
                    Enumeration elements3 = M().elements();
                    while (elements3.hasMoreElements()) {
                    }
                }
                g0(false);
                b0(false);
                if (S() || z()) {
                    Enumeration elements4 = B().elements();
                    while (elements4.hasMoreElements()) {
                        a.C0287a c0287a3 = (a.C0287a) elements4.nextElement();
                        this.M.r(c0287a3.f33902a, c0287a3.f33903b, c0287a3.f33904c);
                    }
                    Enumeration elements5 = F().elements();
                    while (elements5.hasMoreElements()) {
                        a.C0287a c0287a4 = (a.C0287a) elements5.nextElement();
                        this.M.t(c0287a4.f33902a, c0287a4.f33903b, c0287a4.f33904c);
                    }
                    Enumeration elements6 = N().elements();
                    while (elements6.hasMoreElements()) {
                    }
                }
                p0(false);
                c0(false);
                String k02 = k0(r02);
                if (str.equalsIgnoreCase(HttpMethods.GET)) {
                    c10 = C().size() > 0 ? this.M.e(k02, "", s0(Z()), D()) : this.M.d(k02, "", s0(Z()));
                } else if (str.equalsIgnoreCase(HttpMethods.POST)) {
                    c10 = (J() || Y().size() <= 0) ? this.M.g(k02, D(), s0(Z())) : this.M.h(k02, s0(Y()), s0(Z()));
                } else if (str.equalsIgnoreCase(HttpMethods.PUT)) {
                    c10 = this.M.j(k02, D(), s0(Z()));
                } else if (str.equalsIgnoreCase(HttpMethods.DELETE)) {
                    if (Y().size() <= 0 && C().size() <= 0) {
                        c10 = this.M.b(k02, s0(Z()));
                    }
                    c10 = this.M.a(k02, D(), s0(Z()));
                } else {
                    c10 = this.M.c(str, k02, D(), s0(Z()));
                }
                this.N = c10;
                getStatusCode();
            } catch (g0 e10) {
                e = e10;
                f0(e);
                getStatusCode();
            } catch (j0 e11) {
                System.err.println(e11);
                getStatusCode();
            } catch (IOException e12) {
                e = e12;
                f0(e);
                getStatusCode();
            }
        } catch (Throwable th) {
            getStatusCode();
            if (K()) {
                g(P());
                k(O());
                e(Q());
                f(R());
                i0(false);
            }
            throw th;
        }
    }

    @Override // s6.j
    public int getStatusCode() {
        s sVar = this.N;
        if (sVar == null) {
            return 0;
        }
        try {
            return sVar.f();
        } catch (g0 e10) {
            f0(e10);
            return 0;
        } catch (IOException e11) {
            f0(e11);
            this.N = null;
            return 0;
        } catch (Exception e12) {
            t0(e12);
            return 0;
        }
    }

    @Override // s6.j
    public InputStream p() {
        try {
            return this.N.c();
        } catch (g0 e10) {
            throw new IOException("Module/ " + e10.getMessage());
        } catch (Exception e11) {
            throw new IOException("Module/ " + e11.getMessage());
        }
    }

    @Override // s6.j
    public String t() {
        s sVar = this.N;
        if (sVar == null) {
            return "";
        }
        try {
            return sVar.e();
        } catch (g0 e10) {
            e = e10;
            f0(e);
            return "";
        } catch (IOException e11) {
            e = e11;
            f0(e);
            return "";
        } catch (Exception e12) {
            t0(e12);
            return "";
        }
    }
}
