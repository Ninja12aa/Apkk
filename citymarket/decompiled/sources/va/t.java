package va;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public final class t {

    /* renamed from: e, reason: collision with root package name */
    public static final a f35110e = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final n9.h f35111a;

    /* renamed from: b, reason: collision with root package name */
    private final g0 f35112b;

    /* renamed from: c, reason: collision with root package name */
    private final i f35113c;

    /* renamed from: d, reason: collision with root package name */
    private final List f35114d;

    public static final class a {

        /* renamed from: va.t$a$a, reason: collision with other inner class name */
        static final class C0307a extends aa.l implements z9.a {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ List f35115b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0307a(List list) {
                super(0);
                this.f35115b = list;
            }

            @Override // z9.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List b() {
                return this.f35115b;
            }
        }

        static final class b extends aa.l implements z9.a {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ List f35116b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(List list) {
                super(0);
                this.f35116b = list;
            }

            @Override // z9.a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List b() {
                return this.f35116b;
            }
        }

        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        private final List c(Certificate[] certificateArr) {
            return certificateArr != null ? wa.c.t((Certificate[]) Arrays.copyOf(certificateArr, certificateArr.length)) : o9.o.h();
        }

        public final t a(SSLSession sSLSession) {
            List h10;
            aa.k.f(sSLSession, "$this$handshake");
            String cipherSuite = sSLSession.getCipherSuite();
            if (cipherSuite == null) {
                throw new IllegalStateException("cipherSuite == null".toString());
            }
            int hashCode = cipherSuite.hashCode();
            if (hashCode == 1019404634 ? cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") : hashCode == 1208658923 && cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
                throw new IOException("cipherSuite == " + cipherSuite);
            }
            i b10 = i.f35034s1.b(cipherSuite);
            String protocol = sSLSession.getProtocol();
            if (protocol == null) {
                throw new IllegalStateException("tlsVersion == null".toString());
            }
            if (aa.k.a("NONE", protocol)) {
                throw new IOException("tlsVersion == NONE");
            }
            g0 a10 = g0.f34975h.a(protocol);
            try {
                h10 = c(sSLSession.getPeerCertificates());
            } catch (SSLPeerUnverifiedException unused) {
                h10 = o9.o.h();
            }
            return new t(a10, b10, c(sSLSession.getLocalCertificates()), new b(h10));
        }

        public final t b(g0 g0Var, i iVar, List list, List list2) {
            aa.k.f(g0Var, "tlsVersion");
            aa.k.f(iVar, "cipherSuite");
            aa.k.f(list, "peerCertificates");
            aa.k.f(list2, "localCertificates");
            return new t(g0Var, iVar, wa.c.Q(list2), new C0307a(wa.c.Q(list)));
        }
    }

    static final class b extends aa.l implements z9.a {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ z9.a f35117b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(z9.a aVar) {
            super(0);
            this.f35117b = aVar;
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List b() {
            try {
                return (List) this.f35117b.b();
            } catch (SSLPeerUnverifiedException unused) {
                return o9.o.h();
            }
        }
    }

    public t(g0 g0Var, i iVar, List list, z9.a aVar) {
        n9.h a10;
        aa.k.f(g0Var, "tlsVersion");
        aa.k.f(iVar, "cipherSuite");
        aa.k.f(list, "localCertificates");
        aa.k.f(aVar, "peerCertificatesFn");
        this.f35112b = g0Var;
        this.f35113c = iVar;
        this.f35114d = list;
        a10 = n9.j.a(new b(aVar));
        this.f35111a = a10;
    }

    private final String b(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return ((X509Certificate) certificate).getSubjectDN().toString();
        }
        String type = certificate.getType();
        aa.k.e(type, "type");
        return type;
    }

    public final i a() {
        return this.f35113c;
    }

    public final List c() {
        return this.f35114d;
    }

    public final List d() {
        return (List) this.f35111a.getValue();
    }

    public final g0 e() {
        return this.f35112b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (tVar.f35112b == this.f35112b && aa.k.a(tVar.f35113c, this.f35113c) && aa.k.a(tVar.d(), d()) && aa.k.a(tVar.f35114d, this.f35114d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((527 + this.f35112b.hashCode()) * 31) + this.f35113c.hashCode()) * 31) + d().hashCode()) * 31) + this.f35114d.hashCode();
    }

    public String toString() {
        List d10 = d();
        ArrayList arrayList = new ArrayList(o9.p.p(d10, 10));
        Iterator it = d10.iterator();
        while (it.hasNext()) {
            arrayList.add(b((Certificate) it.next()));
        }
        String obj = arrayList.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Handshake{");
        sb2.append("tlsVersion=");
        sb2.append(this.f35112b);
        sb2.append(PolyshapeWriter.KEY_SEPERATOR);
        sb2.append("cipherSuite=");
        sb2.append(this.f35113c);
        sb2.append(PolyshapeWriter.KEY_SEPERATOR);
        sb2.append("peerCertificates=");
        sb2.append(obj);
        sb2.append(PolyshapeWriter.KEY_SEPERATOR);
        sb2.append("localCertificates=");
        List list = this.f35114d;
        ArrayList arrayList2 = new ArrayList(o9.p.p(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(b((Certificate) it2.next()));
        }
        sb2.append(arrayList2);
        sb2.append('}');
        return sb2.toString();
    }
}
