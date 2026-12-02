package a6;

import a6.u;
import j$.util.Objects;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.Authenticator;
import okhttp3.Dns;
import okhttp3.internal._UtilJvmKt;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final Dns f81a;

    /* renamed from: b, reason: collision with root package name */
    private final SocketFactory f82b;

    /* renamed from: c, reason: collision with root package name */
    private final SSLSocketFactory f83c;

    /* renamed from: d, reason: collision with root package name */
    private final HostnameVerifier f84d;

    /* renamed from: e, reason: collision with root package name */
    private final e f85e;

    /* renamed from: f, reason: collision with root package name */
    private final Authenticator f86f;

    /* renamed from: g, reason: collision with root package name */
    private final Proxy f87g;

    /* renamed from: h, reason: collision with root package name */
    private final ProxySelector f88h;

    /* renamed from: i, reason: collision with root package name */
    private final u f89i;

    /* renamed from: j, reason: collision with root package name */
    private final List f90j;

    /* renamed from: k, reason: collision with root package name */
    private final List f91k;

    public a(String str, int i6, Dns dns, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, e eVar, Authenticator authenticator, Proxy proxy, List list, List list2, ProxySelector proxySelector) {
        s5.h.f(str, "uriHost");
        s5.h.f(dns, "dns");
        s5.h.f(socketFactory, "socketFactory");
        s5.h.f(authenticator, "proxyAuthenticator");
        s5.h.f(list, "protocols");
        s5.h.f(list2, "connectionSpecs");
        s5.h.f(proxySelector, "proxySelector");
        this.f81a = dns;
        this.f82b = socketFactory;
        this.f83c = sSLSocketFactory;
        this.f84d = hostnameVerifier;
        this.f85e = eVar;
        this.f86f = authenticator;
        this.f87g = proxy;
        this.f88h = proxySelector;
        this.f89i = new u.a().s(sSLSocketFactory != null ? "https" : "http").g(str).n(i6).c();
        this.f90j = _UtilJvmKt.toImmutableList(list);
        this.f91k = _UtilJvmKt.toImmutableList(list2);
    }

    public final e a() {
        return this.f85e;
    }

    public final List b() {
        return this.f91k;
    }

    public final Dns c() {
        return this.f81a;
    }

    public final boolean d(a aVar) {
        s5.h.f(aVar, "that");
        if (s5.h.a(this.f81a, aVar.f81a) && s5.h.a(this.f86f, aVar.f86f) && s5.h.a(this.f90j, aVar.f90j) && s5.h.a(this.f91k, aVar.f91k) && s5.h.a(this.f88h, aVar.f88h) && s5.h.a(this.f87g, aVar.f87g) && s5.h.a(this.f83c, aVar.f83c) && s5.h.a(this.f84d, aVar.f84d) && s5.h.a(this.f85e, aVar.f85e) && this.f89i.m() == aVar.f89i.m()) {
            return true;
        }
        return false;
    }

    public final HostnameVerifier e() {
        return this.f84d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (s5.h.a(this.f89i, aVar.f89i) && d(aVar)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final List f() {
        return this.f90j;
    }

    public final Proxy g() {
        return this.f87g;
    }

    public final Authenticator h() {
        return this.f86f;
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.f89i.hashCode()) * 31) + this.f81a.hashCode()) * 31) + this.f86f.hashCode()) * 31) + this.f90j.hashCode()) * 31) + this.f91k.hashCode()) * 31) + this.f88h.hashCode()) * 31) + Objects.hashCode(this.f87g)) * 31) + Objects.hashCode(this.f83c)) * 31) + Objects.hashCode(this.f84d)) * 31) + Objects.hashCode(this.f85e);
    }

    public final ProxySelector i() {
        return this.f88h;
    }

    public final SocketFactory j() {
        return this.f82b;
    }

    public final SSLSocketFactory k() {
        return this.f83c;
    }

    public final u l() {
        return this.f89i;
    }

    public String toString() {
        StringBuilder sb;
        Object obj;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Address{");
        sb2.append(this.f89i.h());
        sb2.append(':');
        sb2.append(this.f89i.m());
        sb2.append(", ");
        if (this.f87g != null) {
            sb = new StringBuilder();
            sb.append("proxy=");
            obj = this.f87g;
        } else {
            sb = new StringBuilder();
            sb.append("proxySelector=");
            obj = this.f88h;
        }
        sb.append(obj);
        sb2.append(sb.toString());
        sb2.append('}');
        return sb2.toString();
    }
}
