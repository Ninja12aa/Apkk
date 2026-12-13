package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import java.util.Objects;

/* loaded from: classes.dex */
public final class I implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final int f10114a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC0571f f10115b;

    public I(AbstractC0571f abstractC0571f, int i9) {
        Objects.requireNonNull(abstractC0571f);
        this.f10115b = abstractC0571f;
        this.f10114a = i9;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        AbstractC0571f abstractC0571f = this.f10115b;
        if (iBinder == null) {
            abstractC0571f.zzf(16);
            return;
        }
        synchronized (abstractC0571f.zzh()) {
            try {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                abstractC0571f.zzi((queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC0580o)) ? new C(iBinder) : (InterfaceC0580o) queryLocalInterface);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f10115b.zzb(0, null, this.f10114a);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC0571f abstractC0571f = this.f10115b;
        synchronized (abstractC0571f.zzh()) {
            abstractC0571f.zzi(null);
        }
        AbstractC0571f abstractC0571f2 = this.f10115b;
        int i9 = this.f10114a;
        Handler handler = abstractC0571f2.zzb;
        handler.sendMessage(handler.obtainMessage(6, i9, 1));
    }
}
