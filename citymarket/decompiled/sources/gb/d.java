package gb;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes3.dex */
public final class d extends ib.c {

    /* renamed from: d, reason: collision with root package name */
    public static final a f28225d = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final X509TrustManager f28226b;

    /* renamed from: c, reason: collision with root package name */
    private final X509TrustManagerExtensions f28227c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final d a(X509TrustManager x509TrustManager) {
            X509TrustManagerExtensions x509TrustManagerExtensions;
            aa.k.f(x509TrustManager, "trustManager");
            try {
                x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
            } catch (IllegalArgumentException unused) {
                x509TrustManagerExtensions = null;
            }
            if (x509TrustManagerExtensions != null) {
                return new d(x509TrustManager, x509TrustManagerExtensions);
            }
            return null;
        }
    }

    public d(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        aa.k.f(x509TrustManager, "trustManager");
        aa.k.f(x509TrustManagerExtensions, "x509TrustManagerExtensions");
        this.f28226b = x509TrustManager;
        this.f28227c = x509TrustManagerExtensions;
    }

    @Override // ib.c
    public List a(List list, String str) {
        aa.k.f(list, "chain");
        aa.k.f(str, "hostname");
        Object[] array = list.toArray(new X509Certificate[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        try {
            List<X509Certificate> checkServerTrusted = this.f28227c.checkServerTrusted((X509Certificate[]) array, "RSA", str);
            aa.k.e(checkServerTrusted, "x509TrustManagerExtensio…ficates, \"RSA\", hostname)");
            return checkServerTrusted;
        } catch (CertificateException e10) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e10.getMessage());
            sSLPeerUnverifiedException.initCause(e10);
            throw sSLPeerUnverifiedException;
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof d) && ((d) obj).f28226b == this.f28226b;
    }

    public int hashCode() {
        return System.identityHashCode(this.f28226b);
    }
}
