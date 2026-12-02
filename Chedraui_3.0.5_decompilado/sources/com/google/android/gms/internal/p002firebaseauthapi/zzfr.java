package com.google.android.gms.internal.p002firebaseauthapi;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzfr extends zzzw<zzfr, zzfq> implements zzaba {
    private static final zzfr zzb;
    private int zze;

    static {
        zzfr zzfrVar = new zzfr();
        zzb = zzfrVar;
        zzzw.zzF(zzfr.class, zzfrVar);
    }

    private zzfr() {
    }

    public static zzfq zzb() {
        return zzb.zzt();
    }

    public static zzfr zzd() {
        return zzb;
    }

    public final int zza() {
        return this.zze;
    }

    /* JADX INFO: Access modifiers changed from: protected */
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
            return new zzfr();
        }
        zzfp zzfpVar = null;
        if (i2 == 4) {
            return new zzfq(zzfpVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
