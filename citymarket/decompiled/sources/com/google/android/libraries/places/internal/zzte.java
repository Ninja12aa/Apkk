package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzte extends zzadk implements zzaes {
    private static final zzte zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private boolean zzj;
    private int zzk;

    static {
        zzte zzteVar = new zzte();
        zzb = zzteVar;
        zzadk.zzG(zzte.class, zzteVar);
    }

    private zzte() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005ဇ\u0004\u0006ဌ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", zztd.zza});
        }
        if (i11 == 3) {
            return new zzte();
        }
        zzsz zzszVar = null;
        if (i11 == 4) {
            return new zztc(zzszVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
