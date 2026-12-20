package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.common.internal.Objects;

/* loaded from: classes.dex */
public final class zzip {
    private final zzio zza;
    private final Integer zzb;
    private final Integer zzc;

    /* synthetic */ zzip(zzin zzinVar, zzim zzimVar) {
        zzio zzioVar;
        Integer num;
        zzioVar = zzinVar.zza;
        this.zza = zzioVar;
        num = zzinVar.zzb;
        this.zzb = num;
        this.zzc = null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzip)) {
            return false;
        }
        zzip zzipVar = (zzip) obj;
        return Objects.equal(this.zza, zzipVar.zza) && Objects.equal(this.zzb, zzipVar.zzb) && Objects.equal(null, null);
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, this.zzb, null);
    }

    @zzdm(zza = 1)
    public final zzio zza() {
        return this.zza;
    }

    @zzdm(zza = 2)
    public final Integer zzb() {
        return this.zzb;
    }
}
