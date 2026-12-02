package com.google.android.gms.internal.mlkit_vision_face;

import com.google.android.gms.common.internal.Objects;

/* compiled from: com.google.android.gms:play-services-mlkit-face-detection@@16.2.0 */
/* loaded from: classes.dex */
public final class zzdc {
    private final zzis zza;
    private final Boolean zzb;
    private final zzii zzc = null;
    private final zzie zzd;
    private final Integer zze;
    private final Integer zzf;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzdc(zzdb zzdbVar, zzcz zzczVar) {
        this.zza = zzdb.zzh(zzdbVar);
        this.zzb = zzdb.zzi(zzdbVar);
        this.zzd = zzdb.zzg(zzdbVar);
        this.zze = zzdb.zzj(zzdbVar);
        this.zzf = zzdb.zzk(zzdbVar);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzdc)) {
            return false;
        }
        zzdc zzdcVar = (zzdc) obj;
        if (Objects.equal(this.zza, zzdcVar.zza) && Objects.equal(this.zzb, zzdcVar.zzb)) {
            zzii zziiVar = zzdcVar.zzc;
            if (Objects.equal(null, null) && Objects.equal(this.zzd, zzdcVar.zzd) && Objects.equal(this.zze, zzdcVar.zze) && Objects.equal(this.zzf, zzdcVar.zzf)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, this.zzb, null, this.zzd, this.zze, this.zzf);
    }

    public final zzie zza() {
        return this.zzd;
    }

    public final zzis zzb() {
        return this.zza;
    }

    public final Boolean zzc() {
        return this.zzb;
    }

    public final Integer zzd() {
        return this.zze;
    }

    public final Integer zze() {
        return this.zzf;
    }
}
