package androidx.work.impl.constraints.trackers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import androidx.core.net.ConnectivityManagerCompat;
import androidx.work.i;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class e extends d {

    /* renamed from: j, reason: collision with root package name */
    static final String f5091j = i.f("NetworkStateTracker");

    /* renamed from: g, reason: collision with root package name */
    private final ConnectivityManager f5092g;

    /* renamed from: h, reason: collision with root package name */
    private b f5093h;

    /* renamed from: i, reason: collision with root package name */
    private a f5094i;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && intent.getAction() != null && intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                i.c().a(e.f5091j, "Network broadcast received", new Throwable[0]);
                e eVar = e.this;
                eVar.d(eVar.g());
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private class b extends ConnectivityManager.NetworkCallback {
        b() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            i.c().a(e.f5091j, String.format("Network capabilities changed: %s", networkCapabilities), new Throwable[0]);
            e eVar = e.this;
            eVar.d(eVar.g());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            i.c().a(e.f5091j, "Network connection lost", new Throwable[0]);
            e eVar = e.this;
            eVar.d(eVar.g());
        }
    }

    public e(Context context, TaskExecutor taskExecutor) {
        super(context, taskExecutor);
        this.f5092g = (ConnectivityManager) this.f5085b.getSystemService("connectivity");
        if (j()) {
            this.f5093h = new b();
        } else {
            this.f5094i = new a();
        }
    }

    private static boolean j() {
        if (Build.VERSION.SDK_INT >= 24) {
            return true;
        }
        return false;
    }

    @Override // androidx.work.impl.constraints.trackers.d
    public void e() {
        if (j()) {
            try {
                i.c().a(f5091j, "Registering network callback", new Throwable[0]);
                this.f5092g.registerDefaultNetworkCallback(this.f5093h);
                return;
            } catch (IllegalArgumentException | SecurityException e6) {
                i.c().b(f5091j, "Received exception while registering network callback", e6);
                return;
            }
        }
        i.c().a(f5091j, "Registering broadcast receiver", new Throwable[0]);
        this.f5085b.registerReceiver(this.f5094i, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @Override // androidx.work.impl.constraints.trackers.d
    public void f() {
        if (j()) {
            try {
                i.c().a(f5091j, "Unregistering network callback", new Throwable[0]);
                this.f5092g.unregisterNetworkCallback(this.f5093h);
                return;
            } catch (IllegalArgumentException | SecurityException e6) {
                i.c().b(f5091j, "Received exception while unregistering network callback", e6);
                return;
            }
        }
        i.c().a(f5091j, "Unregistering broadcast receiver", new Throwable[0]);
        this.f5085b.unregisterReceiver(this.f5094i);
    }

    androidx.work.impl.constraints.a g() {
        boolean z6;
        NetworkInfo activeNetworkInfo = this.f5092g.getActiveNetworkInfo();
        boolean z7 = false;
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            z6 = true;
        } else {
            z6 = false;
        }
        boolean i6 = i();
        boolean a7 = ConnectivityManagerCompat.a(this.f5092g);
        if (activeNetworkInfo != null && !activeNetworkInfo.isRoaming()) {
            z7 = true;
        }
        return new androidx.work.impl.constraints.a(z6, i6, a7, z7);
    }

    @Override // androidx.work.impl.constraints.trackers.d
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public androidx.work.impl.constraints.a b() {
        return g();
    }

    boolean i() {
        try {
            NetworkCapabilities networkCapabilities = this.f5092g.getNetworkCapabilities(this.f5092g.getActiveNetwork());
            if (networkCapabilities != null) {
                if (networkCapabilities.hasCapability(16)) {
                    return true;
                }
            }
            return false;
        } catch (SecurityException e6) {
            i.c().b(f5091j, "Unable to validate active network", e6);
            return false;
        }
    }
}
