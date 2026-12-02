package com.google.android.gms.internal.mlkit_vision_face_bundled;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzqx extends zzns<zzqx, zzqw> implements zzow {
    private static final zzqx zzb;
    private int zze;
    private int zzf;
    private zzmr zzg = zzmr.zzb;
    private String zzh = "";
    private float zzi;

    static {
        zzqx zzqxVar = new zzqx();
        zzb = zzqxVar;
        zzns.zzD(zzqx.class, zzqxVar);
    }

    private zzqx() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzns
    public final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzC(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ည\u0001\u0003ဈ\u0002\u0004ခ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zzqx();
        }
        if (i2 == 4) {
            return new zzqw(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
