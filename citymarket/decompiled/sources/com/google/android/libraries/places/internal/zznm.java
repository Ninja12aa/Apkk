package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zznm extends zzadk implements zzaes {
    private static final zznm zzb;
    private int zze;
    private int zzf;
    private long zzg;
    private long zzh;
    private boolean zzi;
    private boolean zzj;
    private int zzk;
    private int zzl;
    private int zzm;

    static {
        zznm zznmVar = new zznm();
        zzb = zznmVar;
        zzadk.zzG(zznm.class, zznmVar);
    }

    private zznm() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006င\u0005\u0007င\u0006\bင\u0007", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i11 == 3) {
            return new zznm();
        }
        zznf zznfVar = null;
        if (i11 == 4) {
            return new zznl(zznfVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
