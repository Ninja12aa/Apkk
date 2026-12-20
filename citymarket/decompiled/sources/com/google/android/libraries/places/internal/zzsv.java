package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzsv extends zzadk implements zzaes {
    private static final zzsv zzb;
    private int zze;
    private String zzf = "";
    private int zzg;
    private long zzh;

    static {
        zzsv zzsvVar = new zzsv();
        zzb = zzsvVar;
        zzadk.zzG(zzsv.class, zzsvVar);
    }

    private zzsv() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဌ\u0001\u0003ဂ\u0002", new Object[]{"zze", "zzf", "zzg", zzsu.zza, "zzh"});
        }
        if (i11 == 3) {
            return new zzsv();
        }
        zzss zzssVar = null;
        if (i11 == 4) {
            return new zzst(zzssVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
