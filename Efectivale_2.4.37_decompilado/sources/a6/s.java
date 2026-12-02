package a6;

import a6.s;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import okhttp3.internal._UtilJvmKt;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: e, reason: collision with root package name */
    public static final a f332e = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final d0 f333a;

    /* renamed from: b, reason: collision with root package name */
    private final g f334b;

    /* renamed from: c, reason: collision with root package name */
    private final List f335c;

    /* renamed from: d, reason: collision with root package name */
    private final Lazy f336d;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {
        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        public final s c(d0 d0Var, g gVar, List list, List list2) {
            s5.h.f(d0Var, "tlsVersion");
            s5.h.f(gVar, "cipherSuite");
            s5.h.f(list, "peerCertificates");
            s5.h.f(list2, "localCertificates");
            final List immutableList = _UtilJvmKt.toImmutableList(list);
            return new s(d0Var, gVar, _UtilJvmKt.toImmutableList(list2), new Function0() { // from class: a6.q
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    List e6;
                    e6 = s.a.e(immutableList);
                    return e6;
                }
            });
        }

        public final s d(SSLSession sSLSession) {
            final List j6;
            s5.h.f(sSLSession, "<this>");
            String cipherSuite = sSLSession.getCipherSuite();
            if (cipherSuite != null) {
                if (!s5.h.a(cipherSuite, "TLS_NULL_WITH_NULL_NULL") && !s5.h.a(cipherSuite, "SSL_NULL_WITH_NULL_NULL")) {
                    g b7 = g.f212b.b(cipherSuite);
                    String protocol = sSLSession.getProtocol();
                    if (protocol != null) {
                        if (!s5.h.a("NONE", protocol)) {
                            d0 a7 = d0.f194e.a(protocol);
                            try {
                                j6 = _UtilJvmKt.toImmutableList(sSLSession.getPeerCertificates());
                            } catch (SSLPeerUnverifiedException unused) {
                                j6 = kotlin.collections.m.j();
                            }
                            return new s(a7, b7, _UtilJvmKt.toImmutableList(sSLSession.getLocalCertificates()), new Function0() { // from class: a6.r
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    List f6;
                                    f6 = s.a.f(j6);
                                    return f6;
                                }
                            });
                        }
                        throw new IOException("tlsVersion == NONE");
                    }
                    throw new IllegalStateException("tlsVersion == null");
                }
                throw new IOException("cipherSuite == " + cipherSuite);
            }
            throw new IllegalStateException("cipherSuite == null");
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List e(List list) {
            return list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List f(List list) {
            return list;
        }
    }

    public s(d0 d0Var, g gVar, List list, final Function0 function0) {
        s5.h.f(d0Var, "tlsVersion");
        s5.h.f(gVar, "cipherSuite");
        s5.h.f(list, "localCertificates");
        s5.h.f(function0, "peerCertificatesFn");
        this.f333a = d0Var;
        this.f334b = gVar;
        this.f335c = list;
        this.f336d = g5.h.a(new Function0() { // from class: a6.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List f6;
                f6 = s.f(Function0.this);
                return f6;
            }
        });
    }

    private final String c(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return ((X509Certificate) certificate).getSubjectDN().toString();
        }
        String type = certificate.getType();
        s5.h.e(type, "getType(...)");
        return type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List f(Function0 function0) {
        try {
            return (List) function0.invoke();
        } catch (SSLPeerUnverifiedException unused) {
            return kotlin.collections.m.j();
        }
    }

    public final g b() {
        return this.f334b;
    }

    public final List d() {
        return this.f335c;
    }

    public final List e() {
        return (List) this.f336d.getValue();
    }

    public boolean equals(Object obj) {
        if (obj instanceof s) {
            s sVar = (s) obj;
            if (sVar.f333a == this.f333a && s5.h.a(sVar.f334b, this.f334b) && s5.h.a(sVar.e(), e()) && s5.h.a(sVar.f335c, this.f335c)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final d0 g() {
        return this.f333a;
    }

    public int hashCode() {
        return ((((((527 + this.f333a.hashCode()) * 31) + this.f334b.hashCode()) * 31) + e().hashCode()) * 31) + this.f335c.hashCode();
    }

    public String toString() {
        List e6 = e();
        ArrayList arrayList = new ArrayList(kotlin.collections.m.t(e6, 10));
        Iterator it = e6.iterator();
        while (it.hasNext()) {
            arrayList.add(c((Certificate) it.next()));
        }
        String obj = arrayList.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("Handshake{tlsVersion=");
        sb.append(this.f333a);
        sb.append(" cipherSuite=");
        sb.append(this.f334b);
        sb.append(" peerCertificates=");
        sb.append(obj);
        sb.append(" localCertificates=");
        List list = this.f335c;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.m.t(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(c((Certificate) it2.next()));
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }
}
