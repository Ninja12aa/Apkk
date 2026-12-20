package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes.dex */
final class zzav extends zzbh {
    final /* synthetic */ Bundle zza;
    final /* synthetic */ zzn zzb;
    final /* synthetic */ zzbs zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzav(zzbs zzbsVar, Bundle bundle, zzn zznVar) {
        super(zzbsVar, true);
        this.zzc = zzbsVar;
        this.zza = bundle;
        this.zzb = zznVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    final void zza() {
        zzq zzqVar;
        zzqVar = this.zzc.zzj;
        ((zzq) Preconditions.checkNotNull(zzqVar)).performAction(this.zza, this.zzb, this.zzh);
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    protected final void zzb() {
        this.zzb.zzb(null);
    }
}
