package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzqy extends zzadk implements zzaes {
    private static final zzqy zzb;
    private int zze;
    private float zzf;
    private float zzg;
    private float zzh;
    private long zzi;

    static {
        zzqy zzqyVar = new zzqy();
        zzb = zzqyVar;
        zzadk.zzG(zzqy.class, zzqyVar);
    }

    private zzqy() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ဂ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new zzqy();
        }
        zzph zzphVar = null;
        if (i11 == 4) {
            return new zzqx(zzphVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
