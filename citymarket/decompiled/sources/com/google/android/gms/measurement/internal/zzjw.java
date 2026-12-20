package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zzjw extends zzal {
    final /* synthetic */ zzjx zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzjw(zzjx zzjxVar, zzgk zzgkVar) {
        super(zzgkVar);
        this.zza = zzjxVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzal
    public final void zza() {
        this.zza.zzd();
        this.zza.zzs.zzau().zzk().zza("Starting upload from DelayedRunnable");
        this.zza.zzf.zzC();
    }
}
