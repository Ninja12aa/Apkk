package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzqb extends zzadk implements zzaes {
    private static final zzqb zzb;
    private int zze;
    private long zzf;
    private zzpl zzg;
    private long zzh;
    private int zzi;
    private boolean zzj;

    static {
        zzqb zzqbVar = new zzqb();
        zzb = zzqbVar;
        zzadk.zzG(zzqb.class, zzqbVar);
    }

    private zzqb() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001စ\u0000\u0002ဉ\u0001\u0003ဂ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new zzqb();
        }
        zzph zzphVar = null;
        if (i11 == 4) {
            return new zzqa(zzphVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
