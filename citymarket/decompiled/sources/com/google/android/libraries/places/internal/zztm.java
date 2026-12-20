package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zztm extends zzadk implements zzaes {
    private static final zztm zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        zztm zztmVar = new zztm();
        zzb = zztmVar;
        zzadk.zzG(zztm.class, zztmVar);
    }

    private zztm() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002", new Object[]{"zze", "zzf", zztj.zza, "zzg", zztl.zza, "zzh", zztk.zza});
        }
        if (i11 == 3) {
            return new zztm();
        }
        zzsz zzszVar = null;
        if (i11 == 4) {
            return new zzti(zzszVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
