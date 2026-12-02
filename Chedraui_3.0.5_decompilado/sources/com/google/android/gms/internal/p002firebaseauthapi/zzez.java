package com.google.android.gms.internal.p002firebaseauthapi;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzez extends zzzw<zzez, zzey> implements zzaba {
    private static final zzez zzb;
    private zzff zze;
    private zzhw zzf;

    static {
        zzez zzezVar = new zzez();
        zzb = zzezVar;
        zzzw.zzF(zzez.class, zzezVar);
    }

    private zzez() {
    }

    public static zzey zza() {
        return zzb.zzt();
    }

    public static zzez zzc(zzyu zzyuVar, zzzj zzzjVar) throws zzaae {
        return (zzez) zzzw.zzw(zzb, zzyuVar, zzzjVar);
    }

    public static /* synthetic */ void zzf(zzez zzezVar, zzff zzffVar) {
        zzffVar.getClass();
        zzezVar.zze = zzffVar;
    }

    public static /* synthetic */ void zzg(zzez zzezVar, zzhw zzhwVar) {
        zzhwVar.getClass();
        zzezVar.zzf = zzhwVar;
    }

    public final zzff zzd() {
        zzff zzffVar = this.zze;
        return zzffVar == null ? zzff.zzd() : zzffVar;
    }

    public final zzhw zze() {
        zzhw zzhwVar = this.zzf;
        return zzhwVar == null ? zzhw.zzd() : zzhwVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzzw
    public final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\t", new Object[]{"zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzez();
        }
        if (i2 == 4) {
            return new zzey(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
