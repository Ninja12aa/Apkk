package HTTPClient;

import com.google.common.net.HttpHeaders;
import java.io.IOException;

/* loaded from: classes.dex */
class RetryModule implements HTTPClientModule {
    RetryModule() {
    }

    private void f(k0 k0Var, String str, String str2) {
        h0[] a10 = k0Var.a();
        int i10 = 0;
        while (i10 < a10.length && !a10[i10].a().equalsIgnoreCase(str)) {
            i10++;
        }
        if (i10 == a10.length) {
            h0[] u10 = b1.u(a10, i10 + 1);
            u10[i10] = new h0(str, str2);
            k0Var.g(u10);
        } else {
            if (b1.j(a10[i10].b(), str2)) {
                return;
            }
            a10[i10] = new h0(str, a10[i10].b() + ", " + str2);
        }
    }

    @Override // HTTPClient.HTTPClientModule
    public void a(m0 m0Var, p0 p0Var) {
    }

    @Override // HTTPClient.HTTPClientModule
    public void b(m0 m0Var, p0 p0Var) {
    }

    @Override // HTTPClient.HTTPClientModule
    public int c(m0 m0Var, k0 k0Var) {
        k0Var.f131g = 0L;
        k0Var.f133i = false;
        k0Var.f132h = 0;
        return 10;
    }

    @Override // HTTPClient.HTTPClientModule
    public int d(k0 k0Var, m0[] m0VarArr) {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0115  */
    @Override // HTTPClient.HTTPClientModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e(m0 m0Var, p0 p0Var) {
        IOException iOException;
        boolean z10;
        try {
            m0Var.getStatusCode();
        } catch (o0 e10) {
            b0.c(32, "RtryM: Caught RetryException");
            boolean z11 = false;
            try {
                try {
                } catch (NullPointerException e11) {
                    e = e11;
                }
                synchronized (e10.f202c) {
                    try {
                        x xVar = new x();
                        for (o0 o0Var = e10.f202c; o0Var != null; o0Var = o0Var.f203d) {
                            xVar.a(o0Var.f200a);
                        }
                        for (o0 o0Var2 = e10.f202c; o0Var2 != null; o0Var2 = o0Var2.f203d) {
                            b0.e(32, "RtryM: handling exception ", o0Var2);
                            k0 k0Var = o0Var2.f200a;
                            r connection = k0Var.getConnection();
                            if (xVar.c(k0Var) && ((!(z10 = connection.f212d) || connection.f211c < 65537 || k0Var.f132h <= 0) && (((z10 && connection.f211c > 65536) || k0Var.f132h <= 4) && !o0Var2.f201b.f173u))) {
                                k0Var.getStream();
                                if (k0Var.getData() != null && o0Var2.f205f) {
                                    if (!connection.f212d || connection.f211c < 65537) {
                                        k0Var.f131g = 5000 << k0Var.f132h;
                                    } else {
                                        f(k0Var, HttpHeaders.EXPECT, "100-continue");
                                    }
                                }
                                o0 o0Var3 = o0Var2.f203d;
                                if (o0Var3 != null && o0Var3.f200a.getData() != null && ((!connection.f212d || connection.f211c < 65537) && o0Var2.f205f)) {
                                    f(k0Var, HttpHeaders.CONNECTION, "close");
                                }
                                if (connection.f212d && connection.f211c >= 65537 && o0Var2.f205f) {
                                    k0Var.f133i = true;
                                }
                                k0Var.f133i = true;
                                b0.c(32, "RtryM: Retrying request '" + k0Var.getMethod() + " " + k0Var.c() + "'");
                                if (o0Var2.f205f) {
                                    k0Var.f132h++;
                                }
                                m0 m0Var2 = o0Var2.f201b;
                                m0Var2.f155c.n(k0Var, connection.S(k0Var, m0Var2.f156d));
                                o0Var2.f204e = null;
                            }
                            o0Var2.f202c = null;
                        }
                        iOException = e10.f204e;
                        if (iOException == null) {
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (NullPointerException e12) {
                            e = e12;
                            z11 = true;
                            if (z11) {
                                throw e;
                            }
                            iOException = e10.f204e;
                            if (iOException == null) {
                                throw iOException;
                            }
                            e10.f206g = true;
                            throw e10;
                        }
                    }
                }
            } catch (i0 e13) {
                throw new IOException(e13.getMessage());
            }
        }
    }
}
