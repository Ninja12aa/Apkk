package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes2.dex */
final class zzis implements Runnable {
    final /* synthetic */ zzp zza;
    final /* synthetic */ zzjf zzb;

    zzis(zzjf zzjfVar, zzp zzpVar) {
        this.zzb = zzjfVar;
        this.zza = zzpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzed zzedVar;
        zzedVar = this.zzb.zzb;
        if (zzedVar == null) {
            this.zzb.zzs.zzau().zzb().zza("Failed to send measurementEnabled to service");
            return;
        }
        try {
            Preconditions.checkNotNull(this.zza);
            zzedVar.zzh(this.zza);
            this.zzb.zzP();
        } catch (RemoteException e10) {
            this.zzb.zzs.zzau().zzb().zzb("Failed to send measurementEnabled to the service", e10);
        }
    }
}
