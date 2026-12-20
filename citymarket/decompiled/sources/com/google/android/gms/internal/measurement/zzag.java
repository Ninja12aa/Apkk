package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes.dex */
final class zzag extends zzbh {
    final /* synthetic */ Boolean zza;
    final /* synthetic */ zzbs zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzag(zzbs zzbsVar, Boolean bool) {
        super(zzbsVar, true);
        this.zzb = zzbsVar;
        this.zza = bool;
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    final void zza() {
        zzq zzqVar;
        zzq zzqVar2;
        if (this.zza != null) {
            zzqVar2 = this.zzb.zzj;
            ((zzq) Preconditions.checkNotNull(zzqVar2)).setMeasurementEnabled(this.zza.booleanValue(), this.zzh);
        } else {
            zzqVar = this.zzb.zzj;
            ((zzq) Preconditions.checkNotNull(zzqVar)).clearMeasurementEnabled(this.zzh);
        }
    }
}
