package I6;

import A6.l;
import Z6.h;
import Z6.i;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public final class b extends BroadcastReceiver implements i {

    /* renamed from: a, reason: collision with root package name */
    public final L5.c f3260a;

    /* renamed from: b, reason: collision with root package name */
    public h f3261b;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f3262c = new Handler(Looper.getMainLooper());

    /* renamed from: d, reason: collision with root package name */
    public a f3263d;

    public b(Context context, L5.c cVar) {
        this.f3260a = cVar;
    }

    @Override // Z6.i
    public final void a() {
        a aVar = this.f3263d;
        if (aVar != null) {
            ((ConnectivityManager) this.f3260a.f4340a).unregisterNetworkCallback(aVar);
            this.f3263d = null;
        }
    }

    @Override // Z6.i
    public final void b(Object obj, h hVar) {
        this.f3261b = hVar;
        a aVar = new a(this);
        this.f3263d = aVar;
        L5.c cVar = this.f3260a;
        ((ConnectivityManager) cVar.f4340a).registerDefaultNetworkCallback(aVar);
        ConnectivityManager connectivityManager = (ConnectivityManager) cVar.f4340a;
        this.f3262c.post(new l(14, this, L5.c.I(connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork()))));
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        h hVar = this.f3261b;
        if (hVar != null) {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f3260a.f4340a;
            hVar.b(L5.c.I(connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())));
        }
    }
}
