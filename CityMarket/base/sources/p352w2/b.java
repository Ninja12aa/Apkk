package p352w2;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import com.emarsys.core.connection.ConnectionState;
import org.jetbrains.annotations.NotNull;
import p083f3.d;
import p098g3.h;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectionWatchDog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000  2\u00020\u0001:\u0001 B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \t*\u0004\u0018\u00010\u00030\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0092.¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018¨\u0006!"}, d2 = {"Lcom/emarsys/core/connection/ConnectionWatchDog;", "Landroid/net/ConnectivityManager$NetworkCallback;", "inputContext", "Landroid/content/Context;", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "<init>", "(Landroid/content/Context;Lcom/emarsys/core/handler/ConcurrentHandlerHolder;)V", "context", "kotlin.jvm.PlatformType", "intentFilter", "Landroid/content/IntentFilter;", "connectivityManager", "Landroid/net/ConnectivityManager;", "networkRequest", "Landroid/net/NetworkRequest;", "connectionChangeListener", "Lcom/emarsys/core/connection/ConnectionChangeListener;", "connectionState", "Lcom/emarsys/core/connection/ConnectionState;", "getConnectionState", "()Lcom/emarsys/core/connection/ConnectionState;", "isConnected", "", "()Z", "registerReceiver", "", "onCapabilitiesChanged", "network", "Landroid/net/Network;", "networkCapabilities", "Landroid/net/NetworkCapabilities;", "Companion", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class b extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final J2.a f36792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ConnectivityManager f36793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final NetworkRequest f36794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p162k3.b f36795d;

    /* JADX INFO: compiled from: ConnectionWatchDog.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/emarsys/core/connection/ConnectionWatchDog$Companion;", "", "<init>", "()V", "receiver", "Landroid/content/BroadcastReceiver;", "getReceiver", "()Landroid/content/BroadcastReceiver;", "setReceiver", "(Landroid/content/BroadcastReceiver;)V", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public b(@NotNull Context inputContext, @NotNull J2.a concurrentHandlerHolder) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        this.f36792a = concurrentHandlerHolder;
        Context applicationContext = inputContext.getApplicationContext();
        new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        Object systemService = applicationContext.getSystemService("connectivity");
        Intrinsics.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f36793b = (ConnectivityManager) systemService;
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addTransportType(1).addTransportType(3).addTransportType(4).addTransportType(0).build();
        Intrinsics.checkNotNullExpressionValue(networkRequestBuild, "build(...)");
        this.f36794c = networkRequestBuild;
    }

    public final boolean a() {
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = this.f36793b;
        try {
            Network activeNetwork = connectivityManager.getActiveNetwork();
            return activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(@NotNull Network network, @NotNull NetworkCapabilities networkCapabilities) {
        NetworkCapabilities networkCapabilities2;
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(networkCapabilities, "networkCapabilities");
        super.onCapabilitiesChanged(network, networkCapabilities);
        ConnectivityManager connectivityManager = this.f36793b;
        try {
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null || (networkCapabilities2 = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                ConnectionState connectionState = ConnectionState.DISCONNECTED;
            } else if (networkCapabilities2.hasTransport(1) || networkCapabilities2.hasTransport(4) || networkCapabilities2.hasTransport(3)) {
                ConnectionState connectionState2 = ConnectionState.CONNECTED;
            } else if (networkCapabilities2.hasTransport(0)) {
                ConnectionState connectionState3 = ConnectionState.CONNECTED_MOBILE_DATA;
            } else {
                ConnectionState connectionState4 = ConnectionState.DISCONNECTED;
            }
        } catch (Exception unused) {
            ConnectionState connectionState5 = ConnectionState.DISCONNECTED;
        }
        boolean zA = a();
        p162k3.b bVar = this.f36795d;
        if (bVar == null) {
            Intrinsics.l("connectionChangeListener");
            throw null;
        }
        bVar.getClass();
        if (zA) {
            d.a aVar = d.f27256h;
            h hVar = new h(bVar.f31033a.c(new D2.a()).size());
            aVar.getClass();
            d.a.a(hVar, false);
            bVar.run();
        }
    }
}
