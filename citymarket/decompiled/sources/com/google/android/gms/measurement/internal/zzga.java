package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zzga implements Runnable {
    final /* synthetic */ zzas zza;
    final /* synthetic */ zzp zzb;
    final /* synthetic */ zzgh zzc;

    zzga(zzgh zzghVar, zzas zzasVar, zzp zzpVar) {
        this.zzc = zzghVar;
        this.zza = zzasVar;
        this.zzb = zzpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzki zzkiVar;
        zzki zzkiVar2;
        zzas zzb = this.zzc.zzb(this.zza, this.zzb);
        zzkiVar = this.zzc.zza;
        zzkiVar.zzH();
        zzkiVar2 = this.zzc.zza;
        zzkiVar2.zzy(zzb, this.zzb);
    }
}
