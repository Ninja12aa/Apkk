package I6;

import A6.l;
import A6.m;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* loaded from: classes.dex */
public final class a extends ConnectivityManager.NetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f3259a;

    public a(b bVar) {
        this.f3259a = bVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        b bVar = this.f3259a;
        bVar.f3262c.post(new l(14, bVar, L5.c.I(((ConnectivityManager) bVar.f3260a.f4340a).getNetworkCapabilities(network))));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        b bVar = this.f3259a;
        bVar.f3260a.getClass();
        bVar.f3262c.post(new l(14, bVar, L5.c.I(networkCapabilities)));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        b bVar = this.f3259a;
        bVar.getClass();
        bVar.f3262c.postDelayed(new m(bVar, 12), 500L);
    }
}
