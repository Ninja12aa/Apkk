package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zzho implements Runnable {
    final /* synthetic */ zzaf zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ boolean zzd;
    final /* synthetic */ zzhr zze;

    zzho(zzhr zzhrVar, zzaf zzafVar, int i10, long j10, boolean z10) {
        this.zze = zzhrVar;
        this.zza = zzafVar;
        this.zzb = i10;
        this.zzc = j10;
        this.zzd = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zze.zzr(this.zza);
        zzhr.zzW(this.zze, this.zza, this.zzb, this.zzc, false, this.zzd);
    }
}
