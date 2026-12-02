package okhttp3.internal.connection;

import a6.a0;
import a6.c0;
import a6.e;
import a6.i;
import a6.s;
import a6.x;
import a6.y;
import g5.r;
import java.io.IOException;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import kotlin.Metadata;
import kotlin.collections.m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.l;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.RoutePlanner;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http1.Http1ExchangeCodec;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.OkHostnameVerifier;
import okio.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.f;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class ConnectPlan implements RoutePlanner.Plan, ExchangeCodec.Carrier {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final int MAX_TUNNEL_ATTEMPTS = 21;

    @NotNull
    private static final String NPE_THROW_WITH_NULL = "throw with null exception";
    private final int attempt;

    @NotNull
    private final RealCall call;
    private volatile boolean canceled;

    @Nullable
    private RealConnection connection;

    @NotNull
    private final RealConnectionPool connectionPool;
    private final int connectionSpecIndex;

    @Nullable
    private s handshake;
    private final boolean isTlsFallback;

    @Nullable
    private Socket javaNetSocket;
    private final int pingIntervalMillis;

    @Nullable
    private x protocol;

    @Nullable
    private Socket rawSocket;
    private final int readTimeoutMillis;
    private final boolean retryOnConnectionFailure;

    @NotNull
    private final c0 route;

    @NotNull
    private final RealRoutePlanner routePlanner;

    @Nullable
    private final List<c0> routes;
    private BufferedSocket socket;
    private final int socketConnectTimeoutMillis;
    private final int socketReadTimeoutMillis;

    @NotNull
    private final TaskRunner taskRunner;

    @Nullable
    private final y tunnelRequest;
    private final int writeTimeoutMillis;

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

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Proxy.Type.HTTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ConnectPlan(@NotNull TaskRunner taskRunner, @NotNull RealConnectionPool realConnectionPool, int i6, int i7, int i8, int i9, int i10, boolean z6, @NotNull RealCall realCall, @NotNull RealRoutePlanner realRoutePlanner, @NotNull c0 c0Var, @Nullable List<c0> list, int i11, @Nullable y yVar, int i12, boolean z7) {
        h.f(taskRunner, "taskRunner");
        h.f(realConnectionPool, "connectionPool");
        h.f(realCall, "call");
        h.f(realRoutePlanner, "routePlanner");
        h.f(c0Var, "route");
        this.taskRunner = taskRunner;
        this.connectionPool = realConnectionPool;
        this.readTimeoutMillis = i6;
        this.writeTimeoutMillis = i7;
        this.socketConnectTimeoutMillis = i8;
        this.socketReadTimeoutMillis = i9;
        this.pingIntervalMillis = i10;
        this.retryOnConnectionFailure = z6;
        this.call = realCall;
        this.routePlanner = realRoutePlanner;
        this.route = c0Var;
        this.routes = list;
        this.attempt = i11;
        this.tunnelRequest = yVar;
        this.connectionSpecIndex = i12;
        this.isTlsFallback = z7;
    }

    private final void connectSocket() {
        int i6;
        Socket createSocket;
        Proxy.Type type = getRoute().b().type();
        if (type == null) {
            i6 = -1;
        } else {
            i6 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        }
        if (i6 != 1 && i6 != 2) {
            createSocket = new Socket(getRoute().b());
        } else {
            createSocket = getRoute().a().j().createSocket();
            h.c(createSocket);
        }
        this.rawSocket = createSocket;
        if (!this.canceled) {
            createSocket.setSoTimeout(this.socketReadTimeoutMillis);
            try {
                Platform.Companion.get().connectSocket(createSocket, getRoute().d(), this.socketConnectTimeoutMillis);
                try {
                    this.socket = BufferedSocketKt.asBufferedSocket(createSocket);
                    return;
                } catch (NullPointerException e6) {
                    if (!h.a(e6.getMessage(), NPE_THROW_WITH_NULL)) {
                        return;
                    } else {
                        throw new IOException(e6);
                    }
                }
            } catch (ConnectException e7) {
                ConnectException connectException = new ConnectException("Failed to connect to " + getRoute().d());
                connectException.initCause(e7);
                throw connectException;
            }
        }
        throw new IOException("canceled");
    }

    private final void connectTls(SSLSocket sSLSocket, i iVar) {
        x xVar;
        final a6.a a7 = getRoute().a();
        try {
            if (iVar.h()) {
                Platform.Companion.get().configureTlsExtensions(sSLSocket, a7.l().h(), a7.f());
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            s.a aVar = s.f332e;
            h.c(session);
            final s d6 = aVar.d(session);
            HostnameVerifier e6 = a7.e();
            h.c(e6);
            boolean verify = e6.verify(a7.l().h(), session);
            String str = null;
            if (!verify) {
                List e7 = d6.e();
                if (!e7.isEmpty()) {
                    Object obj = e7.get(0);
                    h.d(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    X509Certificate x509Certificate = (X509Certificate) obj;
                    throw new SSLPeerUnverifiedException(l.i("\n            |Hostname " + a7.l().h() + " not verified:\n            |    certificate: " + e.f203c.a(x509Certificate) + "\n            |    DN: " + x509Certificate.getSubjectDN().getName() + "\n            |    subjectAltNames: " + OkHostnameVerifier.INSTANCE.allSubjectAltNames(x509Certificate) + "\n            ", null, 1, null));
                }
                throw new SSLPeerUnverifiedException("Hostname " + a7.l().h() + " not verified (no certificates)");
            }
            final e a8 = a7.a();
            h.c(a8);
            final s sVar = new s(d6.g(), d6.b(), d6.d(), new Function0() { // from class: okhttp3.internal.connection.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    List connectTls$lambda$0;
                    connectTls$lambda$0 = ConnectPlan.connectTls$lambda$0(e.this, d6, a7);
                    return connectTls$lambda$0;
                }
            });
            this.handshake = sVar;
            a8.d(a7.l().h(), new Function0() { // from class: okhttp3.internal.connection.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    List connectTls$lambda$1;
                    connectTls$lambda$1 = ConnectPlan.connectTls$lambda$1(s.this);
                    return connectTls$lambda$1;
                }
            });
            if (iVar.h()) {
                str = Platform.Companion.get().getSelectedProtocol(sSLSocket);
            }
            this.javaNetSocket = sSLSocket;
            this.socket = BufferedSocketKt.asBufferedSocket(sSLSocket);
            if (str != null) {
                xVar = x.f386e.a(str);
            } else {
                xVar = x.f388g;
            }
            this.protocol = xVar;
            Platform.Companion.get().afterHandshake(sSLSocket);
        } catch (Throwable th) {
            Platform.Companion.get().afterHandshake(sSLSocket);
            _UtilJvmKt.closeQuietly(sSLSocket);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List connectTls$lambda$0(e eVar, s sVar, a6.a aVar) {
        CertificateChainCleaner f6 = eVar.f();
        h.c(f6);
        return f6.clean(sVar.e(), aVar.l().h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List connectTls$lambda$1(s sVar) {
        List<Certificate> e6 = sVar.e();
        ArrayList arrayList = new ArrayList(m.t(e6, 10));
        for (Certificate certificate : e6) {
            h.d(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            arrayList.add((X509Certificate) certificate);
        }
        return arrayList;
    }

    private final ConnectPlan copy(int i6, y yVar, int i7, boolean z6) {
        return new ConnectPlan(this.taskRunner, this.connectionPool, this.readTimeoutMillis, this.writeTimeoutMillis, this.socketConnectTimeoutMillis, this.socketReadTimeoutMillis, this.pingIntervalMillis, this.retryOnConnectionFailure, this.call, this.routePlanner, getRoute(), this.routes, i6, yVar, i7, z6);
    }

    static /* synthetic */ ConnectPlan copy$default(ConnectPlan connectPlan, int i6, y yVar, int i7, boolean z6, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i6 = connectPlan.attempt;
        }
        if ((i8 & 2) != 0) {
            yVar = connectPlan.tunnelRequest;
        }
        if ((i8 & 4) != 0) {
            i7 = connectPlan.connectionSpecIndex;
        }
        if ((i8 & 8) != 0) {
            z6 = connectPlan.isTlsFallback;
        }
        return connectPlan.copy(i6, yVar, i7, z6);
    }

    private final y createTunnel() {
        y yVar = this.tunnelRequest;
        h.c(yVar);
        String str = "CONNECT " + _UtilJvmKt.toHostHeader(getRoute().a().l(), true) + " HTTP/1.1";
        while (true) {
            BufferedSocket bufferedSocket = this.socket;
            if (bufferedSocket == null) {
                h.v("socket");
                bufferedSocket = null;
            }
            Http1ExchangeCodec http1ExchangeCodec = new Http1ExchangeCodec(null, this, bufferedSocket);
            BufferedSocket bufferedSocket2 = this.socket;
            if (bufferedSocket2 == null) {
                h.v("socket");
                bufferedSocket2 = null;
            }
            w0 timeout = bufferedSocket2.getSource().timeout();
            long j6 = this.readTimeoutMillis;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            timeout.timeout(j6, timeUnit);
            BufferedSocket bufferedSocket3 = this.socket;
            if (bufferedSocket3 == null) {
                h.v("socket");
                bufferedSocket3 = null;
            }
            bufferedSocket3.getSink().timeout().timeout(this.writeTimeoutMillis, timeUnit);
            http1ExchangeCodec.writeRequest(yVar.f(), str);
            http1ExchangeCodec.finishRequest();
            a0.a readResponseHeaders = http1ExchangeCodec.readResponseHeaders(false);
            h.c(readResponseHeaders);
            a0 c7 = readResponseHeaders.q(yVar).c();
            http1ExchangeCodec.skipConnectBody(c7);
            int B = c7.B();
            if (B == 200) {
                return null;
            }
            if (B == 407) {
                y authenticate = getRoute().a().h().authenticate(getRoute(), c7);
                if (authenticate != null) {
                    if (l.r("close", a0.W(c7, "Connection", null, 2, null), true)) {
                        return authenticate;
                    }
                    yVar = authenticate;
                } else {
                    throw new IOException("Failed to authenticate with proxy");
                }
            } else {
                throw new IOException("Unexpected response code for CONNECT: " + c7.B());
            }
        }
    }

    @Override // okhttp3.internal.connection.RoutePlanner.Plan, okhttp3.internal.http.ExchangeCodec.Carrier
    /* renamed from: cancel */
    public void mo11cancel() {
        this.canceled = true;
        Socket socket = this.rawSocket;
        if (socket != null) {
            _UtilJvmKt.closeQuietly(socket);
        }
    }

    public final void closeQuietly() {
        Socket socket = this.javaNetSocket;
        if (socket != null) {
            _UtilJvmKt.closeQuietly(socket);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00fb  */
    @Override // okhttp3.internal.connection.RoutePlanner.Plan
    @NotNull
    /* renamed from: connectTcp */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RoutePlanner.ConnectResult mo15connectTcp() {
        ConnectPlan connectPlan;
        ConnectPlan connectPlan2;
        Socket socket;
        Socket socket2;
        if (this.rawSocket == null) {
            this.call.getPlansToCancel$okhttp().add(this);
            boolean z6 = false;
            try {
                try {
                    this.call.getEventListener$okhttp().j(this.call, getRoute().d(), getRoute().b());
                    this.connectionPool.getConnectionListener$okhttp().connectStart(getRoute(), this.call);
                    connectSocket();
                    z6 = true;
                    connectPlan2 = this;
                    try {
                        RoutePlanner.ConnectResult connectResult = new RoutePlanner.ConnectResult(connectPlan2, null, null, 6, null);
                        connectPlan2.call.getPlansToCancel$okhttp().remove(this);
                        return connectResult;
                    } catch (IOException e6) {
                        e = e6;
                        IOException iOException = e;
                        if (getRoute().a().g() == null && getRoute().b().type() != Proxy.Type.DIRECT) {
                            getRoute().a().i().connectFailed(getRoute().a().l().r(), getRoute().b().address(), iOException);
                        }
                        connectPlan2.call.getEventListener$okhttp().i(connectPlan2.call, getRoute().d(), getRoute().b(), null, iOException);
                        connectPlan2.connectionPool.getConnectionListener$okhttp().connectFailed(getRoute(), connectPlan2.call, iOException);
                        ConnectPlan connectPlan3 = connectPlan2;
                        try {
                            RoutePlanner.ConnectResult connectResult2 = new RoutePlanner.ConnectResult(connectPlan3, null, iOException, 2, null);
                            connectPlan2.call.getPlansToCancel$okhttp().remove(this);
                            if (!z6 && (socket2 = connectPlan2.rawSocket) != null) {
                                _UtilJvmKt.closeQuietly(socket2);
                            }
                            return connectResult2;
                        } catch (Throwable th) {
                            th = th;
                            connectPlan = connectPlan3;
                            connectPlan.call.getPlansToCancel$okhttp().remove(this);
                            if (!z6) {
                                _UtilJvmKt.closeQuietly(socket);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    connectPlan.call.getPlansToCancel$okhttp().remove(this);
                    if (!z6 && (socket = connectPlan.rawSocket) != null) {
                        _UtilJvmKt.closeQuietly(socket);
                    }
                    throw th;
                }
            } catch (IOException e7) {
                e = e7;
                connectPlan2 = this;
            } catch (Throwable th3) {
                th = th3;
                connectPlan = this;
                connectPlan.call.getPlansToCancel$okhttp().remove(this);
                if (!z6) {
                }
                throw th;
            }
        } else {
            throw new IllegalStateException("TCP already connected");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x01d8  */
    @Override // okhttp3.internal.connection.RoutePlanner.Plan
    @NotNull
    /* renamed from: connectTlsEtc */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RoutePlanner.ConnectResult mo16connectTlsEtc() {
        IOException iOException;
        ConnectPlan connectPlan;
        Socket socket = this.rawSocket;
        if (socket != null) {
            if (!isReady()) {
                List b7 = getRoute().a().b();
                this.call.getPlansToCancel$okhttp().add(this);
                ConnectPlan connectPlan2 = null;
                boolean z6 = false;
                try {
                    try {
                        if (this.tunnelRequest != null) {
                            RoutePlanner.ConnectResult connectTunnel$okhttp = connectTunnel$okhttp();
                            if (connectTunnel$okhttp.getNextPlan() != null || connectTunnel$okhttp.getThrowable() != null) {
                                this.call.getPlansToCancel$okhttp().remove(this);
                                Socket socket2 = this.javaNetSocket;
                                if (socket2 != null) {
                                    _UtilJvmKt.closeQuietly(socket2);
                                }
                                _UtilJvmKt.closeQuietly(socket);
                                return connectTunnel$okhttp;
                            }
                        }
                        if (getRoute().a().k() != null) {
                            BufferedSocket bufferedSocket = this.socket;
                            if (bufferedSocket == null) {
                                h.v("socket");
                                bufferedSocket = null;
                            }
                            if (bufferedSocket.getSource().a().u()) {
                                BufferedSocket bufferedSocket2 = this.socket;
                                if (bufferedSocket2 == null) {
                                    h.v("socket");
                                    bufferedSocket2 = null;
                                }
                                if (bufferedSocket2.getSink().a().u()) {
                                    this.call.getEventListener$okhttp().G(this.call);
                                    Socket createSocket = getRoute().a().k().createSocket(socket, getRoute().a().l().h(), getRoute().a().l().m(), true);
                                    h.d(createSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
                                    SSLSocket sSLSocket = (SSLSocket) createSocket;
                                    ConnectPlan planWithCurrentOrInitialConnectionSpec$okhttp = planWithCurrentOrInitialConnectionSpec$okhttp(b7, sSLSocket);
                                    i iVar = (i) b7.get(planWithCurrentOrInitialConnectionSpec$okhttp.connectionSpecIndex);
                                    ConnectPlan nextConnectionSpec$okhttp = planWithCurrentOrInitialConnectionSpec$okhttp.nextConnectionSpec$okhttp(b7, sSLSocket);
                                    try {
                                        iVar.b(sSLSocket, planWithCurrentOrInitialConnectionSpec$okhttp.isTlsFallback);
                                        connectTls(sSLSocket, iVar);
                                        this.call.getEventListener$okhttp().F(this.call, this.handshake);
                                        connectPlan = nextConnectionSpec$okhttp;
                                    } catch (IOException e6) {
                                        iOException = e6;
                                        connectPlan = nextConnectionSpec$okhttp;
                                        this.call.getEventListener$okhttp().i(this.call, getRoute().d(), getRoute().b(), null, iOException);
                                        this.connectionPool.getConnectionListener$okhttp().connectFailed(getRoute(), this.call, iOException);
                                        if (this.retryOnConnectionFailure && RetryTlsHandshakeKt.retryTlsHandshake(iOException)) {
                                            connectPlan2 = connectPlan;
                                        }
                                        RoutePlanner.ConnectResult connectResult = new RoutePlanner.ConnectResult(this, connectPlan2, iOException);
                                        this.call.getPlansToCancel$okhttp().remove(this);
                                        if (!z6) {
                                            Socket socket3 = this.javaNetSocket;
                                            if (socket3 != null) {
                                                _UtilJvmKt.closeQuietly(socket3);
                                            }
                                            _UtilJvmKt.closeQuietly(socket);
                                        }
                                        return connectResult;
                                    }
                                }
                            }
                            throw new IOException("TLS tunnel buffered too many bytes!");
                        }
                        this.javaNetSocket = socket;
                        List f6 = getRoute().a().f();
                        x xVar = x.f391j;
                        if (!f6.contains(xVar)) {
                            xVar = x.f388g;
                        }
                        this.protocol = xVar;
                        connectPlan = null;
                        try {
                            TaskRunner taskRunner = this.taskRunner;
                            RealConnectionPool realConnectionPool = this.connectionPool;
                            c0 route = getRoute();
                            Socket socket4 = this.javaNetSocket;
                            h.c(socket4);
                            s sVar = this.handshake;
                            x xVar2 = this.protocol;
                            h.c(xVar2);
                            BufferedSocket bufferedSocket3 = this.socket;
                            if (bufferedSocket3 == null) {
                                h.v("socket");
                                bufferedSocket3 = null;
                            }
                            RealConnection realConnection = new RealConnection(taskRunner, realConnectionPool, route, socket, socket4, sVar, xVar2, bufferedSocket3, this.pingIntervalMillis, this.connectionPool.getConnectionListener$okhttp());
                            this.connection = realConnection;
                            realConnection.start();
                            this.call.getEventListener$okhttp().h(this.call, getRoute().d(), getRoute().b(), this.protocol);
                        } catch (IOException e7) {
                            iOException = e7;
                        }
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (IOException e8) {
                    iOException = e8;
                    connectPlan = null;
                }
                try {
                    RoutePlanner.ConnectResult connectResult2 = new RoutePlanner.ConnectResult(this, null, null, 6, null);
                    this.call.getPlansToCancel$okhttp().remove(this);
                    return connectResult2;
                } catch (IOException e9) {
                    iOException = e9;
                    z6 = true;
                    this.call.getEventListener$okhttp().i(this.call, getRoute().d(), getRoute().b(), null, iOException);
                    this.connectionPool.getConnectionListener$okhttp().connectFailed(getRoute(), this.call, iOException);
                    if (this.retryOnConnectionFailure) {
                        connectPlan2 = connectPlan;
                    }
                    RoutePlanner.ConnectResult connectResult3 = new RoutePlanner.ConnectResult(this, connectPlan2, iOException);
                    this.call.getPlansToCancel$okhttp().remove(this);
                    if (!z6) {
                    }
                    return connectResult3;
                } catch (Throwable th2) {
                    th = th2;
                    z6 = true;
                    this.call.getPlansToCancel$okhttp().remove(this);
                    if (!z6) {
                        Socket socket5 = this.javaNetSocket;
                        if (socket5 != null) {
                            _UtilJvmKt.closeQuietly(socket5);
                        }
                        _UtilJvmKt.closeQuietly(socket);
                    }
                    throw th;
                }
            }
            throw new IllegalStateException("already connected");
        }
        throw new IllegalArgumentException("TCP not connected");
    }

    @NotNull
    public final RoutePlanner.ConnectResult connectTunnel$okhttp() {
        y createTunnel = createTunnel();
        if (createTunnel == null) {
            return new RoutePlanner.ConnectResult(this, null, null, 6, null);
        }
        Socket socket = this.rawSocket;
        if (socket != null) {
            _UtilJvmKt.closeQuietly(socket);
        }
        int i6 = this.attempt + 1;
        if (i6 < 21) {
            this.call.getEventListener$okhttp().h(this.call, getRoute().d(), getRoute().b(), null);
            return new RoutePlanner.ConnectResult(this, copy$default(this, i6, createTunnel, 0, false, 12, null), null, 4, null);
        }
        ProtocolException protocolException = new ProtocolException("Too many tunnel connections attempted: 21");
        this.call.getEventListener$okhttp().i(this.call, getRoute().d(), getRoute().b(), null, protocolException);
        this.connectionPool.getConnectionListener$okhttp().connectFailed(getRoute(), this.call, protocolException);
        return new RoutePlanner.ConnectResult(this, null, protocolException, 2, null);
    }

    public final int getConnectionSpecIndex$okhttp() {
        return this.connectionSpecIndex;
    }

    @Nullable
    public final Socket getJavaNetSocket$okhttp() {
        return this.javaNetSocket;
    }

    @Override // okhttp3.internal.http.ExchangeCodec.Carrier
    @NotNull
    public c0 getRoute() {
        return this.route;
    }

    @Nullable
    public final List<c0> getRoutes$okhttp() {
        return this.routes;
    }

    @Override // okhttp3.internal.connection.RoutePlanner.Plan
    @NotNull
    /* renamed from: handleSuccess */
    public RealConnection mo12handleSuccess() {
        this.call.getClient().u().connected(getRoute());
        RealConnection realConnection = this.connection;
        h.c(realConnection);
        realConnection.getConnectionListener$okhttp().connectEnd(realConnection, getRoute(), this.call);
        ReusePlan planReusePooledConnection$okhttp = this.routePlanner.planReusePooledConnection$okhttp(this, this.routes);
        if (planReusePooledConnection$okhttp != null) {
            return planReusePooledConnection$okhttp.getConnection();
        }
        synchronized (realConnection) {
            this.connectionPool.put(realConnection);
            this.call.acquireConnectionNoEvents(realConnection);
            r rVar = r.f11914a;
        }
        this.call.getEventListener$okhttp().k(this.call, realConnection);
        realConnection.getConnectionListener$okhttp().connectionAcquired(realConnection, this.call);
        return realConnection;
    }

    @Override // okhttp3.internal.connection.RoutePlanner.Plan
    public boolean isReady() {
        if (this.protocol != null) {
            return true;
        }
        return false;
    }

    public final boolean isTlsFallback$okhttp() {
        return this.isTlsFallback;
    }

    @Nullable
    public final ConnectPlan nextConnectionSpec$okhttp(@NotNull List<i> list, @NotNull SSLSocket sSLSocket) {
        h.f(list, "connectionSpecs");
        h.f(sSLSocket, "sslSocket");
        boolean z6 = true;
        int i6 = this.connectionSpecIndex + 1;
        int size = list.size();
        for (int i7 = i6; i7 < size; i7++) {
            if (list.get(i7).e(sSLSocket)) {
                if (this.connectionSpecIndex == -1) {
                    z6 = false;
                }
                return copy$default(this, 0, null, i7, z6, 3, null);
            }
        }
        return null;
    }

    @NotNull
    public final ConnectPlan planWithCurrentOrInitialConnectionSpec$okhttp(@NotNull List<i> list, @NotNull SSLSocket sSLSocket) {
        h.f(list, "connectionSpecs");
        h.f(sSLSocket, "sslSocket");
        if (this.connectionSpecIndex != -1) {
            return this;
        }
        ConnectPlan nextConnectionSpec$okhttp = nextConnectionSpec$okhttp(list, sSLSocket);
        if (nextConnectionSpec$okhttp != null) {
            return nextConnectionSpec$okhttp;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unable to find acceptable protocols. isFallback=");
        sb.append(this.isTlsFallback);
        sb.append(", modes=");
        sb.append(list);
        sb.append(", supported protocols=");
        String[] enabledProtocols = sSLSocket.getEnabledProtocols();
        h.c(enabledProtocols);
        String arrays = Arrays.toString(enabledProtocols);
        h.e(arrays, "toString(...)");
        sb.append(arrays);
        throw new UnknownServiceException(sb.toString());
    }

    @Override // okhttp3.internal.connection.RoutePlanner.Plan
    @NotNull
    /* renamed from: retry */
    public RoutePlanner.Plan mo13retry() {
        return new ConnectPlan(this.taskRunner, this.connectionPool, this.readTimeoutMillis, this.writeTimeoutMillis, this.socketConnectTimeoutMillis, this.socketReadTimeoutMillis, this.pingIntervalMillis, this.retryOnConnectionFailure, this.call, this.routePlanner, getRoute(), this.routes, this.attempt, this.tunnelRequest, this.connectionSpecIndex, this.isTlsFallback);
    }

    public final void setJavaNetSocket$okhttp(@Nullable Socket socket) {
        this.javaNetSocket = socket;
    }

    @Override // okhttp3.internal.http.ExchangeCodec.Carrier
    public void trackFailure(@NotNull RealCall realCall, @Nullable IOException iOException) {
        h.f(realCall, "call");
    }

    @Override // okhttp3.internal.http.ExchangeCodec.Carrier
    public void noNewExchanges() {
    }
}
