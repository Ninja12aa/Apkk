package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzqf extends zzadk implements zzaes {
    private static final zzqf zzb;
    private int zze;
    private int zzf;
    private long zzg;
    private long zzh;

    static {
        zzqf zzqfVar = new zzqf();
        zzb = zzqfVar;
        zzadk.zzG(zzqf.class, zzqfVar);
    }

    private zzqf() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zzqf();
        }
        zzph zzphVar = null;
        if (i11 == 4) {
            return new zzqe(zzphVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
