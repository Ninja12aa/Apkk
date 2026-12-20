package com.google.android.gms.internal.mlkit_vision_common;

/* loaded from: classes.dex */
public enum zzfk implements zzai {
    SOURCE_UNKNOWN(0),
    BITMAP(1),
    BYTEARRAY(2),
    BYTEBUFFER(3),
    FILEPATH(4),
    ANDROID_MEDIA_IMAGE(5);

    private final int zzg;

    zzfk(int i10) {
        this.zzg = i10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzai
    public final int zza() {
        return this.zzg;
    }
}
