package fb;

import android.os.Build;
import android.security.NetworkSecurityPolicy;
import com.google.firebase.analytics.FirebaseAnalytics;
import gb.n;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import o9.o;

/* loaded from: classes3.dex */
public final class e extends m {

    /* renamed from: f, reason: collision with root package name */
    private static final boolean f27853f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f27854g = new a(null);

    /* renamed from: d, reason: collision with root package name */
    private final List f27855d;

    /* renamed from: e, reason: collision with root package name */
    private final gb.j f27856e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final m a() {
            if (b()) {
                return new e();
            }
            return null;
        }

        public final boolean b() {
            return e.f27853f;
        }
    }

    public static final class b implements ib.e {

        /* renamed from: a, reason: collision with root package name */
        private final X509TrustManager f27857a;

        /* renamed from: b, reason: collision with root package name */
        private final Method f27858b;

        public b(X509TrustManager x509TrustManager, Method method) {
            aa.k.f(x509TrustManager, "trustManager");
            aa.k.f(method, "findByIssuerAndSignatureMethod");
            this.f27857a = x509TrustManager;
            this.f27858b = method;
        }

        @Override // ib.e
        public X509Certificate a(X509Certificate x509Certificate) {
            aa.k.f(x509Certificate, "cert");
            try {
                Object invoke = this.f27858b.invoke(this.f27857a, x509Certificate);
                if (invoke != null) {
                    return ((TrustAnchor) invoke).getTrustedCert();
                }
                throw new NullPointerException("null cannot be cast to non-null type java.security.cert.TrustAnchor");
            } catch (IllegalAccessException e10) {
                throw new AssertionError("unable to get issues and signature", e10);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return aa.k.a(this.f27857a, bVar.f27857a) && aa.k.a(this.f27858b, bVar.f27858b);
        }

        public int hashCode() {
            X509TrustManager x509TrustManager = this.f27857a;
            int hashCode = (x509TrustManager != null ? x509TrustManager.hashCode() : 0) * 31;
            Method method = this.f27858b;
            return hashCode + (method != null ? method.hashCode() : 0);
        }

        public String toString() {
            return "CustomTrustRootIndex(trustManager=" + this.f27857a + ", findByIssuerAndSignatureMethod=" + this.f27858b + ")";
        }
    }

    static {
        boolean z10 = false;
        if (m.f27882c.h() && Build.VERSION.SDK_INT < 30) {
            z10 = true;
        }
        f27853f = z10;
    }

    public e() {
        List k10;
        k10 = o.k(n.a.b(n.f28250j, null, 1, null), new gb.l(gb.h.f28233g.d()), new gb.l(gb.k.f28247b.a()), new gb.l(gb.i.f28241b.a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : k10) {
            if (((gb.m) obj).b()) {
                arrayList.add(obj);
            }
        }
        this.f27855d = arrayList;
        this.f27856e = gb.j.f28242d.a();
    }

    @Override // fb.m
    public ib.c c(X509TrustManager x509TrustManager) {
        aa.k.f(x509TrustManager, "trustManager");
        gb.d a10 = gb.d.f28225d.a(x509TrustManager);
        return a10 != null ? a10 : super.c(x509TrustManager);
    }

    @Override // fb.m
    public ib.e d(X509TrustManager x509TrustManager) {
        aa.k.f(x509TrustManager, "trustManager");
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            aa.k.e(declaredMethod, FirebaseAnalytics.Param.METHOD);
            declaredMethod.setAccessible(true);
            return new b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.d(x509TrustManager);
        }
    }

    @Override // fb.m
    public void e(SSLSocket sSLSocket, String str, List list) {
        Object obj;
        aa.k.f(sSLSocket, "sslSocket");
        aa.k.f(list, "protocols");
        Iterator it = this.f27855d.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((gb.m) obj).a(sSLSocket)) {
                    break;
                }
            }
        }
        gb.m mVar = (gb.m) obj;
        if (mVar != null) {
            mVar.d(sSLSocket, str, list);
        }
    }

    @Override // fb.m
    public void f(Socket socket, InetSocketAddress inetSocketAddress, int i10) {
        aa.k.f(socket, "socket");
        aa.k.f(inetSocketAddress, "address");
        try {
            socket.connect(inetSocketAddress, i10);
        } catch (ClassCastException e10) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e10;
            }
            throw new IOException("Exception in connect", e10);
        }
    }

    @Override // fb.m
    public String h(SSLSocket sSLSocket) {
        Object obj;
        aa.k.f(sSLSocket, "sslSocket");
        Iterator it = this.f27855d.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((gb.m) obj).a(sSLSocket)) {
                break;
            }
        }
        gb.m mVar = (gb.m) obj;
        if (mVar != null) {
            return mVar.c(sSLSocket);
        }
        return null;
    }

    @Override // fb.m
    public Object i(String str) {
        aa.k.f(str, "closer");
        return this.f27856e.a(str);
    }

    @Override // fb.m
    public boolean j(String str) {
        NetworkSecurityPolicy networkSecurityPolicy;
        boolean isCleartextTrafficPermitted;
        NetworkSecurityPolicy networkSecurityPolicy2;
        boolean isCleartextTrafficPermitted2;
        aa.k.f(str, "hostname");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 24) {
            networkSecurityPolicy2 = NetworkSecurityPolicy.getInstance();
            isCleartextTrafficPermitted2 = networkSecurityPolicy2.isCleartextTrafficPermitted(str);
            return isCleartextTrafficPermitted2;
        }
        if (i10 < 23) {
            return true;
        }
        networkSecurityPolicy = NetworkSecurityPolicy.getInstance();
        aa.k.e(networkSecurityPolicy, "NetworkSecurityPolicy.getInstance()");
        isCleartextTrafficPermitted = networkSecurityPolicy.isCleartextTrafficPermitted();
        return isCleartextTrafficPermitted;
    }

    @Override // fb.m
    public void m(String str, Object obj) {
        aa.k.f(str, "message");
        if (this.f27856e.b(obj)) {
            return;
        }
        m.l(this, str, 5, null, 4, null);
    }
}
