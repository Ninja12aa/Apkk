package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes2.dex */
final class zzio implements Runnable {
    final /* synthetic */ zzp zza;
    final /* synthetic */ Bundle zzb;
    final /* synthetic */ zzjf zzc;

    zzio(zzjf zzjfVar, zzp zzpVar, Bundle bundle) {
        this.zzc = zzjfVar;
        this.zza = zzpVar;
        this.zzb = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzed zzedVar;
        zzedVar = this.zzc.zzb;
        if (zzedVar == null) {
            this.zzc.zzs.zzau().zzb().zza("Failed to send default event parameters to service");
            return;
        }
        try {
            Preconditions.checkNotNull(this.zza);
            zzedVar.zzt(this.zzb, this.zza);
        } catch (RemoteException e10) {
            this.zzc.zzs.zzau().zzb().zzb("Failed to send default event parameters to service", e10);
        }
    }
}
