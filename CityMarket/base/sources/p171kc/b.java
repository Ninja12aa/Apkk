package p171kc;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import android.os.Looper;
import com.google.firebase.crashlytics.internal.common.RunnableC2457z;
import io.flutter.plugin.common.EventChannel;

/* JADX INFO: compiled from: ConnectivityBroadcastReceiver.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends BroadcastReceiver implements EventChannel.StreamHandler {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f31091e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p171kc.a f31092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EventChannel.EventSink f31093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f31094c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f31095d;

    /* JADX INFO: compiled from: ConnectivityBroadcastReceiver.java */
    public class a extends ConnectivityManager.NetworkCallback {
        public a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onAvailable(Network network) {
            b bVar = b.this;
            bVar.f31094c.post(new RunnableC2457z(7, bVar, p171kc.a.a(bVar.f31092a.f31090a.getNetworkCapabilities(network))));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            b bVar = b.this;
            bVar.f31092a.getClass();
            bVar.f31094c.post(new RunnableC2457z(7, bVar, p171kc.a.a(networkCapabilities)));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(Network network) {
            int i10 = b.f31091e;
            b bVar = b.this;
            bVar.getClass();
            bVar.f31094c.postDelayed(new p163k4.b(bVar, 1), 500L);
        }
    }

    public b(Context context, p171kc.a aVar) {
        this.f31092a = aVar;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onCancel(Object obj) {
        a aVar = this.f31095d;
        if (aVar != null) {
            this.f31092a.f31090a.unregisterNetworkCallback(aVar);
            this.f31095d = null;
        }
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onListen(Object obj, EventChannel.EventSink eventSink) {
        this.f31093b = eventSink;
        a aVar = new a();
        this.f31095d = aVar;
        p171kc.a aVar2 = this.f31092a;
        aVar2.f31090a.registerDefaultNetworkCallback(aVar);
        ConnectivityManager connectivityManager = aVar2.f31090a;
        this.f31094c.post(new RunnableC2457z(7, this, p171kc.a.a(connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork()))));
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        EventChannel.EventSink eventSink = this.f31093b;
        if (eventSink != null) {
            ConnectivityManager connectivityManager = this.f31092a.f31090a;
            eventSink.success(p171kc.a.a(connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())));
        }
    }
}
