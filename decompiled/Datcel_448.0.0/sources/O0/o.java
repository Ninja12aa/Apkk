package O0;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.apache.tika.metadata.HttpHeaders;
import x4.AbstractC1451L;
import x4.AbstractC1484t;
import x4.C1443D;
import x4.C1447H;
import x4.C1452M;
import x4.C1453N;
import x4.C1486v;
import x4.C1488x;
import x4.i0;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final C1453N f4911a;

    static {
        new o(new D0.n(10));
    }

    public o(D0.n nVar) {
        C1453N c1453n;
        C1488x c1488x = (C1488x) ((C1452M) nVar.f1314b).f17500a;
        if (c1488x == null) {
            c1453n = C1443D.f17485f;
        } else {
            Collection entrySet = c1488x.entrySet();
            if (((AbstractCollection) entrySet).isEmpty()) {
                c1453n = C1443D.f17485f;
            } else {
                C1486v c1486v = (C1486v) entrySet;
                D0.k kVar = new D0.k(c1486v.f17607b.size(), 14);
                Iterator it = c1486v.iterator();
                int i9 = 0;
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    i0 f9 = ((C1447H) entry.getValue()).f();
                    kVar.o(key, f9);
                    i9 += f9.f17554d;
                }
                c1453n = new C1453N(kVar.f(), i9);
            }
        }
        this.f4911a = c1453n;
    }

    public static String a(String str) {
        return s8.k.g(str, "Accept") ? "Accept" : s8.k.g(str, "Allow") ? "Allow" : s8.k.g(str, "Authorization") ? "Authorization" : s8.k.g(str, "Bandwidth") ? "Bandwidth" : s8.k.g(str, "Blocksize") ? "Blocksize" : s8.k.g(str, "Cache-Control") ? "Cache-Control" : s8.k.g(str, "Connection") ? "Connection" : s8.k.g(str, "Content-Base") ? "Content-Base" : s8.k.g(str, HttpHeaders.CONTENT_ENCODING) ? HttpHeaders.CONTENT_ENCODING : s8.k.g(str, HttpHeaders.CONTENT_LANGUAGE) ? HttpHeaders.CONTENT_LANGUAGE : s8.k.g(str, HttpHeaders.CONTENT_LENGTH) ? HttpHeaders.CONTENT_LENGTH : s8.k.g(str, HttpHeaders.CONTENT_LOCATION) ? HttpHeaders.CONTENT_LOCATION : s8.k.g(str, HttpHeaders.CONTENT_TYPE) ? HttpHeaders.CONTENT_TYPE : s8.k.g(str, "CSeq") ? "CSeq" : s8.k.g(str, "Date") ? "Date" : s8.k.g(str, "Expires") ? "Expires" : s8.k.g(str, HttpHeaders.LOCATION) ? HttpHeaders.LOCATION : s8.k.g(str, "Proxy-Authenticate") ? "Proxy-Authenticate" : s8.k.g(str, "Proxy-Require") ? "Proxy-Require" : s8.k.g(str, "Public") ? "Public" : s8.k.g(str, "Range") ? "Range" : s8.k.g(str, "RTP-Info") ? "RTP-Info" : s8.k.g(str, "RTCP-Interval") ? "RTCP-Interval" : s8.k.g(str, "Scale") ? "Scale" : s8.k.g(str, "Session") ? "Session" : s8.k.g(str, "Speed") ? "Speed" : s8.k.g(str, "Supported") ? "Supported" : s8.k.g(str, "Timestamp") ? "Timestamp" : s8.k.g(str, "Transport") ? "Transport" : s8.k.g(str, "User-Agent") ? "User-Agent" : s8.k.g(str, "Via") ? "Via" : s8.k.g(str, "WWW-Authenticate") ? "WWW-Authenticate" : str;
    }

    public final String b(String str) {
        AbstractC1451L d4 = this.f4911a.d(a(str));
        if (d4.isEmpty()) {
            return null;
        }
        return (String) AbstractC1484t.j(d4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o) {
            return this.f4911a.equals(((o) obj).f4911a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4911a.hashCode();
    }
}
