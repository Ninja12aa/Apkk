package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zzgg implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzgh zze;

    zzgg(zzgh zzghVar, String str, String str2, String str3, long j10) {
        this.zze = zzghVar;
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzki zzkiVar;
        zzki zzkiVar2;
        String str = this.zza;
        if (str == null) {
            zzkiVar2 = this.zze.zza;
            zzkiVar2.zzO().zzx().zzn(this.zzb, null);
        } else {
            zzhy zzhyVar = new zzhy(this.zzc, str, this.zzd);
            zzkiVar = this.zze.zza;
            zzkiVar.zzO().zzx().zzn(this.zzb, zzhyVar);
        }
    }
}
