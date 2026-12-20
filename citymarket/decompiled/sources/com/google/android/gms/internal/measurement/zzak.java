package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes.dex */
final class zzak extends zzbh {
    final /* synthetic */ long zza;
    final /* synthetic */ zzbs zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzak(zzbs zzbsVar, long j10) {
        super(zzbsVar, true);
        this.zzb = zzbsVar;
        this.zza = j10;
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    final void zza() {
        zzq zzqVar;
        zzqVar = this.zzb.zzj;
        ((zzq) Preconditions.checkNotNull(zzqVar)).setSessionTimeoutDuration(this.zza);
    }
}
