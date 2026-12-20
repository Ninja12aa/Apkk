package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: classes.dex */
public enum zzsm implements zzop {
    HANG_DETECTION_DEFAULT(0),
    HANG_DETECTION_NONE(1),
    HANG_DETECTION_LOG_ONLY(2),
    HANG_DETECTION_CRASH_PROCESS(3),
    HANG_DETECTION_ABANDON_THREAD(4);

    private static final zzoq<zzsm> zzf = new zzoq<zzsm>() { // from class: com.google.android.gms.internal.mlkit_vision_barcode.zzsk
    };
    private final int zzg;

    zzsm(int i10) {
        this.zzg = i10;
    }

    public static zzor zza() {
        return zzsl.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + zzsm.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
    }
}
