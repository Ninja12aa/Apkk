package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.common.api.Api;

/* loaded from: classes.dex */
public final class zzkj {
    private String zza;
    private String zzb;
    private String zzc;
    private String zzd;
    private zzcb<String> zze;
    private String zzf;
    private Boolean zzg;
    private Boolean zzh;
    private Boolean zzi;
    private Integer zzj;

    public final zzkj zza(String str) {
        this.zza = str;
        return this;
    }

    public final zzkj zzb(String str) {
        this.zzb = str;
        return this;
    }

    public final zzkj zzc(String str) {
        this.zzc = str;
        return this;
    }

    public final zzkj zzd(String str) {
        this.zzd = str;
        return this;
    }

    public final zzkj zze(zzcb<String> zzcbVar) {
        this.zze = zzcbVar;
        return this;
    }

    public final zzkj zzf(String str) {
        this.zzf = str;
        return this;
    }

    public final zzkj zzg(Boolean bool) {
        this.zzg = bool;
        return this;
    }

    public final zzkj zzh(Boolean bool) {
        this.zzh = bool;
        return this;
    }

    public final zzkj zzi(Boolean bool) {
        this.zzi = bool;
        return this;
    }

    public final zzkj zzj(Integer num) {
        this.zzj = Integer.valueOf(num.intValue() & Api.BaseClientBuilder.API_PRIORITY_OTHER);
        return this;
    }

    public final zzkk zzk() {
        return new zzkk(this, null);
    }
}
