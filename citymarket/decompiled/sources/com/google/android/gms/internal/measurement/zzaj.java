package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes.dex */
final class zzaj extends zzbh {
    final /* synthetic */ zzbs zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzaj(zzbs zzbsVar) {
        super(zzbsVar, true);
        this.zza = zzbsVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    final void zza() {
        zzq zzqVar;
        zzqVar = this.zza.zzj;
        ((zzq) Preconditions.checkNotNull(zzqVar)).resetAnalyticsData(this.zzh);
    }
}
