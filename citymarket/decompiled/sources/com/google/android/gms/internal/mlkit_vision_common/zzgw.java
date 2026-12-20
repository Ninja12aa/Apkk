package com.google.android.gms.internal.mlkit_vision_common;

import com.google.android.gms.common.api.Api;

/* loaded from: classes.dex */
public final class zzgw {
    private String zza;
    private String zzb;
    private String zzc;
    private String zzd;
    private zzp<String> zze;
    private String zzf;
    private Boolean zzg;
    private Boolean zzh;
    private Boolean zzi;
    private Integer zzj;

    public final zzgw zza(String str) {
        this.zza = str;
        return this;
    }

    public final zzgw zzb(String str) {
        this.zzb = str;
        return this;
    }

    public final zzgw zzc(String str) {
        this.zzc = str;
        return this;
    }

    public final zzgw zzd(String str) {
        this.zzd = str;
        return this;
    }

    public final zzgw zze(zzp<String> zzpVar) {
        this.zze = zzpVar;
        return this;
    }

    public final zzgw zzf(String str) {
        this.zzf = str;
        return this;
    }

    public final zzgw zzg(Boolean bool) {
        this.zzg = bool;
        return this;
    }

    public final zzgw zzh(Boolean bool) {
        this.zzh = bool;
        return this;
    }

    public final zzgw zzi(Boolean bool) {
        this.zzi = bool;
        return this;
    }

    public final zzgw zzj(Integer num) {
        this.zzj = Integer.valueOf(num.intValue() & Api.BaseClientBuilder.API_PRIORITY_OTHER);
        return this;
    }

    public final zzgx zzk() {
        return new zzgx(this, null);
    }
}
