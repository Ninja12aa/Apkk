package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.common.internal.Objects;

/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.2.0 */
/* loaded from: classes.dex */
public final class zzdp {
    private final zzjb zza;
    private final Boolean zzc;
    private final zzlb zze;
    private final zzcb<zzjo> zzf;
    private final zzcb<zzjp> zzg;
    private final Boolean zzb = null;
    private final zzir zzd = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzdp(zzdo zzdoVar, zzdm zzdmVar) {
        this.zza = zzdo.zzi(zzdoVar);
        this.zzc = zzdo.zzk(zzdoVar);
        this.zze = zzdo.zzj(zzdoVar);
        this.zzf = zzdo.zza(zzdoVar);
        this.zzg = zzdo.zzb(zzdoVar);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzdp)) {
            return false;
        }
        zzdp zzdpVar = (zzdp) obj;
        if (Objects.equal(this.zza, zzdpVar.zza)) {
            Boolean bool = zzdpVar.zzb;
            if (Objects.equal(null, null) && Objects.equal(this.zzc, zzdpVar.zzc)) {
                zzir zzirVar = zzdpVar.zzd;
                if (Objects.equal(null, null) && Objects.equal(this.zze, zzdpVar.zze) && Objects.equal(this.zzf, zzdpVar.zzf) && Objects.equal(this.zzg, zzdpVar.zzg)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, null, this.zzc, null, this.zze, this.zzf, this.zzg);
    }

    public final zzcb<zzjo> zza() {
        return this.zzf;
    }

    public final zzcb<zzjp> zzb() {
        return this.zzg;
    }

    public final zzjb zzc() {
        return this.zza;
    }

    public final zzlb zzd() {
        return this.zze;
    }

    public final Boolean zze() {
        return this.zzc;
    }
}
