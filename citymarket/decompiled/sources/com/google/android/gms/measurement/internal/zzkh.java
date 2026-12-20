package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
final class zzkh {
    com.google.android.gms.internal.measurement.zzdk zza;
    List<Long> zzb;
    List<com.google.android.gms.internal.measurement.zzdc> zzc;
    long zzd;
    final /* synthetic */ zzki zze;

    /* synthetic */ zzkh(zzki zzkiVar, zzkb zzkbVar) {
        this.zze = zzkiVar;
    }

    private static final long zzb(com.google.android.gms.internal.measurement.zzdc zzdcVar) {
        return ((zzdcVar.zzf() / 1000) / 60) / 60;
    }

    public final boolean zza(long j10, com.google.android.gms.internal.measurement.zzdc zzdcVar) {
        Preconditions.checkNotNull(zzdcVar);
        if (this.zzc == null) {
            this.zzc = new ArrayList();
        }
        if (this.zzb == null) {
            this.zzb = new ArrayList();
        }
        if (this.zzc.size() > 0 && zzb(this.zzc.get(0)) != zzb(zzdcVar)) {
            return false;
        }
        long zzbw = this.zzd + zzdcVar.zzbw();
        this.zze.zzd();
        if (zzbw >= Math.max(0, zzea.zzh.zzb(null).intValue())) {
            return false;
        }
        this.zzd = zzbw;
        this.zzc.add(zzdcVar);
        this.zzb.add(Long.valueOf(j10));
        int size = this.zzc.size();
        this.zze.zzd();
        return size < Math.max(1, zzea.zzi.zzb(null).intValue());
    }
}
