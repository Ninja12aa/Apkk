package O4;

import A.j;
import B.RunnableC0004c;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.os.Looper;
import g5.C1013g;
import g5.InterfaceC1014h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b extends BroadcastReceiver implements InterfaceC1014h {

    /* renamed from: H, reason: collision with root package name */
    public final j f3293H;

    /* renamed from: L, reason: collision with root package name */
    public C1013g f3294L;

    /* renamed from: M, reason: collision with root package name */
    public final Handler f3295M = new Handler(Looper.getMainLooper());

    /* renamed from: Q, reason: collision with root package name */
    public a f3296Q;

    public b(Context context, j jVar) {
        this.f3293H = jVar;
    }

    @Override // g5.InterfaceC1014h
    public final void n(Object obj, C1013g c1013g) {
        this.f3294L = c1013g;
        a aVar = new a(this);
        this.f3296Q = aVar;
        j jVar = this.f3293H;
        ((ConnectivityManager) jVar.f24L).registerDefaultNetworkCallback(aVar);
        ConnectivityManager connectivityManager = (ConnectivityManager) jVar.f24L;
        this.f3295M.post(new RunnableC0004c(this, 17, j.T(connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork()))));
    }

    @Override // g5.InterfaceC1014h
    public final void onCancel() {
        a aVar = this.f3296Q;
        if (aVar != null) {
            ((ConnectivityManager) this.f3293H.f24L).unregisterNetworkCallback(aVar);
            this.f3296Q = null;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C1013g c1013g = this.f3294L;
        if (c1013g != null) {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f3293H.f24L;
            c1013g.b(j.T(connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())));
        }
    }
}
