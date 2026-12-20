package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzqw extends zzadk implements zzaes {
    private static final zzqw zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private long zzh;
    private long zzi;

    static {
        zzqw zzqwVar = new zzqw();
        zzb = zzqwVar;
        zzadk.zzG(zzqw.class, zzqwVar);
    }

    private zzqw() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003ဂ\u0002\u0004ဂ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new zzqw();
        }
        zzph zzphVar = null;
        if (i11 == 4) {
            return new zzqv(zzphVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
