package com.google.android.gms.internal.play_billing;

import sun.misc.Unsafe;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
final class zzip extends zzir {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzip(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.play_billing.zzir
    public final double zza(Object obj, long j) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j));
    }

    @Override // com.google.android.gms.internal.play_billing.zzir
    public final float zzb(Object obj, long j) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j));
    }

    @Override // com.google.android.gms.internal.play_billing.zzir
    public final void zzc(Object obj, long j, boolean z) {
        if (zzis.zzb) {
            zzis.zzC(obj, j, r3 ? (byte) 1 : (byte) 0);
        } else {
            zzis.zzD(obj, j, r3 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzir
    public final void zzd(Object obj, long j, byte b) {
        if (zzis.zzb) {
            zzis.zzC(obj, j, b);
        } else {
            zzis.zzD(obj, j, b);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzir
    public final void zze(Object obj, long j, double d) {
        this.zza.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // com.google.android.gms.internal.play_billing.zzir
    public final void zzf(Object obj, long j, float f) {
        this.zza.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // com.google.android.gms.internal.play_billing.zzir
    public final boolean zzg(Object obj, long j) {
        if (zzis.zzb) {
            return zzis.zzt(obj, j);
        }
        return zzis.zzu(obj, j);
    }
}
