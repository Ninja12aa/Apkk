package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzoi extends zzadk implements zzaes {
    private static final zzoi zzb;
    private int zze;
    private int zzf = 0;
    private Object zzg;

    static {
        zzoi zzoiVar = new zzoi();
        zzb = zzoiVar;
        zzadk.zzG(zzoi.class, zzoiVar);
    }

    private zzoi() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0003\u0001\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ြ\u0000\u0002ြ\u0000\u0003ြ\u0000", new Object[]{"zzg", "zzf", "zze", zzom.class, zzog.class, zzok.class});
        }
        if (i11 == 3) {
            return new zzoi();
        }
        zzoe zzoeVar = null;
        if (i11 == 4) {
            return new zzoh(zzoeVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
