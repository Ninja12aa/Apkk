package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzg extends zzadk implements zzaes {
    private static final zzg zzb;
    private int zze;
    private zzaa zzf;
    private long zzg;
    private long zzh;
    private int zzi;
    private int zzj;
    private boolean zzk;
    private long zzl;
    private boolean zzm;
    private zzan zzn;

    static {
        zzg zzgVar = new zzg();
        zzb = zzgVar;
        zzadk.zzG(zzg.class, zzgVar);
    }

    private zzg() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဌ\u0003\u0005ဌ\u0004\u0006ဇ\u0005\u0007ဂ\u0006\bဇ\u0007\tဉ\b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", zzao.zza, "zzj", zzm.zza, "zzk", "zzl", "zzm", "zzn"});
        }
        if (i11 == 3) {
            return new zzg();
        }
        zza zzaVar = null;
        if (i11 == 4) {
            return new zzf(zzaVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
