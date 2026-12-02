package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.locks.Lock;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class h1 implements zabz {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ e f7219a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ h1(e eVar, r1.x xVar) {
        this.f7219a = eVar;
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void a(Bundle bundle) {
        Lock lock;
        Lock lock2;
        lock = this.f7219a.f7187p;
        lock.lock();
        try {
            e.t(this.f7219a, bundle);
            this.f7219a.f7184m = ConnectionResult.f7021h;
            e.u(this.f7219a);
        } finally {
            lock2 = this.f7219a.f7187p;
            lock2.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void b(int i6, boolean z6) {
        Lock lock;
        Lock lock2;
        boolean z7;
        Lock lock3;
        ConnectionResult connectionResult;
        ConnectionResult connectionResult2;
        e0 e0Var;
        lock = this.f7219a.f7187p;
        lock.lock();
        try {
            e eVar = this.f7219a;
            z7 = eVar.f7186o;
            if (!z7) {
                connectionResult = eVar.f7185n;
                if (connectionResult != null) {
                    connectionResult2 = eVar.f7185n;
                    if (connectionResult2.x0()) {
                        this.f7219a.f7186o = true;
                        e0Var = this.f7219a.f7179h;
                        e0Var.onConnectionSuspended(i6);
                        lock3 = this.f7219a.f7187p;
                        lock3.unlock();
                    }
                }
            }
            this.f7219a.f7186o = false;
            e.s(this.f7219a, i6, z6);
            lock3 = this.f7219a.f7187p;
            lock3.unlock();
        } catch (Throwable th) {
            lock2 = this.f7219a.f7187p;
            lock2.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void c(ConnectionResult connectionResult) {
        Lock lock;
        Lock lock2;
        lock = this.f7219a.f7187p;
        lock.lock();
        try {
            this.f7219a.f7184m = connectionResult;
            e.u(this.f7219a);
        } finally {
            lock2 = this.f7219a.f7187p;
            lock2.unlock();
        }
    }
}
