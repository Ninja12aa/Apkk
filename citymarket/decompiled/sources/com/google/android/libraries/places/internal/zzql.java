package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzql extends zzadk implements zzaes {
    private static final zzql zzb;
    private int zze;
    private long zzf;
    private long zzg;
    private int zzh;
    private int zzi;

    static {
        zzql zzqlVar = new zzql();
        zzb = zzqlVar;
        zzadk.zzG(zzql.class, zzqlVar);
    }

    private zzql() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new zzql();
        }
        zzph zzphVar = null;
        if (i11 == 4) {
            return new zzqk(zzphVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
