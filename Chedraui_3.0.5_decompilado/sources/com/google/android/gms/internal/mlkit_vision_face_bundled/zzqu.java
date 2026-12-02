package com.google.android.gms.internal.mlkit_vision_face_bundled;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzqu extends zzns<zzqu, zzqt> implements zzow {
    private static final zzqu zzb;
    private int zze;
    private float zzf;
    private float zzg;
    private float zzh;
    private float zzi;

    static {
        zzqu zzquVar = new zzqu();
        zzb = zzquVar;
        zzns.zzD(zzqu.class, zzquVar);
    }

    private zzqu() {
    }

    public static zzqu zzj() {
        return zzb;
    }

    public final float zzc() {
        return this.zzf;
    }

    public final float zze() {
        return this.zzh;
    }

    public final float zzf() {
        return this.zzg;
    }

    public final float zzg() {
        return this.zzi;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzns
    public final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzC(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zzqu();
        }
        zzqn zzqnVar = null;
        if (i2 == 4) {
            return new zzqt(zzqnVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
