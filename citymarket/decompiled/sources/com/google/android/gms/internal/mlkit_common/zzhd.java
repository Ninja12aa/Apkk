package com.google.android.gms.internal.mlkit_common;

import com.google.android.gms.common.internal.Objects;

/* loaded from: classes.dex */
public final class zzhd {
    private final String zza;
    private final String zzb;
    private final zzhc zzc;
    private final String zzd;
    private final String zze;
    private final zzhb zzf;
    private final Long zzg;
    private final Boolean zzh;
    private final Boolean zzi;

    /* synthetic */ zzhd(zzha zzhaVar, zzgz zzgzVar) {
        String str;
        zzhc zzhcVar;
        String str2;
        zzhb zzhbVar;
        str = zzhaVar.zza;
        this.zza = str;
        this.zzb = null;
        zzhcVar = zzhaVar.zzb;
        this.zzc = zzhcVar;
        this.zzd = null;
        str2 = zzhaVar.zzc;
        this.zze = str2;
        zzhbVar = zzhaVar.zzd;
        this.zzf = zzhbVar;
        this.zzg = null;
        this.zzh = null;
        this.zzi = null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzhd)) {
            return false;
        }
        zzhd zzhdVar = (zzhd) obj;
        return Objects.equal(this.zza, zzhdVar.zza) && Objects.equal(null, null) && Objects.equal(this.zzc, zzhdVar.zzc) && Objects.equal(null, null) && Objects.equal(this.zze, zzhdVar.zze) && Objects.equal(this.zzf, zzhdVar.zzf) && Objects.equal(null, null) && Objects.equal(null, null) && Objects.equal(null, null);
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, null, this.zzc, null, this.zze, this.zzf, null, null, null);
    }

    @zzbi(zza = 1)
    public final String zza() {
        return this.zza;
    }

    @zzbi(zza = 3)
    public final zzhc zzb() {
        return this.zzc;
    }

    @zzbi(zza = 5)
    public final String zzc() {
        return this.zze;
    }

    @zzbi(zza = 6)
    public final zzhb zzd() {
        return this.zzf;
    }
}
