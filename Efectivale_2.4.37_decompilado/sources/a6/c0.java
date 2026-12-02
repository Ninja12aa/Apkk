package a6;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import okhttp3.internal._HostnamesCommonKt;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    private final a f188a;

    /* renamed from: b, reason: collision with root package name */
    private final Proxy f189b;

    /* renamed from: c, reason: collision with root package name */
    private final InetSocketAddress f190c;

    public c0(a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        s5.h.f(aVar, "address");
        s5.h.f(proxy, "proxy");
        s5.h.f(inetSocketAddress, "socketAddress");
        this.f188a = aVar;
        this.f189b = proxy;
        this.f190c = inetSocketAddress;
    }

    public final a a() {
        return this.f188a;
    }

    public final Proxy b() {
        return this.f189b;
    }

    public final boolean c() {
        if (this.f189b.type() != Proxy.Type.HTTP) {
            return false;
        }
        if (this.f188a.k() == null && !this.f188a.f().contains(x.f391j)) {
            return false;
        }
        return true;
    }

    public final InetSocketAddress d() {
        return this.f190c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof c0) {
            c0 c0Var = (c0) obj;
            if (s5.h.a(c0Var.f188a, this.f188a) && s5.h.a(c0Var.f189b, this.f189b) && s5.h.a(c0Var.f190c, this.f190c)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        return ((((527 + this.f188a.hashCode()) * 31) + this.f189b.hashCode()) * 31) + this.f190c.hashCode();
    }

    public String toString() {
        String str;
        String hostAddress;
        StringBuilder sb = new StringBuilder();
        String h6 = this.f188a.l().h();
        InetAddress address = this.f190c.getAddress();
        if (address != null && (hostAddress = address.getHostAddress()) != null) {
            str = _HostnamesCommonKt.toCanonicalHost(hostAddress);
        } else {
            str = null;
        }
        if (kotlin.text.l.G(h6, ':', false, 2, null)) {
            sb.append("[");
            sb.append(h6);
            sb.append("]");
        } else {
            sb.append(h6);
        }
        if (this.f188a.l().m() != this.f190c.getPort() || s5.h.a(h6, str)) {
            sb.append(":");
            sb.append(this.f188a.l().m());
        }
        if (!s5.h.a(h6, str)) {
            if (s5.h.a(this.f189b, Proxy.NO_PROXY)) {
                sb.append(" at ");
            } else {
                sb.append(" via proxy ");
            }
            if (str == null) {
                sb.append("<unresolved>");
            } else if (kotlin.text.l.G(str, ':', false, 2, null)) {
                sb.append("[");
                sb.append(str);
                sb.append("]");
            } else {
                sb.append(str);
            }
            sb.append(":");
            sb.append(this.f190c.getPort());
        }
        return sb.toString();
    }
}
