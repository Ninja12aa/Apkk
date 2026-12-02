package okhttp3.internal.connection;

import a6.a0;
import a6.c0;
import a6.i;
import a6.u;
import a6.x;
import a6.y;
import java.io.IOException;
import java.net.Socket;
import java.net.UnknownServiceException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.f;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.RoutePlanner;
import okhttp3.internal.connection.RouteSelector;
import okhttp3.internal.platform.Platform;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class RealRoutePlanner implements RoutePlanner {

    @NotNull
    private final a6.a address;

    @NotNull
    private final RealCall call;

    @NotNull
    private final RealConnectionPool connectionPool;

    @NotNull
    private final f deferredPlans;
    private final boolean doExtensiveHealthChecks;
    private final boolean fastFallback;

    @Nullable
    private c0 nextRouteToTry;
    private final int pingIntervalMillis;
    private final int readTimeoutMillis;
    private final boolean retryOnConnectionFailure;

    @NotNull
    private final RouteDatabase routeDatabase;

    @Nullable
    private RouteSelector.Selection routeSelection;

    @Nullable
    private RouteSelector routeSelector;
    private final int socketConnectTimeoutMillis;
    private final int socketReadTimeoutMillis;

    @NotNull
    private final TaskRunner taskRunner;
    private final int writeTimeoutMillis;

    public RealRoutePlanner(@NotNull TaskRunner taskRunner, @NotNull RealConnectionPool realConnectionPool, int i6, int i7, int i8, int i9, int i10, boolean z6, boolean z7, @NotNull a6.a aVar, @NotNull RouteDatabase routeDatabase, @NotNull RealCall realCall, @NotNull y yVar) {
        h.f(taskRunner, "taskRunner");
        h.f(realConnectionPool, "connectionPool");
        h.f(aVar, "address");
        h.f(routeDatabase, "routeDatabase");
        h.f(realCall, "call");
        h.f(yVar, "request");
        this.taskRunner = taskRunner;
        this.connectionPool = realConnectionPool;
        this.readTimeoutMillis = i6;
        this.writeTimeoutMillis = i7;
        this.socketConnectTimeoutMillis = i8;
        this.socketReadTimeoutMillis = i9;
        this.pingIntervalMillis = i10;
        this.retryOnConnectionFailure = z6;
        this.fastFallback = z7;
        this.address = aVar;
        this.routeDatabase = routeDatabase;
        this.call = realCall;
        this.doExtensiveHealthChecks = !h.a(yVar.i(), "GET");
        this.deferredPlans = new f();
    }

    private final y createTunnelRequest(c0 c0Var) {
        y a7 = new y.a().q(c0Var.a().l()).m("CONNECT", null).k("Host", _UtilJvmKt.toHostHeader(c0Var.a().l(), true)).k("Proxy-Connection", "Keep-Alive").k("User-Agent", _UtilCommonKt.USER_AGENT).a();
        y authenticate = c0Var.a().h().authenticate(c0Var, new a0.a().q(a7).o(x.f388g).f(407).l("Preemptive Authenticate").r(-1L).p(-1L).i("Proxy-Authenticate", "OkHttp-Preemptive").c());
        if (authenticate == null) {
            return a7;
        }
        return authenticate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ConnectPlan planConnectToRoute$okhttp$default(RealRoutePlanner realRoutePlanner, c0 c0Var, List list, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            list = null;
        }
        return realRoutePlanner.planConnectToRoute$okhttp(c0Var, list);
    }

    private final ReusePlan planReuseCallConnection() {
        Socket releaseConnectionNoEvents$okhttp;
        boolean z6;
        RealConnection connection = this.call.getConnection();
        if (connection == null) {
            return null;
        }
        boolean isHealthy = connection.isHealthy(this.doExtensiveHealthChecks);
        synchronized (connection) {
            try {
                if (!isHealthy) {
                    z6 = !connection.getNoNewExchanges();
                    connection.setNoNewExchanges(true);
                    releaseConnectionNoEvents$okhttp = this.call.releaseConnectionNoEvents$okhttp();
                } else {
                    if (!connection.getNoNewExchanges() && sameHostAndPort(connection.route().a().l())) {
                        z6 = false;
                        releaseConnectionNoEvents$okhttp = null;
                    }
                    releaseConnectionNoEvents$okhttp = this.call.releaseConnectionNoEvents$okhttp();
                    z6 = false;
                }
            } finally {
            }
        }
        if (this.call.getConnection() != null) {
            if (releaseConnectionNoEvents$okhttp == null) {
                return new ReusePlan(connection);
            }
            throw new IllegalStateException("Check failed.");
        }
        if (releaseConnectionNoEvents$okhttp != null) {
            _UtilJvmKt.closeQuietly(releaseConnectionNoEvents$okhttp);
        }
        this.call.getEventListener$okhttp().l(this.call, connection);
        connection.getConnectionListener$okhttp().connectionReleased(connection, this.call);
        if (releaseConnectionNoEvents$okhttp != null) {
            connection.getConnectionListener$okhttp().connectionClosed(connection);
        } else if (z6) {
            connection.getConnectionListener$okhttp().noNewExchanges(connection);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReusePlan planReusePooledConnection$okhttp$default(RealRoutePlanner realRoutePlanner, ConnectPlan connectPlan, List list, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            connectPlan = null;
        }
        if ((i6 & 2) != 0) {
            list = null;
        }
        return realRoutePlanner.planReusePooledConnection$okhttp(connectPlan, list);
    }

    private final c0 retryRoute(RealConnection realConnection) {
        c0 c0Var;
        synchronized (realConnection) {
            c0Var = null;
            if (realConnection.getRouteFailureCount$okhttp() == 0 && realConnection.getNoNewExchanges() && _UtilJvmKt.canReuseConnectionFor(realConnection.route().a().l(), getAddress().l())) {
                c0Var = realConnection.route();
            }
        }
        return c0Var;
    }

    @Override // okhttp3.internal.connection.RoutePlanner
    @NotNull
    public a6.a getAddress() {
        return this.address;
    }

    @Override // okhttp3.internal.connection.RoutePlanner
    @NotNull
    public f getDeferredPlans() {
        return this.deferredPlans;
    }

    @Override // okhttp3.internal.connection.RoutePlanner
    public boolean hasNext(@Nullable RealConnection realConnection) {
        RouteSelector routeSelector;
        c0 retryRoute;
        if (!getDeferredPlans().isEmpty() || this.nextRouteToTry != null) {
            return true;
        }
        if (realConnection != null && (retryRoute = retryRoute(realConnection)) != null) {
            this.nextRouteToTry = retryRoute;
            return true;
        }
        RouteSelector.Selection selection = this.routeSelection;
        if ((selection != null && selection.hasNext()) || (routeSelector = this.routeSelector) == null) {
            return true;
        }
        return routeSelector.hasNext();
    }

    @Override // okhttp3.internal.connection.RoutePlanner
    public boolean isCanceled() {
        return this.call.isCanceled();
    }

    @Override // okhttp3.internal.connection.RoutePlanner
    @NotNull
    public RoutePlanner.Plan plan() {
        ReusePlan planReuseCallConnection = planReuseCallConnection();
        if (planReuseCallConnection != null) {
            return planReuseCallConnection;
        }
        ReusePlan planReusePooledConnection$okhttp$default = planReusePooledConnection$okhttp$default(this, null, null, 3, null);
        if (planReusePooledConnection$okhttp$default != null) {
            return planReusePooledConnection$okhttp$default;
        }
        if (!getDeferredPlans().isEmpty()) {
            return (RoutePlanner.Plan) getDeferredPlans().removeFirst();
        }
        ConnectPlan planConnect$okhttp = planConnect$okhttp();
        ReusePlan planReusePooledConnection$okhttp = planReusePooledConnection$okhttp(planConnect$okhttp, planConnect$okhttp.getRoutes$okhttp());
        if (planReusePooledConnection$okhttp != null) {
            return planReusePooledConnection$okhttp;
        }
        return planConnect$okhttp;
    }

    @NotNull
    public final ConnectPlan planConnect$okhttp() {
        c0 c0Var = this.nextRouteToTry;
        if (c0Var != null) {
            this.nextRouteToTry = null;
            return planConnectToRoute$okhttp$default(this, c0Var, null, 2, null);
        }
        RouteSelector.Selection selection = this.routeSelection;
        if (selection != null && selection.hasNext()) {
            return planConnectToRoute$okhttp$default(this, selection.next(), null, 2, null);
        }
        RouteSelector routeSelector = this.routeSelector;
        if (routeSelector == null) {
            routeSelector = new RouteSelector(getAddress(), this.routeDatabase, this.call, this.fastFallback);
            this.routeSelector = routeSelector;
        }
        if (routeSelector.hasNext()) {
            RouteSelector.Selection next = routeSelector.next();
            this.routeSelection = next;
            if (!isCanceled()) {
                return planConnectToRoute$okhttp(next.next(), next.getRoutes());
            }
            throw new IOException("Canceled");
        }
        throw new IOException("exhausted all routes");
    }

    @NotNull
    public final ConnectPlan planConnectToRoute$okhttp(@NotNull c0 c0Var, @Nullable List<c0> list) {
        y yVar;
        h.f(c0Var, "route");
        if (c0Var.a().k() == null) {
            if (c0Var.a().b().contains(i.f288k)) {
                String h6 = c0Var.a().l().h();
                if (!Platform.Companion.get().isCleartextTrafficPermitted(h6)) {
                    throw new UnknownServiceException("CLEARTEXT communication to " + h6 + " not permitted by network security policy");
                }
            } else {
                throw new UnknownServiceException("CLEARTEXT communication not enabled for client");
            }
        } else if (c0Var.a().f().contains(x.f391j)) {
            throw new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS");
        }
        if (c0Var.c()) {
            yVar = createTunnelRequest(c0Var);
        } else {
            yVar = null;
        }
        return new ConnectPlan(this.taskRunner, this.connectionPool, this.readTimeoutMillis, this.writeTimeoutMillis, this.socketConnectTimeoutMillis, this.socketReadTimeoutMillis, this.pingIntervalMillis, this.retryOnConnectionFailure, this.call, this, c0Var, list, 0, yVar, -1, false);
    }

    @Nullable
    public final ReusePlan planReusePooledConnection$okhttp(@Nullable ConnectPlan connectPlan, @Nullable List<c0> list) {
        boolean z6;
        RealConnectionPool realConnectionPool = this.connectionPool;
        boolean z7 = this.doExtensiveHealthChecks;
        a6.a address = getAddress();
        RealCall realCall = this.call;
        if (connectPlan != null && connectPlan.isReady()) {
            z6 = true;
        } else {
            z6 = false;
        }
        RealConnection callAcquirePooledConnection$okhttp = realConnectionPool.callAcquirePooledConnection$okhttp(z7, address, realCall, list, z6);
        if (callAcquirePooledConnection$okhttp == null) {
            return null;
        }
        if (connectPlan != null) {
            this.nextRouteToTry = connectPlan.getRoute();
            connectPlan.closeQuietly();
        }
        this.call.getEventListener$okhttp().k(this.call, callAcquirePooledConnection$okhttp);
        callAcquirePooledConnection$okhttp.getConnectionListener$okhttp().connectionAcquired(callAcquirePooledConnection$okhttp, this.call);
        return new ReusePlan(callAcquirePooledConnection$okhttp);
    }

    @Override // okhttp3.internal.connection.RoutePlanner
    public boolean sameHostAndPort(@NotNull u uVar) {
        h.f(uVar, "url");
        u l6 = getAddress().l();
        if (uVar.m() == l6.m() && h.a(uVar.h(), l6.h())) {
            return true;
        }
        return false;
    }
}
