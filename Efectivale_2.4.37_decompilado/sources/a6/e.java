package a6;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.functions.Function0;
import okhttp3.internal.tls.CertificateChainCleaner;
import okio.f;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: c, reason: collision with root package name */
    public static final b f203c = new b(null);

    /* renamed from: d, reason: collision with root package name */
    public static final e f204d = new a().a();

    /* renamed from: a, reason: collision with root package name */
    private final Set f205a;

    /* renamed from: b, reason: collision with root package name */
    private final CertificateChainCleaner f206b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final List f207a = new ArrayList();

        /* JADX WARN: Multi-variable type inference failed */
        public final e a() {
            return new e(kotlin.collections.m.X(this.f207a), null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {
        public /* synthetic */ b(s5.f fVar) {
            this();
        }

        public final String a(Certificate certificate) {
            s5.h.f(certificate, "certificate");
            if (certificate instanceof X509Certificate) {
                return "sha256/" + b((X509Certificate) certificate).a();
            }
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
        }

        public final okio.f b(X509Certificate x509Certificate) {
            s5.h.f(x509Certificate, "<this>");
            f.a aVar = okio.f.f14177g;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            s5.h.e(encoded, "getEncoded(...)");
            return f.a.g(aVar, encoded, 0, 0, 3, null).y();
        }

        private b() {
        }
    }

    public e(Set set, CertificateChainCleaner certificateChainCleaner) {
        s5.h.f(set, "pins");
        this.f205a = set;
        this.f206b = certificateChainCleaner;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List c(e eVar, List list, String str) {
        List<Certificate> clean;
        CertificateChainCleaner certificateChainCleaner = eVar.f206b;
        if (certificateChainCleaner != null && (clean = certificateChainCleaner.clean(list, str)) != null) {
            list = clean;
        }
        List<Certificate> list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.m.t(list2, 10));
        for (Certificate certificate : list2) {
            s5.h.d(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            arrayList.add((X509Certificate) certificate);
        }
        return arrayList;
    }

    public final void b(final String str, final List list) {
        s5.h.f(str, "hostname");
        s5.h.f(list, "peerCertificates");
        d(str, new Function0() { // from class: a6.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List c7;
                c7 = e.c(e.this, list, str);
                return c7;
            }
        });
    }

    public final void d(String str, Function0 function0) {
        s5.h.f(str, "hostname");
        s5.h.f(function0, "cleanedPeerCertificatesFn");
        List e6 = e(str);
        if (e6.isEmpty()) {
            return;
        }
        List<X509Certificate> list = (List) function0.invoke();
        for (X509Certificate x509Certificate : list) {
            Iterator it = e6.iterator();
            if (it.hasNext()) {
                android.support.v4.media.session.a.a(it.next());
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Certificate pinning failure!");
        sb.append("\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : list) {
            sb.append("\n    ");
            sb.append(f203c.a(x509Certificate2));
            sb.append(": ");
            sb.append(x509Certificate2.getSubjectDN().getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(":");
        Iterator it2 = e6.iterator();
        while (it2.hasNext()) {
            android.support.v4.media.session.a.a(it2.next());
            sb.append("\n    ");
            sb.append((Object) null);
        }
        throw new SSLPeerUnverifiedException(sb.toString());
    }

    public final List e(String str) {
        s5.h.f(str, "hostname");
        Set set = this.f205a;
        List j6 = kotlin.collections.m.j();
        Iterator it = set.iterator();
        if (!it.hasNext()) {
            return j6;
        }
        android.support.v4.media.session.a.a(it.next());
        throw null;
    }

    public boolean equals(Object obj) {
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (s5.h.a(eVar.f205a, this.f205a) && s5.h.a(eVar.f206b, this.f206b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final CertificateChainCleaner f() {
        return this.f206b;
    }

    public final e g(CertificateChainCleaner certificateChainCleaner) {
        s5.h.f(certificateChainCleaner, "certificateChainCleaner");
        if (s5.h.a(this.f206b, certificateChainCleaner)) {
            return this;
        }
        return new e(this.f205a, certificateChainCleaner);
    }

    public int hashCode() {
        int i6;
        int hashCode = (1517 + this.f205a.hashCode()) * 41;
        CertificateChainCleaner certificateChainCleaner = this.f206b;
        if (certificateChainCleaner != null) {
            i6 = certificateChainCleaner.hashCode();
        } else {
            i6 = 0;
        }
        return hashCode + i6;
    }

    public /* synthetic */ e(Set set, CertificateChainCleaner certificateChainCleaner, int i6, s5.f fVar) {
        this(set, (i6 & 2) != 0 ? null : certificateChainCleaner);
    }
}
