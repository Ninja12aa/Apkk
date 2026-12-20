package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes.dex */
final class zzat extends zzbh {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ boolean zzc;
    final /* synthetic */ zzn zzd;
    final /* synthetic */ zzbs zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzat(zzbs zzbsVar, String str, String str2, boolean z10, zzn zznVar) {
        super(zzbsVar, true);
        this.zze = zzbsVar;
        this.zza = str;
        this.zzb = str2;
        this.zzc = z10;
        this.zzd = zznVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    final void zza() {
        zzq zzqVar;
        zzqVar = this.zze.zzj;
        ((zzq) Preconditions.checkNotNull(zzqVar)).getUserProperties(this.zza, this.zzb, this.zzc, this.zzd);
    }

    @Override // com.google.android.gms.internal.measurement.zzbh
    protected final void zzb() {
        this.zzd.zzb(null);
    }
}
