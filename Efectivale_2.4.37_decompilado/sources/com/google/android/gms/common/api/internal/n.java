package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.Lock;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class n implements BaseGmsClient.ConnectionProgressReportCallbacks {

    /* renamed from: a, reason: collision with root package name */
    private final WeakReference f7247a;

    /* renamed from: b, reason: collision with root package name */
    private final Api f7248b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f7249c;

    public n(w wVar, Api api, boolean z6) {
        this.f7247a = new WeakReference(wVar);
        this.f7248b = api;
        this.f7249c = z6;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.ConnectionProgressReportCallbacks
    public final void a(ConnectionResult connectionResult) {
        e0 e0Var;
        boolean z6;
        Lock lock;
        Lock lock2;
        boolean n6;
        boolean o6;
        Lock lock3;
        w wVar = (w) this.f7247a.get();
        if (wVar == null) {
            return;
        }
        Looper myLooper = Looper.myLooper();
        e0Var = wVar.f7286a;
        if (myLooper == e0Var.f7202q.g()) {
            z6 = true;
        } else {
            z6 = false;
        }
        t1.e.r(z6, "onReportServiceBinding must be called on the GoogleApiClient handler thread");
        lock = wVar.f7287b;
        lock.lock();
        try {
            n6 = wVar.n(0);
            if (!n6) {
                lock3 = wVar.f7287b;
            } else {
                if (!connectionResult.x0()) {
                    wVar.l(connectionResult, this.f7248b, this.f7249c);
                }
                o6 = wVar.o();
                if (o6) {
                    wVar.m();
                }
                lock3 = wVar.f7287b;
            }
            lock3.unlock();
        } catch (Throwable th) {
            lock2 = wVar.f7287b;
            lock2.unlock();
            throw th;
        }
    }
}
