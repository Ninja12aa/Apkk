package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzpx extends zzadk implements zzaes {
    private static final zzpx zzb;
    private int zze;
    private int zzf;
    private long zzg;
    private zzpl zzh;
    private long zzi;
    private int zzj;
    private zzado zzk = zzadk.zzz();
    private zzado zzl = zzadk.zzz();
    private int zzm;

    static {
        zzpx zzpxVar = new zzpx();
        zzb = zzpxVar;
        zzadk.zzG(zzpx.class, zzpxVar);
    }

    private zzpx() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဌ\u0000\u0002စ\u0001\u0003ဉ\u0002\u0004ဂ\u0003\u0005င\u0004\u0006\u0016\u0007\u0016\bင\u0005", new Object[]{"zze", "zzf", zzpw.zza, "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i11 == 3) {
            return new zzpx();
        }
        zzph zzphVar = null;
        if (i11 == 4) {
            return new zzpv(zzphVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
