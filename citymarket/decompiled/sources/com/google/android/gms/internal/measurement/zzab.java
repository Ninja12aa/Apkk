package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes.dex */
final class zzab extends zzbh {
    final /* synthetic */ Bundle zza;
    final /* synthetic */ zzbs zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzab(zzbs zzbsVar, Bundle bundle) {
        super(zzbsVar, true);
        this.zzb = zzbsVar;
        this.zza = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    final void zza() {
        zzq zzqVar;
        zzqVar = this.zzb.zzj;
        ((zzq) Preconditions.checkNotNull(zzqVar)).setConditionalUserProperty(this.zza, this.zzh);
    }
}
