package bb;

import com.google.common.net.HttpHeaders;
import ha.q;
import java.util.List;
import o9.o;
import va.b0;
import va.c0;
import va.d0;
import va.e0;
import va.m;
import va.n;
import va.w;
import va.y;

/* loaded from: classes3.dex */
public final class a implements w {

    /* renamed from: a, reason: collision with root package name */
    private final n f5273a;

    public a(n nVar) {
        aa.k.f(nVar, "cookieJar");
        this.f5273a = nVar;
    }

    private final String b(List list) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                o.o();
            }
            m mVar = (m) obj;
            if (i10 > 0) {
                sb2.append("; ");
            }
            sb2.append(mVar.e());
            sb2.append('=');
            sb2.append(mVar.g());
            i10 = i11;
        }
        String sb3 = sb2.toString();
        aa.k.e(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }

    @Override // va.w
    public d0 a(w.a aVar) {
        e0 a10;
        aa.k.f(aVar, "chain");
        b0 a11 = aVar.a();
        b0.a i10 = a11.i();
        c0 a12 = a11.a();
        if (a12 != null) {
            y b10 = a12.b();
            if (b10 != null) {
                i10.g(HttpHeaders.CONTENT_TYPE, b10.toString());
            }
            long a13 = a12.a();
            if (a13 != -1) {
                i10.g(HttpHeaders.CONTENT_LENGTH, String.valueOf(a13));
                i10.l(HttpHeaders.TRANSFER_ENCODING);
            } else {
                i10.g(HttpHeaders.TRANSFER_ENCODING, "chunked");
                i10.l(HttpHeaders.CONTENT_LENGTH);
            }
        }
        boolean z10 = false;
        if (a11.d(HttpHeaders.HOST) == null) {
            i10.g(HttpHeaders.HOST, wa.c.P(a11.j(), false, 1, null));
        }
        if (a11.d(HttpHeaders.CONNECTION) == null) {
            i10.g(HttpHeaders.CONNECTION, "Keep-Alive");
        }
        if (a11.d(HttpHeaders.ACCEPT_ENCODING) == null && a11.d(HttpHeaders.RANGE) == null) {
            i10.g(HttpHeaders.ACCEPT_ENCODING, "gzip");
            z10 = true;
        }
        List a14 = this.f5273a.a(a11.j());
        if (!a14.isEmpty()) {
            i10.g(HttpHeaders.COOKIE, b(a14));
        }
        if (a11.d(HttpHeaders.USER_AGENT) == null) {
            i10.g(HttpHeaders.USER_AGENT, "okhttp/4.9.0");
        }
        d0 b11 = aVar.b(i10.b());
        e.f(this.f5273a, a11.j(), b11.k());
        d0.a r10 = b11.r().r(a11);
        if (z10 && q.n("gzip", d0.j(b11, HttpHeaders.CONTENT_ENCODING, null, 2, null), true) && e.b(b11) && (a10 = b11.a()) != null) {
            kb.n nVar = new kb.n(a10.e());
            r10.k(b11.k().o().g(HttpHeaders.CONTENT_ENCODING).g(HttpHeaders.CONTENT_LENGTH).d());
            r10.b(new h(d0.j(b11, HttpHeaders.CONTENT_TYPE, null, 2, null), -1L, kb.q.d(nVar)));
        }
        return r10.c();
    }
}
