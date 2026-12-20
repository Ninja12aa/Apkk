package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zzgb implements Runnable {
    final /* synthetic */ zzas zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzgh zzc;

    zzgb(zzgh zzghVar, zzas zzasVar, String str) {
        this.zzc = zzghVar;
        this.zza = zzasVar;
        this.zzb = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzki zzkiVar;
        zzki zzkiVar2;
        zzkiVar = this.zzc.zza;
        zzkiVar.zzH();
        zzkiVar2 = this.zzc.zza;
        zzkiVar2.zzv(this.zza, this.zzb);
    }
}
