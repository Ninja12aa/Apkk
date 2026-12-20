package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzps extends zzadk implements zzaes {
    private static final zzps zzb;
    private int zze;
    private zzln zzf;
    private long zzg;
    private long zzh;

    static {
        zzps zzpsVar = new zzps();
        zzb = zzpsVar;
        zzadk.zzG(zzps.class, zzpsVar);
    }

    private zzps() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zzps();
        }
        zzph zzphVar = null;
        if (i11 == 4) {
            return new zzpr(zzphVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
