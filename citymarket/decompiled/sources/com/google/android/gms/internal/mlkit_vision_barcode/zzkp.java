package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.common.internal.Objects;

/* loaded from: classes.dex */
public final class zzkp {
    private final zzcb<zzkm> zza;

    /* synthetic */ zzkp(zzko zzkoVar, zzkn zzknVar) {
        zzcb<zzkm> zzcbVar;
        zzcbVar = zzkoVar.zza;
        this.zza = zzcbVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzkp) {
            return Objects.equal(this.zza, ((zzkp) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza);
    }

    @zzdm(zza = 1)
    public final zzcb<zzkm> zza() {
        return this.zza;
    }
}
