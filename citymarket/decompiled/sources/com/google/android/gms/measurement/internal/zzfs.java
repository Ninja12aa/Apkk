package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zzfs implements Runnable {
    final /* synthetic */ zzaa zza;
    final /* synthetic */ zzgh zzb;

    zzfs(zzgh zzghVar, zzaa zzaaVar) {
        this.zzb = zzghVar;
        this.zza = zzaaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzki zzkiVar;
        zzki zzkiVar2;
        zzki zzkiVar3;
        zzkiVar = this.zzb.zza;
        zzkiVar.zzH();
        if (this.zza.zzc.zza() == null) {
            zzkiVar3 = this.zzb.zza;
            zzkiVar3.zzS(this.zza);
        } else {
            zzkiVar2 = this.zzb.zza;
            zzkiVar2.zzQ(this.zza);
        }
    }
}
