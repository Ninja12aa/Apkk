package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzaah extends zzadk implements zzaes {
    private static final zzaah zzb;
    private int zze;
    private int zzf;
    private zzadr zzg = zzadk.zzB();
    private zzadr zzh = zzadk.zzB();
    private zzadr zzi = zzadk.zzB();

    static {
        zzaah zzaahVar = new zzaah();
        zzb = zzaahVar;
        zzadk.zzG(zzaah.class, zzaahVar);
    }

    private zzaah() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0003\u0000\u0001င\u0000\u0002\u001a\u0003\u001b\u0004\u001b", new Object[]{"zze", "zzf", "zzg", "zzh", zzaaj.class, "zzi", zzvt.class});
        }
        if (i11 == 3) {
            return new zzaah();
        }
        zzvo zzvoVar = null;
        if (i11 == 4) {
            return new zzaag(zzvoVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
