package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: classes.dex */
public enum zzrn implements zzop {
    DELEGATE_NONE(0),
    NNAPI(1),
    GPU(2),
    HEXAGON(3),
    EDGETPU(4);

    private static final zzoq<zzrn> zzf = new zzoq<zzrn>() { // from class: com.google.android.gms.internal.mlkit_vision_barcode.zzrl
    };
    private final int zzg;

    zzrn(int i10) {
        this.zzg = i10;
    }

    public static zzor zza() {
        return zzrm.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + zzrn.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
    }
}
