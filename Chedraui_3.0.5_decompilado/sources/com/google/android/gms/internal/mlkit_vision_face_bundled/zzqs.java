package com.google.android.gms.internal.mlkit_vision_face_bundled;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzqs extends zzns<zzqs, zzqo> implements zzow {
    private static final zzqs zzb;
    private int zze;
    private int zzf;
    private String zzg = "";
    private float zzh;
    private float zzi;

    static {
        zzqs zzqsVar = new zzqs();
        zzb = zzqsVar;
        zzns.zzD(zzqs.class, zzqsVar);
    }

    private zzqs() {
    }

    public final float zzc() {
        return this.zzh;
    }

    public final String zzf() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzns
    public final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzC(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ခ\u0002\u0004ခ\u0003", new Object[]{"zze", "zzf", zzqr.zzb(), "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zzqs();
        }
        if (i2 == 4) {
            return new zzqo(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
