package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes.dex */
final class zzam extends zzbh {
    final /* synthetic */ String zza;
    final /* synthetic */ zzbs zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzam(zzbs zzbsVar, String str) {
        super(zzbsVar, true);
        this.zzb = zzbsVar;
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    final void zza() {
        zzq zzqVar;
        zzqVar = this.zzb.zzj;
        ((zzq) Preconditions.checkNotNull(zzqVar)).beginAdUnitExposure(this.zza, this.zzi);
    }
}
