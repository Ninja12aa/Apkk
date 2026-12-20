package HTTPClient;

import com.google.api.client.http.HttpMethods;
import com.google.common.net.HttpHeaders;

/* loaded from: classes.dex */
class ContentMD5Module implements HTTPClientModule {
    ContentMD5Module() {
    }

    @Override // HTTPClient.HTTPClientModule
    public void a(m0 m0Var, p0 p0Var) {
        boolean j10;
        String str;
        if (p0Var.getMethod().equals(HttpMethods.HEAD)) {
            return;
        }
        String a10 = m0Var.a(HttpHeaders.CONTENT_MD5);
        String a11 = m0Var.a(HttpHeaders.TRAILER);
        if (a11 != null) {
            try {
                j10 = b1.j(a11, HttpHeaders.CONTENT_MD5);
            } catch (i0 e10) {
                throw new g0(e10.toString());
            }
        } else {
            j10 = false;
        }
        if ((a10 != null || j10) && m0Var.a(HttpHeaders.TRANSFER_ENCODING) == null) {
            if (a10 != null) {
                str = "CMD5M: Received digest: " + a10 + " - pushing md5-check-stream";
            } else {
                str = "CMD5M: Expecting digest in trailer  - pushing md5-check-stream";
            }
            b0.c(32, str);
            m0Var.f157e = new f0(m0Var.f157e, new d1(m0Var));
        }
    }

    @Override // HTTPClient.HTTPClientModule
    public void b(m0 m0Var, p0 p0Var) {
    }

    @Override // HTTPClient.HTTPClientModule
    public int c(m0 m0Var, k0 k0Var) {
        return 10;
    }

    @Override // HTTPClient.HTTPClientModule
    public int d(k0 k0Var, m0[] m0VarArr) {
        return 0;
    }

    @Override // HTTPClient.HTTPClientModule
    public void e(m0 m0Var, p0 p0Var) {
    }
}
