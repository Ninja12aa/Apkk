package ib;

import aa.k;
import ha.q;
import ha.r;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import o9.o;
import o9.w;

/* loaded from: classes3.dex */
public final class d implements HostnameVerifier {

    /* renamed from: a, reason: collision with root package name */
    public static final d f29465a = new d();

    private d() {
    }

    private final List b(X509Certificate x509Certificate, int i10) {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return o.h();
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && !(!k.a(list.get(0), Integer.valueOf(i10))) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return o.h();
        }
    }

    private final boolean d(String str, String str2) {
        boolean G;
        if (str == null || str.length() == 0 || q.B(str, ".", false, 2, null) || q.m(str, "..", false, 2, null) || str2 == null || str2.length() == 0 || q.B(str2, ".", false, 2, null) || q.m(str2, "..", false, 2, null)) {
            return false;
        }
        if (!q.m(str, ".", false, 2, null)) {
            str = str + ".";
        }
        String str3 = str;
        if (!q.m(str2, ".", false, 2, null)) {
            str2 = str2 + ".";
        }
        Locale locale = Locale.US;
        k.e(locale, "Locale.US");
        if (str2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = str2.toLowerCase(locale);
        k.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        G = r.G(lowerCase, "*", false, 2, null);
        if (!G) {
            return k.a(str3, lowerCase);
        }
        if (!q.B(lowerCase, "*.", false, 2, null) || r.Q(lowerCase, '*', 1, false, 4, null) != -1 || str3.length() < lowerCase.length() || k.a("*.", lowerCase)) {
            return false;
        }
        String substring = lowerCase.substring(1);
        k.e(substring, "(this as java.lang.String).substring(startIndex)");
        if (!q.m(str3, substring, false, 2, null)) {
            return false;
        }
        int length = str3.length() - substring.length();
        return length <= 0 || r.W(str3, '.', length + (-1), false, 4, null) == -1;
    }

    private final boolean e(String str, X509Certificate x509Certificate) {
        Locale locale = Locale.US;
        k.e(locale, "Locale.US");
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = str.toLowerCase(locale);
        k.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        List b10 = b(x509Certificate, 2);
        if ((b10 instanceof Collection) && b10.isEmpty()) {
            return false;
        }
        Iterator it = b10.iterator();
        while (it.hasNext()) {
            if (f29465a.d(lowerCase, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    private final boolean f(String str, X509Certificate x509Certificate) {
        String e10 = wa.a.e(str);
        List b10 = b(x509Certificate, 7);
        if ((b10 instanceof Collection) && b10.isEmpty()) {
            return false;
        }
        Iterator it = b10.iterator();
        while (it.hasNext()) {
            if (k.a(e10, wa.a.e((String) it.next()))) {
                return true;
            }
        }
        return false;
    }

    public final List a(X509Certificate x509Certificate) {
        List K;
        k.f(x509Certificate, "certificate");
        K = w.K(b(x509Certificate, 7), b(x509Certificate, 2));
        return K;
    }

    public final boolean c(String str, X509Certificate x509Certificate) {
        k.f(str, "host");
        k.f(x509Certificate, "certificate");
        return wa.c.f(str) ? f(str, x509Certificate) : e(str, x509Certificate);
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        k.f(str, "host");
        k.f(sSLSession, "session");
        try {
            Certificate certificate = sSLSession.getPeerCertificates()[0];
            if (certificate != null) {
                return c(str, (X509Certificate) certificate);
            }
            throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
        } catch (SSLException unused) {
            return false;
        }
    }
}
