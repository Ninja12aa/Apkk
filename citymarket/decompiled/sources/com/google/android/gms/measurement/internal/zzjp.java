package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* loaded from: classes2.dex */
final class zzjp implements Runnable {
    final long zza;
    final long zzb;
    final /* synthetic */ zzjq zzc;

    zzjp(zzjq zzjqVar, long j10, long j11) {
        this.zzc = zzjqVar;
        this.zza = j10;
        this.zzb = j11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zza.zzs.zzav().zzh(new Runnable(this) { // from class: com.google.android.gms.measurement.internal.zzjo
            private final zzjp zza;

            {
                this.zza = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                zzjp zzjpVar = this.zza;
                zzjq zzjqVar = zzjpVar.zzc;
                long j10 = zzjpVar.zza;
                long j11 = zzjpVar.zzb;
                zzjqVar.zza.zzg();
                zzjqVar.zza.zzs.zzau().zzj().zza("Application going to the background");
                boolean z10 = true;
                if (zzjqVar.zza.zzs.zzc().zzn(null, zzea.zzar)) {
                    zzjqVar.zza.zzs.zzd().zzl.zzb(true);
                }
                Bundle bundle = new Bundle();
                if (!zzjqVar.zza.zzs.zzc().zzt()) {
                    zzjqVar.zza.zzb.zzb(j11);
                    if (zzjqVar.zza.zzs.zzc().zzn(null, zzea.zzaj)) {
                        zzjs zzjsVar = zzjqVar.zza.zzb;
                        long j12 = zzjsVar.zzb;
                        zzjsVar.zzb = j11;
                        bundle.putLong("_et", j11 - j12);
                        zzif.zzm(zzjqVar.zza.zzs.zzx().zzh(true), bundle, true);
                    } else {
                        z10 = false;
                    }
                    zzjqVar.zza.zzb.zzd(false, z10, j11);
                }
                zzjqVar.zza.zzs.zzk().zzt("auto", "_ab", j10, bundle);
            }
        });
    }
}
