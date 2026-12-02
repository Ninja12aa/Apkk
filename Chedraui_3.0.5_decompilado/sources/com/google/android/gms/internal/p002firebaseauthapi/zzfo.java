package com.google.android.gms.internal.p002firebaseauthapi;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzfo extends zzzw<zzfo, zzfn> implements zzaba {
    private static final zzfo zzb;
    private zzfr zze;
    private int zzf;

    static {
        zzfo zzfoVar = new zzfo();
        zzb = zzfoVar;
        zzzw.zzF(zzfo.class, zzfoVar);
    }

    private zzfo() {
    }

    public static zzfn zzb() {
        return zzb.zzt();
    }

    public static zzfo zzd(zzyu zzyuVar, zzzj zzzjVar) throws zzaae {
        return (zzfo) zzzw.zzw(zzb, zzyuVar, zzzjVar);
    }

    public static /* synthetic */ void zzf(zzfo zzfoVar, zzfr zzfrVar) {
        zzfrVar.getClass();
        zzfoVar.zze = zzfrVar;
    }

    public final int zza() {
        return this.zzf;
    }

    public final zzfr zze() {
        zzfr zzfrVar = this.zze;
        return zzfrVar == null ? zzfr.zzd() : zzfrVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzzw
    public final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\u000b", new Object[]{"zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzfo();
        }
        if (i2 == 4) {
            return new zzfn(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
