package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zzfr implements Runnable {
    final /* synthetic */ zzaa zza;
    final /* synthetic */ zzp zzb;
    final /* synthetic */ zzgh zzc;

    zzfr(zzgh zzghVar, zzaa zzaaVar, zzp zzpVar) {
        this.zzc = zzghVar;
        this.zza = zzaaVar;
        this.zzb = zzpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzki zzkiVar;
        zzki zzkiVar2;
        zzki zzkiVar3;
        zzkiVar = this.zzc.zza;
        zzkiVar.zzH();
        if (this.zza.zzc.zza() == null) {
            zzkiVar3 = this.zzc.zza;
            zzkiVar3.zzT(this.zza, this.zzb);
        } else {
            zzkiVar2 = this.zzc.zza;
            zzkiVar2.zzR(this.zza, this.zzb);
        }
    }
}
