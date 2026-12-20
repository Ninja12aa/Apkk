package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzrn extends zzadk implements zzaes {
    private static final zzrn zzb;
    private int zze;
    private float zzf;
    private float zzg;
    private float zzh;
    private int zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;

    static {
        zzrn zzrnVar = new zzrn();
        zzb = zzrnVar;
        zzadk.zzG(zzrn.class, zzrnVar);
    }

    private zzrn() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004င\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဂ\u0007\tဂ\b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i11 == 3) {
            return new zzrn();
        }
        zzri zzriVar = null;
        if (i11 == 4) {
            return new zzrm(zzriVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
