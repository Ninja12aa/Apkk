package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zzgd implements Runnable {
    final /* synthetic */ zzkl zza;
    final /* synthetic */ zzp zzb;
    final /* synthetic */ zzgh zzc;

    zzgd(zzgh zzghVar, zzkl zzklVar, zzp zzpVar) {
        this.zzc = zzghVar;
        this.zza = zzklVar;
        this.zzb = zzpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzki zzkiVar;
        zzki zzkiVar2;
        zzki zzkiVar3;
        zzkiVar = this.zzc.zza;
        zzkiVar.zzH();
        if (this.zza.zza() == null) {
            zzkiVar3 = this.zzc.zza;
            zzkiVar3.zzL(this.zza, this.zzb);
        } else {
            zzkiVar2 = this.zzc.zza;
            zzkiVar2.zzK(this.zza, this.zzb);
        }
    }
}
