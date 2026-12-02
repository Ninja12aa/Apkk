package com.google.android.gms.internal.mlkit_vision_face_bundled;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzau extends zzns<zzau, zzat> implements zzow {
    private static final zzau zzb;
    private int zze;
    private float zzf;
    private float zzg;
    private float zzh;

    static {
        zzau zzauVar = new zzau();
        zzb = zzauVar;
        zzns.zzD(zzau.class, zzauVar);
    }

    private zzau() {
    }

    public final float zza() {
        return this.zzf;
    }

    public final float zzb() {
        return this.zzg;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzns
    public final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzC(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new zzau();
        }
        zzam zzamVar = null;
        if (i2 == 4) {
            return new zzat(zzamVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
