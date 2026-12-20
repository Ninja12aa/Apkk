package com.google.android.gms.internal.mlkit_common;

import com.google.android.gms.common.api.Api;

/* loaded from: classes.dex */
public final class zzih {
    private String zza;
    private String zzb;
    private String zzc;
    private String zzd;
    private zzak<String> zze;
    private String zzf;
    private Boolean zzg;
    private Boolean zzh;
    private Boolean zzi;
    private Integer zzj;

    public final zzih zza(String str) {
        this.zza = str;
        return this;
    }

    public final zzih zzb(String str) {
        this.zzb = str;
        return this;
    }

    public final zzih zzc(String str) {
        this.zzc = str;
        return this;
    }

    public final zzih zzd(String str) {
        this.zzd = str;
        return this;
    }

    public final zzih zze(zzak<String> zzakVar) {
        this.zze = zzakVar;
        return this;
    }

    public final zzih zzf(String str) {
        this.zzf = str;
        return this;
    }

    public final zzih zzg(Boolean bool) {
        this.zzg = bool;
        return this;
    }

    public final zzih zzh(Boolean bool) {
        this.zzh = bool;
        return this;
    }

    public final zzih zzi(Boolean bool) {
        this.zzi = bool;
        return this;
    }

    public final zzih zzj(Integer num) {
        this.zzj = Integer.valueOf(num.intValue() & Api.BaseClientBuilder.API_PRIORITY_OTHER);
        return this;
    }

    public final zzii zzk() {
        return new zzii(this, null);
    }
}
