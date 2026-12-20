package gb;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* loaded from: classes3.dex */
public final class l implements m {

    /* renamed from: a, reason: collision with root package name */
    private m f28248a;

    /* renamed from: b, reason: collision with root package name */
    private final a f28249b;

    public interface a {
        boolean a(SSLSocket sSLSocket);

        m b(SSLSocket sSLSocket);
    }

    public l(a aVar) {
        aa.k.f(aVar, "socketAdapterFactory");
        this.f28249b = aVar;
    }

    private final synchronized m e(SSLSocket sSLSocket) {
        try {
            if (this.f28248a == null && this.f28249b.a(sSLSocket)) {
                this.f28248a = this.f28249b.b(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f28248a;
    }

    @Override // gb.m
    public boolean a(SSLSocket sSLSocket) {
        aa.k.f(sSLSocket, "sslSocket");
        return this.f28249b.a(sSLSocket);
    }

    @Override // gb.m
    public boolean b() {
        return true;
    }

    @Override // gb.m
    public String c(SSLSocket sSLSocket) {
        aa.k.f(sSLSocket, "sslSocket");
        m e10 = e(sSLSocket);
        if (e10 != null) {
            return e10.c(sSLSocket);
        }
        return null;
    }

    @Override // gb.m
    public void d(SSLSocket sSLSocket, String str, List list) {
        aa.k.f(sSLSocket, "sslSocket");
        aa.k.f(list, "protocols");
        m e10 = e(sSLSocket);
        if (e10 != null) {
            e10.d(sSLSocket, str, list);
        }
    }
}
