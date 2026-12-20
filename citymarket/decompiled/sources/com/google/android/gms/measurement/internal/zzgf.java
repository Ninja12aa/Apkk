package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zzgf implements Runnable {
    final /* synthetic */ zzp zza;
    final /* synthetic */ zzgh zzb;

    zzgf(zzgh zzghVar, zzp zzpVar) {
        this.zzb = zzghVar;
        this.zza = zzpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzki zzkiVar;
        zzki zzkiVar2;
        zzkiVar = this.zzb.zza;
        zzkiVar.zzH();
        zzkiVar2 = this.zzb.zza;
        zzkiVar2.zzP(this.zza);
    }
}
