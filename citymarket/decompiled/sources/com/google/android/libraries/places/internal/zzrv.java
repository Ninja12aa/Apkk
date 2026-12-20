package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzrv extends zzadk implements zzaes {
    private static final zzrv zzb;
    private int zze;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzm;
    private String zzf = "";
    private zzadr zzl = zzadk.zzB();

    static {
        zzrv zzrvVar = new zzrv();
        zzb = zzrvVar;
        zzadk.zzG(zzrv.class, zzrvVar);
    }

    private zzrv() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001ဈ\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006င\u0005\u0007\u001b\bင\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", zzrs.class, "zzm"});
        }
        if (i11 == 3) {
            return new zzrv();
        }
        zzri zzriVar = null;
        if (i11 == 4) {
            return new zzru(zzriVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
