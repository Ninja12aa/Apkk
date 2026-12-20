package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzzj extends zzadk implements zzaes {
    private static final zzzj zzb;
    private int zze;
    private int zzf;
    private long zzg;
    private int zzh;

    static {
        zzzj zzzjVar = new zzzj();
        zzb = zzzjVar;
        zzadk.zzG(zzzj.class, zzzjVar);
    }

    private zzzj() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\b\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001\bဌ\u0002", new Object[]{"zze", "zzf", zzzi.zza, "zzg", "zzh", zzvp.zza});
        }
        if (i11 == 3) {
            return new zzzj();
        }
        zzvo zzvoVar = null;
        if (i11 == 4) {
            return new zzzh(zzvoVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
