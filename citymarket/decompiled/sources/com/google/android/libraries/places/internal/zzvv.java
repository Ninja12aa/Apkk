package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzvv extends zzadk implements zzaes {
    private static final zzvv zzb;
    private int zze;
    private int zzf;

    static {
        zzvv zzvvVar = new zzvv();
        zzb = zzvvVar;
        zzadk.zzG(zzvv.class, zzvvVar);
    }

    private zzvv() {
    }

    public static zzvu zza() {
        return (zzvu) zzb.zzx();
    }

    static /* synthetic */ void zzd(zzvv zzvvVar, int i10) {
        zzvvVar.zze |= 1;
        zzvvVar.zzf = i10;
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"zze", "zzf"});
        }
        if (i11 == 3) {
            return new zzvv();
        }
        zzvo zzvoVar = null;
        if (i11 == 4) {
            return new zzvu(zzvoVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
