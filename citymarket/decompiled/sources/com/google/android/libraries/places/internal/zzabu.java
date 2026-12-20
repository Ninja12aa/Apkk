package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzabu extends zzadk implements zzaes {
    private static final zzabu zzb;
    private int zze;
    private int zzf;
    private int zzg = 1;
    private int zzh;
    private int zzi;

    static {
        zzabu zzabuVar = new zzabu();
        zzb = zzabuVar;
        zzadk.zzG(zzabu.class, zzabuVar);
    }

    private zzabu() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zze", "zzf", zzabs.zza, "zzg", zzabt.zza, "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new zzabu();
        }
        zzabq zzabqVar = null;
        if (i11 == 4) {
            return new zzabr(zzabqVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
