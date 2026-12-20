package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzmk extends zzadk implements zzaes {
    private static final zzmk zzb;
    private int zze;
    private zzadr zzf = zzadk.zzB();
    private int zzg;

    static {
        zzmk zzmkVar = new zzmk();
        zzb = zzmkVar;
        zzadk.zzG(zzmk.class, zzmkVar);
    }

    private zzmk() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002င\u0000", new Object[]{"zze", "zzf", zzmf.class, "zzg"});
        }
        if (i11 == 3) {
            return new zzmk();
        }
        zzmd zzmdVar = null;
        if (i11 == 4) {
            return new zzmj(zzmdVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
