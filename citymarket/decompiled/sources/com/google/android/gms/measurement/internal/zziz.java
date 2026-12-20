package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zziz implements Runnable {
    final /* synthetic */ zzed zza;
    final /* synthetic */ zzje zzb;

    zziz(zzje zzjeVar, zzed zzedVar) {
        this.zzb = zzjeVar;
        this.zza = zzedVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.zzb) {
            try {
                zzje.zzd(this.zzb, false);
                if (!this.zzb.zza.zzh()) {
                    this.zzb.zza.zzs.zzau().zzk().zza("Connected to service");
                    this.zzb.zza.zzE(this.zza);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
