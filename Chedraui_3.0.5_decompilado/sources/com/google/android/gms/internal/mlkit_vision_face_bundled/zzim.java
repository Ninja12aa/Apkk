package com.google.android.gms.internal.mlkit_vision_face_bundled;

import com.google.android.gms.common.internal.Objects;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzim {
    private final zzik zza;
    private final zzii zzb;
    private final zzil zzc;
    private final zzij zzd;
    private final Boolean zze;
    private final Float zzf;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzim(zzih zzihVar, zzig zzigVar) {
        zzik zzikVar;
        zzii zziiVar;
        zzil zzilVar;
        zzij zzijVar;
        Boolean bool;
        Float f;
        zzikVar = zzihVar.zza;
        this.zza = zzikVar;
        zziiVar = zzihVar.zzb;
        this.zzb = zziiVar;
        zzilVar = zzihVar.zzc;
        this.zzc = zzilVar;
        zzijVar = zzihVar.zzd;
        this.zzd = zzijVar;
        bool = zzihVar.zze;
        this.zze = bool;
        f = zzihVar.zzf;
        this.zzf = f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzim)) {
            return false;
        }
        zzim zzimVar = (zzim) obj;
        return Objects.equal(this.zza, zzimVar.zza) && Objects.equal(this.zzb, zzimVar.zzb) && Objects.equal(this.zzc, zzimVar.zzc) && Objects.equal(this.zzd, zzimVar.zzd) && Objects.equal(this.zze, zzimVar.zze) && Objects.equal(this.zzf, zzimVar.zzf);
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf);
    }

    public final zzii zza() {
        return this.zzb;
    }

    public final zzij zzb() {
        return this.zzd;
    }

    public final zzik zzc() {
        return this.zza;
    }

    public final zzil zzd() {
        return this.zzc;
    }

    public final Boolean zze() {
        return this.zze;
    }

    public final Float zzf() {
        return this.zzf;
    }
}
