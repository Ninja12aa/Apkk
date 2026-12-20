package f1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import androidx.work.l;

/* loaded from: classes.dex */
public class g extends d {

    /* renamed from: j, reason: collision with root package name */
    static final String f27766j = l.f("NetworkStateTracker");

    /* renamed from: g, reason: collision with root package name */
    private final ConnectivityManager f27767g;

    /* renamed from: h, reason: collision with root package name */
    private b f27768h;

    /* renamed from: i, reason: collision with root package name */
    private a f27769i;

    private class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || intent.getAction() == null || !intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                return;
            }
            l.c().a(g.f27766j, "Network broadcast received", new Throwable[0]);
            g gVar = g.this;
            gVar.d(gVar.g());
        }
    }

    private class b extends ConnectivityManager.NetworkCallback {
        b() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            l.c().a(g.f27766j, String.format("Network capabilities changed: %s", networkCapabilities), new Throwable[0]);
            g gVar = g.this;
            gVar.d(gVar.g());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            l.c().a(g.f27766j, "Network connection lost", new Throwable[0]);
            g gVar = g.this;
            gVar.d(gVar.g());
        }
    }

    public g(Context context, j1.a aVar) {
        super(context, aVar);
        this.f27767g = (ConnectivityManager) this.f27760b.getSystemService("connectivity");
        if (j()) {
            this.f27768h = new b();
        } else {
            this.f27769i = new a();
        }
    }

    private static boolean j() {
        return Build.VERSION.SDK_INT >= 24;
    }

    @Override // f1.d
    public void e() {
        if (!j()) {
            l.c().a(f27766j, "Registering broadcast receiver", new Throwable[0]);
            this.f27760b.registerReceiver(this.f27769i, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            return;
        }
        try {
            l.c().a(f27766j, "Registering network callback", new Throwable[0]);
            this.f27767g.registerDefaultNetworkCallback(this.f27768h);
        } catch (IllegalArgumentException | SecurityException e10) {
            l.c().b(f27766j, "Received exception while registering network callback", e10);
        }
    }

    @Override // f1.d
    public void f() {
        if (!j()) {
            l.c().a(f27766j, "Unregistering broadcast receiver", new Throwable[0]);
            this.f27760b.unregisterReceiver(this.f27769i);
            return;
        }
        try {
            l.c().a(f27766j, "Unregistering network callback", new Throwable[0]);
            this.f27767g.unregisterNetworkCallback(this.f27768h);
        } catch (IllegalArgumentException | SecurityException e10) {
            l.c().b(f27766j, "Received exception while unregistering network callback", e10);
        }
    }

    d1.b g() {
        NetworkInfo activeNetworkInfo = this.f27767g.getActiveNetworkInfo();
        boolean z10 = false;
        boolean z11 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        boolean i10 = i();
        boolean b10 = androidx.core.net.a.b(this.f27767g);
        if (activeNetworkInfo != null && !activeNetworkInfo.isRoaming()) {
            z10 = true;
        }
        return new d1.b(z11, i10, b10, z10);
    }

    @Override // f1.d
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public d1.b b() {
        return g();
    }

    boolean i() {
        Network activeNetwork;
        if (Build.VERSION.SDK_INT < 23) {
            return false;
        }
        try {
            activeNetwork = this.f27767g.getActiveNetwork();
            NetworkCapabilities networkCapabilities = this.f27767g.getNetworkCapabilities(activeNetwork);
            if (networkCapabilities != null) {
                return networkCapabilities.hasCapability(16);
            }
            return false;
        } catch (SecurityException e10) {
            l.c().b(f27766j, "Unable to validate active network", e10);
            return false;
        }
    }
}
