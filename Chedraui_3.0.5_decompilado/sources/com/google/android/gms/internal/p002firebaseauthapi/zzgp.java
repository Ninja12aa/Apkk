package com.google.android.gms.internal.p002firebaseauthapi;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzgp extends zzzw<zzgp, zzgo> implements zzaba {
    private static final zzgp zzb;

    static {
        zzgp zzgpVar = new zzgp();
        zzb = zzgpVar;
        zzzw.zzF(zzgp.class, zzgpVar);
    }

    private zzgp() {
    }

    public static zzgp zzb() {
        return zzb;
    }

    public static zzgp zzc(zzyu zzyuVar, zzzj zzzjVar) throws zzaae {
        return (zzgp) zzzw.zzw(zzb, zzyuVar, zzzjVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzzw
    public final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0000", null);
        }
        if (i2 == 3) {
            return new zzgp();
        }
        if (i2 == 4) {
            return new zzgo(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
