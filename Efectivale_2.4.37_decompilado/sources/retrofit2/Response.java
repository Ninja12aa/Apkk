package retrofit2;

import a6.a0;
import a6.b0;
import a6.t;
import a6.x;
import a6.y;
import j$.util.Objects;
import javax.annotation.Nullable;
import retrofit2.OkHttpCall;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class Response<T> {

    @Nullable
    private final T body;

    @Nullable
    private final b0 errorBody;
    private final a0 rawResponse;

    private Response(a0 a0Var, @Nullable T t6, @Nullable b0 b0Var) {
        this.rawResponse = a0Var;
        this.body = t6;
        this.errorBody = b0Var;
    }

    public static <T> Response<T> error(int i6, b0 b0Var) {
        Objects.requireNonNull(b0Var, "body == null");
        if (i6 >= 400) {
            return error(b0Var, new a0.a().b(new OkHttpCall.NoContentResponseBody(b0Var.contentType(), b0Var.contentLength())).f(i6).l("Response.error()").o(x.f388g).q(new y.a().r("http://localhost/").a()).c());
        }
        throw new IllegalArgumentException("code < 400: " + i6);
    }

    public static <T> Response<T> success(@Nullable T t6) {
        return success(t6, new a0.a().f(200).l("OK").o(x.f388g).q(new y.a().r("http://localhost/").a()).c());
    }

    @Nullable
    public T body() {
        return this.body;
    }

    public int code() {
        return this.rawResponse.B();
    }

    @Nullable
    public b0 errorBody() {
        return this.errorBody;
    }

    public t headers() {
        return this.rawResponse.b0();
    }

    public boolean isSuccessful() {
        return this.rawResponse.d0();
    }

    public String message() {
        return this.rawResponse.f0();
    }

    public a0 raw() {
        return this.rawResponse;
    }

    public String toString() {
        return this.rawResponse.toString();
    }

    public static <T> Response<T> success(int i6, @Nullable T t6) {
        if (i6 >= 200 && i6 < 300) {
            return success(t6, new a0.a().f(i6).l("Response.success()").o(x.f388g).q(new y.a().r("http://localhost/").a()).c());
        }
        throw new IllegalArgumentException("code < 200 or >= 300: " + i6);
    }

    public static <T> Response<T> error(b0 b0Var, a0 a0Var) {
        Objects.requireNonNull(b0Var, "body == null");
        Objects.requireNonNull(a0Var, "rawResponse == null");
        if (!a0Var.d0()) {
            return new Response<>(a0Var, null, b0Var);
        }
        throw new IllegalArgumentException("rawResponse should not be successful response");
    }

    public static <T> Response<T> success(@Nullable T t6, t tVar) {
        Objects.requireNonNull(tVar, "headers == null");
        return success(t6, new a0.a().f(200).l("OK").o(x.f388g).j(tVar).q(new y.a().r("http://localhost/").a()).c());
    }

    public static <T> Response<T> success(@Nullable T t6, a0 a0Var) {
        Objects.requireNonNull(a0Var, "rawResponse == null");
        if (a0Var.d0()) {
            return new Response<>(a0Var, t6, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }
}
