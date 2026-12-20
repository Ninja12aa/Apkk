package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzxg extends zzadk implements zzaes {
    private static final zzxg zzb;
    private int zze;
    private int zzf;

    static {
        zzxg zzxgVar = new zzxg();
        zzb = zzxgVar;
        zzadk.zzG(zzxg.class, zzxgVar);
    }

    private zzxg() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဌ\u0000", new Object[]{"zze", "zzf", zzxf.zza});
        }
        if (i11 == 3) {
            return new zzxg();
        }
        zzvo zzvoVar = null;
        if (i11 == 4) {
            return new zzxe(zzvoVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
