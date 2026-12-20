package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zzia implements Runnable {
    final /* synthetic */ zzhy zza;
    final /* synthetic */ zzhy zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ boolean zzd;
    final /* synthetic */ zzif zze;

    zzia(zzif zzifVar, zzhy zzhyVar, zzhy zzhyVar2, long j10, boolean z10) {
        this.zze = zzifVar;
        this.zza = zzhyVar;
        this.zzb = zzhyVar2;
        this.zzc = j10;
        this.zzd = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zze.zzB(this.zza, this.zzb, this.zzc, this.zzd, null);
    }
}
