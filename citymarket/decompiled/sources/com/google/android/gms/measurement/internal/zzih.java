package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes2.dex */
final class zzih implements Runnable {
    final /* synthetic */ zzp zza;
    final /* synthetic */ boolean zzb;
    final /* synthetic */ zzkl zzc;
    final /* synthetic */ zzjf zzd;

    zzih(zzjf zzjfVar, zzp zzpVar, boolean z10, zzkl zzklVar) {
        this.zzd = zzjfVar;
        this.zza = zzpVar;
        this.zzb = z10;
        this.zzc = zzklVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzed zzedVar;
        zzedVar = this.zzd.zzb;
        if (zzedVar == null) {
            this.zzd.zzs.zzau().zzb().zza("Discarding data. Failed to set user property");
            return;
        }
        Preconditions.checkNotNull(this.zza);
        this.zzd.zzk(zzedVar, this.zzb ? null : this.zzc, this.zza);
        this.zzd.zzP();
    }
}
