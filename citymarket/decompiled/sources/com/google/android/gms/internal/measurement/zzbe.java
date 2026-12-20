package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes.dex */
final class zzbe extends zzbh {
    final /* synthetic */ zzbj zza;
    final /* synthetic */ zzbs zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzbe(zzbs zzbsVar, zzbj zzbjVar) {
        super(zzbsVar, true);
        this.zzb = zzbsVar;
        this.zza = zzbjVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    final void zza() {
        zzq zzqVar;
        zzqVar = this.zzb.zzj;
        ((zzq) Preconditions.checkNotNull(zzqVar)).unregisterOnMeasurementEventListener(this.zza);
    }
}
