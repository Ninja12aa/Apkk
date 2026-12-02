package com.google.android.gms.internal.mlkit_vision_face_bundled;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzbo extends zzns<zzbo, zzbn> implements zzow {
    private static final zzbo zzb;
    private int zze;
    private zzmr zzf = zzmr.zzb;
    private String zzg = "";

    static {
        zzbo zzboVar = new zzbo();
        zzb = zzboVar;
        zzns.zzD(zzbo.class, zzboVar);
    }

    private zzbo() {
    }

    public static zzbn zza() {
        return zzb.zzv();
    }

    public static /* synthetic */ void zzc(zzbo zzboVar, String str) {
        zzboVar.zze |= 2;
        zzboVar.zzg = "models";
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzns
    public final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzC(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ည\u0000\u0002ဈ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzbo();
        }
        if (i2 == 4) {
            return new zzbn(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
