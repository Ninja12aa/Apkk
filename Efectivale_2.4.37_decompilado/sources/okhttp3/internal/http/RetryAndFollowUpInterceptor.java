package okhttp3.internal.http;

import a6.a0;
import a6.c0;
import a6.u;
import a6.y;
import a6.z;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Metadata;
import kotlin.collections.m;
import kotlin.text.j;
import okhttp3.Interceptor;
import okhttp3.a;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http2.ConnectionShutdownException;
import org.jetbrains.annotations.NotNull;
import s5.f;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class RetryAndFollowUpInterceptor implements Interceptor {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final int MAX_FOLLOW_UPS = 20;

    @NotNull
    private final a client;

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

    public RetryAndFollowUpInterceptor(@NotNull a aVar) {
        h.f(aVar, "client");
        this.client = aVar;
    }

    private final y buildRedirectRequest(a0 a0Var, String str) {
        String W;
        u p6;
        boolean z6;
        z zVar = null;
        if (!this.client.s() || (W = a0.W(a0Var, "Location", null, 2, null)) == null || (p6 = a0Var.x0().m().p(W)) == null) {
            return null;
        }
        if (!h.a(p6.q(), a0Var.x0().m().q()) && !this.client.t()) {
            return null;
        }
        y.a j6 = a0Var.x0().j();
        if (HttpMethod.permitsRequestBody(str)) {
            int B = a0Var.B();
            HttpMethod httpMethod = HttpMethod.INSTANCE;
            if (!httpMethod.redirectsWithBody(str) && B != 308 && B != 307) {
                z6 = false;
            } else {
                z6 = true;
            }
            if (httpMethod.redirectsToGet(str) && B != 308 && B != 307) {
                j6.m("GET", null);
            } else {
                if (z6) {
                    zVar = a0Var.x0().a();
                }
                j6.m(str, zVar);
            }
            if (!z6) {
                j6.n("Transfer-Encoding");
                j6.n("Content-Length");
                j6.n("Content-Type");
            }
        }
        if (!_UtilJvmKt.canReuseConnectionFor(a0Var.x0().m(), p6)) {
            j6.n("Authorization");
        }
        return j6.q(p6).a();
    }

    private final y followUpRequest(a0 a0Var, Exchange exchange) {
        c0 c0Var;
        RealConnection connection$okhttp;
        if (exchange != null && (connection$okhttp = exchange.getConnection$okhttp()) != null) {
            c0Var = connection$okhttp.route();
        } else {
            c0Var = null;
        }
        int B = a0Var.B();
        String i6 = a0Var.x0().i();
        if (B != 307 && B != 308) {
            if (B != 401) {
                if (B != 421) {
                    if (B != 503) {
                        if (B != 407) {
                            if (B != 408) {
                                switch (B) {
                                    case 300:
                                    case 301:
                                    case 302:
                                    case 303:
                                        break;
                                    default:
                                        return null;
                                }
                            } else {
                                if (!this.client.H()) {
                                    return null;
                                }
                                z a7 = a0Var.x0().a();
                                if (a7 != null && a7.isOneShot()) {
                                    return null;
                                }
                                a0 u02 = a0Var.u0();
                                if ((u02 != null && u02.B() == 408) || retryAfter(a0Var, 0) > 0) {
                                    return null;
                                }
                                return a0Var.x0();
                            }
                        } else {
                            h.c(c0Var);
                            if (c0Var.b().type() == Proxy.Type.HTTP) {
                                return this.client.E().authenticate(c0Var, a0Var);
                            }
                            throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                        }
                    } else {
                        a0 u03 = a0Var.u0();
                        if ((u03 != null && u03.B() == 503) || retryAfter(a0Var, Integer.MAX_VALUE) != 0) {
                            return null;
                        }
                        return a0Var.x0();
                    }
                } else {
                    z a8 = a0Var.x0().a();
                    if ((a8 != null && a8.isOneShot()) || exchange == null || !exchange.isCoalescedConnection$okhttp()) {
                        return null;
                    }
                    exchange.getConnection$okhttp().noCoalescedConnections$okhttp();
                    return a0Var.x0();
                }
            } else {
                return this.client.f().authenticate(c0Var, a0Var);
            }
        }
        return buildRedirectRequest(a0Var, i6);
    }

    private final boolean isRecoverable(IOException iOException, boolean z6) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            if (!(iOException instanceof SocketTimeoutException) || z6) {
                return false;
            }
            return true;
        }
        if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        return true;
    }

    private final boolean recover(IOException iOException, RealCall realCall, y yVar) {
        boolean z6 = iOException instanceof ConnectionShutdownException;
        boolean z7 = !z6;
        if (!this.client.H()) {
            return false;
        }
        if ((!z6 && requestIsOneShot(iOException, yVar)) || !isRecoverable(iOException, z7) || !realCall.retryAfterFailure()) {
            return false;
        }
        return true;
    }

    private final boolean requestIsOneShot(IOException iOException, y yVar) {
        z a7 = yVar.a();
        if ((a7 != null && a7.isOneShot()) || (iOException instanceof FileNotFoundException)) {
            return true;
        }
        return false;
    }

    private final int retryAfter(a0 a0Var, int i6) {
        String W = a0.W(a0Var, "Retry-After", null, 2, null);
        if (W == null) {
            return i6;
        }
        if (new j("\\d+").b(W)) {
            Integer valueOf = Integer.valueOf(W);
            h.e(valueOf, "valueOf(...)");
            return valueOf.intValue();
        }
        return Integer.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        r0 = r12.proceed(r0).t0().q(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
    
        if (r7 == null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
    
        r6 = okhttp3.internal.UnreadableResponseBodyKt.stripBody(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
    
        r7 = r0.n(r6).c();
        r0 = r1.getInterceptorScopedExchange$okhttp();
        r6 = followUpRequest(r7, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
    
        if (r6 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0065, code lost:
    
        r0 = r6.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0069, code lost:
    
        if (r0 == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006f, code lost:
    
        if (r0.isOneShot() == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0071, code lost:
    
        r1.getEventListener$okhttp().q(r1, r7, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
    
        r1.exitNetworkInterceptorExchange$okhttp(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007b, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007c, code lost:
    
        okhttp3.internal._UtilCommonKt.closeQuietly(r7.c());
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0087, code lost:
    
        if (r8 > 20) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0089, code lost:
    
        r1.getEventListener$okhttp().q(r1, r7, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0095, code lost:
    
        r1.getEventListener$okhttp().q(r1, r7, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b2, code lost:
    
        throw new java.net.ProtocolException("Too many follow-up requests: " + r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x004c, code lost:
    
        if (r0 == null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0052, code lost:
    
        if (r0.isDuplex$okhttp() == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0054, code lost:
    
        r1.timeoutEarlyExit();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0057, code lost:
    
        r1.getEventListener$okhttp().q(r1, r7, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x005e, code lost:
    
        r1.exitNetworkInterceptorExchange$okhttp(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0061, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0062, code lost:
    
        r12 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00da, code lost:
    
        r1.exitNetworkInterceptorExchange$okhttp(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00dd, code lost:
    
        throw r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0039, code lost:
    
        r6 = null;
     */
    @Override // okhttp3.Interceptor
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a0 intercept(@NotNull Interceptor.Chain chain) {
        y followUpRequest;
        h.f(chain, "chain");
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        y request$okhttp = realInterceptorChain.getRequest$okhttp();
        RealCall call$okhttp = realInterceptorChain.getCall$okhttp();
        List j6 = m.j();
        boolean z6 = false;
        int i6 = 0;
        a0 a0Var = null;
        while (true) {
            boolean z7 = true;
            while (true) {
                call$okhttp.enterNetworkInterceptorExchange(request$okhttp, z7, realInterceptorChain);
                try {
                    if (!call$okhttp.isCanceled()) {
                        try {
                            break;
                        } catch (IOException e6) {
                            boolean recover = recover(e6, call$okhttp, request$okhttp);
                            call$okhttp.getEventListener$okhttp().D(call$okhttp, e6, recover);
                            if (recover) {
                                j6 = m.O(j6, e6);
                                call$okhttp.exitNetworkInterceptorExchange$okhttp(true);
                                z7 = false;
                            } else {
                                throw _UtilCommonKt.withSuppressed(e6, j6);
                            }
                        }
                    } else {
                        throw new IOException("Canceled");
                    }
                } catch (Throwable th) {
                    th = th;
                    z6 = true;
                }
            }
            call$okhttp.exitNetworkInterceptorExchange$okhttp(true);
            request$okhttp = followUpRequest;
        }
    }
}
