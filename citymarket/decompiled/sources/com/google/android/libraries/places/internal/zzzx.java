package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzzx extends zzadk implements zzaes {
    private static final zzzx zzb;
    private int zze;
    private int zzf;
    private String zzg = "";
    private String zzh = "";

    static {
        zzzx zzzxVar = new zzzx();
        zzb = zzzxVar;
        zzadk.zzG(zzzx.class, zzzxVar);
    }

    private zzzx() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ဈ\u0002", new Object[]{"zze", "zzf", zzvq.zza, "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zzzx();
        }
        zzvo zzvoVar = null;
        if (i11 == 4) {
            return new zzzw(zzvoVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
