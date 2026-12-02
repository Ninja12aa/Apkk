package okhttp3.internal.http;

import a6.a0;
import a6.b0;
import a6.l;
import a6.v;
import a6.y;
import a6.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.m;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.CookieJar;
import okhttp3.Interceptor;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okio.j0;
import okio.q;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class BridgeInterceptor implements Interceptor {

    @NotNull
    private final CookieJar cookieJar;

    public BridgeInterceptor(@NotNull CookieJar cookieJar) {
        h.f(cookieJar, "cookieJar");
        this.cookieJar = cookieJar;
    }

    private final String cookieHeader(List<l> list) {
        StringBuilder sb = new StringBuilder();
        int i6 = 0;
        for (Object obj : list) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                m.s();
            }
            l lVar = (l) obj;
            if (i6 > 0) {
                sb.append("; ");
            }
            sb.append(lVar.e());
            sb.append('=');
            sb.append(lVar.g());
            i6 = i7;
        }
        return sb.toString();
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public a0 intercept(@NotNull Interceptor.Chain chain) {
        b0 c7;
        h.f(chain, "chain");
        y request = chain.request();
        y.a j6 = request.j();
        z a7 = request.a();
        if (a7 != null) {
            v contentType = a7.contentType();
            if (contentType != null) {
                j6.k("Content-Type", contentType.toString());
            }
            long contentLength = a7.contentLength();
            if (contentLength != -1) {
                j6.k("Content-Length", String.valueOf(contentLength));
                j6.n("Transfer-Encoding");
            } else {
                j6.k("Transfer-Encoding", "chunked");
                j6.n("Content-Length");
            }
        }
        boolean z6 = false;
        if (request.e("Host") == null) {
            j6.k("Host", _UtilJvmKt.toHostHeader$default(request.m(), false, 1, null));
        }
        if (request.e("Connection") == null) {
            j6.k("Connection", "Keep-Alive");
        }
        if (request.e("Accept-Encoding") == null && request.e("Range") == null) {
            j6.k("Accept-Encoding", "gzip");
            z6 = true;
        }
        List b7 = this.cookieJar.b(request.m());
        if (!b7.isEmpty()) {
            j6.k("Cookie", cookieHeader(b7));
        }
        if (request.e("User-Agent") == null) {
            j6.k("User-Agent", _UtilCommonKt.USER_AGENT);
        }
        y a8 = j6.a();
        a0 proceed = chain.proceed(a8);
        HttpHeaders.receiveHeaders(this.cookieJar, a8.m(), proceed.b0());
        a0.a q6 = proceed.t0().q(a8);
        if (z6 && kotlin.text.l.r("gzip", a0.W(proceed, "Content-Encoding", null, 2, null), true) && HttpHeaders.promisesBody(proceed) && (c7 = proceed.c()) != null) {
            q qVar = new q(c7.source());
            q6.j(proceed.b0().d().h("Content-Encoding").h("Content-Length").e());
            q6.b(new RealResponseBody(a0.W(proceed, "Content-Type", null, 2, null), -1L, j0.c(qVar)));
        }
        return q6.c();
    }
}
