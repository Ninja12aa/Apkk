package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: classes.dex */
public enum zztc implements zzop {
    NNAPI_EXECUTION_PRIORITY_UNDEFINED(0),
    NNAPI_EXECUTION_PRIORITY_LOW(1),
    NNAPI_EXECUTION_PRIORITY_MEDIUM(2),
    NNAPI_EXECUTION_PRIORITY_HIGH(3);

    private static final zzoq<zztc> zze = new zzoq<zztc>() { // from class: com.google.android.gms.internal.mlkit_vision_barcode.zzta
    };
    private final int zzf;

    zztc(int i10) {
        this.zzf = i10;
    }

    public static zzor zza() {
        return zztb.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + zztc.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
    }
}
