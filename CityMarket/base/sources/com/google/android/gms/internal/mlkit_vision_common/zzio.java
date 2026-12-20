package com.google.android.gms.internal.mlkit_vision_common;

import J5.InterfaceC0718f;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public enum zzio implements InterfaceC0718f {
    SOURCE_UNKNOWN(0),
    BITMAP(1),
    BYTEARRAY(2),
    BYTEBUFFER(3),
    FILEPATH(4),
    ANDROID_MEDIA_IMAGE(5);

    private final int zzh;

    zzio(int i10) {
        this.zzh = i10;
    }

    @Override // J5.InterfaceC0718f
    public final int zza() {
        return this.zzh;
    }
}
