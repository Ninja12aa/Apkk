package fb;

import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import o9.o;

/* loaded from: classes3.dex */
public final class c extends m {

    /* renamed from: e, reason: collision with root package name */
    private static final boolean f27850e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f27851f = new a(null);

    /* renamed from: d, reason: collision with root package name */
    private final List f27852d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final m a() {
            if (b()) {
                return new c();
            }
            return null;
        }

        public final boolean b() {
            return c.f27850e;
        }
    }

    static {
        f27850e = m.f27882c.h() && Build.VERSION.SDK_INT >= 29;
    }

    public c() {
        List k10;
        k10 = o.k(gb.c.f28224a.a(), new gb.l(gb.h.f28233g.d()), new gb.l(gb.k.f28247b.a()), new gb.l(gb.i.f28241b.a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : k10) {
            if (((gb.m) obj).b()) {
                arrayList.add(obj);
            }
        }
        this.f27852d = arrayList;
    }

    @Override // fb.m
    public ib.c c(X509TrustManager x509TrustManager) {
        aa.k.f(x509TrustManager, "trustManager");
        gb.d a10 = gb.d.f28225d.a(x509TrustManager);
        return a10 != null ? a10 : super.c(x509TrustManager);
    }

    @Override // fb.m
    public void e(SSLSocket sSLSocket, String str, List list) {
        Object obj;
        aa.k.f(sSLSocket, "sslSocket");
        aa.k.f(list, "protocols");
        Iterator it = this.f27852d.iterator();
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
    public String h(SSLSocket sSLSocket) {
        Object obj;
        aa.k.f(sSLSocket, "sslSocket");
        Iterator it = this.f27852d.iterator();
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
    public boolean j(String str) {
        NetworkSecurityPolicy networkSecurityPolicy;
        boolean isCleartextTrafficPermitted;
        aa.k.f(str, "hostname");
        networkSecurityPolicy = NetworkSecurityPolicy.getInstance();
        isCleartextTrafficPermitted = networkSecurityPolicy.isCleartextTrafficPermitted(str);
        return isCleartextTrafficPermitted;
    }
}
