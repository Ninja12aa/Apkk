package gb;

import gb.l;
import java.util.List;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* loaded from: classes3.dex */
public final class k implements m {

    /* renamed from: b, reason: collision with root package name */
    public static final b f28247b = new b(null);

    /* renamed from: a, reason: collision with root package name */
    private static final l.a f28246a = new a();

    public static final class a implements l.a {
        a() {
        }

        @Override // gb.l.a
        public boolean a(SSLSocket sSLSocket) {
            aa.k.f(sSLSocket, "sslSocket");
            return fb.g.f27863f.c() && Conscrypt.isConscrypt(sSLSocket);
        }

        @Override // gb.l.a
        public m b(SSLSocket sSLSocket) {
            aa.k.f(sSLSocket, "sslSocket");
            return new k();
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(aa.g gVar) {
            this();
        }

        public final l.a a() {
            return k.f28246a;
        }
    }

    @Override // gb.m
    public boolean a(SSLSocket sSLSocket) {
        aa.k.f(sSLSocket, "sslSocket");
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // gb.m
    public boolean b() {
        return fb.g.f27863f.c();
    }

    @Override // gb.m
    public String c(SSLSocket sSLSocket) {
        aa.k.f(sSLSocket, "sslSocket");
        if (a(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // gb.m
    public void d(SSLSocket sSLSocket, String str, List list) {
        aa.k.f(sSLSocket, "sslSocket");
        aa.k.f(list, "protocols");
        if (a(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            Object[] array = fb.m.f27882c.b(list).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) array);
        }
    }
}
