package okhttp3.internal.http;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class HttpMethod {

    @NotNull
    public static final HttpMethod INSTANCE = new HttpMethod();

    private HttpMethod() {
    }

    @JvmStatic
    public static final boolean invalidatesCache(@NotNull String str) {
        h.f(str, "method");
        if (!h.a(str, "POST") && !h.a(str, "PATCH") && !h.a(str, "PUT") && !h.a(str, "DELETE") && !h.a(str, "MOVE")) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean permitsRequestBody(@NotNull String str) {
        h.f(str, "method");
        if (!h.a(str, "GET") && !h.a(str, "HEAD")) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean requiresRequestBody(@NotNull String str) {
        h.f(str, "method");
        if (!h.a(str, "POST") && !h.a(str, "PUT") && !h.a(str, "PATCH") && !h.a(str, "PROPPATCH") && !h.a(str, "QUERY") && !h.a(str, "REPORT")) {
            return false;
        }
        return true;
    }

    public final boolean isCacheable(@NotNull String str) {
        h.f(str, "requestMethod");
        if (!h.a(str, "GET") && !h.a(str, "QUERY")) {
            return false;
        }
        return true;
    }

    public final boolean redirectsToGet(@NotNull String str) {
        h.f(str, "method");
        return !h.a(str, "PROPFIND");
    }

    public final boolean redirectsWithBody(@NotNull String str) {
        h.f(str, "method");
        return h.a(str, "PROPFIND");
    }
}
