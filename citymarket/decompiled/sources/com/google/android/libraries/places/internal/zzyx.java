package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzyx extends zzadk implements zzaes {
    private static final zzyx zzb;
    private int zze;
    private zzwl zzf;
    private int zzg;
    private int zzh;
    private boolean zzi;
    private long zzj;
    private int zzk;
    private int zzl;
    private int zzm;

    static {
        zzyx zzyxVar = new zzyx();
        zzb = zzyxVar;
        zzadk.zzG(zzyx.class, zzyxVar);
    }

    private zzyx() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဂ\u0004\u0006ဌ\u0005\u0007င\u0006\bဌ\u0007", new Object[]{"zze", "zzf", "zzg", zzwm.zza, "zzh", zzyw.zza, "zzi", "zzj", "zzk", zzyv.zza, "zzl", "zzm", zzvp.zza});
        }
        if (i11 == 3) {
            return new zzyx();
        }
        zzvo zzvoVar = null;
        if (i11 == 4) {
            return new zzyu(zzvoVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
