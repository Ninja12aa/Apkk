package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzra extends zzadk implements zzaes {
    private static final zzra zzb;
    private int zze;
    private int zzf;
    private float zzg;
    private int zzh;
    private float zzi;
    private int zzj;

    static {
        zzra zzraVar = new zzra();
        zzb = zzraVar;
        zzadk.zzG(zzra.class, zzraVar);
    }

    private zzra() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ခ\u0001\u0003င\u0002\u0004ခ\u0003\u0005င\u0004", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new zzra();
        }
        zzph zzphVar = null;
        if (i11 == 4) {
            return new zzqz(zzphVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
