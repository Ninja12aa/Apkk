package com.google.android.gms.internal.mlkit_common;

import com.google.android.gms.common.internal.Objects;

/* compiled from: com.google.mlkit:common@@17.2.0 */
/* loaded from: classes.dex */
public final class zzhh {
    private final String zza;
    private final String zzb;
    private final zzhg zzc;
    private final String zzd;
    private final String zze;
    private final zzhf zzf;
    private final Long zzg;
    private final Boolean zzh;
    private final Boolean zzi;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzhh(zzhe zzheVar, zzhd zzhdVar) {
        String str;
        zzhg zzhgVar;
        String str2;
        zzhf zzhfVar;
        str = zzheVar.zza;
        this.zza = str;
        this.zzb = null;
        zzhgVar = zzheVar.zzb;
        this.zzc = zzhgVar;
        this.zzd = null;
        str2 = zzheVar.zzc;
        this.zze = str2;
        zzhfVar = zzheVar.zzd;
        this.zzf = zzhfVar;
        this.zzg = null;
        this.zzh = null;
        this.zzi = null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzhh)) {
            return false;
        }
        zzhh zzhhVar = (zzhh) obj;
        if (Objects.equal(this.zza, zzhhVar.zza)) {
            String str = zzhhVar.zzb;
            if (Objects.equal(null, null) && Objects.equal(this.zzc, zzhhVar.zzc)) {
                String str2 = zzhhVar.zzd;
                if (Objects.equal(null, null) && Objects.equal(this.zze, zzhhVar.zze) && Objects.equal(this.zzf, zzhhVar.zzf)) {
                    Long l = zzhhVar.zzg;
                    if (Objects.equal(null, null)) {
                        Boolean bool = zzhhVar.zzh;
                        if (Objects.equal(null, null)) {
                            Boolean bool2 = zzhhVar.zzi;
                            if (Objects.equal(null, null)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, null, this.zzc, null, this.zze, this.zzf, null, null, null);
    }

    public final zzhf zza() {
        return this.zzf;
    }

    public final zzhg zzb() {
        return this.zzc;
    }

    public final String zzc() {
        return this.zze;
    }

    public final String zzd() {
        return this.zza;
    }
}
