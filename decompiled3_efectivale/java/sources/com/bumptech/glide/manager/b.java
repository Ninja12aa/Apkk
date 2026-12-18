package com.bumptech.glide.manager;

import android.content.Context;
import com.bumptech.glide.manager.ConnectivityMonitor;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class b implements ConnectivityMonitor {

    /* renamed from: b, reason: collision with root package name */
    private final Context f6671b;

    /* renamed from: e, reason: collision with root package name */
    final ConnectivityMonitor.ConnectivityListener f6672e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Context context, ConnectivityMonitor.ConnectivityListener connectivityListener) {
        this.f6671b = context.getApplicationContext();
        this.f6672e = connectivityListener;
    }

    private void k() {
        SingletonConnectivityReceiver.a(this.f6671b).d(this.f6672e);
    }

    private void l() {
        SingletonConnectivityReceiver.a(this.f6671b).e(this.f6672e);
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void b() {
        k();
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void f() {
        l();
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onDestroy() {
    }
}
