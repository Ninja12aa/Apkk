package com.google.android.gms.internal.p002firebaseauthapi;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
@Deprecated
/* loaded from: classes.dex */
public final class zzim extends zzzw<zzim, zzil> implements zzaba {
    private static final zzim zzb;
    private int zzg;
    private boolean zzh;
    private String zze = "";
    private String zzf = "";
    private String zzi = "";

    static {
        zzim zzimVar = new zzim();
        zzb = zzimVar;
        zzzw.zzF(zzim.class, zzimVar);
    }

    private zzim() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzzw
    public final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u000b\u0004\u0007\u0005Ȉ", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zzim();
        }
        zzik zzikVar = null;
        if (i2 == 4) {
            return new zzil(zzikVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
