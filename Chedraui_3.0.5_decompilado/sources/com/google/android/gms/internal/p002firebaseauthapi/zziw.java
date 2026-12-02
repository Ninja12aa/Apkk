package com.google.android.gms.internal.p002firebaseauthapi;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zziw extends zzzw<zziw, zzit> implements zzaba {
    private static final zziw zzb;
    private int zze;
    private zzaab<zziv> zzf = zzz();

    static {
        zziw zziwVar = new zziw();
        zzb = zziwVar;
        zzzw.zzF(zziw.class, zziwVar);
    }

    private zziw() {
    }

    public static zzit zza() {
        return zzb.zzt();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zze(zziw zziwVar, zziv zzivVar) {
        zzivVar.getClass();
        zzaab<zziv> zzaabVar = zziwVar.zzf;
        if (!zzaabVar.zzc()) {
            zziwVar.zzf = zzzw.zzA(zzaabVar);
        }
        zziwVar.zzf.add(zzivVar);
    }

    public final zziv zzb(int i) {
        return this.zzf.get(0);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzzw
    protected final Object zzj(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzE(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zze", "zzf", zziv.class});
        }
        if (i2 == 3) {
            return new zziw();
        }
        zzis zzisVar = null;
        if (i2 == 4) {
            return new zzit(zzisVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
