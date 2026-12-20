package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzmc extends zzadk implements zzaes {
    private static final zzmc zzb;
    private int zze;
    private zzly zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;

    static {
        zzmc zzmcVar = new zzmc();
        zzb = zzmcVar;
        zzadk.zzG(zzmc.class, zzmcVar);
    }

    private zzmc() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဋ\u0001\u0003ဋ\u0002\u0004ဋ\u0003\u0005ဋ\u0004\u0006ဋ\u0005\u0007ဋ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i11 == 3) {
            return new zzmc();
        }
        zzlo zzloVar = null;
        if (i11 == 4) {
            return new zzmb(zzloVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
