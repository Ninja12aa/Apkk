package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzzs extends zzadk implements zzaes {
    private static final zzzs zzb;
    private zzadr zze = zzadk.zzB();
    private zzadr zzf = zzadk.zzB();

    static {
        zzzs zzzsVar = new zzzs();
        zzb = zzzsVar;
        zzadk.zzG(zzzs.class, zzzsVar);
    }

    private zzzs() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001a\u0002\u001b", new Object[]{"zze", "zzf", zzvt.class});
        }
        if (i11 == 3) {
            return new zzzs();
        }
        zzvo zzvoVar = null;
        if (i11 == 4) {
            return new zzzr(zzvoVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
