package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zzgw implements Runnable {
    final /* synthetic */ long zza;
    final /* synthetic */ zzhr zzb;

    zzgw(zzhr zzhrVar, long j10) {
        this.zzb = zzhrVar;
        this.zza = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzs.zzd().zzf.zzb(this.zza);
        this.zzb.zzs.zzau().zzj().zzb("Session timeout duration set", Long.valueOf(this.zza));
    }
}
