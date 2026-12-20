package com.google.android.gms.internal.mlkit_common;

import com.google.android.gms.common.internal.Objects;

/* loaded from: classes.dex */
public final class zzhh {
    private final zzhd zza;
    private final zzhg zzb;
    private final zzhg zzc;
    private final Boolean zzd;

    /* synthetic */ zzhh(zzhf zzhfVar, zzhe zzheVar) {
        zzhd zzhdVar;
        zzhdVar = zzhfVar.zza;
        this.zza = zzhdVar;
        this.zzb = null;
        this.zzc = null;
        this.zzd = null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof zzhh) && Objects.equal(this.zza, ((zzhh) obj).zza) && Objects.equal(null, null) && Objects.equal(null, null) && Objects.equal(null, null);
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, null, null, null);
    }

    @zzbi(zza = 1)
    public final zzhd zza() {
        return this.zza;
    }
}
