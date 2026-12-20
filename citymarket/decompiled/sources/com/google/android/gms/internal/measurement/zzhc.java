package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
final class zzhc {
    private final Object zza;
    private final int zzb;

    zzhc(Object obj, int i10) {
        this.zza = obj;
        this.zzb = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhc)) {
            return false;
        }
        zzhc zzhcVar = (zzhc) obj;
        return this.zza == zzhcVar.zza && this.zzb == zzhcVar.zzb;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.zza) * 65535) + this.zzb;
    }
}
