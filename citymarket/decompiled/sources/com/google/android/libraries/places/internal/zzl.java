package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzl extends zzadk implements zzaes {
    private static final zzl zzb;
    private int zze;
    private zzaa zzf;
    private long zzg;
    private int zzh;
    private boolean zzi;
    private zzan zzj;

    static {
        zzl zzlVar = new zzl();
        zzb = zzlVar;
        zzadk.zzG(zzl.class, zzlVar);
    }

    private zzl() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဉ\u0004", new Object[]{"zze", "zzf", "zzg", "zzh", zzm.zza, "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new zzl();
        }
        zza zzaVar = null;
        if (i11 == 4) {
            return new zzk(zzaVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
