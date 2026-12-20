package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzlf;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
final class zzke implements Callable<String> {
    final /* synthetic */ zzp zza;
    final /* synthetic */ zzki zzb;

    zzke(zzki zzkiVar, zzp zzpVar) {
        this.zzb = zzkiVar;
        this.zza = zzpVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ String call() {
        zzlf.zzb();
        if (!this.zzb.zzd().zzn(null, zzea.zzaw) || (this.zzb.zzt((String) Preconditions.checkNotNull(this.zza.zza)).zzh() && zzaf.zzc(this.zza.zzv).zzh())) {
            return this.zzb.zzU(this.zza).zzd();
        }
        this.zzb.zzau().zzk().zza("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}
