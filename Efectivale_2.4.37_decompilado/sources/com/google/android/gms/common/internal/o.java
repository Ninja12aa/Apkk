package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class o implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    private final int f7454a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ BaseGmsClient f7455b;

    public o(BaseGmsClient baseGmsClient, int i6) {
        this.f7455b = baseGmsClient;
        this.f7454a = i6;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Object obj;
        IGmsServiceBroker jVar;
        BaseGmsClient baseGmsClient = this.f7455b;
        if (iBinder != null) {
            obj = baseGmsClient.f7381n;
            synchronized (obj) {
                try {
                    BaseGmsClient baseGmsClient2 = this.f7455b;
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof IGmsServiceBroker)) {
                        jVar = (IGmsServiceBroker) queryLocalInterface;
                    } else {
                        jVar = new j(iBinder);
                    }
                    baseGmsClient2.f7382o = jVar;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f7455b.j0(0, null, this.f7454a);
            return;
        }
        BaseGmsClient.i0(baseGmsClient, 16);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Object obj;
        obj = this.f7455b.f7381n;
        synchronized (obj) {
            this.f7455b.f7382o = null;
        }
        BaseGmsClient baseGmsClient = this.f7455b;
        int i6 = this.f7454a;
        Handler handler = baseGmsClient.f7379l;
        handler.sendMessage(handler.obtainMessage(6, i6, 1));
    }
}
