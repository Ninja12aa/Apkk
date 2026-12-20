package va;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* loaded from: classes3.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    private final a f34955a;

    /* renamed from: b, reason: collision with root package name */
    private final Proxy f34956b;

    /* renamed from: c, reason: collision with root package name */
    private final InetSocketAddress f34957c;

    public f0(a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        aa.k.f(aVar, "address");
        aa.k.f(proxy, "proxy");
        aa.k.f(inetSocketAddress, "socketAddress");
        this.f34955a = aVar;
        this.f34956b = proxy;
        this.f34957c = inetSocketAddress;
    }

    public final a a() {
        return this.f34955a;
    }

    public final Proxy b() {
        return this.f34956b;
    }

    public final boolean c() {
        return this.f34955a.k() != null && this.f34956b.type() == Proxy.Type.HTTP;
    }

    public final InetSocketAddress d() {
        return this.f34957c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof f0) {
            f0 f0Var = (f0) obj;
            if (aa.k.a(f0Var.f34955a, this.f34955a) && aa.k.a(f0Var.f34956b, this.f34956b) && aa.k.a(f0Var.f34957c, this.f34957c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((527 + this.f34955a.hashCode()) * 31) + this.f34956b.hashCode()) * 31) + this.f34957c.hashCode();
    }

    public String toString() {
        return "Route{" + this.f34957c + '}';
    }
}
