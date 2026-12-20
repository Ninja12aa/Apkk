package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes.dex */
final class zzaz extends zzbh {
    final /* synthetic */ zzn zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ zzbs zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzaz(zzbs zzbsVar, zzn zznVar, int i10) {
        super(zzbsVar, true);
        this.zzc = zzbsVar;
        this.zza = zznVar;
        this.zzb = i10;
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    final void zza() {
        zzq zzqVar;
        zzqVar = this.zzc.zzj;
        ((zzq) Preconditions.checkNotNull(zzqVar)).getTestFlag(this.zza, this.zzb);
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    protected final void zzb() {
        this.zza.zzb(null);
    }
}
