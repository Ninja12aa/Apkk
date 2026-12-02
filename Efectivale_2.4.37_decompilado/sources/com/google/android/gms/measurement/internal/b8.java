package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b8 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzq f8145b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ n8 f8146e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b8(n8 n8Var, zzq zzqVar) {
        this.f8146e = n8Var;
        this.f8145b = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzee zzeeVar;
        n8 n8Var = this.f8146e;
        zzeeVar = n8Var.f8489d;
        if (zzeeVar == null) {
            n8Var.f8546a.b().r().a("Failed to send consent settings to service");
            return;
        }
        try {
            t1.e.m(this.f8145b);
            zzeeVar.g0(this.f8145b);
            this.f8146e.E();
        } catch (RemoteException e6) {
            this.f8146e.f8546a.b().r().b("Failed to send consent settings to the service", e6);
        }
    }
}
