package va;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import va.v;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final v f34829a;

    /* renamed from: b, reason: collision with root package name */
    private final List f34830b;

    /* renamed from: c, reason: collision with root package name */
    private final List f34831c;

    /* renamed from: d, reason: collision with root package name */
    private final q f34832d;

    /* renamed from: e, reason: collision with root package name */
    private final SocketFactory f34833e;

    /* renamed from: f, reason: collision with root package name */
    private final SSLSocketFactory f34834f;

    /* renamed from: g, reason: collision with root package name */
    private final HostnameVerifier f34835g;

    /* renamed from: h, reason: collision with root package name */
    private final g f34836h;

    /* renamed from: i, reason: collision with root package name */
    private final b f34837i;

    /* renamed from: j, reason: collision with root package name */
    private final Proxy f34838j;

    /* renamed from: k, reason: collision with root package name */
    private final ProxySelector f34839k;

    public a(String str, int i10, q qVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, g gVar, b bVar, Proxy proxy, List list, List list2, ProxySelector proxySelector) {
        aa.k.f(str, "uriHost");
        aa.k.f(qVar, "dns");
        aa.k.f(socketFactory, "socketFactory");
        aa.k.f(bVar, "proxyAuthenticator");
        aa.k.f(list, "protocols");
        aa.k.f(list2, "connectionSpecs");
        aa.k.f(proxySelector, "proxySelector");
        this.f34832d = qVar;
        this.f34833e = socketFactory;
        this.f34834f = sSLSocketFactory;
        this.f34835g = hostnameVerifier;
        this.f34836h = gVar;
        this.f34837i = bVar;
        this.f34838j = proxy;
        this.f34839k = proxySelector;
        this.f34829a = new v.a().o(sSLSocketFactory != null ? "https" : "http").e(str).k(i10).a();
        this.f34830b = wa.c.Q(list);
        this.f34831c = wa.c.Q(list2);
    }

    public final g a() {
        return this.f34836h;
    }

    public final List b() {
        return this.f34831c;
    }

    public final q c() {
        return this.f34832d;
    }

    public final boolean d(a aVar) {
        aa.k.f(aVar, "that");
        return aa.k.a(this.f34832d, aVar.f34832d) && aa.k.a(this.f34837i, aVar.f34837i) && aa.k.a(this.f34830b, aVar.f34830b) && aa.k.a(this.f34831c, aVar.f34831c) && aa.k.a(this.f34839k, aVar.f34839k) && aa.k.a(this.f34838j, aVar.f34838j) && aa.k.a(this.f34834f, aVar.f34834f) && aa.k.a(this.f34835g, aVar.f34835g) && aa.k.a(this.f34836h, aVar.f34836h) && this.f34829a.m() == aVar.f34829a.m();
    }

    public final HostnameVerifier e() {
        return this.f34835g;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (aa.k.a(this.f34829a, aVar.f34829a) && d(aVar)) {
                return true;
            }
        }
        return false;
    }

    public final List f() {
        return this.f34830b;
    }

    public final Proxy g() {
        return this.f34838j;
    }

    public final b h() {
        return this.f34837i;
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.f34829a.hashCode()) * 31) + this.f34832d.hashCode()) * 31) + this.f34837i.hashCode()) * 31) + this.f34830b.hashCode()) * 31) + this.f34831c.hashCode()) * 31) + this.f34839k.hashCode()) * 31) + Objects.hashCode(this.f34838j)) * 31) + Objects.hashCode(this.f34834f)) * 31) + Objects.hashCode(this.f34835g)) * 31) + Objects.hashCode(this.f34836h);
    }

    public final ProxySelector i() {
        return this.f34839k;
    }

    public final SocketFactory j() {
        return this.f34833e;
    }

    public final SSLSocketFactory k() {
        return this.f34834f;
    }

    public final v l() {
        return this.f34829a;
    }

    public String toString() {
        StringBuilder sb2;
        Object obj;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Address{");
        sb3.append(this.f34829a.h());
        sb3.append(':');
        sb3.append(this.f34829a.m());
        sb3.append(", ");
        if (this.f34838j != null) {
            sb2 = new StringBuilder();
            sb2.append("proxy=");
            obj = this.f34838j;
        } else {
            sb2 = new StringBuilder();
            sb2.append("proxySelector=");
            obj = this.f34839k;
        }
        sb2.append(obj);
        sb3.append(sb2.toString());
        sb3.append("}");
        return sb3.toString();
    }
}
