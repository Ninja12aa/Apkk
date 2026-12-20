package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public enum zznf implements A {
    SOURCE_UNKNOWN(0),
    APP_ASSET(1),
    LOCAL(2),
    CLOUD(3),
    SDK_BUILT_IN(4),
    URI(5);

    private final int zzh;

    zznf(int i10) {
        this.zzh = i10;
    }

    @Override // com.google.android.gms.internal.mlkit_common.A
    public final int zza() {
        return this.zzh;
    }
}
