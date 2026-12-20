package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzlf;

/* loaded from: classes2.dex */
final class zzfz implements Runnable {
    final /* synthetic */ zzp zza;
    final /* synthetic */ zzgh zzb;

    zzfz(zzgh zzghVar, zzp zzpVar) {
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
        zzp zzpVar = this.zza;
        zzlf.zzb();
        if (zzkiVar2.zzd().zzn(null, zzea.zzaw)) {
            zzkiVar2.zzav().zzg();
            zzkiVar2.zzr();
            Preconditions.checkNotEmpty(zzpVar.zza);
            zzaf zzc = zzaf.zzc(zzpVar.zzv);
            zzaf zzt = zzkiVar2.zzt(zzpVar.zza);
            zzkiVar2.zzau().zzk().zzc("Setting consent, package, consent", zzpVar.zza, zzc);
            zzkiVar2.zzs(zzpVar.zza, zzc);
            if (zzc.zzi(zzt)) {
                zzkiVar2.zzJ(zzpVar);
            }
        }
    }
}
