package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zzhm implements Runnable {
    final /* synthetic */ zzaf zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ boolean zze;
    final /* synthetic */ zzhr zzf;

    zzhm(zzhr zzhrVar, zzaf zzafVar, long j10, int i10, long j11, boolean z10) {
        this.zzf = zzhrVar;
        this.zza = zzafVar;
        this.zzb = j10;
        this.zzc = i10;
        this.zzd = j11;
        this.zze = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzf.zzr(this.zza);
        this.zzf.zzG(this.zzb, false);
        zzhr.zzW(this.zzf, this.zza, this.zzc, this.zzd, true, this.zze);
    }
}
