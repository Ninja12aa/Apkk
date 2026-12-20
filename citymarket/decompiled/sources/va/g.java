package va;

import java.security.Principal;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import kb.i;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    private final Set f34960a;

    /* renamed from: b, reason: collision with root package name */
    private final ib.c f34961b;

    /* renamed from: d, reason: collision with root package name */
    public static final b f34959d = new b(null);

    /* renamed from: c, reason: collision with root package name */
    public static final g f34958c = new a().b();

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final List f34962a = new ArrayList();

        public final a a(String str, String... strArr) {
            aa.k.f(str, "pattern");
            aa.k.f(strArr, "pins");
            for (String str2 : strArr) {
                this.f34962a.add(new c(str, str2));
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final g b() {
            Set X;
            X = o9.w.X(this.f34962a);
            return new g(X, null, 2, 0 == true ? 1 : 0);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(aa.g gVar) {
            this();
        }

        public final String a(Certificate certificate) {
            aa.k.f(certificate, "certificate");
            if (!(certificate instanceof X509Certificate)) {
                throw new IllegalArgumentException("Certificate pinning requires X509 certificates".toString());
            }
            return "sha256/" + c((X509Certificate) certificate).a();
        }

        public final kb.i b(X509Certificate x509Certificate) {
            aa.k.f(x509Certificate, "$this$sha1Hash");
            i.a aVar = kb.i.f30244e;
            PublicKey publicKey = x509Certificate.getPublicKey();
            aa.k.e(publicKey, "publicKey");
            byte[] encoded = publicKey.getEncoded();
            aa.k.e(encoded, "publicKey.encoded");
            return i.a.f(aVar, encoded, 0, 0, 3, null).r();
        }

        public final kb.i c(X509Certificate x509Certificate) {
            aa.k.f(x509Certificate, "$this$sha256Hash");
            i.a aVar = kb.i.f30244e;
            PublicKey publicKey = x509Certificate.getPublicKey();
            aa.k.e(publicKey, "publicKey");
            byte[] encoded = publicKey.getEncoded();
            aa.k.e(encoded, "publicKey.encoded");
            return i.a.f(aVar, encoded, 0, 0, 3, null).s();
        }
    }

    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        private final String f34963a;

        /* renamed from: b, reason: collision with root package name */
        private final String f34964b;

        /* renamed from: c, reason: collision with root package name */
        private final kb.i f34965c;

        public c(String str, String str2) {
            kb.i a10;
            aa.k.f(str, "pattern");
            aa.k.f(str2, "pin");
            if (!((ha.q.B(str, "*.", false, 2, null) && ha.r.R(str, "*", 1, false, 4, null) == -1) || (ha.q.B(str, "**.", false, 2, null) && ha.r.R(str, "*", 2, false, 4, null) == -1) || ha.r.R(str, "*", 0, false, 6, null) == -1)) {
                throw new IllegalArgumentException(("Unexpected pattern: " + str).toString());
            }
            String e10 = wa.a.e(str);
            if (e10 == null) {
                throw new IllegalArgumentException("Invalid pattern: " + str);
            }
            this.f34963a = e10;
            if (ha.q.B(str2, "sha1/", false, 2, null)) {
                this.f34964b = "sha1";
                i.a aVar = kb.i.f30244e;
                String substring = str2.substring(5);
                aa.k.e(substring, "(this as java.lang.String).substring(startIndex)");
                a10 = aVar.a(substring);
                if (a10 == null) {
                    throw new IllegalArgumentException("Invalid pin hash: " + str2);
                }
            } else {
                if (!ha.q.B(str2, "sha256/", false, 2, null)) {
                    throw new IllegalArgumentException("pins must start with 'sha256/' or 'sha1/': " + str2);
                }
                this.f34964b = "sha256";
                i.a aVar2 = kb.i.f30244e;
                String substring2 = str2.substring(7);
                aa.k.e(substring2, "(this as java.lang.String).substring(startIndex)");
                a10 = aVar2.a(substring2);
                if (a10 == null) {
                    throw new IllegalArgumentException("Invalid pin hash: " + str2);
                }
            }
            this.f34965c = a10;
        }

        public final kb.i a() {
            return this.f34965c;
        }

        public final String b() {
            return this.f34964b;
        }

        public final boolean c(String str) {
            aa.k.f(str, "hostname");
            if (ha.q.B(this.f34963a, "**.", false, 2, null)) {
                int length = this.f34963a.length() - 3;
                int length2 = str.length() - length;
                if (!ha.h.s(str, str.length() - length, this.f34963a, 3, length, false, 16, null)) {
                    return false;
                }
                if (length2 != 0 && str.charAt(length2 - 1) != '.') {
                    return false;
                }
            } else {
                if (!ha.q.B(this.f34963a, "*.", false, 2, null)) {
                    return aa.k.a(str, this.f34963a);
                }
                int length3 = this.f34963a.length() - 1;
                int length4 = str.length() - length3;
                if (!ha.h.s(str, str.length() - length3, this.f34963a, 1, length3, false, 16, null) || ha.r.W(str, '.', length4 - 1, false, 4, null) != -1) {
                    return false;
                }
            }
            return true;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return ((aa.k.a(this.f34963a, cVar.f34963a) ^ true) || (aa.k.a(this.f34964b, cVar.f34964b) ^ true) || (aa.k.a(this.f34965c, cVar.f34965c) ^ true)) ? false : true;
        }

        public int hashCode() {
            return (((this.f34963a.hashCode() * 31) + this.f34964b.hashCode()) * 31) + this.f34965c.hashCode();
        }

        public String toString() {
            return this.f34964b + '/' + this.f34965c.a();
        }
    }

    static final class d extends aa.l implements z9.a {

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f34967c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f34968d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(List list, String str) {
            super(0);
            this.f34967c = list;
            this.f34968d = str;
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List b() {
            List list;
            ib.c d10 = g.this.d();
            if (d10 == null || (list = d10.a(this.f34967c, this.f34968d)) == null) {
                list = this.f34967c;
            }
            List<Certificate> list2 = list;
            ArrayList arrayList = new ArrayList(o9.p.p(list2, 10));
            for (Certificate certificate : list2) {
                if (certificate == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                }
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    public g(Set set, ib.c cVar) {
        aa.k.f(set, "pins");
        this.f34960a = set;
        this.f34961b = cVar;
    }

    public final void a(String str, List list) {
        aa.k.f(str, "hostname");
        aa.k.f(list, "peerCertificates");
        b(str, new d(list, str));
    }

    public final void b(String str, z9.a aVar) {
        aa.k.f(str, "hostname");
        aa.k.f(aVar, "cleanedPeerCertificatesFn");
        List<c> c10 = c(str);
        if (c10.isEmpty()) {
            return;
        }
        List<X509Certificate> list = (List) aVar.b();
        for (X509Certificate x509Certificate : list) {
            kb.i iVar = null;
            kb.i iVar2 = null;
            for (c cVar : c10) {
                String b10 = cVar.b();
                int hashCode = b10.hashCode();
                if (hashCode != -903629273) {
                    if (hashCode == 3528965 && b10.equals("sha1")) {
                        if (iVar2 == null) {
                            iVar2 = f34959d.b(x509Certificate);
                        }
                        if (aa.k.a(cVar.a(), iVar2)) {
                            return;
                        }
                    }
                    throw new AssertionError("unsupported hashAlgorithm: " + cVar.b());
                }
                if (!b10.equals("sha256")) {
                    throw new AssertionError("unsupported hashAlgorithm: " + cVar.b());
                }
                if (iVar == null) {
                    iVar = f34959d.c(x509Certificate);
                }
                if (aa.k.a(cVar.a(), iVar)) {
                    return;
                }
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Certificate pinning failure!");
        sb2.append("\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : list) {
            sb2.append("\n    ");
            sb2.append(f34959d.a(x509Certificate2));
            sb2.append(": ");
            Principal subjectDN = x509Certificate2.getSubjectDN();
            aa.k.e(subjectDN, "element.subjectDN");
            sb2.append(subjectDN.getName());
        }
        sb2.append("\n  Pinned certificates for ");
        sb2.append(str);
        sb2.append(":");
        for (c cVar2 : c10) {
            sb2.append("\n    ");
            sb2.append(cVar2);
        }
        String sb3 = sb2.toString();
        aa.k.e(sb3, "StringBuilder().apply(builderAction).toString()");
        throw new SSLPeerUnverifiedException(sb3);
    }

    public final List c(String str) {
        aa.k.f(str, "hostname");
        Set set = this.f34960a;
        List h10 = o9.o.h();
        for (Object obj : set) {
            if (((c) obj).c(str)) {
                if (h10.isEmpty()) {
                    h10 = new ArrayList();
                }
                aa.y.b(h10).add(obj);
            }
        }
        return h10;
    }

    public final ib.c d() {
        return this.f34961b;
    }

    public final g e(ib.c cVar) {
        aa.k.f(cVar, "certificateChainCleaner");
        return aa.k.a(this.f34961b, cVar) ? this : new g(this.f34960a, cVar);
    }

    public boolean equals(Object obj) {
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (aa.k.a(gVar.f34960a, this.f34960a) && aa.k.a(gVar.f34961b, this.f34961b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (1517 + this.f34960a.hashCode()) * 41;
        ib.c cVar = this.f34961b;
        return hashCode + (cVar != null ? cVar.hashCode() : 0);
    }

    public /* synthetic */ g(Set set, ib.c cVar, int i10, aa.g gVar) {
        this(set, (i10 & 2) != 0 ? null : cVar);
    }
}
