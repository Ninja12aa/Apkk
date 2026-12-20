package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes2.dex */
final class zzim implements Runnable {
    final /* synthetic */ zzp zza;
    final /* synthetic */ zzjf zzb;

    zzim(zzjf zzjfVar, zzp zzpVar) {
        this.zzb = zzjfVar;
        this.zza = zzpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzed zzedVar;
        zzedVar = this.zzb.zzb;
        if (zzedVar == null) {
            this.zzb.zzs.zzau().zzb().zza("Discarding data. Failed to send app launch");
            return;
        }
        try {
            Preconditions.checkNotNull(this.zza);
            zzedVar.zzf(this.zza);
            this.zzb.zzs.zzn().zzn();
            this.zzb.zzk(zzedVar, null, this.zza);
            this.zzb.zzP();
        } catch (RemoteException e10) {
            this.zzb.zzs.zzau().zzb().zzb("Failed to send app launch to the service", e10);
        }
    }
}
