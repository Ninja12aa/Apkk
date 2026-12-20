package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzsy extends zzadk implements zzaes {
    private static final zzsy zzb;
    private int zze;
    private int zzf = 0;
    private Object zzg;

    static {
        zzsy zzsyVar = new zzsy();
        zzb = zzsyVar;
        zzadk.zzG(zzsy.class, zzsyVar);
    }

    private zzsy() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ြ\u0000", new Object[]{"zzg", "zzf", "zze", zzoi.class});
        }
        if (i11 == 3) {
            return new zzsy();
        }
        zzsw zzswVar = null;
        if (i11 == 4) {
            return new zzsx(zzswVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
