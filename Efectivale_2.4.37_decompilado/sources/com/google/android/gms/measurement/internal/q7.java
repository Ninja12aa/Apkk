package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class q7 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzq f8582b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ n8 f8583e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q7(n8 n8Var, zzq zzqVar) {
        this.f8583e = n8Var;
        this.f8582b = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzee zzeeVar;
        n8 n8Var = this.f8583e;
        zzeeVar = n8Var.f8489d;
        if (zzeeVar == null) {
            n8Var.f8546a.b().r().a("Failed to reset data on the service: not connected to service");
            return;
        }
        try {
            t1.e.m(this.f8582b);
            zzeeVar.m0(this.f8582b);
        } catch (RemoteException e6) {
            this.f8583e.f8546a.b().r().b("Failed to reset data on the service: remote exception", e6);
        }
        this.f8583e.E();
    }
}
