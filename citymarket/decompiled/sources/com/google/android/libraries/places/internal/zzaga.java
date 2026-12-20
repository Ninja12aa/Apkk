package com.google.android.libraries.places.internal;

import sun.misc.Unsafe;

/* loaded from: classes2.dex */
final class zzaga extends zzagc {
    zzaga(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.libraries.places.internal.zzagc
    public final double zza(Object obj, long j10) {
        return Double.longBitsToDouble(zzk(obj, j10));
    }

    @Override // com.google.android.libraries.places.internal.zzagc
    public final float zzb(Object obj, long j10) {
        return Float.intBitsToFloat(zzj(obj, j10));
    }

    @Override // com.google.android.libraries.places.internal.zzagc
    public final void zzc(Object obj, long j10, boolean z10) {
        if (zzagd.zzb) {
            zzagd.zzD(obj, j10, r3 ? (byte) 1 : (byte) 0);
        } else {
            zzagd.zzE(obj, j10, r3 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzagc
    public final void zzd(Object obj, long j10, byte b10) {
        if (zzagd.zzb) {
            zzagd.zzD(obj, j10, b10);
        } else {
            zzagd.zzE(obj, j10, b10);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzagc
    public final void zze(Object obj, long j10, double d10) {
        zzo(obj, j10, Double.doubleToLongBits(d10));
    }

    @Override // com.google.android.libraries.places.internal.zzagc
    public final void zzf(Object obj, long j10, float f10) {
        zzn(obj, j10, Float.floatToIntBits(f10));
    }

    @Override // com.google.android.libraries.places.internal.zzagc
    public final boolean zzg(Object obj, long j10) {
        return zzagd.zzb ? zzagd.zzt(obj, j10) : zzagd.zzu(obj, j10);
    }
}
