package com.google.android.gms.internal.measurement;

import android.app.Activity;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;

/* loaded from: classes.dex */
final class zzbq extends zzbh {
    final /* synthetic */ Activity zza;
    final /* synthetic */ zzbr zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzbq(zzbr zzbrVar, Activity activity) {
        super(zzbrVar.zza, true);
        this.zzb = zzbrVar;
        this.zza = activity;
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    final void zza() {
        zzq zzqVar;
        zzqVar = this.zzb.zza.zzj;
        ((zzq) Preconditions.checkNotNull(zzqVar)).onActivityDestroyed(ObjectWrapper.wrap(this.zza), this.zzi);
    }
}
