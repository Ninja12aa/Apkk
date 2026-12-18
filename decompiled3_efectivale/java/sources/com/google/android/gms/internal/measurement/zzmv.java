package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class zzmv extends zzmw {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzmv(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.measurement.zzmw
    public final double zza(Object obj, long j6) {
        return Double.longBitsToDouble(zzk(obj, j6));
    }

    @Override // com.google.android.gms.internal.measurement.zzmw
    public final float zzb(Object obj, long j6) {
        return Float.intBitsToFloat(zzj(obj, j6));
    }

    @Override // com.google.android.gms.internal.measurement.zzmw
    public final void zzc(Object obj, long j6, boolean z6) {
        if (zzmx.zzb) {
            zzmx.zzD(obj, j6, r3 ? (byte) 1 : (byte) 0);
        } else {
            zzmx.zzE(obj, j6, r3 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzmw
    public final void zzd(Object obj, long j6, byte b7) {
        if (zzmx.zzb) {
            zzmx.zzD(obj, j6, b7);
        } else {
            zzmx.zzE(obj, j6, b7);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzmw
    public final void zze(Object obj, long j6, double d6) {
        zzo(obj, j6, Double.doubleToLongBits(d6));
    }

    @Override // com.google.android.gms.internal.measurement.zzmw
    public final void zzf(Object obj, long j6, float f6) {
        zzn(obj, j6, Float.floatToIntBits(f6));
    }

    @Override // com.google.android.gms.internal.measurement.zzmw
    public final boolean zzg(Object obj, long j6) {
        if (zzmx.zzb) {
            return zzmx.zzt(obj, j6);
        }
        return zzmx.zzu(obj, j6);
    }
}
