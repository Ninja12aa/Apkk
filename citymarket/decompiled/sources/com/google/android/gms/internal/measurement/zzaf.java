package com.google.android.gms.internal.measurement;

import android.app.Activity;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;

/* loaded from: classes.dex */
final class zzaf extends zzbh {
    final /* synthetic */ Activity zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzbs zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzaf(zzbs zzbsVar, Activity activity, String str, String str2) {
        super(zzbsVar, true);
        this.zzd = zzbsVar;
        this.zza = activity;
        this.zzb = str;
        this.zzc = str2;
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    final void zza() {
        zzq zzqVar;
        zzqVar = this.zzd.zzj;
        ((zzq) Preconditions.checkNotNull(zzqVar)).setCurrentScreen(ObjectWrapper.wrap(this.zza), this.zzb, this.zzc, this.zzh);
    }
}
