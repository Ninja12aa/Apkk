package com.google.android.gms.internal.p002firebaseauthapi;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
@Deprecated
/* loaded from: classes.dex */
public final class zzjn extends zzzw<zzjn, zzjm> implements zzaba {
    private static final zzjn zzb;
    private String zze = "";
    private zzaab<zzim> zzf = zzz();

    static {
        zzjn zzjnVar = new zzjn();
        zzb = zzjnVar;
        zzzw.zzF(zzjn.class, zzjnVar);
    }

    private zzjn() {
    }

    public static zzjn zzb() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzzw
    public final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"zze", "zzf", zzim.class});
        }
        if (i2 == 3) {
            return new zzjn();
        }
        if (i2 == 4) {
            return new zzjm(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
