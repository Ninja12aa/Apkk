package okhttp3.internal.http1;

import a6.a0;
import a6.t;
import a6.u;
import a6.y;
import a6.z;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.l;
import okhttp3.CookieJar;
import okhttp3.a;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.connection.BufferedSocket;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.RequestLine;
import okhttp3.internal.http.StatusLine;
import okio.BufferedSink;
import okio.Sink;
import okio.Source;
import okio.e;
import okio.o;
import okio.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.f;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class Http1ExchangeCodec implements ExchangeCodec {
    private static final long NO_CHUNK_YET = -1;
    private static final int STATE_CLOSED = 6;
    private static final int STATE_IDLE = 0;
    private static final int STATE_OPEN_REQUEST_BODY = 1;
    private static final int STATE_OPEN_RESPONSE_BODY = 4;
    private static final int STATE_READING_RESPONSE_BODY = 5;
    private static final int STATE_READ_RESPONSE_HEADERS = 3;
    private static final int STATE_WRITING_REQUEST_BODY = 2;

    @NotNull
    private final ExchangeCodec.Carrier carrier;

    @Nullable
    private final a client;

    @NotNull
    private final HeadersReader headersReader;

    @NotNull
    private final BufferedSocket socket;
    private int state;

    @Nullable
    private t trailers;

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final t TRAILERS_RESPONSE_BODY_TRUNCATED = t.f337e.a("OkHttp-Response-Body", "Truncated");

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public abstract class AbstractSource implements Source {
        private boolean closed;
        final /* synthetic */ Http1ExchangeCodec this$0;

        @NotNull
        private final o timeout;

        @NotNull
        private final u url;

        public AbstractSource(@NotNull Http1ExchangeCodec http1ExchangeCodec, u uVar) {
            h.f(uVar, "url");
            this.this$0 = http1ExchangeCodec;
            this.url = uVar;
            this.timeout = new o(http1ExchangeCodec.getSocket().getSource().timeout());
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public abstract /* synthetic */ void close();

        protected final boolean getClosed() {
            return this.closed;
        }

        @NotNull
        protected final o getTimeout() {
            return this.timeout;
        }

        @NotNull
        public final u getUrl() {
            return this.url;
        }

        @Override // okio.Source
        public long read(@NotNull e eVar, long j6) {
            h.f(eVar, "sink");
            try {
                return this.this$0.getSocket().getSource().read(eVar, j6);
            } catch (IOException e6) {
                this.this$0.getCarrier().noNewExchanges();
                responseBodyComplete(Http1ExchangeCodec.TRAILERS_RESPONSE_BODY_TRUNCATED);
                throw e6;
            }
        }

        public final void responseBodyComplete(@NotNull t tVar) {
            a aVar;
            CookieJar n6;
            h.f(tVar, "trailers");
            if (this.this$0.state != 6) {
                if (this.this$0.state == 5) {
                    this.this$0.detachTimeout(this.timeout);
                    this.this$0.trailers = tVar;
                    this.this$0.state = 6;
                    if (tVar.size() > 0 && (aVar = this.this$0.client) != null && (n6 = aVar.n()) != null) {
                        HttpHeaders.receiveHeaders(n6, this.url, tVar);
                        return;
                    }
                    return;
                }
                throw new IllegalStateException("state: " + this.this$0.state);
            }
        }

        protected final void setClosed(boolean z6) {
            this.closed = z6;
        }

        @Override // okio.Source
        @NotNull
        public w0 timeout() {
            return this.timeout;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    @SourceDebugExtension
    /* loaded from: classes.dex */
    public final class ChunkedSink implements Sink {
        private boolean closed;

        @NotNull
        private final o timeout;

        public ChunkedSink() {
            this.timeout = new o(Http1ExchangeCodec.this.getSocket().getSink().timeout());
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            Http1ExchangeCodec.this.getSocket().getSink().H("0\r\n\r\n");
            Http1ExchangeCodec.this.detachTimeout(this.timeout);
            Http1ExchangeCodec.this.state = 3;
        }

        @Override // okio.Sink, java.io.Flushable
        public synchronized void flush() {
            if (this.closed) {
                return;
            }
            Http1ExchangeCodec.this.getSocket().getSink().flush();
        }

        @Override // okio.Sink
        @NotNull
        public w0 timeout() {
            return this.timeout;
        }

        @Override // okio.Sink
        public void write(@NotNull e eVar, long j6) {
            h.f(eVar, "source");
            if (!this.closed) {
                if (j6 == 0) {
                    return;
                }
                BufferedSink sink = Http1ExchangeCodec.this.getSocket().getSink();
                sink.P(j6);
                sink.H("\r\n");
                sink.write(eVar, j6);
                sink.H("\r\n");
                return;
            }
            throw new IllegalStateException("closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    @SourceDebugExtension
    /* loaded from: classes.dex */
    public final class ChunkedSource extends AbstractSource {
        private long bytesRemainingInChunk;
        private boolean hasMoreChunks;
        final /* synthetic */ Http1ExchangeCodec this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChunkedSource(@NotNull Http1ExchangeCodec http1ExchangeCodec, u uVar) {
            super(http1ExchangeCodec, uVar);
            h.f(uVar, "url");
            this.this$0 = http1ExchangeCodec;
            this.bytesRemainingInChunk = Http1ExchangeCodec.NO_CHUNK_YET;
            this.hasMoreChunks = true;
        }

        private final void readChunkSize() {
            if (this.bytesRemainingInChunk != Http1ExchangeCodec.NO_CHUNK_YET) {
                this.this$0.getSocket().getSource().X();
            }
            try {
                this.bytesRemainingInChunk = this.this$0.getSocket().getSource().q0();
                String obj = l.z0(this.this$0.getSocket().getSource().X()).toString();
                if (this.bytesRemainingInChunk >= 0 && (obj.length() <= 0 || l.C(obj, ";", false, 2, null))) {
                    if (this.bytesRemainingInChunk == 0) {
                        this.hasMoreChunks = false;
                        responseBodyComplete(this.this$0.headersReader.readHeaders());
                        return;
                    }
                    return;
                }
                throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.bytesRemainingInChunk + obj + '\"');
            } catch (NumberFormatException e6) {
                throw new ProtocolException(e6.getMessage());
            }
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (getClosed()) {
                return;
            }
            if (this.hasMoreChunks && !_UtilJvmKt.discard(this, 100, TimeUnit.MILLISECONDS)) {
                this.this$0.getCarrier().noNewExchanges();
                responseBodyComplete(Http1ExchangeCodec.TRAILERS_RESPONSE_BODY_TRUNCATED);
            }
            setClosed(true);
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, okio.Source
        public long read(@NotNull e eVar, long j6) {
            h.f(eVar, "sink");
            if (j6 >= 0) {
                if (!getClosed()) {
                    if (!this.hasMoreChunks) {
                        return Http1ExchangeCodec.NO_CHUNK_YET;
                    }
                    long j7 = this.bytesRemainingInChunk;
                    if (j7 == 0 || j7 == Http1ExchangeCodec.NO_CHUNK_YET) {
                        readChunkSize();
                        if (!this.hasMoreChunks) {
                            return Http1ExchangeCodec.NO_CHUNK_YET;
                        }
                    }
                    long read = super.read(eVar, Math.min(j6, this.bytesRemainingInChunk));
                    if (read != Http1ExchangeCodec.NO_CHUNK_YET) {
                        this.bytesRemainingInChunk -= read;
                        return read;
                    }
                    this.this$0.getCarrier().noNewExchanges();
                    ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                    responseBodyComplete(Http1ExchangeCodec.TRAILERS_RESPONSE_BODY_TRUNCATED);
                    throw protocolException;
                }
                throw new IllegalStateException("closed");
            }
            throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    @SourceDebugExtension
    /* loaded from: classes.dex */
    public final class FixedLengthSource extends AbstractSource {
        private long bytesRemaining;
        final /* synthetic */ Http1ExchangeCodec this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FixedLengthSource(@NotNull Http1ExchangeCodec http1ExchangeCodec, u uVar, long j6) {
            super(http1ExchangeCodec, uVar);
            h.f(uVar, "url");
            this.this$0 = http1ExchangeCodec;
            this.bytesRemaining = j6;
            if (j6 == 0) {
                responseBodyComplete(t.f338f);
            }
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (getClosed()) {
                return;
            }
            if (this.bytesRemaining != 0 && !_UtilJvmKt.discard(this, 100, TimeUnit.MILLISECONDS)) {
                this.this$0.getCarrier().noNewExchanges();
                responseBodyComplete(Http1ExchangeCodec.TRAILERS_RESPONSE_BODY_TRUNCATED);
            }
            setClosed(true);
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, okio.Source
        public long read(@NotNull e eVar, long j6) {
            h.f(eVar, "sink");
            if (j6 >= 0) {
                if (!getClosed()) {
                    long j7 = this.bytesRemaining;
                    if (j7 == 0) {
                        return Http1ExchangeCodec.NO_CHUNK_YET;
                    }
                    long read = super.read(eVar, Math.min(j7, j6));
                    if (read != Http1ExchangeCodec.NO_CHUNK_YET) {
                        long j8 = this.bytesRemaining - read;
                        this.bytesRemaining = j8;
                        if (j8 == 0) {
                            responseBodyComplete(t.f338f);
                        }
                        return read;
                    }
                    this.this$0.getCarrier().noNewExchanges();
                    ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                    responseBodyComplete(Http1ExchangeCodec.TRAILERS_RESPONSE_BODY_TRUNCATED);
                    throw protocolException;
                }
                throw new IllegalStateException("closed");
            }
            throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    @SourceDebugExtension
    /* loaded from: classes.dex */
    public final class KnownLengthSink implements Sink {
        private boolean closed;

        @NotNull
        private final o timeout;

        public KnownLengthSink() {
            this.timeout = new o(Http1ExchangeCodec.this.getSocket().getSink().timeout());
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            Http1ExchangeCodec.this.detachTimeout(this.timeout);
            Http1ExchangeCodec.this.state = 3;
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() {
            if (this.closed) {
                return;
            }
            Http1ExchangeCodec.this.getSocket().getSink().flush();
        }

        @Override // okio.Sink
        @NotNull
        public w0 timeout() {
            return this.timeout;
        }

        @Override // okio.Sink
        public void write(@NotNull e eVar, long j6) {
            h.f(eVar, "source");
            if (!this.closed) {
                _UtilCommonKt.checkOffsetAndCount(eVar.size(), 0L, j6);
                Http1ExchangeCodec.this.getSocket().getSink().write(eVar, j6);
                return;
            }
            throw new IllegalStateException("closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    @SourceDebugExtension
    /* loaded from: classes.dex */
    public final class UnknownLengthSource extends AbstractSource {
        private boolean inputExhausted;
        final /* synthetic */ Http1ExchangeCodec this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnknownLengthSource(@NotNull Http1ExchangeCodec http1ExchangeCodec, u uVar) {
            super(http1ExchangeCodec, uVar);
            h.f(uVar, "url");
            this.this$0 = http1ExchangeCodec;
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (getClosed()) {
                return;
            }
            if (!this.inputExhausted) {
                responseBodyComplete(Http1ExchangeCodec.TRAILERS_RESPONSE_BODY_TRUNCATED);
            }
            setClosed(true);
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, okio.Source
        public long read(@NotNull e eVar, long j6) {
            h.f(eVar, "sink");
            if (j6 >= 0) {
                if (!getClosed()) {
                    if (this.inputExhausted) {
                        return Http1ExchangeCodec.NO_CHUNK_YET;
                    }
                    long read = super.read(eVar, j6);
                    if (read == Http1ExchangeCodec.NO_CHUNK_YET) {
                        this.inputExhausted = true;
                        responseBodyComplete(t.f338f);
                        return Http1ExchangeCodec.NO_CHUNK_YET;
                    }
                    return read;
                }
                throw new IllegalStateException("closed");
            }
            throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
        }
    }

    public Http1ExchangeCodec(@Nullable a aVar, @NotNull ExchangeCodec.Carrier carrier, @NotNull BufferedSocket bufferedSocket) {
        h.f(carrier, "carrier");
        h.f(bufferedSocket, "socket");
        this.client = aVar;
        this.carrier = carrier;
        this.socket = bufferedSocket;
        this.headersReader = new HeadersReader(getSocket().getSource());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void detachTimeout(o oVar) {
        w0 a7 = oVar.a();
        oVar.b(w0.NONE);
        a7.clearDeadline();
        a7.clearTimeout();
    }

    private final boolean isChunked(a0 a0Var) {
        return l.r("chunked", a0.W(a0Var, "Transfer-Encoding", null, 2, null), true);
    }

    private final Sink newChunkedSink() {
        if (this.state == 1) {
            this.state = 2;
            return new ChunkedSink();
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    private final Source newChunkedSource(u uVar) {
        if (this.state == 4) {
            this.state = 5;
            return new ChunkedSource(this, uVar);
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    private final Source newFixedLengthSource(u uVar, long j6) {
        if (this.state == 4) {
            this.state = 5;
            return new FixedLengthSource(this, uVar, j6);
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    private final Sink newKnownLengthSink() {
        if (this.state == 1) {
            this.state = 2;
            return new KnownLengthSink();
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    private final Source newUnknownLengthSource(u uVar) {
        if (this.state == 4) {
            this.state = 5;
            getCarrier().noNewExchanges();
            return new UnknownLengthSource(this, uVar);
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void cancel() {
        getCarrier().mo11cancel();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @NotNull
    public Sink createRequestBody(@NotNull y yVar, long j6) {
        h.f(yVar, "request");
        z a7 = yVar.a();
        if (a7 != null && a7.isDuplex()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if (isChunked(yVar)) {
            return newChunkedSink();
        }
        if (j6 != NO_CHUNK_YET) {
            return newKnownLengthSink();
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void finishRequest() {
        getSocket().getSink().flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void flushRequest() {
        getSocket().getSink().flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @NotNull
    public ExchangeCodec.Carrier getCarrier() {
        return this.carrier;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public boolean isResponseComplete() {
        if (this.state == 6) {
            return true;
        }
        return false;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @NotNull
    public Source openResponseBodySource(@NotNull a0 a0Var) {
        h.f(a0Var, "response");
        if (!HttpHeaders.promisesBody(a0Var)) {
            return newFixedLengthSource(a0Var.x0().m(), 0L);
        }
        if (isChunked(a0Var)) {
            return newChunkedSource(a0Var.x0().m());
        }
        long headersContentLength = _UtilJvmKt.headersContentLength(a0Var);
        if (headersContentLength != NO_CHUNK_YET) {
            return newFixedLengthSource(a0Var.x0().m(), headersContentLength);
        }
        return newUnknownLengthSource(a0Var.x0().m());
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @Nullable
    public t peekTrailers() {
        t tVar = this.trailers;
        if (tVar != TRAILERS_RESPONSE_BODY_TRUNCATED) {
            int i6 = this.state;
            if (i6 != 5 && i6 != 6) {
                throw new IllegalStateException(("Trailers cannot be read because the state is " + this.state).toString());
            }
            return tVar;
        }
        throw new IOException("Trailers cannot be read because the response body was truncated");
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @Nullable
    public a0.a readResponseHeaders(boolean z6) {
        int i6 = this.state;
        if (i6 != 0 && i6 != 1 && i6 != 2 && i6 != 3) {
            throw new IllegalStateException(("state: " + this.state).toString());
        }
        try {
            StatusLine parse = StatusLine.Companion.parse(this.headersReader.readLine());
            a0.a j6 = new a0.a().o(parse.protocol).f(parse.code).l(parse.message).j(this.headersReader.readHeaders());
            if (z6 && parse.code == 100) {
                return null;
            }
            int i7 = parse.code;
            if (i7 == 100) {
                this.state = 3;
                return j6;
            }
            if (102 <= i7 && i7 < 200) {
                this.state = 3;
                return j6;
            }
            this.state = 4;
            return j6;
        } catch (EOFException e6) {
            throw new IOException("unexpected end of stream on " + getCarrier().getRoute().a().l().o(), e6);
        }
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public long reportedContentLength(@NotNull a0 a0Var) {
        h.f(a0Var, "response");
        if (!HttpHeaders.promisesBody(a0Var)) {
            return 0L;
        }
        if (isChunked(a0Var)) {
            return NO_CHUNK_YET;
        }
        return _UtilJvmKt.headersContentLength(a0Var);
    }

    public final void skipConnectBody(@NotNull a0 a0Var) {
        h.f(a0Var, "response");
        long headersContentLength = _UtilJvmKt.headersContentLength(a0Var);
        if (headersContentLength == NO_CHUNK_YET) {
            return;
        }
        Source newFixedLengthSource = newFixedLengthSource(a0Var.x0().m(), headersContentLength);
        _UtilJvmKt.skipAll(newFixedLengthSource, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
        newFixedLengthSource.close();
    }

    public final void writeRequest(@NotNull t tVar, @NotNull String str) {
        h.f(tVar, "headers");
        h.f(str, "requestLine");
        if (this.state == 0) {
            getSocket().getSink().H(str).H("\r\n");
            int size = tVar.size();
            for (int i6 = 0; i6 < size; i6++) {
                getSocket().getSink().H(tVar.c(i6)).H(": ").H(tVar.f(i6)).H("\r\n");
            }
            getSocket().getSink().H("\r\n");
            this.state = 1;
            return;
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void writeRequestHeaders(@NotNull y yVar) {
        h.f(yVar, "request");
        RequestLine requestLine = RequestLine.INSTANCE;
        Proxy.Type type = getCarrier().getRoute().b().type();
        h.e(type, "type(...)");
        writeRequest(yVar.f(), requestLine.get(yVar, type));
    }

    private final boolean isChunked(y yVar) {
        return l.r("chunked", yVar.e("Transfer-Encoding"), true);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @NotNull
    public BufferedSocket getSocket() {
        return this.socket;
    }
}
