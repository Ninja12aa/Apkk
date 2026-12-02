package okhttp3.internal.connection;

import a6.c0;
import a6.s;
import a6.u;
import a6.x;
import g5.r;
import io.reactivex.annotations.SchedulerSupport;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.Proxy;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Connection;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.Lockable;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http1.Http1ExchangeCodec;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.FlowControlListener;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2ExchangeCodec;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.internal.tls.OkHostnameVerifier;
import okio.e;
import okio.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.f;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class RealConnection extends Http2Connection.Listener implements Connection, ExchangeCodec.Carrier, Lockable {

    @NotNull
    public static final Companion Companion = new Companion(null);
    public static final long IDLE_CONNECTION_HEALTHY_NS = 10000000000L;
    private int allocationLimit;

    @NotNull
    private final List<Reference<RealCall>> calls;

    @NotNull
    private final ConnectionListener connectionListener;

    @NotNull
    private final RealConnectionPool connectionPool;

    @Nullable
    private final s handshake;

    @Nullable
    private Http2Connection http2Connection;
    private long idleAtNs;

    @NotNull
    private final Socket javaNetSocket;
    private boolean noCoalescedConnections;
    private boolean noNewExchanges;
    private final int pingIntervalMillis;

    @NotNull
    private final x protocol;

    @NotNull
    private final Socket rawSocket;
    private int refusedStreamCount;

    @NotNull
    private final c0 route;
    private int routeFailureCount;

    @NotNull
    private final BufferedSocket socket;
    private int successCount;

    @NotNull
    private final TaskRunner taskRunner;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        @NotNull
        public final RealConnection newTestConnection(@NotNull TaskRunner taskRunner, @NotNull RealConnectionPool realConnectionPool, @NotNull c0 c0Var, @NotNull Socket socket, long j6) {
            h.f(taskRunner, "taskRunner");
            h.f(realConnectionPool, "connectionPool");
            h.f(c0Var, "route");
            h.f(socket, "socket");
            RealConnection realConnection = new RealConnection(taskRunner, realConnectionPool, c0Var, new Socket(), socket, null, x.f390i, new BufferedSocket() { // from class: okhttp3.internal.connection.RealConnection$Companion$newTestConnection$bufferedSocket$1
                private final e sink = new e();
                private final e source = new e();

                @Override // okhttp3.internal.connection.BufferedSocket, okio.Socket
                public e getSink() {
                    return this.sink;
                }

                @Override // okhttp3.internal.connection.BufferedSocket, okio.Socket
                public e getSource() {
                    return this.source;
                }

                @Override // okhttp3.internal.connection.BufferedSocket, okio.Socket
                public void cancel() {
                }
            }, 0, ConnectionListener.Companion.getNONE());
            realConnection.setIdleAtNs(j6);
            return realConnection;
        }

        private Companion() {
        }
    }

    public RealConnection(@NotNull TaskRunner taskRunner, @NotNull RealConnectionPool realConnectionPool, @NotNull c0 c0Var, @NotNull Socket socket, @NotNull Socket socket2, @Nullable s sVar, @NotNull x xVar, @NotNull BufferedSocket bufferedSocket, int i6, @NotNull ConnectionListener connectionListener) {
        h.f(taskRunner, "taskRunner");
        h.f(realConnectionPool, "connectionPool");
        h.f(c0Var, "route");
        h.f(socket, "rawSocket");
        h.f(socket2, "javaNetSocket");
        h.f(xVar, "protocol");
        h.f(bufferedSocket, "socket");
        h.f(connectionListener, "connectionListener");
        this.taskRunner = taskRunner;
        this.connectionPool = realConnectionPool;
        this.route = c0Var;
        this.rawSocket = socket;
        this.javaNetSocket = socket2;
        this.handshake = sVar;
        this.protocol = xVar;
        this.socket = bufferedSocket;
        this.pingIntervalMillis = i6;
        this.connectionListener = connectionListener;
        this.allocationLimit = 1;
        this.calls = new ArrayList();
        this.idleAtNs = Long.MAX_VALUE;
    }

    private final boolean certificateSupportHost(u uVar, s sVar) {
        List e6 = sVar.e();
        if (!e6.isEmpty()) {
            OkHostnameVerifier okHostnameVerifier = OkHostnameVerifier.INSTANCE;
            String h6 = uVar.h();
            Object obj = e6.get(0);
            h.d(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            if (okHostnameVerifier.verify(h6, (X509Certificate) obj)) {
                return true;
            }
        }
        return false;
    }

    private final boolean routeMatchesAny(List<c0> list) {
        List<c0> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        for (c0 c0Var : list2) {
            Proxy.Type type = c0Var.b().type();
            Proxy.Type type2 = Proxy.Type.DIRECT;
            if (type == type2 && getRoute().b().type() == type2 && h.a(getRoute().d(), c0Var.d())) {
                return true;
            }
        }
        return false;
    }

    private final void startHttp2() {
        FlowControlListener flowControlListener;
        this.javaNetSocket.setSoTimeout(0);
        Object obj = this.connectionListener;
        if (obj instanceof FlowControlListener) {
            flowControlListener = (FlowControlListener) obj;
        } else {
            flowControlListener = null;
        }
        if (flowControlListener == null) {
            flowControlListener = FlowControlListener.None.INSTANCE;
        }
        Http2Connection build = new Http2Connection.Builder(true, this.taskRunner).socket(this.socket, getRoute().a().l().h()).listener(this).pingIntervalMillis(this.pingIntervalMillis).flowControlListener(flowControlListener).build();
        this.http2Connection = build;
        this.allocationLimit = Http2Connection.Companion.getDEFAULT_SETTINGS().getMaxConcurrentStreams();
        Http2Connection.start$default(build, false, 1, null);
    }

    private final boolean supportsUrl(u uVar) {
        s sVar;
        if (_UtilJvmKt.assertionsEnabled && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        u l6 = getRoute().a().l();
        if (uVar.m() != l6.m()) {
            return false;
        }
        if (h.a(uVar.h(), l6.h())) {
            return true;
        }
        if (this.noCoalescedConnections || (sVar = this.handshake) == null || !certificateSupportHost(uVar, sVar)) {
            return false;
        }
        return true;
    }

    @Override // okhttp3.internal.http.ExchangeCodec.Carrier
    /* renamed from: cancel */
    public void mo11cancel() {
        _UtilJvmKt.closeQuietly(this.rawSocket);
    }

    public final void connectFailed$okhttp(@NotNull okhttp3.a aVar, @NotNull c0 c0Var, @NotNull IOException iOException) {
        h.f(aVar, "client");
        h.f(c0Var, "failedRoute");
        h.f(iOException, "failure");
        if (c0Var.b().type() != Proxy.Type.DIRECT) {
            a6.a a7 = c0Var.a();
            a7.i().connectFailed(a7.l().r(), c0Var.b().address(), iOException);
        }
        aVar.u().failed(c0Var);
    }

    public final int getAllocationLimit$okhttp() {
        return this.allocationLimit;
    }

    @NotNull
    public final List<Reference<RealCall>> getCalls() {
        return this.calls;
    }

    @NotNull
    public final ConnectionListener getConnectionListener$okhttp() {
        return this.connectionListener;
    }

    @NotNull
    public final RealConnectionPool getConnectionPool() {
        return this.connectionPool;
    }

    public final long getIdleAtNs() {
        return this.idleAtNs;
    }

    public final boolean getNoNewExchanges() {
        return this.noNewExchanges;
    }

    @Override // okhttp3.internal.http.ExchangeCodec.Carrier
    @NotNull
    public c0 getRoute() {
        return this.route;
    }

    public final int getRouteFailureCount$okhttp() {
        return this.routeFailureCount;
    }

    @NotNull
    public final TaskRunner getTaskRunner() {
        return this.taskRunner;
    }

    @Nullable
    public s handshake() {
        return this.handshake;
    }

    public final void incrementSuccessCount$okhttp() {
        synchronized (this) {
            this.successCount++;
        }
    }

    public final boolean isEligible$okhttp(@NotNull a6.a aVar, @Nullable List<c0> list) {
        h.f(aVar, "address");
        if (_UtilJvmKt.assertionsEnabled && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        if (this.calls.size() >= this.allocationLimit || this.noNewExchanges || !getRoute().a().d(aVar)) {
            return false;
        }
        if (h.a(aVar.l().h(), route().a().l().h())) {
            return true;
        }
        if (this.http2Connection == null || list == null || !routeMatchesAny(list) || aVar.e() != OkHostnameVerifier.INSTANCE || !supportsUrl(aVar.l())) {
            return false;
        }
        try {
            a6.e a7 = aVar.a();
            h.c(a7);
            String h6 = aVar.l().h();
            s handshake = handshake();
            h.c(handshake);
            a7.b(h6, handshake.e());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public final boolean isHealthy(boolean z6) {
        long j6;
        if (_UtilJvmKt.assertionsEnabled && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        long nanoTime = System.nanoTime();
        if (!this.rawSocket.isClosed() && !this.javaNetSocket.isClosed() && !this.javaNetSocket.isInputShutdown() && !this.javaNetSocket.isOutputShutdown()) {
            Http2Connection http2Connection = this.http2Connection;
            if (http2Connection != null) {
                return http2Connection.isHealthy(nanoTime);
            }
            synchronized (this) {
                j6 = nanoTime - this.idleAtNs;
            }
            if (j6 >= IDLE_CONNECTION_HEALTHY_NS && z6) {
                return _UtilJvmKt.isHealthy(this.javaNetSocket, this.socket.getSource());
            }
            return true;
        }
        return false;
    }

    public final boolean isMultiplexed$okhttp() {
        if (this.http2Connection != null) {
            return true;
        }
        return false;
    }

    @NotNull
    public final ExchangeCodec newCodec$okhttp(@NotNull okhttp3.a aVar, @NotNull RealInterceptorChain realInterceptorChain) {
        h.f(aVar, "client");
        h.f(realInterceptorChain, "chain");
        BufferedSocket bufferedSocket = this.socket;
        Http2Connection http2Connection = this.http2Connection;
        if (http2Connection != null) {
            return new Http2ExchangeCodec(aVar, this, realInterceptorChain, http2Connection);
        }
        this.javaNetSocket.setSoTimeout(realInterceptorChain.readTimeoutMillis());
        w0 timeout = bufferedSocket.getSource().timeout();
        long readTimeoutMillis$okhttp = realInterceptorChain.getReadTimeoutMillis$okhttp();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeout.timeout(readTimeoutMillis$okhttp, timeUnit);
        bufferedSocket.getSink().timeout().timeout(realInterceptorChain.getWriteTimeoutMillis$okhttp(), timeUnit);
        return new Http1ExchangeCodec(aVar, this, bufferedSocket);
    }

    public final void noCoalescedConnections$okhttp() {
        synchronized (this) {
            this.noCoalescedConnections = true;
            r rVar = r.f11914a;
        }
    }

    @Override // okhttp3.internal.http.ExchangeCodec.Carrier
    public void noNewExchanges() {
        synchronized (this) {
            this.noNewExchanges = true;
            r rVar = r.f11914a;
        }
        this.connectionListener.noNewExchanges(this);
    }

    @Override // okhttp3.internal.http2.Http2Connection.Listener
    public void onSettings(@NotNull Http2Connection http2Connection, @NotNull Settings settings) {
        h.f(http2Connection, "connection");
        h.f(settings, "settings");
        synchronized (this) {
            this.allocationLimit = settings.getMaxConcurrentStreams();
            r rVar = r.f11914a;
        }
    }

    @Override // okhttp3.internal.http2.Http2Connection.Listener
    public void onStream(@NotNull Http2Stream http2Stream) {
        h.f(http2Stream, "stream");
        http2Stream.close(ErrorCode.REFUSED_STREAM, null);
    }

    @NotNull
    public x protocol() {
        return this.protocol;
    }

    @NotNull
    public c0 route() {
        return getRoute();
    }

    public final void setIdleAtNs(long j6) {
        this.idleAtNs = j6;
    }

    public final void setNoNewExchanges(boolean z6) {
        this.noNewExchanges = z6;
    }

    public final void setRouteFailureCount$okhttp(int i6) {
        this.routeFailureCount = i6;
    }

    @NotNull
    public Socket socket() {
        return this.javaNetSocket;
    }

    public final void start() {
        this.idleAtNs = System.nanoTime();
        x xVar = this.protocol;
        if (xVar != x.f390i && xVar != x.f391j) {
            return;
        }
        startHttp2();
    }

    @NotNull
    public String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder();
        sb.append("Connection{");
        sb.append(getRoute().a().l().h());
        sb.append(':');
        sb.append(getRoute().a().l().m());
        sb.append(", proxy=");
        sb.append(getRoute().b());
        sb.append(" hostAddress=");
        sb.append(getRoute().d());
        sb.append(" cipherSuite=");
        s sVar = this.handshake;
        if (sVar == null || (obj = sVar.b()) == null) {
            obj = SchedulerSupport.NONE;
        }
        sb.append(obj);
        sb.append(" protocol=");
        sb.append(this.protocol);
        sb.append('}');
        return sb.toString();
    }

    @Override // okhttp3.internal.http.ExchangeCodec.Carrier
    public void trackFailure(@NotNull RealCall realCall, @Nullable IOException iOException) {
        boolean z6;
        h.f(realCall, "call");
        synchronized (this) {
            try {
                if (iOException instanceof StreamResetException) {
                    if (((StreamResetException) iOException).errorCode == ErrorCode.REFUSED_STREAM) {
                        int i6 = this.refusedStreamCount + 1;
                        this.refusedStreamCount = i6;
                        if (i6 > 1) {
                            z6 = !this.noNewExchanges;
                            this.noNewExchanges = true;
                            this.routeFailureCount++;
                            r rVar = r.f11914a;
                        }
                        z6 = false;
                        r rVar2 = r.f11914a;
                    } else {
                        if (((StreamResetException) iOException).errorCode != ErrorCode.CANCEL || !realCall.isCanceled()) {
                            z6 = !this.noNewExchanges;
                            this.noNewExchanges = true;
                            this.routeFailureCount++;
                            r rVar22 = r.f11914a;
                        }
                        z6 = false;
                        r rVar222 = r.f11914a;
                    }
                } else {
                    if (isMultiplexed$okhttp()) {
                        if (iOException instanceof ConnectionShutdownException) {
                        }
                        z6 = false;
                        r rVar2222 = r.f11914a;
                    }
                    boolean z7 = !this.noNewExchanges;
                    this.noNewExchanges = true;
                    if (this.successCount == 0) {
                        if (iOException != null) {
                            connectFailed$okhttp(realCall.getClient(), getRoute(), iOException);
                        }
                        this.routeFailureCount++;
                    }
                    z6 = z7;
                    r rVar22222 = r.f11914a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z6) {
            this.connectionListener.noNewExchanges(this);
        }
    }

    public final void useAsSocket$okhttp() {
        this.javaNetSocket.setSoTimeout(0);
        noNewExchanges();
    }
}
