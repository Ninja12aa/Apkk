package com.google.android.gms.internal.mlkit_vision_common;

import J5.InterfaceC0718f;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public enum zzii implements InterfaceC0718f {
    UNKNOWN_FORMAT(0),
    NV16(1),
    NV21(2),
    YV12(3),
    YUV_420_888(7),
    JPEG(8),
    BITMAP(4),
    CM_SAMPLE_BUFFER_REF(5),
    UI_IMAGE(6),
    CV_PIXEL_BUFFER_REF(9);

    private final int zzl;

    zzii(int i10) {
        this.zzl = i10;
    }

    @Override // J5.InterfaceC0718f
    public final int zza() {
        return this.zzl;
    }
}
