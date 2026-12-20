package com.google.android.gms.internal.mlkit_vision_barcode;

import sun.misc.Unsafe;

/* loaded from: classes.dex */
final class zzqx extends zzqz {
    zzqx(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqz
    public final byte zza(Object obj, long j10) {
        byte zzI;
        byte zzH;
        if (zzra.zzb) {
            zzH = zzra.zzH(obj, j10);
            return zzH;
        }
        zzI = zzra.zzI(obj, j10);
        return zzI;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqz
    public final void zzb(Object obj, long j10, byte b10) {
        if (zzra.zzb) {
            zzra.zzJ(obj, j10, b10);
        } else {
            zzra.zzK(obj, j10, b10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqz
    public final boolean zzc(Object obj, long j10) {
        return zzra.zzb ? zzra.zzy(obj, j10) : zzra.zzz(obj, j10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqz
    public final void zzd(Object obj, long j10, boolean z10) {
        if (zzra.zzb) {
            zzra.zzJ(obj, j10, r3 ? (byte) 1 : (byte) 0);
        } else {
            zzra.zzK(obj, j10, r3 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqz
    public final float zze(Object obj, long j10) {
        return Float.intBitsToFloat(zzn(obj, j10));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqz
    public final void zzf(Object obj, long j10, float f10) {
        zzo(obj, j10, Float.floatToIntBits(f10));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqz
    public final double zzg(Object obj, long j10) {
        return Double.longBitsToDouble(zzp(obj, j10));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqz
    public final void zzh(Object obj, long j10, double d10) {
        zzq(obj, j10, Double.doubleToLongBits(d10));
    }
}
