package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zznr extends zzadk implements zzaes {
    private static final zznr zzb;
    private int zze;
    private zzado zzf = zzadk.zzz();
    private zzado zzg = zzadk.zzz();
    private int zzh;
    private int zzi;
    private long zzj;
    private int zzk;

    static {
        zznr zznrVar = new zznr();
        zzb = zznrVar;
        zzadk.zzG(zznr.class, zznrVar);
    }

    private zznr() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0002\u0000\u0001\u0016\u0002\u0016\u0003င\u0000\u0004င\u0001\u0005ဂ\u0002\u0006င\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new zznr();
        }
        zznn zznnVar = null;
        if (i11 == 4) {
            return new zznq(zznnVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
