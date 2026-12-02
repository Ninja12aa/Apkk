package okhttp3.internal.http2;

import a6.a0;
import a6.t;
import a6.x;
import a6.y;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http.RequestLine;
import okhttp3.internal.http.StatusLine;
import okio.Sink;
import okio.Socket;
import okio.Source;
import okio.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class Http2ExchangeCodec implements ExchangeCodec {
    private volatile boolean canceled;

    @NotNull
    private final ExchangeCodec.Carrier carrier;

    @NotNull
    private final RealInterceptorChain chain;

    @NotNull
    private final Http2Connection http2Connection;

    @NotNull
    private final x protocol;

    @Nullable
    private volatile Http2Stream stream;

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String CONNECTION = "connection";

    @NotNull
    private static final String HOST = "host";

    @NotNull
    private static final String KEEP_ALIVE = "keep-alive";

    @NotNull
    private static final String PROXY_CONNECTION = "proxy-connection";

    @NotNull
    private static final String TE = "te";

    @NotNull
    private static final String TRANSFER_ENCODING = "transfer-encoding";

    @NotNull
    private static final String ENCODING = "encoding";

    @NotNull
    private static final String UPGRADE = "upgrade";

    @NotNull
    private static final List<String> HTTP_2_SKIPPED_REQUEST_HEADERS = _UtilJvmKt.immutableListOf(CONNECTION, HOST, KEEP_ALIVE, PROXY_CONNECTION, TE, TRANSFER_ENCODING, ENCODING, UPGRADE, Header.TARGET_METHOD_UTF8, Header.TARGET_PATH_UTF8, Header.TARGET_SCHEME_UTF8, Header.TARGET_AUTHORITY_UTF8);

    @NotNull
    private static final List<String> HTTP_2_SKIPPED_RESPONSE_HEADERS = _UtilJvmKt.immutableListOf(CONNECTION, HOST, KEEP_ALIVE, PROXY_CONNECTION, TE, TRANSFER_ENCODING, ENCODING, UPGRADE);

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(s5.f fVar) {
            this();
        }

        @NotNull
        public final List<Header> http2HeadersList(@NotNull y yVar) {
            s5.h.f(yVar, "request");
            t f6 = yVar.f();
            ArrayList arrayList = new ArrayList(f6.size() + 4);
            arrayList.add(new Header(Header.TARGET_METHOD, yVar.i()));
            arrayList.add(new Header(Header.TARGET_PATH, RequestLine.INSTANCE.requestPath(yVar.m())));
            String e6 = yVar.e("Host");
            if (e6 != null) {
                arrayList.add(new Header(Header.TARGET_AUTHORITY, e6));
            }
            arrayList.add(new Header(Header.TARGET_SCHEME, yVar.m().q()));
            int size = f6.size();
            for (int i6 = 0; i6 < size; i6++) {
                String c7 = f6.c(i6);
                Locale locale = Locale.US;
                s5.h.e(locale, "US");
                String lowerCase = c7.toLowerCase(locale);
                s5.h.e(lowerCase, "toLowerCase(...)");
                if (!Http2ExchangeCodec.HTTP_2_SKIPPED_REQUEST_HEADERS.contains(lowerCase) || (s5.h.a(lowerCase, Http2ExchangeCodec.TE) && s5.h.a(f6.f(i6), "trailers"))) {
                    arrayList.add(new Header(lowerCase, f6.f(i6)));
                }
            }
            return arrayList;
        }

        @NotNull
        public final a0.a readHttp2HeadersList(@NotNull t tVar, @NotNull x xVar) {
            s5.h.f(tVar, "headerBlock");
            s5.h.f(xVar, "protocol");
            t.a aVar = new t.a();
            int size = tVar.size();
            StatusLine statusLine = null;
            for (int i6 = 0; i6 < size; i6++) {
                String c7 = tVar.c(i6);
                String f6 = tVar.f(i6);
                if (s5.h.a(c7, Header.RESPONSE_STATUS_UTF8)) {
                    statusLine = StatusLine.Companion.parse("HTTP/1.1 " + f6);
                } else if (!Http2ExchangeCodec.HTTP_2_SKIPPED_RESPONSE_HEADERS.contains(c7)) {
                    aVar.d(c7, f6);
                }
            }
            if (statusLine != null) {
                return new a0.a().o(xVar).f(statusLine.code).l(statusLine.message).j(aVar.e());
            }
            throw new ProtocolException("Expected ':status' header not present");
        }

        private Companion() {
        }
    }

    public Http2ExchangeCodec(@NotNull okhttp3.a aVar, @NotNull ExchangeCodec.Carrier carrier, @NotNull RealInterceptorChain realInterceptorChain, @NotNull Http2Connection http2Connection) {
        s5.h.f(aVar, "client");
        s5.h.f(carrier, "carrier");
        s5.h.f(realInterceptorChain, "chain");
        s5.h.f(http2Connection, "http2Connection");
        this.carrier = carrier;
        this.chain = realInterceptorChain;
        this.http2Connection = http2Connection;
        List C = aVar.C();
        x xVar = x.f391j;
        this.protocol = C.contains(xVar) ? xVar : x.f390i;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void cancel() {
        this.canceled = true;
        Http2Stream http2Stream = this.stream;
        if (http2Stream != null) {
            http2Stream.closeLater(ErrorCode.CANCEL);
        }
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @NotNull
    public Sink createRequestBody(@NotNull y yVar, long j6) {
        s5.h.f(yVar, "request");
        Http2Stream http2Stream = this.stream;
        s5.h.c(http2Stream);
        return http2Stream.getSink();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void finishRequest() {
        Http2Stream http2Stream = this.stream;
        s5.h.c(http2Stream);
        http2Stream.getSink().close();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void flushRequest() {
        this.http2Connection.flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @NotNull
    public ExchangeCodec.Carrier getCarrier() {
        return this.carrier;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @NotNull
    public Socket getSocket() {
        Http2Stream http2Stream = this.stream;
        s5.h.c(http2Stream);
        return http2Stream;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public boolean isResponseComplete() {
        Http2Stream http2Stream = this.stream;
        if (http2Stream == null || !http2Stream.isSourceComplete()) {
            return false;
        }
        return true;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @NotNull
    public Source openResponseBodySource(@NotNull a0 a0Var) {
        s5.h.f(a0Var, "response");
        Http2Stream http2Stream = this.stream;
        s5.h.c(http2Stream);
        return http2Stream.getSource();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @Nullable
    public t peekTrailers() {
        Http2Stream http2Stream = this.stream;
        s5.h.c(http2Stream);
        return http2Stream.peekTrailers();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @Nullable
    public a0.a readResponseHeaders(boolean z6) {
        Http2Stream http2Stream = this.stream;
        if (http2Stream != null) {
            a0.a readHttp2HeadersList = Companion.readHttp2HeadersList(http2Stream.takeHeaders(z6), this.protocol);
            if (z6 && readHttp2HeadersList.g() == 100) {
                return null;
            }
            return readHttp2HeadersList;
        }
        throw new IOException("stream wasn't created");
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public long reportedContentLength(@NotNull a0 a0Var) {
        s5.h.f(a0Var, "response");
        if (!HttpHeaders.promisesBody(a0Var)) {
            return 0L;
        }
        return _UtilJvmKt.headersContentLength(a0Var);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void writeRequestHeaders(@NotNull y yVar) {
        boolean z6;
        s5.h.f(yVar, "request");
        if (this.stream != null) {
            return;
        }
        if (yVar.a() != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.stream = this.http2Connection.newStream(Companion.http2HeadersList(yVar), z6);
        if (!this.canceled) {
            Http2Stream http2Stream = this.stream;
            s5.h.c(http2Stream);
            w0 readTimeout = http2Stream.readTimeout();
            long readTimeoutMillis$okhttp = this.chain.getReadTimeoutMillis$okhttp();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            readTimeout.timeout(readTimeoutMillis$okhttp, timeUnit);
            Http2Stream http2Stream2 = this.stream;
            s5.h.c(http2Stream2);
            http2Stream2.writeTimeout().timeout(this.chain.getWriteTimeoutMillis$okhttp(), timeUnit);
            return;
        }
        Http2Stream http2Stream3 = this.stream;
        s5.h.c(http2Stream3);
        http2Stream3.closeLater(ErrorCode.CANCEL);
        throw new IOException("Canceled");
    }
}
