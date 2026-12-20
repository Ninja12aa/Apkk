package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzaad extends zzadk implements zzaes {
    private static final zzaad zzb;
    private int zze;
    private int zzf;
    private zzadr zzg = zzadk.zzB();
    private zzadr zzh = zzadk.zzB();

    static {
        zzaad zzaadVar = new zzaad();
        zzb = zzaadVar;
        zzadk.zzG(zzaad.class, zzaadVar);
    }

    private zzaad() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001င\u0000\u0002\u001a\u0003\u001b", new Object[]{"zze", "zzf", "zzg", "zzh", zzaaf.class});
        }
        if (i11 == 3) {
            return new zzaad();
        }
        zzvo zzvoVar = null;
        if (i11 == 4) {
            return new zzaac(zzvoVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
