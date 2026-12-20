package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzzb extends zzadk implements zzaes {
    private static final zzzb zzb;
    private int zze;
    private int zzf;

    static {
        zzzb zzzbVar = new zzzb();
        zzb = zzzbVar;
        zzadk.zzG(zzzb.class, zzzbVar);
    }

    private zzzb() {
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
            return new zzzb();
        }
        zzvo zzvoVar = null;
        if (i11 == 4) {
            return new zzza(zzvoVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
