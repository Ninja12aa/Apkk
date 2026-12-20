package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes2.dex */
final class zzij implements Runnable {
    final /* synthetic */ zzp zza;
    final /* synthetic */ zzjf zzb;

    zzij(zzjf zzjfVar, zzp zzpVar) {
        this.zzb = zzjfVar;
        this.zza = zzpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzed zzedVar;
        zzedVar = this.zzb.zzb;
        if (zzedVar == null) {
            this.zzb.zzs.zzau().zzb().zza("Failed to reset data on the service: not connected to service");
            return;
        }
        try {
            Preconditions.checkNotNull(this.zza);
            zzedVar.zzs(this.zza);
        } catch (RemoteException e10) {
            this.zzb.zzs.zzau().zzb().zzb("Failed to reset data on the service: remote exception", e10);
        }
        this.zzb.zzP();
    }
}
