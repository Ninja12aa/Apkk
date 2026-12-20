package com.google.android.gms.measurement.internal;

import android.os.Handler;

/* loaded from: classes2.dex */
final class zzjq {
    final /* synthetic */ zzju zza;
    private zzjp zzb;

    zzjq(zzju zzjuVar) {
        this.zza = zzjuVar;
    }

    final void zza() {
        Handler handler;
        this.zza.zzg();
        if (this.zzb != null) {
            handler = this.zza.zzd;
            handler.removeCallbacks(this.zzb);
        }
        if (this.zza.zzs.zzc().zzn(null, zzea.zzar)) {
            this.zza.zzs.zzd().zzl.zzb(false);
        }
    }

    final void zzb(long j10) {
        Handler handler;
        this.zzb = new zzjp(this, this.zza.zzs.zzay().currentTimeMillis(), j10);
        handler = this.zza.zzd;
        handler.postDelayed(this.zzb, 2000L);
    }
}
