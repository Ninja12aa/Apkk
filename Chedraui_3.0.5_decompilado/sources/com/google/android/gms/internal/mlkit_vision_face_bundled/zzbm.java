package com.google.android.gms.internal.mlkit_vision_face_bundled;

import kotlin.text.Typography;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public enum zzbm implements zznu {
    MODE_TYPE_UNKNOWN(0),
    FAST(1),
    ACCURATE(2),
    SELFIE(3);

    private static final zznv<zzbm> zze = new zznv<zzbm>() { // from class: com.google.android.gms.internal.mlkit_vision_face_bundled.zzbk
    };
    private final int zzg;

    zzbm(int i) {
        this.zzg = i;
    }

    public static zzbm zzb(int i) {
        if (i == 0) {
            return MODE_TYPE_UNKNOWN;
        }
        if (i == 1) {
            return FAST;
        }
        if (i == 2) {
            return ACCURATE;
        }
        if (i != 3) {
            return null;
        }
        return SELFIE;
    }

    public static zznw zzc() {
        return zzbl.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + Typography.greater;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zznu
    public final int zza() {
        return this.zzg;
    }
}
