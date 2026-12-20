package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* loaded from: classes2.dex */
final class zzin implements Runnable {
    final /* synthetic */ zzhy zza;
    final /* synthetic */ zzjf zzb;

    zzin(zzjf zzjfVar, zzhy zzhyVar) {
        this.zzb = zzjfVar;
        this.zza = zzhyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzed zzedVar;
        long j10;
        String str;
        String str2;
        String packageName;
        zzedVar = this.zzb.zzb;
        if (zzedVar == null) {
            this.zzb.zzs.zzau().zzb().zza("Failed to send current screen to service");
            return;
        }
        try {
            zzhy zzhyVar = this.zza;
            if (zzhyVar == null) {
                j10 = 0;
                str = null;
                str2 = null;
                packageName = this.zzb.zzs.zzax().getPackageName();
            } else {
                j10 = zzhyVar.zzc;
                str = zzhyVar.zza;
                str2 = zzhyVar.zzb;
                packageName = this.zzb.zzs.zzax().getPackageName();
            }
            zzedVar.zzk(j10, str, str2, packageName);
            this.zzb.zzP();
        } catch (RemoteException e10) {
            this.zzb.zzs.zzau().zzb().zzb("Failed to send current screen to the service", e10);
        }
    }
}
