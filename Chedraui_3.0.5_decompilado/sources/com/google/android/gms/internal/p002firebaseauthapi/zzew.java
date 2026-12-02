package com.google.android.gms.internal.p002firebaseauthapi;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzew extends zzzw<zzew, zzev> implements zzaba {
    private static final zzew zzb;
    private int zze;
    private zzfc zzf;
    private zzht zzg;

    static {
        zzew zzewVar = new zzew();
        zzb = zzewVar;
        zzzw.zzF(zzew.class, zzewVar);
    }

    private zzew() {
    }

    public static zzev zzb() {
        return zzb.zzt();
    }

    public static zzew zzd(zzyu zzyuVar, zzzj zzzjVar) throws zzaae {
        return (zzew) zzzw.zzw(zzb, zzyuVar, zzzjVar);
    }

    public static /* synthetic */ void zzh(zzew zzewVar, zzfc zzfcVar) {
        zzfcVar.getClass();
        zzewVar.zzf = zzfcVar;
    }

    public static /* synthetic */ void zzi(zzew zzewVar, zzht zzhtVar) {
        zzhtVar.getClass();
        zzewVar.zzg = zzhtVar;
    }

    public final int zza() {
        return this.zze;
    }

    public final zzfc zze() {
        zzfc zzfcVar = this.zzf;
        return zzfcVar == null ? zzfc.zzd() : zzfcVar;
    }

    public final zzht zzf() {
        zzht zzhtVar = this.zzg;
        return zzhtVar == null ? zzht.zzd() : zzhtVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzzw
    public final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\t", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzew();
        }
        if (i2 == 4) {
            return new zzev(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
