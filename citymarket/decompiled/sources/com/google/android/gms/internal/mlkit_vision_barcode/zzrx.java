package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: classes.dex */
public enum zzrx implements zzop {
    UNDEFINED(0),
    TPU_CORE_OFF(1),
    READY(2),
    ACTIVE_MIN_POWER(3),
    ACTIVE_VERY_LOW_POWER(4),
    ACTIVE_LOW_POWER(5),
    ACTIVE(6),
    OVER_DRIVE(7);

    private static final zzoq<zzrx> zzi = new zzoq<zzrx>() { // from class: com.google.android.gms.internal.mlkit_vision_barcode.zzrv
    };
    private final int zzj;

    zzrx(int i10) {
        this.zzj = i10;
    }

    public static zzor zza() {
        return zzrw.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + zzrx.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzj + " name=" + name() + '>';
    }
}
