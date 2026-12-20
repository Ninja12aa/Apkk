package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzmq extends zzadk implements zzaes {
    private static final zzmq zzb;
    private int zze;
    private zzmf zzf;
    private int zzg;
    private int zzh;

    static {
        zzmq zzmqVar = new zzmq();
        zzb = zzmqVar;
        zzadk.zzG(zzmq.class, zzmqVar);
    }

    private zzmq() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဌ\u0001\u0003င\u0002", new Object[]{"zze", "zzf", "zzg", zzmp.zza, "zzh"});
        }
        if (i11 == 3) {
            return new zzmq();
        }
        zzmd zzmdVar = null;
        if (i11 == 4) {
            return new zzmo(zzmdVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
