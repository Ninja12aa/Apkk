package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzrq extends zzadk implements zzaes {
    private static final zzrq zzb;
    private int zze;
    private String zzf = "";
    private int zzg;
    private int zzh;
    private float zzi;
    private float zzj;
    private float zzk;
    private long zzl;

    static {
        zzrq zzrqVar = new zzrq();
        zzb = zzrqVar;
        zzadk.zzG(zzrq.class, zzrqVar);
    }

    private zzrq() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဌ\u0001\u0003င\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ခ\u0005\u0007ဂ\u0006", new Object[]{"zze", "zzf", "zzg", zzsf.zza, "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i11 == 3) {
            return new zzrq();
        }
        zzri zzriVar = null;
        if (i11 == 4) {
            return new zzrp(zzriVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
