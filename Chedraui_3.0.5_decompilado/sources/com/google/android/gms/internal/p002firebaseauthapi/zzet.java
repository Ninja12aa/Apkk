package com.google.android.gms.internal.p002firebaseauthapi;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzet extends zzzw<zzet, zzes> implements zzaba {
    private static final zzet zzb;
    private int zze;

    static {
        zzet zzetVar = new zzet();
        zzb = zzetVar;
        zzzw.zzF(zzet.class, zzetVar);
    }

    private zzet() {
    }

    public static zzes zzb() {
        return zzb.zzt();
    }

    public static zzet zzd() {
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
            return new zzet();
        }
        zzer zzerVar = null;
        if (i2 == 4) {
            return new zzes(zzerVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
