package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzod extends zzadk implements zzaes {
    private static final zzod zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;

    static {
        zzod zzodVar = new zzod();
        zzb = zzodVar;
        zzadk.zzG(zzod.class, zzodVar);
    }

    private zzod() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006င\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new zzod();
        }
        zznw zznwVar = null;
        if (i11 == 4) {
            return new zzoc(zznwVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
