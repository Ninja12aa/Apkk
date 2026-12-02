package O4;

import A.j;
import B.RunnableC0004c;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a extends ConnectivityManager.NetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f3292a;

    public a(b bVar) {
        this.f3292a = bVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        b bVar = this.f3292a;
        bVar.f3295M.post(new RunnableC0004c(bVar, 17, j.T(((ConnectivityManager) bVar.f3293H.f24L).getNetworkCapabilities(network))));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        b bVar = this.f3292a;
        bVar.f3293H.getClass();
        bVar.f3295M.post(new RunnableC0004c(bVar, 17, j.T(networkCapabilities)));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        b bVar = this.f3292a;
        bVar.f3295M.postDelayed(new A.d(19, bVar), 500L);
    }
}
