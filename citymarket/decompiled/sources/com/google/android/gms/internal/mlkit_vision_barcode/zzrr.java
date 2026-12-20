package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: classes.dex */
public enum zzrr implements zzop {
    MMIO(0),
    REFERENCE(1),
    SIMULATOR(2),
    REMOTE_SIMULATOR(3);

    private static final zzoq<zzrr> zze = new zzoq<zzrr>() { // from class: com.google.android.gms.internal.mlkit_vision_barcode.zzrp
    };
    private final int zzf;

    zzrr(int i10) {
        this.zzf = i10;
    }

    public static zzor zza() {
        return zzrq.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + zzrr.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
    }
}
