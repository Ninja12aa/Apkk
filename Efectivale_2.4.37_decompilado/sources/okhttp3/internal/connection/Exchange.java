package okhttp3.internal.connection;

import a6.a0;
import a6.b0;
import a6.t;
import a6.y;
import a6.z;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.EventListener;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RealResponseBody;
import okio.Sink;
import okio.Socket;
import okio.Source;
import okio.e;
import okio.j0;
import okio.m;
import okio.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class Exchange {

    @NotNull
    private final RealCall call;

    @NotNull
    private final ExchangeCodec codec;

    @NotNull
    private final EventListener eventListener;

    @NotNull
    private final ExchangeFinder finder;
    private boolean hasFailure;
    private boolean isDuplex;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    @SourceDebugExtension
    /* loaded from: classes.dex */
    public final class RequestBodySink extends m {
        private long bytesReceived;
        private boolean closed;
        private boolean completed;
        private final long contentLength;
        private boolean invokeStartEvent;
        private final boolean isSocket;
        final /* synthetic */ Exchange this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequestBodySink(@NotNull Exchange exchange, Sink sink, long j6, boolean z6) {
            super(sink);
            h.f(sink, "delegate");
            this.this$0 = exchange;
            this.contentLength = j6;
            this.isSocket = z6;
            this.invokeStartEvent = z6;
        }

        private final IOException complete(IOException iOException) {
            if (this.completed) {
                return iOException;
            }
            this.completed = true;
            return Exchange.bodyComplete$default(this.this$0, this.bytesReceived, this.isSocket, false, true, iOException, 4, null);
        }

        @Override // okio.m, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            long j6 = this.contentLength;
            if (j6 != -1 && this.bytesReceived != j6) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                complete(null);
            } catch (IOException e6) {
                IOException complete = complete(e6);
                h.c(complete);
                throw complete;
            }
        }

        @Override // okio.m, okio.Sink, java.io.Flushable
        public void flush() {
            try {
                super.flush();
            } catch (IOException e6) {
                IOException complete = complete(e6);
                h.c(complete);
                throw complete;
            }
        }

        @Override // okio.m, okio.Sink
        public void write(@NotNull e eVar, long j6) {
            h.f(eVar, "source");
            if (!this.closed) {
                long j7 = this.contentLength;
                if (j7 != -1 && this.bytesReceived + j6 > j7) {
                    throw new ProtocolException("expected " + this.contentLength + " bytes but received " + (this.bytesReceived + j6));
                }
                try {
                    if (this.invokeStartEvent) {
                        this.invokeStartEvent = false;
                        this.this$0.getEventListener$okhttp().u(this.this$0.getCall$okhttp());
                    }
                    super.write(eVar, j6);
                    this.bytesReceived += j6;
                    return;
                } catch (IOException e6) {
                    IOException complete = complete(e6);
                    h.c(complete);
                    throw complete;
                }
            }
            throw new IllegalStateException("closed");
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    @SourceDebugExtension
    /* loaded from: classes.dex */
    public final class ResponseBodySource extends n {
        private long bytesReceived;
        private boolean closed;
        private boolean completed;
        private final long contentLength;
        private boolean invokeStartEvent;
        private final boolean isSocket;
        final /* synthetic */ Exchange this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResponseBodySource(@NotNull Exchange exchange, Source source, long j6, boolean z6) {
            super(source);
            h.f(source, "delegate");
            this.this$0 = exchange;
            this.contentLength = j6;
            this.isSocket = z6;
            this.invokeStartEvent = true;
            if (j6 == 0) {
                complete(null);
            }
        }

        @Override // okio.n, okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            try {
                super.close();
                complete(null);
            } catch (IOException e6) {
                IOException complete = complete(e6);
                h.c(complete);
                throw complete;
            }
        }

        @Nullable
        public final IOException complete(@Nullable IOException iOException) {
            if (this.completed) {
                return iOException;
            }
            this.completed = true;
            if (iOException == null && this.invokeStartEvent) {
                this.invokeStartEvent = false;
                this.this$0.getEventListener$okhttp().z(this.this$0.getCall$okhttp());
            }
            return Exchange.bodyComplete$default(this.this$0, this.bytesReceived, this.isSocket, true, false, iOException, 8, null);
        }

        @Override // okio.n, okio.Source
        public long read(@NotNull e eVar, long j6) {
            h.f(eVar, "sink");
            if (!this.closed) {
                try {
                    long read = delegate().read(eVar, j6);
                    if (this.invokeStartEvent) {
                        this.invokeStartEvent = false;
                        this.this$0.getEventListener$okhttp().z(this.this$0.getCall$okhttp());
                    }
                    if (read == -1) {
                        complete(null);
                        return -1L;
                    }
                    long j7 = this.bytesReceived + read;
                    long j8 = this.contentLength;
                    if (j8 != -1 && j7 > j8) {
                        throw new ProtocolException("expected " + this.contentLength + " bytes but received " + j7);
                    }
                    this.bytesReceived = j7;
                    if (this.this$0.codec.isResponseComplete()) {
                        complete(null);
                    }
                    return read;
                } catch (IOException e6) {
                    IOException complete = complete(e6);
                    h.c(complete);
                    throw complete;
                }
            }
            throw new IllegalStateException("closed");
        }
    }

    public Exchange(@NotNull RealCall realCall, @NotNull EventListener eventListener, @NotNull ExchangeFinder exchangeFinder, @NotNull ExchangeCodec exchangeCodec) {
        h.f(realCall, "call");
        h.f(eventListener, "eventListener");
        h.f(exchangeFinder, "finder");
        h.f(exchangeCodec, "codec");
        this.call = realCall;
        this.eventListener = eventListener;
        this.finder = exchangeFinder;
        this.codec = exchangeCodec;
    }

    public static /* synthetic */ IOException bodyComplete$default(Exchange exchange, long j6, boolean z6, boolean z7, boolean z8, IOException iOException, int i6, Object obj) {
        boolean z9;
        boolean z10;
        if ((i6 & 1) != 0) {
            j6 = -1;
        }
        long j7 = j6;
        if ((i6 & 4) != 0) {
            z9 = false;
        } else {
            z9 = z7;
        }
        if ((i6 & 8) != 0) {
            z10 = false;
        } else {
            z10 = z8;
        }
        return exchange.bodyComplete(j7, z6, z9, z10, iOException);
    }

    private final void trackFailure(IOException iOException) {
        this.hasFailure = true;
        this.codec.getCarrier().trackFailure(this.call, iOException);
    }

    @Nullable
    public final IOException bodyComplete(long j6, boolean z6, boolean z7, boolean z8, @Nullable IOException iOException) {
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        if (iOException != null) {
            trackFailure(iOException);
        }
        if (z8) {
            if (iOException != null) {
                this.eventListener.v(this.call, iOException);
            } else {
                this.eventListener.t(this.call, j6);
            }
        }
        if (z7) {
            if (iOException != null) {
                this.eventListener.A(this.call, iOException);
            } else {
                this.eventListener.y(this.call, j6);
            }
        }
        RealCall realCall = this.call;
        if (z8 && !z6) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z7 && !z6) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z8 && z6) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z7 && z6) {
            z12 = true;
        } else {
            z12 = false;
        }
        return realCall.messageDone$okhttp(this, z9, z10, z12, z11, iOException);
    }

    public final void cancel() {
        this.codec.cancel();
    }

    @NotNull
    public final Sink createRequestBody(@NotNull y yVar, boolean z6) {
        h.f(yVar, "request");
        this.isDuplex = z6;
        z a7 = yVar.a();
        h.c(a7);
        long contentLength = a7.contentLength();
        this.eventListener.u(this.call);
        return new RequestBodySink(this, this.codec.createRequestBody(yVar, contentLength), contentLength, false);
    }

    public final void detachWithViolence() {
        this.codec.cancel();
        this.call.messageDone$okhttp(this, true, true, true, true, null);
    }

    public final void finishRequest() {
        try {
            this.codec.finishRequest();
        } catch (IOException e6) {
            this.eventListener.v(this.call, e6);
            trackFailure(e6);
            throw e6;
        }
    }

    public final void flushRequest() {
        try {
            this.codec.flushRequest();
        } catch (IOException e6) {
            this.eventListener.v(this.call, e6);
            trackFailure(e6);
            throw e6;
        }
    }

    @NotNull
    public final RealCall getCall$okhttp() {
        return this.call;
    }

    @NotNull
    public final RealConnection getConnection$okhttp() {
        RealConnection realConnection;
        ExchangeCodec.Carrier carrier = this.codec.getCarrier();
        if (carrier instanceof RealConnection) {
            realConnection = (RealConnection) carrier;
        } else {
            realConnection = null;
        }
        if (realConnection != null) {
            return realConnection;
        }
        throw new IllegalStateException("no connection for CONNECT tunnels");
    }

    @NotNull
    public final EventListener getEventListener$okhttp() {
        return this.eventListener;
    }

    @NotNull
    public final ExchangeFinder getFinder$okhttp() {
        return this.finder;
    }

    public final boolean getHasFailure$okhttp() {
        return this.hasFailure;
    }

    public final boolean isCoalescedConnection$okhttp() {
        return !h.a(this.finder.getRoutePlanner().getAddress().l().h(), this.codec.getCarrier().getRoute().a().l().h());
    }

    public final boolean isDuplex$okhttp() {
        return this.isDuplex;
    }

    public final void noNewExchangesOnConnection() {
        this.codec.getCarrier().noNewExchanges();
    }

    public final void noRequestBody() {
        RealCall.messageDone$okhttp$default(this.call, this, true, false, false, false, null, 28, null);
    }

    @NotNull
    public final b0 openResponseBody(@NotNull a0 a0Var) {
        Exchange exchange;
        h.f(a0Var, "response");
        try {
            String W = a0.W(a0Var, "Content-Type", null, 2, null);
            long reportedContentLength = this.codec.reportedContentLength(a0Var);
            exchange = this;
            try {
                return new RealResponseBody(W, reportedContentLength, j0.c(new ResponseBodySource(exchange, this.codec.openResponseBodySource(a0Var), reportedContentLength, false)));
            } catch (IOException e6) {
                e = e6;
                IOException iOException = e;
                exchange.eventListener.A(exchange.call, iOException);
                trackFailure(iOException);
                throw iOException;
            }
        } catch (IOException e7) {
            e = e7;
            exchange = this;
        }
    }

    @Nullable
    public final t peekTrailers() {
        return this.codec.peekTrailers();
    }

    @Nullable
    public final a0.a readResponseHeaders(boolean z6) {
        try {
            a0.a readResponseHeaders = this.codec.readResponseHeaders(z6);
            if (readResponseHeaders != null) {
                readResponseHeaders.k(this);
                return readResponseHeaders;
            }
            return readResponseHeaders;
        } catch (IOException e6) {
            this.eventListener.A(this.call, e6);
            trackFailure(e6);
            throw e6;
        }
    }

    public final void responseHeadersEnd(@NotNull a0 a0Var) {
        h.f(a0Var, "response");
        this.eventListener.B(this.call, a0Var);
    }

    public final void responseHeadersStart() {
        this.eventListener.C(this.call);
    }

    @NotNull
    public final Socket upgradeToSocket() {
        this.call.upgradeToSocket();
        ExchangeCodec.Carrier carrier = this.codec.getCarrier();
        h.d(carrier, "null cannot be cast to non-null type okhttp3.internal.connection.RealConnection");
        ((RealConnection) carrier).useAsSocket$okhttp();
        return new Socket() { // from class: okhttp3.internal.connection.Exchange$upgradeToSocket$1
            private final Exchange.RequestBodySink sink;
            private final Exchange.ResponseBodySource source;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.sink = new Exchange.RequestBodySink(Exchange.this, Exchange.this.codec.getSocket().getSink(), -1L, true);
                this.source = new Exchange.ResponseBodySource(Exchange.this, Exchange.this.codec.getSocket().getSource(), -1L, true);
            }

            @Override // okio.Socket
            public void cancel() {
                Exchange.this.cancel();
            }

            @Override // okio.Socket
            public Exchange.RequestBodySink getSink() {
                return this.sink;
            }

            @Override // okio.Socket
            public Exchange.ResponseBodySource getSource() {
                return this.source;
            }
        };
    }

    public final void writeRequestHeaders(@NotNull y yVar) {
        h.f(yVar, "request");
        try {
            this.eventListener.x(this.call);
            this.codec.writeRequestHeaders(yVar);
            this.eventListener.w(this.call, yVar);
        } catch (IOException e6) {
            this.eventListener.v(this.call, e6);
            trackFailure(e6);
            throw e6;
        }
    }
}
