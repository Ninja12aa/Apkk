package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* loaded from: classes2.dex */
final class zziq implements Runnable {
    final /* synthetic */ zzas zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ com.google.android.gms.internal.measurement.zzt zzc;
    final /* synthetic */ zzjf zzd;

    zziq(zzjf zzjfVar, zzas zzasVar, String str, com.google.android.gms.internal.measurement.zzt zztVar) {
        this.zzd = zzjfVar;
        this.zza = zzasVar;
        this.zzb = str;
        this.zzc = zztVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzed zzedVar;
        byte[] bArr = null;
        try {
            try {
                zzedVar = this.zzd.zzb;
                if (zzedVar == null) {
                    this.zzd.zzs.zzau().zzb().zza("Discarding data. Failed to send event to service to bundle");
                } else {
                    bArr = zzedVar.zzj(this.zza, this.zzb);
                    this.zzd.zzP();
                }
            } catch (RemoteException e10) {
                this.zzd.zzs.zzau().zzb().zzb("Failed to send event to the service to bundle", e10);
            }
        } finally {
            this.zzd.zzs.zzl().zzag(this.zzc, bArr);
        }
    }
}
