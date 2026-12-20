package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzxs extends zzadk implements zzaes {
    private static final zzxs zzb;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        zzxs zzxsVar = new zzxs();
        zzb = zzxsVar;
        zzadk.zzG(zzxs.class, zzxsVar);
    }

    private zzxs() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဋ\u0001", new Object[]{"zze", "zzf", zzxr.zza, "zzg"});
        }
        if (i11 == 3) {
            return new zzxs();
        }
        zzvo zzvoVar = null;
        if (i11 == 4) {
            return new zzxq(zzvoVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
