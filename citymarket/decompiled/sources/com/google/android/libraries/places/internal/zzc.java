package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzc extends zzadk implements zzaes {
    private static final zzc zzb;
    private int zze;
    private zzae zzf;
    private zzj zzg;
    private zzl zzh;
    private zzg zzi;
    private zzs zzj;
    private zze zzk;
    private zzp zzl;
    private zzw zzm;
    private zzu zzn;

    static {
        zzc zzcVar = new zzc();
        zzb = zzcVar;
        zzadk.zzG(zzc.class, zzcVar);
    }

    private zzc() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဉ\b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i11 == 3) {
            return new zzc();
        }
        zza zzaVar = null;
        if (i11 == 4) {
            return new zzb(zzaVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
