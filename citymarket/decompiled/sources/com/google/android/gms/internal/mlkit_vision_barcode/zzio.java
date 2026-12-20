package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: classes.dex */
public enum zzio implements zzdk {
    UNKNOWN_FORMAT(0),
    NV16(1),
    NV21(2),
    YV12(3),
    YUV_420_888(7),
    JPEG(8),
    BITMAP(4),
    CM_SAMPLE_BUFFER_REF(5),
    UI_IMAGE(6);

    private final int zzj;

    zzio(int i10) {
        this.zzj = i10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzdk
    public final int zza() {
        return this.zzj;
    }
}
