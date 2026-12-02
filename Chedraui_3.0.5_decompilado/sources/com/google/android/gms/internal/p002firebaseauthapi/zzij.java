package com.google.android.gms.internal.p002firebaseauthapi;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzij extends zzzw<zzij, zzii> implements zzaba {
    private static final zzij zzb;
    private String zze = "";
    private zzyu zzf = zzyu.zzb;
    private int zzg;

    static {
        zzij zzijVar = new zzij();
        zzb = zzijVar;
        zzzw.zzF(zzij.class, zzijVar);
    }

    private zzij() {
    }

    public static zzii zza() {
        return zzb.zzt();
    }

    public static /* synthetic */ zzij zzb() {
        return zzb;
    }

    public static zzij zzc() {
        return zzb;
    }

    public static /* synthetic */ void zzg(zzij zzijVar, String str) {
        str.getClass();
        zzijVar.zze = str;
    }

    public static /* synthetic */ void zzh(zzij zzijVar, zzyu zzyuVar) {
        zzijVar.zzf = zzyuVar;
    }

    public static /* synthetic */ void zzi(zzij zzijVar, zzjk zzjkVar) {
        zzijVar.zzg = zzjkVar.zza();
    }

    public final zzjk zzd() {
        zzjk zzb2 = zzjk.zzb(this.zzg);
        return zzb2 == null ? zzjk.UNRECOGNIZED : zzb2;
    }

    public final zzyu zze() {
        return this.zzf;
    }

    public final String zzf() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzzw
    public final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzij();
        }
        zzih zzihVar = null;
        if (i2 == 4) {
            return new zzii(zzihVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
