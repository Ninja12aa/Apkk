package com.google.android.gms.measurement.internal;

import android.app.ActivityManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzll;

/* loaded from: classes2.dex */
final class zzjt {
    final /* synthetic */ zzju zza;

    zzjt(zzju zzjuVar) {
        this.zza = zzjuVar;
    }

    final void zza() {
        this.zza.zzg();
        if (this.zza.zzs.zzd().zzl(this.zza.zzs.zzay().currentTimeMillis())) {
            this.zza.zzs.zzd().zzg.zzb(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                this.zza.zzs.zzau().zzk().zza("Detected application was in foreground");
                zzc(this.zza.zzs.zzay().currentTimeMillis(), false);
            }
        }
    }

    final void zzb(long j10, boolean z10) {
        this.zza.zzg();
        this.zza.zzl();
        if (this.zza.zzs.zzd().zzl(j10)) {
            this.zza.zzs.zzd().zzg.zzb(true);
        }
        this.zza.zzs.zzd().zzj.zzb(j10);
        if (this.zza.zzs.zzd().zzg.zza()) {
            zzc(j10, z10);
        }
    }

    @VisibleForTesting
    final void zzc(long j10, boolean z10) {
        this.zza.zzg();
        if (this.zza.zzs.zzF()) {
            this.zza.zzs.zzd().zzj.zzb(j10);
            this.zza.zzs.zzau().zzk().zzb("Session started, time", Long.valueOf(this.zza.zzs.zzay().elapsedRealtime()));
            Long valueOf = Long.valueOf(j10 / 1000);
            this.zza.zzs.zzk().zzB("auto", "_sid", valueOf, j10);
            this.zza.zzs.zzd().zzg.zzb(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", valueOf.longValue());
            if (this.zza.zzs.zzc().zzn(null, zzea.zzah) && z10) {
                bundle.putLong("_aib", 1L);
            }
            this.zza.zzs.zzk().zzt("auto", "_s", j10, bundle);
            zzll.zzb();
            if (this.zza.zzs.zzc().zzn(null, zzea.zzam)) {
                String zza = this.zza.zzs.zzd().zzo.zza();
                if (TextUtils.isEmpty(zza)) {
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("_ffr", zza);
                this.zza.zzs.zzk().zzt("auto", "_ssr", j10, bundle2);
            }
        }
    }
}
