package com.google.android.gms.internal.p002firebaseauthapi;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzgm extends zzzw<zzgm, zzgl> implements zzaba {
    private static final zzgm zzb;
    private int zze;
    private zzyu zzf = zzyu.zzb;

    static {
        zzgm zzgmVar = new zzgm();
        zzb = zzgmVar;
        zzzw.zzF(zzgm.class, zzgmVar);
    }

    private zzgm() {
    }

    public static zzgl zzb() {
        return zzb.zzt();
    }

    public static zzgm zzd(zzyu zzyuVar, zzzj zzzjVar) throws zzaae {
        return (zzgm) zzzw.zzw(zzb, zzyuVar, zzzjVar);
    }

    public final int zza() {
        return this.zze;
    }

    public final zzyu zze() {
        return this.zzf;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzzw
    public final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzgm();
        }
        zzgk zzgkVar = null;
        if (i2 == 4) {
            return new zzgl(zzgkVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
