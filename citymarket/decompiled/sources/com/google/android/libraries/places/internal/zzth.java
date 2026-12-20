package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzth extends zzadk implements zzaes {
    private static final zzth zzb;
    private int zze;
    private int zzf;
    private zzto zzg;
    private zztb zzh;

    static {
        zzth zzthVar = new zzth();
        zzb = zzthVar;
        zzadk.zzG(zzth.class, zzthVar);
    }

    private zzth() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zze", "zzf", zztg.zza, "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zzth();
        }
        zzsz zzszVar = null;
        if (i11 == 4) {
            return new zztf(zzszVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
