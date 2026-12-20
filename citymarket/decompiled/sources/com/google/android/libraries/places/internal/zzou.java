package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzou extends zzadk implements zzaes {
    private static final zzou zzb;
    private int zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;

    static {
        zzou zzouVar = new zzou();
        zzb = zzouVar;
        zzadk.zzG(zzou.class, zzouVar);
    }

    private zzou() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဋ\u0003\u0005ဋ\u0004\u0006ဋ\u0005\u0007ဋ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i11 == 3) {
            return new zzou();
        }
        zzos zzosVar = null;
        if (i11 == 4) {
            return new zzot(zzosVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
