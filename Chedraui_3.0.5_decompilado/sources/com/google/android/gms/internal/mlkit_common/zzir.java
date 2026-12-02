package com.google.android.gms.internal.mlkit_common;

/* compiled from: com.google.mlkit:common@@17.2.0 */
/* loaded from: classes.dex */
public final class zzir {
    private String zza;
    private String zzb;
    private String zzc;
    private String zzd;
    private zzaj<String> zze;
    private String zzf;
    private Boolean zzg;
    private Boolean zzh;
    private Boolean zzi;
    private Integer zzj;

    public final zzir zzb(String str) {
        this.zza = str;
        return this;
    }

    public final zzir zzc(String str) {
        this.zzb = str;
        return this;
    }

    public final zzir zzd(Integer num) {
        this.zzj = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final zzir zze(Boolean bool) {
        this.zzg = bool;
        return this;
    }

    public final zzir zzf(Boolean bool) {
        this.zzi = bool;
        return this;
    }

    public final zzir zzg(Boolean bool) {
        this.zzh = bool;
        return this;
    }

    public final zzir zzh(zzaj<String> zzajVar) {
        this.zze = zzajVar;
        return this;
    }

    public final zzir zzi(String str) {
        this.zzf = str;
        return this;
    }

    public final zzir zzj(String str) {
        this.zzc = str;
        return this;
    }

    public final zzir zzk(String str) {
        this.zzd = str;
        return this;
    }

    public final zzis zzl() {
        return new zzis(this, null);
    }
}
