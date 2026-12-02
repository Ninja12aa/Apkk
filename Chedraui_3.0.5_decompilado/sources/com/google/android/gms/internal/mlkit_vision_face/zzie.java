package com.google.android.gms.internal.mlkit_vision_face;

import com.google.android.gms.common.internal.Objects;

/* compiled from: com.google.android.gms:play-services-mlkit-face-detection@@16.2.0 */
/* loaded from: classes.dex */
public final class zzie {
    private final zzic zza;
    private final zzia zzb;
    private final zzid zzc;
    private final zzib zzd;
    private final Boolean zze;
    private final Float zzf;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzie(zzhz zzhzVar, zzhy zzhyVar) {
        zzic zzicVar;
        zzia zziaVar;
        zzid zzidVar;
        zzib zzibVar;
        Boolean bool;
        Float f;
        zzicVar = zzhzVar.zza;
        this.zza = zzicVar;
        zziaVar = zzhzVar.zzb;
        this.zzb = zziaVar;
        zzidVar = zzhzVar.zzc;
        this.zzc = zzidVar;
        zzibVar = zzhzVar.zzd;
        this.zzd = zzibVar;
        bool = zzhzVar.zze;
        this.zze = bool;
        f = zzhzVar.zzf;
        this.zzf = f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzie)) {
            return false;
        }
        zzie zzieVar = (zzie) obj;
        return Objects.equal(this.zza, zzieVar.zza) && Objects.equal(this.zzb, zzieVar.zzb) && Objects.equal(this.zzc, zzieVar.zzc) && Objects.equal(this.zzd, zzieVar.zzd) && Objects.equal(this.zze, zzieVar.zze) && Objects.equal(this.zzf, zzieVar.zzf);
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf);
    }

    public final zzia zza() {
        return this.zzb;
    }

    public final zzib zzb() {
        return this.zzd;
    }

    public final zzic zzc() {
        return this.zza;
    }

    public final zzid zzd() {
        return this.zzc;
    }

    public final Boolean zze() {
        return this.zze;
    }

    public final Float zzf() {
        return this.zzf;
    }
}
