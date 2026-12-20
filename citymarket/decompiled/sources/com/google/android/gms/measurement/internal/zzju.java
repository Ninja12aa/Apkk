package com.google.android.gms.measurement.internal;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes2.dex */
public final class zzju extends zzf {
    protected final zzjt zza;
    protected final zzjs zzb;
    protected final zzjq zzc;
    private Handler zzd;

    zzju(zzfp zzfpVar) {
        super(zzfpVar);
        this.zza = new zzjt(this);
        this.zzb = new zzjs(this);
        this.zzc = new zzjq(this);
    }

    static /* synthetic */ void zzh(zzju zzjuVar, long j10) {
        zzjuVar.zzg();
        zzjuVar.zzl();
        zzjuVar.zzs.zzau().zzk().zzb("Activity resumed, time", Long.valueOf(j10));
        zzae zzc = zzjuVar.zzs.zzc();
        zzdz<Boolean> zzdzVar = zzea.zzar;
        if (zzc.zzn(null, zzdzVar)) {
            if (zzjuVar.zzs.zzc().zzt() || zzjuVar.zzs.zzd().zzl.zza()) {
                zzjuVar.zzb.zza(j10);
            }
            zzjuVar.zzc.zza();
        } else {
            zzjuVar.zzc.zza();
            if (zzjuVar.zzs.zzc().zzt()) {
                zzjuVar.zzb.zza(j10);
            }
        }
        zzjt zzjtVar = zzjuVar.zza;
        zzjtVar.zza.zzg();
        if (zzjtVar.zza.zzs.zzF()) {
            if (!zzjtVar.zza.zzs.zzc().zzn(null, zzdzVar)) {
                zzjtVar.zza.zzs.zzd().zzl.zzb(false);
            }
            zzjtVar.zzb(zzjtVar.zza.zzs.zzay().currentTimeMillis(), false);
        }
    }

    static /* synthetic */ void zzi(zzju zzjuVar, long j10) {
        zzjuVar.zzg();
        zzjuVar.zzl();
        zzjuVar.zzs.zzau().zzk().zzb("Activity paused, time", Long.valueOf(j10));
        zzjuVar.zzc.zzb(j10);
        if (zzjuVar.zzs.zzc().zzt()) {
            zzjuVar.zzb.zzb(j10);
        }
        zzjt zzjtVar = zzjuVar.zza;
        if (zzjtVar.zza.zzs.zzc().zzn(null, zzea.zzar)) {
            return;
        }
        zzjtVar.zza.zzs.zzd().zzl.zzb(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzl() {
        zzg();
        if (this.zzd == null) {
            this.zzd = new com.google.android.gms.internal.measurement.zzm(Looper.getMainLooper());
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzf
    protected final boolean zze() {
        return false;
    }
}
