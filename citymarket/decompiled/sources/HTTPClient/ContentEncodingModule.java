package HTTPClient;

import com.google.api.client.http.HttpMethods;
import com.google.common.net.HttpHeaders;
import java.io.InputStream;
import java.util.Vector;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

/* loaded from: classes.dex */
class ContentEncodingModule implements HTTPClientModule {
    ContentEncodingModule() {
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00da  */
    @Override // HTTPClient.HTTPClientModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(m0 m0Var, p0 p0Var) {
        InputStream gZIPInputStream;
        String a10 = m0Var.a(HttpHeaders.CONTENT_ENCODING);
        if (a10 == null || p0Var.getMethod().equals(HttpMethods.HEAD) || m0Var.getStatusCode() == 206) {
            return;
        }
        try {
            Vector l10 = b1.l(a10);
            if (l10.size() == 0) {
                return;
            }
            String b10 = ((u) l10.firstElement()).b();
            if (b10.equalsIgnoreCase("gzip") || b10.equalsIgnoreCase("x-gzip")) {
                b0.c(32, "CEM:   pushing gzip-input-stream");
                gZIPInputStream = new GZIPInputStream(m0Var.f157e);
            } else if (b10.equalsIgnoreCase("deflate")) {
                b0.c(32, "CEM:   pushing inflater-input-stream");
                gZIPInputStream = new InflaterInputStream(m0Var.f157e, new Inflater(true));
            } else {
                if (!b10.equalsIgnoreCase("compress") && !b10.equalsIgnoreCase("x-compress")) {
                    if (b10.equalsIgnoreCase("identity")) {
                        b0.c(32, "CEM:   ignoring 'identity' token");
                        l10.removeElementAt(l10.size() - 1);
                    } else {
                        b0.c(32, "CEM:   Unknown content encoding '" + b10 + "'");
                    }
                    if (l10.size() <= 0) {
                        m0Var.u(HttpHeaders.CONTENT_ENCODING, b1.a(l10));
                        return;
                    } else {
                        m0Var.c(HttpHeaders.CONTENT_ENCODING);
                        return;
                    }
                }
                b0.c(32, "CEM:   pushing uncompress-input-stream");
                gZIPInputStream = new a1(m0Var.f157e);
            }
            m0Var.f157e = gZIPInputStream;
            l10.removeElementAt(l10.size() - 1);
            m0Var.c("Content-length");
            if (l10.size() <= 0) {
            }
        } catch (i0 e10) {
            throw new g0(e10.toString());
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
        Vector l10;
        h0[] a10 = k0Var.a();
        int i10 = 0;
        while (i10 < a10.length && !a10[i10].a().equalsIgnoreCase(HttpHeaders.ACCEPT_ENCODING)) {
            i10++;
        }
        if (i10 == a10.length) {
            a10 = b1.u(a10, i10 + 1);
            k0Var.g(a10);
            l10 = new Vector();
        } else {
            try {
                l10 = b1.l(a10[i10].b());
            } catch (i0 e10) {
                throw new g0(e10.toString());
            }
        }
        u f10 = b1.f(l10, "*");
        if (f10 != null) {
            h0[] c10 = f10.c();
            int i11 = 0;
            while (i11 < c10.length && !c10[i11].a().equalsIgnoreCase("q")) {
                i11++;
            }
            if (i11 == c10.length) {
                return 0;
            }
            if (c10[i11].b() == null || c10[i11].b().length() == 0) {
                throw new g0("Invalid q value for \"*\" in Accept-Encoding header: ");
            }
            try {
                if (Float.valueOf(c10[i11].b()).floatValue() > 0.0d) {
                    return 0;
                }
                i10 = i11;
            } catch (NumberFormatException e11) {
                throw new g0("Invalid q value for \"*\" in Accept-Encoding header: " + e11.getMessage());
            }
        }
        if (!l10.contains(new u("gzip"))) {
            l10.addElement(new u("gzip"));
        }
        if (!l10.contains(new u("x-gzip"))) {
            l10.addElement(new u("x-gzip"));
        }
        if (!l10.contains(new u("compress"))) {
            l10.addElement(new u("compress"));
        }
        if (!l10.contains(new u("x-compress"))) {
            l10.addElement(new u("x-compress"));
        }
        a10[i10] = new h0(HttpHeaders.ACCEPT_ENCODING, b1.a(l10));
        return 0;
    }

    @Override // HTTPClient.HTTPClientModule
    public void e(m0 m0Var, p0 p0Var) {
    }
}
