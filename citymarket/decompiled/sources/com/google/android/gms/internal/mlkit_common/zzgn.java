package com.google.android.gms.internal.mlkit_common;

/* loaded from: classes.dex */
public enum zzgn implements zzbg {
    UNKNOWN(0),
    TRANSLATE(1);

    private final int zzc;

    zzgn(int i10) {
        this.zzc = i10;
    }

    public static zzgn zzb(int i10) {
        for (zzgn zzgnVar : values()) {
            if (zzgnVar.zzc == i10) {
                return zzgnVar;
            }
        }
        return UNKNOWN;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzbg
    public final int zza() {
        return this.zzc;
    }
}
