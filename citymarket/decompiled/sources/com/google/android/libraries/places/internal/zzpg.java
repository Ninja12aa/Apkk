package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzpg extends zzadk implements zzaes {
    private static final zzpg zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private int zzn;

    static {
        zzpg zzpgVar = new zzpg();
        zzb = zzpgVar;
        zzadk.zzG(zzpg.class, zzpgVar);
    }

    private zzpg() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဋ\u0000\u0002ဋ\u0001\u0003ဋ\u0002\u0004ဋ\u0003\u0005ဋ\u0004\u0006ဋ\u0005\u0007ဋ\u0006\bဋ\u0007\tဋ\b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i11 == 3) {
            return new zzpg();
        }
        zzos zzosVar = null;
        if (i11 == 4) {
            return new zzpf(zzosVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
