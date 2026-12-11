package expo.modules.fetch;

import com.google.common.net.HttpHeaders;
import com.squareup.zstd.okio.OkioZstd;
import io.sentry.protocol.Response;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.GzipSource;
import okio.Okio;
import org.brotli.dec.BrotliInputStream;

/* compiled from: TransparentCompressionInterceptor.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0015\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Lexpo/modules/fetch/TransparentCompressionInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "uncompress", Response.TYPE, "uncompress$expo_release", "expo_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class TransparentCompressionInterceptor implements Interceptor {
    public static final TransparentCompressionInterceptor INSTANCE = new TransparentCompressionInterceptor();

    private TransparentCompressionInterceptor() {
    }

    @Override // okhttp3.Interceptor
    public okhttp3.Response intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        if (request.header(HttpHeaders.ACCEPT_ENCODING) == null) {
            request = request.newBuilder().header(HttpHeaders.ACCEPT_ENCODING, "zstd, br, gzip").build();
        }
        return uncompress$expo_release(chain.proceed(request));
    }

    public final okhttp3.Response uncompress$expo_release(okhttp3.Response response) {
        ResponseBody body;
        String header$default;
        BufferedSource buffer;
        Intrinsics.checkNotNullParameter(response, "response");
        if (okhttp3.internal.http.HttpHeaders.promisesBody(response) && (body = response.body()) != null && (header$default = okhttp3.Response.header$default(response, HttpHeaders.CONTENT_ENCODING, null, 2, null)) != null) {
            String lowerCase = header$default.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            int hashCode = lowerCase.hashCode();
            if (hashCode != 3152) {
                if (hashCode != 3189082) {
                    if (hashCode == 3748713 && lowerCase.equals("zstd")) {
                        buffer = Okio.buffer(OkioZstd.zstdDecompress(body.getSource()));
                        return response.newBuilder().removeHeader(HttpHeaders.CONTENT_ENCODING).removeHeader(HttpHeaders.CONTENT_LENGTH).body(ResponseBody.INSTANCE.create(buffer, body.get$contentType(), -1L)).build();
                    }
                } else if (lowerCase.equals("gzip")) {
                    buffer = Okio.buffer(new GzipSource(body.getSource()));
                    return response.newBuilder().removeHeader(HttpHeaders.CONTENT_ENCODING).removeHeader(HttpHeaders.CONTENT_LENGTH).body(ResponseBody.INSTANCE.create(buffer, body.get$contentType(), -1L)).build();
                }
            } else if (lowerCase.equals("br")) {
                buffer = Okio.buffer(Okio.source(new BrotliInputStream(body.getSource().inputStream())));
                return response.newBuilder().removeHeader(HttpHeaders.CONTENT_ENCODING).removeHeader(HttpHeaders.CONTENT_LENGTH).body(ResponseBody.INSTANCE.create(buffer, body.get$contentType(), -1L)).build();
            }
        }
        return response;
    }
}
