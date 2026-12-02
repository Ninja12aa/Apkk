package com.google.android.gms.internal.p002firebaseauthapi;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzgu extends zzzw<zzgu, zzgt> implements zzaba {
    private static final zzgu zzb;
    private zzij zze;

    static {
        zzgu zzguVar = new zzgu();
        zzb = zzguVar;
        zzzw.zzF(zzgu.class, zzguVar);
    }

    private zzgu() {
    }

    public static zzgt zza() {
        return zzb.zzt();
    }

    public static zzgu zzc() {
        return zzb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zze(zzgu zzguVar, zzij zzijVar) {
        zzijVar.getClass();
        zzguVar.zze = zzijVar;
    }

    public final zzij zzd() {
        zzij zzijVar = this.zze;
        return zzijVar == null ? zzij.zzc() : zzijVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzzw
    public final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0000\u0000\u0002\t", new Object[]{"zze"});
        }
        if (i2 == 3) {
            return new zzgu();
        }
        zzgs zzgsVar = null;
        if (i2 == 4) {
            return new zzgt(zzgsVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
