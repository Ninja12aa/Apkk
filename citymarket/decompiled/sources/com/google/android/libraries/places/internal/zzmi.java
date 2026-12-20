package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzmi extends zzadk implements zzaes {
    private static final zzmi zzb;
    private int zze;
    private int zzf;
    private zzmk zzg;
    private zzms zzh;
    private zzmn zzi;
    private zzmq zzj;

    static {
        zzmi zzmiVar = new zzmi();
        zzb = zzmiVar;
        zzadk.zzG(zzmi.class, zzmiVar);
    }

    private zzmi() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004", new Object[]{"zze", "zzf", zzmh.zza, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new zzmi();
        }
        zzmd zzmdVar = null;
        if (i11 == 4) {
            return new zzmg(zzmdVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
