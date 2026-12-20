package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzpe extends zzadk implements zzaes {
    private static final zzpe zzb;
    private int zze;
    private int zzf;

    static {
        zzpe zzpeVar = new zzpe();
        zzb = zzpeVar;
        zzadk.zzG(zzpe.class, zzpeVar);
    }

    private zzpe() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဌ\u0000", new Object[]{"zze", "zzf", zzpd.zza});
        }
        if (i11 == 3) {
            return new zzpe();
        }
        zzos zzosVar = null;
        if (i11 == 4) {
            return new zzpc(zzosVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
