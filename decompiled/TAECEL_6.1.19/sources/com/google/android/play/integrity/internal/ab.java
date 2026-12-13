package com.google.android.play.integrity.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* compiled from: com.google.android.play:integrity@@1.2.0 */
/* loaded from: classes3.dex */
final class ab implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ ac f51a;

    /* synthetic */ ab(ac acVar, aa aaVar) {
        this.f51a = acVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        q qVar;
        qVar = this.f51a.c;
        qVar.c("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f51a.c().post(new y(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        q qVar;
        qVar = this.f51a.c;
        qVar.c("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f51a.c().post(new z(this));
    }
}
