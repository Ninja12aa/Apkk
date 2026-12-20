package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zzak implements Runnable {
    final /* synthetic */ zzgk zza;
    final /* synthetic */ zzal zzb;

    zzak(zzal zzalVar, zzgk zzgkVar) {
        this.zzb = zzalVar;
        this.zza = zzgkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzat();
        if (zzz.zza()) {
            this.zza.zzav().zzh(this);
            return;
        }
        boolean zzc = this.zzb.zzc();
        zzal.zze(this.zzb, 0L);
        if (zzc) {
            this.zzb.zza();
        }
    }
}
