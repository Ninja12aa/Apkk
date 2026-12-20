package fb;

import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.Provider;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import o9.p;
import va.a0;
import va.z;

/* loaded from: classes3.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    private static volatile m f27880a;

    /* renamed from: b, reason: collision with root package name */
    private static final Logger f27881b;

    /* renamed from: c, reason: collision with root package name */
    public static final a f27882c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        private final m d() {
            gb.e.f28230c.b();
            m a10 = c.f27851f.a();
            if (a10 != null) {
                return a10;
            }
            m a11 = e.f27854g.a();
            aa.k.c(a11);
            return a11;
        }

        private final m e() {
            l a10;
            f a11;
            g b10;
            if (j() && (b10 = g.f27863f.b()) != null) {
                return b10;
            }
            if (i() && (a11 = f.f27860f.a()) != null) {
                return a11;
            }
            if (k() && (a10 = l.f27878f.a()) != null) {
                return a10;
            }
            k a12 = k.f27876e.a();
            if (a12 != null) {
                return a12;
            }
            m a13 = h.f27866i.a();
            return a13 != null ? a13 : new m();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final m f() {
            return h() ? d() : e();
        }

        private final boolean i() {
            Provider provider = Security.getProviders()[0];
            aa.k.e(provider, "Security.getProviders()[0]");
            return aa.k.a("BC", provider.getName());
        }

        private final boolean j() {
            Provider provider = Security.getProviders()[0];
            aa.k.e(provider, "Security.getProviders()[0]");
            return aa.k.a("Conscrypt", provider.getName());
        }

        private final boolean k() {
            Provider provider = Security.getProviders()[0];
            aa.k.e(provider, "Security.getProviders()[0]");
            return aa.k.a("OpenJSSE", provider.getName());
        }

        public final List b(List list) {
            aa.k.f(list, "protocols");
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((a0) obj) != a0.HTTP_1_0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(p.p(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((a0) it.next()).toString());
            }
            return arrayList2;
        }

        public final byte[] c(List list) {
            aa.k.f(list, "protocols");
            kb.f fVar = new kb.f();
            for (String str : b(list)) {
                fVar.writeByte(str.length());
                fVar.g0(str);
            }
            return fVar.I();
        }

        public final m g() {
            return m.f27880a;
        }

        public final boolean h() {
            return aa.k.a("Dalvik", System.getProperty("java.vm.name"));
        }
    }

    static {
        a aVar = new a(null);
        f27882c = aVar;
        f27880a = aVar.f();
        f27881b = Logger.getLogger(z.class.getName());
    }

    public static /* synthetic */ void l(m mVar, String str, int i10, Throwable th, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
        }
        if ((i11 & 2) != 0) {
            i10 = 4;
        }
        if ((i11 & 4) != 0) {
            th = null;
        }
        mVar.k(str, i10, th);
    }

    public void b(SSLSocket sSLSocket) {
        aa.k.f(sSLSocket, "sslSocket");
    }

    public ib.c c(X509TrustManager x509TrustManager) {
        aa.k.f(x509TrustManager, "trustManager");
        return new ib.a(d(x509TrustManager));
    }

    public ib.e d(X509TrustManager x509TrustManager) {
        aa.k.f(x509TrustManager, "trustManager");
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        aa.k.e(acceptedIssuers, "trustManager.acceptedIssuers");
        return new ib.b((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public void e(SSLSocket sSLSocket, String str, List list) {
        aa.k.f(sSLSocket, "sslSocket");
        aa.k.f(list, "protocols");
    }

    public void f(Socket socket, InetSocketAddress inetSocketAddress, int i10) {
        aa.k.f(socket, "socket");
        aa.k.f(inetSocketAddress, "address");
        socket.connect(inetSocketAddress, i10);
    }

    public final String g() {
        return "OkHttp";
    }

    public String h(SSLSocket sSLSocket) {
        aa.k.f(sSLSocket, "sslSocket");
        return null;
    }

    public Object i(String str) {
        aa.k.f(str, "closer");
        if (f27881b.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    public boolean j(String str) {
        aa.k.f(str, "hostname");
        return true;
    }

    public void k(String str, int i10, Throwable th) {
        aa.k.f(str, "message");
        f27881b.log(i10 == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    public void m(String str, Object obj) {
        aa.k.f(str, "message");
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        k(str, 5, (Throwable) obj);
    }

    public SSLContext n() {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        aa.k.e(sSLContext, "SSLContext.getInstance(\"TLS\")");
        return sSLContext;
    }

    public SSLSocketFactory o(X509TrustManager x509TrustManager) {
        aa.k.f(x509TrustManager, "trustManager");
        try {
            SSLContext n10 = n();
            n10.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = n10.getSocketFactory();
            aa.k.e(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e10) {
            throw new AssertionError("No System TLS: " + e10, e10);
        }
    }

    public X509TrustManager p() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        aa.k.e(trustManagerFactory, "factory");
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        aa.k.c(trustManagers);
        if (trustManagers.length == 1 && (trustManagers[0] instanceof X509TrustManager)) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager != null) {
                return (X509TrustManager) trustManager;
            }
            throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Unexpected default trust managers: ");
        String arrays = Arrays.toString(trustManagers);
        aa.k.e(arrays, "java.util.Arrays.toString(this)");
        sb2.append(arrays);
        throw new IllegalStateException(sb2.toString().toString());
    }

    public String toString() {
        String simpleName = getClass().getSimpleName();
        aa.k.e(simpleName, "javaClass.simpleName");
        return simpleName;
    }
}
