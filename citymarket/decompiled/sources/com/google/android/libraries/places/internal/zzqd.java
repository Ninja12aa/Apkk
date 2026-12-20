package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzqd extends zzadk implements zzaes {
    private static final zzqd zzb;
    private int zze;
    private long zzf;
    private int zzg;
    private float zzh;
    private int zzi;
    private float zzj;
    private float zzk;

    static {
        zzqd zzqdVar = new zzqd();
        zzb = zzqdVar;
        zzadk.zzG(zzqd.class, zzqdVar);
    }

    private zzqd() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001စ\u0000\u0002င\u0001\u0003ခ\u0002\u0004င\u0003\u0005ခ\u0004\u0006ခ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new zzqd();
        }
        zzph zzphVar = null;
        if (i11 == 4) {
            return new zzqc(zzphVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
