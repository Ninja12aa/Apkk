package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes.dex */
final class zzba extends zzbh {
    final /* synthetic */ boolean zza;
    final /* synthetic */ zzbs zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzba(zzbs zzbsVar, boolean z10) {
        super(zzbsVar, true);
        this.zzb = zzbsVar;
        this.zza = z10;
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    final void zza() {
        zzq zzqVar;
        zzqVar = this.zzb.zzj;
        ((zzq) Preconditions.checkNotNull(zzqVar)).setDataCollectionEnabled(this.zza);
    }
}
