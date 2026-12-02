package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.locks.Lock;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class i1 implements zabz {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ e f7223a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ i1(e eVar, r1.y yVar) {
        this.f7223a = eVar;
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void a(Bundle bundle) {
        Lock lock;
        Lock lock2;
        lock = this.f7223a.f7187p;
        lock.lock();
        try {
            this.f7223a.f7185n = ConnectionResult.f7021h;
            e.u(this.f7223a);
        } finally {
            lock2 = this.f7223a.f7187p;
            lock2.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void b(int i6, boolean z6) {
        Lock lock;
        Lock lock2;
        boolean z7;
        e0 e0Var;
        Lock lock3;
        lock = this.f7223a.f7187p;
        lock.lock();
        try {
            e eVar = this.f7223a;
            z7 = eVar.f7186o;
            if (z7) {
                eVar.f7186o = false;
                e.s(this.f7223a, i6, z6);
                lock3 = this.f7223a.f7187p;
            } else {
                eVar.f7186o = true;
                e0Var = this.f7223a.f7178g;
                e0Var.onConnectionSuspended(i6);
                lock3 = this.f7223a.f7187p;
            }
            lock3.unlock();
        } catch (Throwable th) {
            lock2 = this.f7223a.f7187p;
            lock2.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void c(ConnectionResult connectionResult) {
        Lock lock;
        Lock lock2;
        lock = this.f7223a.f7187p;
        lock.lock();
        try {
            this.f7223a.f7185n = connectionResult;
            e.u(this.f7223a);
        } finally {
            lock2 = this.f7223a.f7187p;
            lock2.unlock();
        }
    }
}
