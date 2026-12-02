package okhttp3;

import a6.a0;
import a6.n;
import a6.s;
import a6.u;
import a6.x;
import a6.y;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import kotlin.Metadata;
import s5.f;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class EventListener {

    /* renamed from: a, reason: collision with root package name */
    public static final b f14052a = new b(null);

    /* renamed from: b, reason: collision with root package name */
    public static final EventListener f14053b = new a();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public interface Factory {
        EventListener a(Call call);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a extends EventListener {
        a() {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {
        public /* synthetic */ b(f fVar) {
            this();
        }

        private b() {
        }
    }

    public void A(Call call, IOException iOException) {
        h.f(call, "call");
        h.f(iOException, "ioe");
    }

    public void B(Call call, a0 a0Var) {
        h.f(call, "call");
        h.f(a0Var, "response");
    }

    public void C(Call call) {
        h.f(call, "call");
    }

    public void D(Call call, IOException iOException, boolean z6) {
        h.f(call, "call");
        h.f(iOException, "exception");
    }

    public void E(Call call, a0 a0Var) {
        h.f(call, "call");
        h.f(a0Var, "response");
    }

    public void F(Call call, s sVar) {
        h.f(call, "call");
    }

    public void G(Call call) {
        h.f(call, "call");
    }

    public void a(Call call, a0 a0Var) {
        h.f(call, "call");
        h.f(a0Var, "cachedResponse");
    }

    public void b(Call call, a0 a0Var) {
        h.f(call, "call");
        h.f(a0Var, "response");
    }

    public void c(Call call) {
        h.f(call, "call");
    }

    public void d(Call call) {
        h.f(call, "call");
    }

    public void e(Call call, IOException iOException) {
        h.f(call, "call");
        h.f(iOException, "ioe");
    }

    public void f(Call call) {
        h.f(call, "call");
    }

    public void g(Call call) {
        h.f(call, "call");
    }

    public void h(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, x xVar) {
        h.f(call, "call");
        h.f(inetSocketAddress, "inetSocketAddress");
        h.f(proxy, "proxy");
    }

    public void i(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, x xVar, IOException iOException) {
        h.f(call, "call");
        h.f(inetSocketAddress, "inetSocketAddress");
        h.f(proxy, "proxy");
        h.f(iOException, "ioe");
    }

    public void j(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        h.f(call, "call");
        h.f(inetSocketAddress, "inetSocketAddress");
        h.f(proxy, "proxy");
    }

    public void k(Call call, Connection connection) {
        h.f(call, "call");
        h.f(connection, "connection");
    }

    public void l(Call call, Connection connection) {
        h.f(call, "call");
        h.f(connection, "connection");
    }

    public void m(Call call, n nVar) {
        h.f(call, "call");
        h.f(nVar, "dispatcher");
    }

    public void n(Call call, n nVar) {
        h.f(call, "call");
        h.f(nVar, "dispatcher");
    }

    public void o(Call call, String str, List list) {
        h.f(call, "call");
        h.f(str, "domainName");
        h.f(list, "inetAddressList");
    }

    public void p(Call call, String str) {
        h.f(call, "call");
        h.f(str, "domainName");
    }

    public void q(Call call, a0 a0Var, y yVar) {
        h.f(call, "call");
        h.f(a0Var, "networkResponse");
    }

    public void r(Call call, u uVar, List list) {
        h.f(call, "call");
        h.f(uVar, "url");
        h.f(list, "proxies");
    }

    public void s(Call call, u uVar) {
        h.f(call, "call");
        h.f(uVar, "url");
    }

    public void t(Call call, long j6) {
        h.f(call, "call");
    }

    public void u(Call call) {
        h.f(call, "call");
    }

    public void v(Call call, IOException iOException) {
        h.f(call, "call");
        h.f(iOException, "ioe");
    }

    public void w(Call call, y yVar) {
        h.f(call, "call");
        h.f(yVar, "request");
    }

    public void x(Call call) {
        h.f(call, "call");
    }

    public void y(Call call, long j6) {
        h.f(call, "call");
    }

    public void z(Call call) {
        h.f(call, "call");
    }
}
