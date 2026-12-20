package gb;

import gb.l;
import java.util.List;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* loaded from: classes3.dex */
public final class i implements m {

    /* renamed from: b, reason: collision with root package name */
    public static final b f28241b = new b(null);

    /* renamed from: a, reason: collision with root package name */
    private static final l.a f28240a = new a();

    public static final class a implements l.a {
        a() {
        }

        @Override // gb.l.a
        public boolean a(SSLSocket sSLSocket) {
            aa.k.f(sSLSocket, "sslSocket");
            return fb.f.f27860f.b() && (sSLSocket instanceof BCSSLSocket);
        }

        @Override // gb.l.a
        public m b(SSLSocket sSLSocket) {
            aa.k.f(sSLSocket, "sslSocket");
            return new i();
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(aa.g gVar) {
            this();
        }

        public final l.a a() {
            return i.f28240a;
        }
    }

    @Override // gb.m
    public boolean a(SSLSocket sSLSocket) {
        aa.k.f(sSLSocket, "sslSocket");
        return sSLSocket instanceof BCSSLSocket;
    }

    @Override // gb.m
    public boolean b() {
        return fb.f.f27860f.b();
    }

    @Override // gb.m
    public String c(SSLSocket sSLSocket) {
        aa.k.f(sSLSocket, "sslSocket");
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null || (applicationProtocol.hashCode() == 0 && applicationProtocol.equals(""))) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // gb.m
    public void d(SSLSocket sSLSocket, String str, List list) {
        aa.k.f(sSLSocket, "sslSocket");
        aa.k.f(list, "protocols");
        if (a(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            aa.k.e(parameters, "sslParameters");
            Object[] array = fb.m.f27882c.b(list).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            parameters.setApplicationProtocols((String[]) array);
            bCSSLSocket.setParameters(parameters);
        }
    }
}
