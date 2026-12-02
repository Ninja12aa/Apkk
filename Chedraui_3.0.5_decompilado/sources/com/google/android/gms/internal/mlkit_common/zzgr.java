package com.google.android.gms.internal.mlkit_common;

/* compiled from: com.google.mlkit:common@@17.2.0 */
/* loaded from: classes.dex */
public enum zzgr implements zzau {
    UNKNOWN(0),
    TRANSLATE(1);

    private final int zzd;

    zzgr(int i) {
        this.zzd = i;
    }

    public static zzgr zzb(int i) {
        for (zzgr zzgrVar : values()) {
            if (zzgrVar.zzd == i) {
                return zzgrVar;
            }
        }
        return UNKNOWN;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzau
    public final int zza() {
        return this.zzd;
    }
}
