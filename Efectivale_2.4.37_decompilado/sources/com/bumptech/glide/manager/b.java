package com.bumptech.glide.manager;

import android.content.Context;
import com.bumptech.glide.manager.ConnectivityMonitor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
