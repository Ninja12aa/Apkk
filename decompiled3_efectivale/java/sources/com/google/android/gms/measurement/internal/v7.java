package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class v7 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ f7 f8785b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ n8 f8786e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v7(n8 n8Var, f7 f7Var) {
        this.f8786e = n8Var;
        this.f8785b = f7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzee zzeeVar;
        n8 n8Var = this.f8786e;
        zzeeVar = n8Var.f8489d;
        if (zzeeVar == null) {
            n8Var.f8546a.b().r().a("Failed to send current screen to service");
            return;
        }
        try {
            f7 f7Var = this.f8785b;
            if (f7Var == null) {
                zzeeVar.U(0L, null, null, n8Var.f8546a.f().getPackageName());
            } else {
                zzeeVar.U(f7Var.f8257c, f7Var.f8255a, f7Var.f8256b, n8Var.f8546a.f().getPackageName());
            }
            this.f8786e.E();
        } catch (RemoteException e6) {
            this.f8786e.f8546a.b().r().b("Failed to send current screen to the service", e6);
        }
    }
}
