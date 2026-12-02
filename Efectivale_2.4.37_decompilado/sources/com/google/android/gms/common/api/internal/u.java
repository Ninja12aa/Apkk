package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.signin.zae;
import java.util.concurrent.locks.Lock;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class u implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ w f7280b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ u(w wVar, r1.g gVar) {
        this.f7280b = wVar;
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        t1.c cVar;
        zae zaeVar;
        cVar = this.f7280b.f7303r;
        zaeVar = this.f7280b.f7296k;
        ((zae) t1.e.m(zaeVar)).n(new t(this.f7280b));
    }

    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        Lock lock;
        Lock lock2;
        boolean p6;
        Lock lock3;
        lock = this.f7280b.f7287b;
        lock.lock();
        try {
            p6 = this.f7280b.p(connectionResult);
            if (p6) {
                this.f7280b.h();
                this.f7280b.m();
            } else {
                this.f7280b.k(connectionResult);
            }
            lock3 = this.f7280b.f7287b;
            lock3.unlock();
        } catch (Throwable th) {
            lock2 = this.f7280b.f7287b;
            lock2.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnectionSuspended(int i6) {
    }
}
