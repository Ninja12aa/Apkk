package okhttp3.internal.http;

import a6.a0;
import a6.b0;
import a6.t;
import a6.y;
import a6.z;
import g5.b;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.Metadata;
import kotlin.text.l;
import okhttp3.Interceptor;
import okhttp3.TrailersSource;
import okhttp3.internal.UnreadableResponseBody;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.http2.ConnectionShutdownException;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.j0;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class CallServerInterceptor implements Interceptor {

    @NotNull
    public static final CallServerInterceptor INSTANCE = new CallServerInterceptor();

    private CallServerInterceptor() {
    }

    private final boolean shouldIgnoreAndWaitForRealResponse(int i6) {
        if (i6 == 100) {
            return true;
        }
        if (102 <= i6 && i6 < 200) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0100 A[Catch: IOException -> 0x010d, TryCatch #1 {IOException -> 0x010d, blocks: (B:28:0x00fa, B:30:0x0100, B:32:0x0109, B:34:0x0110, B:37:0x0137, B:41:0x0143, B:44:0x014e, B:45:0x0155, B:49:0x0159, B:54:0x016b, B:55:0x01ae, B:57:0x01bd, B:64:0x01d2, B:66:0x01e1, B:67:0x0207, B:68:0x01c7, B:69:0x0195), top: B:27:0x00fa }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // okhttp3.Interceptor
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a0 intercept(@NotNull Interceptor.Chain chain) {
        a0.a aVar;
        boolean z6;
        IOException iOException;
        a0.a aVar2;
        a0 c7;
        int B;
        boolean z7;
        boolean z8;
        a0 c8;
        h.f(chain, "chain");
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        final Exchange exchange$okhttp = realInterceptorChain.getExchange$okhttp();
        h.c(exchange$okhttp);
        y request$okhttp = realInterceptorChain.getRequest$okhttp();
        z a7 = request$okhttp.a();
        long currentTimeMillis = System.currentTimeMillis();
        boolean z9 = false;
        if (HttpMethod.permitsRequestBody(request$okhttp.i()) && a7 != null) {
            aVar = 1;
        } else {
            aVar = null;
        }
        boolean r6 = l.r("upgrade", request$okhttp.e("Connection"), true);
        try {
            exchange$okhttp.writeRequestHeaders(request$okhttp);
            try {
                if (aVar != null) {
                    if (l.r("100-continue", request$okhttp.e("Expect"), true)) {
                        exchange$okhttp.flushRequest();
                        aVar = exchange$okhttp.readResponseHeaders(true);
                        try {
                            exchange$okhttp.responseHeadersStart();
                            z6 = false;
                        } catch (IOException e6) {
                            e = e6;
                            z6 = true;
                            if (!(e instanceof ConnectionShutdownException)) {
                                if (exchange$okhttp.getHasFailure$okhttp()) {
                                    a0.a aVar3 = aVar;
                                    iOException = e;
                                    aVar2 = aVar3;
                                    if (aVar2 == null) {
                                    }
                                    c7 = aVar2.q(request$okhttp).h(exchange$okhttp.getConnection$okhttp().handshake()).r(currentTimeMillis).p(System.currentTimeMillis()).c();
                                    B = c7.B();
                                    while (shouldIgnoreAndWaitForRealResponse(B)) {
                                        try {
                                        } catch (IOException e7) {
                                            e = e7;
                                            if (iOException == null) {
                                            }
                                        }
                                    }
                                    exchange$okhttp.responseHeadersEnd(c7);
                                    if (B != 101) {
                                    }
                                    if (z7) {
                                        throw new ProtocolException("Unexpected 101 code on HTTP/2 connection");
                                    }
                                    if (!z7) {
                                    }
                                    z8 = false;
                                    if (!r6) {
                                    }
                                    final b0 openResponseBody = exchange$okhttp.openResponseBody(c7);
                                    c8 = c7.t0().b(openResponseBody).t(new TrailersSource() { // from class: okhttp3.internal.http.CallServerInterceptor$intercept$1
                                        public t get() {
                                            BufferedSource source = openResponseBody.source();
                                            if (source.isOpen()) {
                                                _UtilJvmKt.skipAll(source);
                                            }
                                            t peek = peek();
                                            if (peek != null) {
                                                return peek;
                                            }
                                            throw new IllegalStateException("null trailers after exhausting response body?!");
                                        }

                                        public t peek() {
                                            return Exchange.this.peekTrailers();
                                        }
                                    }).c();
                                    if (!l.r("close", c8.x0().e("Connection"), true)) {
                                    }
                                    exchange$okhttp.noNewExchangesOnConnection();
                                    if (B == 204) {
                                    }
                                    throw new ProtocolException("HTTP " + B + " had non-zero Content-Length: " + c8.c().contentLength());
                                }
                                throw e;
                            }
                            throw e;
                        }
                    } else {
                        z6 = true;
                        aVar = null;
                    }
                    if (aVar == null) {
                        if (a7.isDuplex()) {
                            exchange$okhttp.flushRequest();
                            a7.writeTo(j0.b(exchange$okhttp.createRequestBody(request$okhttp, true)));
                        } else {
                            BufferedSink b7 = j0.b(exchange$okhttp.createRequestBody(request$okhttp, false));
                            a7.writeTo(b7);
                            b7.close();
                        }
                    } else {
                        exchange$okhttp.noRequestBody();
                        if (!exchange$okhttp.getConnection$okhttp().isMultiplexed$okhttp()) {
                            exchange$okhttp.noNewExchangesOnConnection();
                        }
                    }
                } else {
                    exchange$okhttp.noRequestBody();
                    z6 = true;
                    aVar = null;
                }
                if (a7 == null || !a7.isDuplex()) {
                    exchange$okhttp.finishRequest();
                }
                aVar2 = aVar;
                iOException = null;
            } catch (IOException e8) {
                e = e8;
            }
        } catch (IOException e9) {
            e = e9;
            z6 = true;
            aVar = null;
        }
        if (aVar2 == null) {
            try {
                aVar2 = exchange$okhttp.readResponseHeaders(false);
                h.c(aVar2);
                if (z6) {
                    exchange$okhttp.responseHeadersStart();
                    z6 = false;
                }
            } catch (IOException e10) {
                e = e10;
                if (iOException == null) {
                    b.a(iOException, e);
                    throw iOException;
                }
                throw e;
            }
        }
        c7 = aVar2.q(request$okhttp).h(exchange$okhttp.getConnection$okhttp().handshake()).r(currentTimeMillis).p(System.currentTimeMillis()).c();
        B = c7.B();
        while (shouldIgnoreAndWaitForRealResponse(B)) {
            a0.a readResponseHeaders = exchange$okhttp.readResponseHeaders(z9);
            h.c(readResponseHeaders);
            if (z6) {
                exchange$okhttp.responseHeadersStart();
            }
            c7 = readResponseHeaders.q(request$okhttp).h(exchange$okhttp.getConnection$okhttp().handshake()).r(currentTimeMillis).p(System.currentTimeMillis()).c();
            B = c7.B();
            z9 = false;
        }
        exchange$okhttp.responseHeadersEnd(c7);
        if (B != 101) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (z7 && exchange$okhttp.getConnection$okhttp().isMultiplexed$okhttp()) {
            throw new ProtocolException("Unexpected 101 code on HTTP/2 connection");
        }
        if (!z7 && l.r("upgrade", a0.W(c7, "Connection", null, 2, null), true)) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (!r6 && z8) {
            c8 = c7.t0().b(new UnreadableResponseBody(c7.c().contentType(), c7.c().contentLength())).s(exchange$okhttp.upgradeToSocket()).c();
        } else {
            final b0 openResponseBody2 = exchange$okhttp.openResponseBody(c7);
            c8 = c7.t0().b(openResponseBody2).t(new TrailersSource() { // from class: okhttp3.internal.http.CallServerInterceptor$intercept$1
                public t get() {
                    BufferedSource source = openResponseBody2.source();
                    if (source.isOpen()) {
                        _UtilJvmKt.skipAll(source);
                    }
                    t peek = peek();
                    if (peek != null) {
                        return peek;
                    }
                    throw new IllegalStateException("null trailers after exhausting response body?!");
                }

                public t peek() {
                    return Exchange.this.peekTrailers();
                }
            }).c();
        }
        if (!l.r("close", c8.x0().e("Connection"), true) || l.r("close", a0.W(c8, "Connection", null, 2, null), true)) {
            exchange$okhttp.noNewExchangesOnConnection();
        }
        if ((B == 204 && B != 205) || c8.c().contentLength() <= 0) {
            return c8;
        }
        throw new ProtocolException("HTTP " + B + " had non-zero Content-Length: " + c8.c().contentLength());
    }
}
