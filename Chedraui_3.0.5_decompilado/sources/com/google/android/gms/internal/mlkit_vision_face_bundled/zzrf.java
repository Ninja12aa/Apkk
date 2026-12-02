package com.google.android.gms.internal.mlkit_vision_face_bundled;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzrf extends zzns<zzrf, zzqy> implements zzow {
    private static final zzrf zzb;
    private int zze;
    private float zzf;
    private float zzg;
    private float zzh;
    private int zzi = 15000;
    private int zzj;
    private float zzk;

    static {
        zzrf zzrfVar = new zzrf();
        zzb = zzrfVar;
        zzns.zzD(zzrf.class, zzrfVar);
    }

    private zzrf() {
    }

    public final float zzc() {
        return this.zzf;
    }

    public final float zze() {
        return this.zzg;
    }

    public final zzrb zzf() {
        zzrb zzc = zzrb.zzc(this.zzi);
        return zzc == null ? zzrb.LANDMARK_UNKNOWN : zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzns
    public final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzC(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ဌ\u0003\u0005ဌ\u0004\u0006ခ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", zzrb.zzb(), "zzj", zzre.zzb(), "zzk"});
        }
        if (i2 == 3) {
            return new zzrf();
        }
        if (i2 == 4) {
            return new zzqy(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
