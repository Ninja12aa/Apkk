package com.google.android.gms.internal.mlkit_vision_common;

import com.google.android.gms.common.api.Api;

/* loaded from: classes.dex */
public final class zzfj {
    private Long zza;
    private zzfk zzb;
    private zzff zzc;
    private Integer zzd;
    private Integer zze;
    private Integer zzf;
    private Integer zzg;

    public final zzfj zza(Long l10) {
        this.zza = Long.valueOf(l10.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final zzfj zzb(zzfk zzfkVar) {
        this.zzb = zzfkVar;
        return this;
    }

    public final zzfj zzc(zzff zzffVar) {
        this.zzc = zzffVar;
        return this;
    }

    public final zzfj zzd(Integer num) {
        this.zzd = Integer.valueOf(num.intValue() & Api.BaseClientBuilder.API_PRIORITY_OTHER);
        return this;
    }

    public final zzfj zze(Integer num) {
        this.zze = Integer.valueOf(num.intValue() & Api.BaseClientBuilder.API_PRIORITY_OTHER);
        return this;
    }

    public final zzfj zzf(Integer num) {
        this.zzf = Integer.valueOf(num.intValue() & Api.BaseClientBuilder.API_PRIORITY_OTHER);
        return this;
    }

    public final zzfj zzg(Integer num) {
        this.zzg = Integer.valueOf(num.intValue() & Api.BaseClientBuilder.API_PRIORITY_OTHER);
        return this;
    }

    public final zzfl zzh() {
        return new zzfl(this, null);
    }
}
