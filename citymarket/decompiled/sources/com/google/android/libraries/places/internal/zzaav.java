package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzaav extends zzadk implements zzaes {
    private static final zzaav zzb;
    private int zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;
    private boolean zzn;

    static {
        zzaav zzaavVar = new zzaav();
        zzb = zzaavVar;
        zzadk.zzG(zzaav.class, zzaavVar);
    }

    private zzaav() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006\bဇ\u0007\tဇ\b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i11 == 3) {
            return new zzaav();
        }
        zzaat zzaatVar = null;
        if (i11 == 4) {
            return new zzaau(zzaatVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
