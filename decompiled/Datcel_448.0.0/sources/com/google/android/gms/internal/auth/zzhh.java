package com.google.android.gms.internal.auth;

import sun.misc.Unsafe;

/* loaded from: classes.dex */
final class zzhh extends zzhi {
    public zzhh(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.auth.zzhi
    public final double zza(Object obj, long j9) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j9));
    }

    @Override // com.google.android.gms.internal.auth.zzhi
    public final float zzb(Object obj, long j9) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j9));
    }

    @Override // com.google.android.gms.internal.auth.zzhi
    public final void zzc(Object obj, long j9, boolean z8) {
        if (zzhj.zza) {
            zzhj.zzi(obj, j9, z8);
        } else {
            zzhj.zzj(obj, j9, z8);
        }
    }

    @Override // com.google.android.gms.internal.auth.zzhi
    public final void zzd(Object obj, long j9, double d4) {
        this.zza.putLong(obj, j9, Double.doubleToLongBits(d4));
    }

    @Override // com.google.android.gms.internal.auth.zzhi
    public final void zze(Object obj, long j9, float f9) {
        this.zza.putInt(obj, j9, Float.floatToIntBits(f9));
    }

    @Override // com.google.android.gms.internal.auth.zzhi
    public final boolean zzf(Object obj, long j9) {
        return zzhj.zza ? zzhj.zzq(obj, j9) : zzhj.zzr(obj, j9);
    }
}
