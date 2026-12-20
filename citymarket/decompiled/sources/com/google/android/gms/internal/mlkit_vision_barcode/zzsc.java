package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: classes.dex */
public enum zzsc implements zzop {
    ANY_EXECUTION_PREFERENCE(0),
    LOW_LATENCY(1),
    LOW_POWER(2),
    FORCE_CPU(3);

    private final int zzg;
    public static final zzsc zze = ANY_EXECUTION_PREFERENCE;
    private static final zzoq<zzsc> zzf = new zzoq<zzsc>() { // from class: com.google.android.gms.internal.mlkit_vision_barcode.zzsa
    };

    zzsc(int i10) {
        this.zzg = i10;
    }

    public static zzor zza() {
        return zzsb.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + zzsc.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
    }
}
