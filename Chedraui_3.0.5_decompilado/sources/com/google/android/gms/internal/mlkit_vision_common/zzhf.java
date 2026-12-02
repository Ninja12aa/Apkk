package com.google.android.gms.internal.mlkit_vision_common;

/* compiled from: com.google.mlkit:vision-common@@16.5.0 */
/* loaded from: classes.dex */
public final class zzhf {
    private String zza;
    private String zzb;
    private String zzc;
    private String zzd;
    private zzo<String> zze;
    private String zzf;
    private Boolean zzg;
    private Boolean zzh;
    private Boolean zzi;
    private Integer zzj;

    public final zzhf zzb(String str) {
        this.zza = str;
        return this;
    }

    public final zzhf zzc(String str) {
        this.zzb = str;
        return this;
    }

    public final zzhf zzd(Integer num) {
        this.zzj = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final zzhf zze(Boolean bool) {
        this.zzg = bool;
        return this;
    }

    public final zzhf zzf(Boolean bool) {
        this.zzi = bool;
        return this;
    }

    public final zzhf zzg(Boolean bool) {
        this.zzh = bool;
        return this;
    }

    public final zzhf zzh(zzo<String> zzoVar) {
        this.zze = zzoVar;
        return this;
    }

    public final zzhf zzi(String str) {
        this.zzf = str;
        return this;
    }

    public final zzhf zzj(String str) {
        this.zzc = str;
        return this;
    }

    public final zzhf zzk(String str) {
        this.zzd = str;
        return this;
    }

    public final zzhg zzl() {
        return new zzhg(this, null);
    }
}
