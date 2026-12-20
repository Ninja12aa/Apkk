package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zzgu implements Runnable {
    final /* synthetic */ boolean zza;
    final /* synthetic */ zzhr zzb;

    zzgu(zzhr zzhrVar, boolean z10) {
        this.zzb = zzhrVar;
        this.zza = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zzF = this.zzb.zzs.zzF();
        boolean zzE = this.zzb.zzs.zzE();
        this.zzb.zzs.zzD(this.zza);
        if (zzE == this.zza) {
            this.zzb.zzs.zzau().zzk().zzb("Default data collection state already set to", Boolean.valueOf(this.zza));
        }
        if (this.zzb.zzs.zzF() == zzF || this.zzb.zzs.zzF() != this.zzb.zzs.zzE()) {
            this.zzb.zzs.zzau().zzh().zzc("Default data collection is different than actual status", Boolean.valueOf(this.zza), Boolean.valueOf(zzF));
        }
        this.zzb.zzZ();
    }
}
