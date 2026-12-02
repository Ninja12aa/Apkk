package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a8 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzq f8051b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ n8 f8052e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a8(n8 n8Var, zzq zzqVar) {
        this.f8052e = n8Var;
        this.f8051b = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzee zzeeVar;
        n8 n8Var = this.f8052e;
        zzeeVar = n8Var.f8489d;
        if (zzeeVar == null) {
            n8Var.f8546a.b().r().a("Failed to send measurementEnabled to service");
            return;
        }
        try {
            t1.e.m(this.f8051b);
            zzeeVar.c(this.f8051b);
            this.f8052e.E();
        } catch (RemoteException e6) {
            this.f8052e.f8546a.b().r().b("Failed to send measurementEnabled to the service", e6);
        }
    }
}
