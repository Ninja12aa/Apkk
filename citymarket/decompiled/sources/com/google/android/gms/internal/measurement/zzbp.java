package com.google.android.gms.internal.measurement;

import android.app.Activity;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;

/* loaded from: classes.dex */
final class zzbp extends zzbh {
    final /* synthetic */ Activity zza;
    final /* synthetic */ zzn zzb;
    final /* synthetic */ zzbr zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzbp(zzbr zzbrVar, Activity activity, zzn zznVar) {
        super(zzbrVar.zza, true);
        this.zzc = zzbrVar;
        this.zza = activity;
        this.zzb = zznVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    final void zza() {
        zzq zzqVar;
        zzqVar = this.zzc.zza.zzj;
        ((zzq) Preconditions.checkNotNull(zzqVar)).onActivitySaveInstanceState(ObjectWrapper.wrap(this.zza), this.zzb, this.zzi);
    }
}
