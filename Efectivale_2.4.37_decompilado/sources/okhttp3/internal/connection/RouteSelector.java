package okhttp3.internal.connection;

import a6.c0;
import a6.u;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.m;
import okhttp3.internal._HostnamesCommonKt;
import okhttp3.internal._UtilJvmKt;
import org.jetbrains.annotations.NotNull;
import s5.f;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class RouteSelector {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private final a6.a address;

    @NotNull
    private final RealCall call;
    private final boolean fastFallback;

    @NotNull
    private List<? extends InetSocketAddress> inetSocketAddresses;
    private int nextProxyIndex;

    @NotNull
    private final List<c0> postponedRoutes;

    @NotNull
    private List<? extends Proxy> proxies;

    @NotNull
    private final RouteDatabase routeDatabase;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        @NotNull
        public final String getSocketHost(@NotNull InetSocketAddress inetSocketAddress) {
            h.f(inetSocketAddress, "<this>");
            InetAddress address = inetSocketAddress.getAddress();
            if (address == null) {
                String hostName = inetSocketAddress.getHostName();
                h.e(hostName, "getHostName(...)");
                return hostName;
            }
            String hostAddress = address.getHostAddress();
            h.e(hostAddress, "getHostAddress(...)");
            return hostAddress;
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Selection {
        private int nextRouteIndex;

        @NotNull
        private final List<c0> routes;

        public Selection(@NotNull List<c0> list) {
            h.f(list, "routes");
            this.routes = list;
        }

        @NotNull
        public final List<c0> getRoutes() {
            return this.routes;
        }

        public final boolean hasNext() {
            if (this.nextRouteIndex < this.routes.size()) {
                return true;
            }
            return false;
        }

        @NotNull
        public final c0 next() {
            if (hasNext()) {
                List<c0> list = this.routes;
                int i6 = this.nextRouteIndex;
                this.nextRouteIndex = i6 + 1;
                return list.get(i6);
            }
            throw new NoSuchElementException();
        }
    }

    public RouteSelector(@NotNull a6.a aVar, @NotNull RouteDatabase routeDatabase, @NotNull RealCall realCall, boolean z6) {
        h.f(aVar, "address");
        h.f(routeDatabase, "routeDatabase");
        h.f(realCall, "call");
        this.address = aVar;
        this.routeDatabase = routeDatabase;
        this.call = realCall;
        this.fastFallback = z6;
        this.proxies = m.j();
        this.inetSocketAddresses = m.j();
        this.postponedRoutes = new ArrayList();
        resetNextProxy(aVar.l(), aVar.g());
    }

    private final boolean hasNextProxy() {
        if (this.nextProxyIndex < this.proxies.size()) {
            return true;
        }
        return false;
    }

    private final Proxy nextProxy() {
        if (hasNextProxy()) {
            List<? extends Proxy> list = this.proxies;
            int i6 = this.nextProxyIndex;
            this.nextProxyIndex = i6 + 1;
            Proxy proxy = list.get(i6);
            resetNextInetSocketAddress(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.address.l().h() + "; exhausted proxy configurations: " + this.proxies);
    }

    private final void resetNextInetSocketAddress(Proxy proxy) {
        String h6;
        int m6;
        List<InetAddress> a7;
        ArrayList arrayList = new ArrayList();
        this.inetSocketAddresses = arrayList;
        if (proxy.type() != Proxy.Type.DIRECT && proxy.type() != Proxy.Type.SOCKS) {
            SocketAddress address = proxy.address();
            if (address instanceof InetSocketAddress) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                h6 = Companion.getSocketHost(inetSocketAddress);
                m6 = inetSocketAddress.getPort();
            } else {
                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + address.getClass()).toString());
            }
        } else {
            h6 = this.address.l().h();
            m6 = this.address.l().m();
        }
        if (1 <= m6 && m6 < 65536) {
            if (proxy.type() == Proxy.Type.SOCKS) {
                arrayList.add(InetSocketAddress.createUnresolved(h6, m6));
                return;
            }
            if (_HostnamesCommonKt.canParseAsIpAddress(h6)) {
                a7 = m.d(InetAddress.getByName(h6));
            } else {
                this.call.getEventListener$okhttp().p(this.call, h6);
                a7 = this.address.c().a(h6);
                if (!a7.isEmpty()) {
                    this.call.getEventListener$okhttp().o(this.call, h6, a7);
                } else {
                    throw new UnknownHostException(this.address.c() + " returned no addresses for " + h6);
                }
            }
            if (this.fastFallback) {
                a7 = InetAddressOrderKt.reorderForHappyEyeballs(a7);
            }
            Iterator<InetAddress> it = a7.iterator();
            while (it.hasNext()) {
                arrayList.add(new InetSocketAddress(it.next(), m6));
            }
            return;
        }
        throw new SocketException("No route to " + h6 + ':' + m6 + "; port is out of range");
    }

    private final void resetNextProxy(u uVar, Proxy proxy) {
        this.call.getEventListener$okhttp().s(this.call, uVar);
        this.proxies = resetNextProxy$selectProxies(proxy, uVar, this);
        this.nextProxyIndex = 0;
        this.call.getEventListener$okhttp().r(this.call, uVar, this.proxies);
    }

    private static final List<Proxy> resetNextProxy$selectProxies(Proxy proxy, u uVar, RouteSelector routeSelector) {
        if (proxy != null) {
            return m.d(proxy);
        }
        URI r6 = uVar.r();
        if (r6.getHost() == null) {
            return _UtilJvmKt.immutableListOf(Proxy.NO_PROXY);
        }
        List<Proxy> select = routeSelector.address.i().select(r6);
        List<Proxy> list = select;
        if (list != null && !list.isEmpty()) {
            return _UtilJvmKt.toImmutableList(select);
        }
        return _UtilJvmKt.immutableListOf(Proxy.NO_PROXY);
    }

    public final boolean hasNext() {
        if (!hasNextProxy() && this.postponedRoutes.isEmpty()) {
            return false;
        }
        return true;
    }

    @NotNull
    public final Selection next() {
        if (hasNext()) {
            ArrayList arrayList = new ArrayList();
            while (hasNextProxy()) {
                Proxy nextProxy = nextProxy();
                Iterator<? extends InetSocketAddress> it = this.inetSocketAddresses.iterator();
                while (it.hasNext()) {
                    c0 c0Var = new c0(this.address, nextProxy, it.next());
                    if (this.routeDatabase.shouldPostpone(c0Var)) {
                        this.postponedRoutes.add(c0Var);
                    } else {
                        arrayList.add(c0Var);
                    }
                }
                if (!arrayList.isEmpty()) {
                    break;
                }
            }
            if (arrayList.isEmpty()) {
                m.w(arrayList, this.postponedRoutes);
                this.postponedRoutes.clear();
            }
            return new Selection(arrayList);
        }
        throw new NoSuchElementException();
    }
}
