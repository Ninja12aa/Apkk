package com.google.android.gms.measurement.internal;

import android.util.Log;

/* loaded from: classes2.dex */
final class zzej implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ Object zzc;
    final /* synthetic */ Object zzd;
    final /* synthetic */ Object zze;
    final /* synthetic */ zzem zzf;

    zzej(zzem zzemVar, int i10, String str, Object obj, Object obj2, Object obj3) {
        this.zzf = zzemVar;
        this.zza = i10;
        this.zzb = str;
        this.zzc = obj;
        this.zzd = obj2;
        this.zze = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c10;
        long j10;
        char c11;
        long j11;
        zzem zzemVar;
        char c12;
        zzfb zzd = this.zzf.zzs.zzd();
        if (!zzd.zzu()) {
            Log.println(6, this.zzf.zzn(), "Persisted config not initialized. Not logging error/warn");
            return;
        }
        c10 = this.zzf.zza;
        if (c10 == 0) {
            if (this.zzf.zzs.zzc().zzh()) {
                zzemVar = this.zzf;
                zzemVar.zzs.zzat();
                c12 = 'C';
            } else {
                zzemVar = this.zzf;
                zzemVar.zzs.zzat();
                c12 = 'c';
            }
            zzemVar.zza = c12;
        }
        j10 = this.zzf.zzb;
        if (j10 < 0) {
            zzem zzemVar2 = this.zzf;
            zzemVar2.zzs.zzc().zzf();
            zzem.zzt(zzemVar2, 39065L);
        }
        char charAt = "01VDIWEA?".charAt(this.zza);
        c11 = this.zzf.zza;
        j11 = this.zzf.zzb;
        String zzo = zzem.zzo(true, this.zzb, this.zzc, this.zzd, this.zze);
        StringBuilder sb2 = new StringBuilder(String.valueOf(zzo).length() + 24);
        sb2.append("2");
        sb2.append(charAt);
        sb2.append(c11);
        sb2.append(j11);
        sb2.append(":");
        sb2.append(zzo);
        String sb3 = sb2.toString();
        if (sb3.length() > 1024) {
            sb3 = this.zzb.substring(0, 1024);
        }
        zzez zzezVar = zzd.zzb;
        if (zzezVar != null) {
            zzezVar.zza(sb3, 1L);
        }
    }
}
