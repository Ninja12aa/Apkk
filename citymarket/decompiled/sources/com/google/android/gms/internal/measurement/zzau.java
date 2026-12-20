package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;

/* loaded from: classes.dex */
final class zzau extends zzbh {
    final /* synthetic */ String zza;
    final /* synthetic */ Object zzb;
    final /* synthetic */ zzbs zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzau(zzbs zzbsVar, boolean z10, int i10, String str, Object obj, Object obj2, Object obj3) {
        super(zzbsVar, false);
        this.zzc = zzbsVar;
        this.zza = str;
        this.zzb = obj;
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    final void zza() {
        zzq zzqVar;
        zzqVar = this.zzc.zzj;
        ((zzq) Preconditions.checkNotNull(zzqVar)).logHealthData(5, this.zza, ObjectWrapper.wrap(this.zzb), ObjectWrapper.wrap(null), ObjectWrapper.wrap(null));
    }
}
