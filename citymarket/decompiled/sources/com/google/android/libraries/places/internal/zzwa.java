package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzwa extends zzadk implements zzaes {
    private static final zzadp zzb = new zzvx();
    private static final zzwa zze;
    private int zzf;
    private zzado zzg = zzadk.zzz();
    private int zzh;

    static {
        zzwa zzwaVar = new zzwa();
        zze = zzwaVar;
        zzadk.zzG(zzwa.class, zzwaVar);
    }

    private zzwa() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zze, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001e\u0002င\u0000", new Object[]{"zzf", "zzg", zzvy.zza, "zzh"});
        }
        if (i11 == 3) {
            return new zzwa();
        }
        zzvo zzvoVar = null;
        if (i11 == 4) {
            return new zzvz(zzvoVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zze;
    }
}
