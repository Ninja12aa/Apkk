package com.google.android.gms.internal.p002firebaseauthapi;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzjt extends zzzw<zzjt, zzjs> implements zzaba {
    private static final zzjt zzb;
    private int zze;

    static {
        zzjt zzjtVar = new zzjt();
        zzb = zzjtVar;
        zzzw.zzF(zzjt.class, zzjtVar);
    }

    private zzjt() {
    }

    public static zzjt zzb() {
        return zzb;
    }

    public static zzjt zzc(zzyu zzyuVar, zzzj zzzjVar) throws zzaae {
        return (zzjt) zzzw.zzw(zzb, zzyuVar, zzzjVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzzw
    public final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zze"});
        }
        if (i2 == 3) {
            return new zzjt();
        }
        if (i2 == 4) {
            return new zzjs(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
