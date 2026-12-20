package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzqu extends zzadk implements zzaes {
    private static final zzqu zzb;
    private int zze;
    private int zzf;
    private long zzg;
    private int zzh;
    private long zzi;
    private long zzj;
    private long zzk;

    static {
        zzqu zzquVar = new zzqu();
        zzb = zzquVar;
        zzadk.zzG(zzqu.class, zzquVar);
    }

    private zzqu() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001\u0003င\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new zzqu();
        }
        zzph zzphVar = null;
        if (i11 == 4) {
            return new zzqt(zzphVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
