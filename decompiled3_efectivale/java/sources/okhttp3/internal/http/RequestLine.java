package okhttp3.internal.http;

import a6.u;
import a6.y;
import java.net.Proxy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Metadata
/* loaded from: classes.dex */
public final class RequestLine {

    @NotNull
    public static final RequestLine INSTANCE = new RequestLine();

    private RequestLine() {
    }

    private final boolean includeAuthorityInRequestLine(y yVar, Proxy.Type type) {
        if (!yVar.h() && type == Proxy.Type.HTTP) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String get(@NotNull y yVar, @NotNull Proxy.Type type) {
        h.f(yVar, "request");
        h.f(type, "proxyType");
        StringBuilder sb = new StringBuilder();
        sb.append(yVar.i());
        sb.append(' ');
        RequestLine requestLine = INSTANCE;
        if (requestLine.includeAuthorityInRequestLine(yVar, type)) {
            sb.append(yVar.m());
        } else {
            sb.append(requestLine.requestPath(yVar.m()));
        }
        sb.append(" HTTP/1.1");
        return sb.toString();
    }

    @NotNull
    public final String requestPath(@NotNull u uVar) {
        h.f(uVar, "url");
        String c7 = uVar.c();
        String e6 = uVar.e();
        if (e6 != null) {
            return c7 + '?' + e6;
        }
        return c7;
    }
}
