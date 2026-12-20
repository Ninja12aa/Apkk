package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: classes.dex */
public enum zzsz implements zzop {
    NNAPI_EXECUTION_PREFERENCE_UNDEFINED(0),
    NNAPI_EXECUTION_PREFERENCE_LOW_POWER(1),
    NNAPI_EXECUTION_PREFERENCE_FAST_SINGLE_ANSWER(2),
    NNAPI_EXECUTION_PREFERENCE_SUSTAINED_SPEED(3);

    private static final zzoq<zzsz> zze = new zzoq<zzsz>() { // from class: com.google.android.gms.internal.mlkit_vision_barcode.zzsx
    };
    private final int zzf;

    zzsz(int i10) {
        this.zzf = i10;
    }

    public static zzor zza() {
        return zzsy.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + zzsz.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
    }
}
