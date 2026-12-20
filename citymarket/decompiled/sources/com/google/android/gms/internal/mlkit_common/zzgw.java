package com.google.android.gms.internal.mlkit_common;

/* loaded from: classes.dex */
public final class zzgw {
    private zzhh zza;
    private Long zzb;
    private zzgq zzc;
    private Long zzd;
    private zzgx zze;
    private Long zzf;

    public final zzgw zza(zzhh zzhhVar) {
        this.zza = zzhhVar;
        return this;
    }

    public final zzgw zzb(Long l10) {
        this.zzb = Long.valueOf(l10.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final zzgw zzc(zzgq zzgqVar) {
        this.zzc = zzgqVar;
        return this;
    }

    public final zzgw zzd(Long l10) {
        this.zzd = Long.valueOf(l10.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final zzgw zze(zzgx zzgxVar) {
        this.zze = zzgxVar;
        return this;
    }

    public final zzgw zzf(Long l10) {
        this.zzf = l10;
        return this;
    }

    public final zzgy zzg() {
        return new zzgy(this, null);
    }
}
