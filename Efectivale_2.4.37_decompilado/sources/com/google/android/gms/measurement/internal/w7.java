package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class w7 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzq f8809b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ Bundle f8810e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ n8 f8811f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w7(n8 n8Var, zzq zzqVar, Bundle bundle) {
        this.f8811f = n8Var;
        this.f8809b = zzqVar;
        this.f8810e = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzee zzeeVar;
        n8 n8Var = this.f8811f;
        zzeeVar = n8Var.f8489d;
        if (zzeeVar == null) {
            n8Var.f8546a.b().r().a("Failed to send default event parameters to service");
            return;
        }
        try {
            t1.e.m(this.f8809b);
            zzeeVar.e(this.f8810e, this.f8809b);
        } catch (RemoteException e6) {
            this.f8811f.f8546a.b().r().b("Failed to send default event parameters to service", e6);
        }
    }
}
