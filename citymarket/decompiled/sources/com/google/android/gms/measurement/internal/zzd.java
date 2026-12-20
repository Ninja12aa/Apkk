package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import androidx.collection.a;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public final class zzd extends zze {
    private final Map<String, Long> zza;
    private final Map<String, Integer> zzb;
    private long zzc;

    public zzd(zzfp zzfpVar) {
        super(zzfpVar);
        this.zzb = new a();
        this.zza = new a();
    }

    static /* synthetic */ void zzd(zzd zzdVar, String str, long j10) {
        zzdVar.zzg();
        Preconditions.checkNotEmpty(str);
        if (zzdVar.zzb.isEmpty()) {
            zzdVar.zzc = j10;
        }
        Integer num = zzdVar.zzb.get(str);
        if (num != null) {
            zzdVar.zzb.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (zzdVar.zzb.size() >= 100) {
            zzdVar.zzs.zzau().zze().zza("Too many ads visible");
        } else {
            zzdVar.zzb.put(str, 1);
            zzdVar.zza.put(str, Long.valueOf(j10));
        }
    }

    static /* synthetic */ void zze(zzd zzdVar, String str, long j10) {
        zzdVar.zzg();
        Preconditions.checkNotEmpty(str);
        Integer num = zzdVar.zzb.get(str);
        if (num == null) {
            zzdVar.zzs.zzau().zzb().zzb("Call to endAdUnitExposure for unknown ad unit id", str);
            return;
        }
        zzhy zzh = zzdVar.zzs.zzx().zzh(false);
        int intValue = num.intValue() - 1;
        if (intValue != 0) {
            zzdVar.zzb.put(str, Integer.valueOf(intValue));
            return;
        }
        zzdVar.zzb.remove(str);
        Long l10 = zzdVar.zza.get(str);
        if (l10 == null) {
            zzdVar.zzs.zzau().zzb().zza("First ad unit exposure time was never set");
        } else {
            long longValue = l10.longValue();
            zzdVar.zza.remove(str);
            zzdVar.zzi(str, j10 - longValue, zzh);
        }
        if (zzdVar.zzb.isEmpty()) {
            long j11 = zzdVar.zzc;
            if (j11 == 0) {
                zzdVar.zzs.zzau().zzb().zza("First ad exposure time was never set");
            } else {
                zzdVar.zzh(j10 - j11, zzh);
                zzdVar.zzc = 0L;
            }
        }
    }

    private final void zzh(long j10, zzhy zzhyVar) {
        if (zzhyVar == null) {
            this.zzs.zzau().zzk().zza("Not logging ad exposure. No active activity");
            return;
        }
        if (j10 < 1000) {
            this.zzs.zzau().zzk().zzb("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j10));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_xt", j10);
        zzif.zzm(zzhyVar, bundle, true);
        this.zzs.zzk().zzs("am", "_xa", bundle);
    }

    private final void zzi(String str, long j10, zzhy zzhyVar) {
        if (zzhyVar == null) {
            this.zzs.zzau().zzk().zza("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j10 < 1000) {
            this.zzs.zzau().zzk().zzb("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j10));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j10);
        zzif.zzm(zzhyVar, bundle, true);
        this.zzs.zzk().zzs("am", "_xu", bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzj(long j10) {
        Iterator<String> it = this.zza.keySet().iterator();
        while (it.hasNext()) {
            this.zza.put(it.next(), Long.valueOf(j10));
        }
        if (this.zza.isEmpty()) {
            return;
        }
        this.zzc = j10;
    }

    public final void zza(String str, long j10) {
        if (str == null || str.length() == 0) {
            this.zzs.zzau().zzb().zza("Ad unit id must be a non-empty string");
        } else {
            this.zzs.zzav().zzh(new zza(this, str, j10));
        }
    }

    public final void zzb(String str, long j10) {
        if (str == null || str.length() == 0) {
            this.zzs.zzau().zzb().zza("Ad unit id must be a non-empty string");
        } else {
            this.zzs.zzav().zzh(new zzb(this, str, j10));
        }
    }

    public final void zzc(long j10) {
        zzhy zzh = this.zzs.zzx().zzh(false);
        for (String str : this.zza.keySet()) {
            zzi(str, j10 - this.zza.get(str).longValue(), zzh);
        }
        if (!this.zza.isEmpty()) {
            zzh(j10 - this.zzc, zzh);
        }
        zzj(j10);
    }
}
