package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzrf extends zzadk implements zzaes {
    private static final zzrf zzb;
    private int zze;
    private int zzf;
    private float zzg;

    static {
        zzrf zzrfVar = new zzrf();
        zzb = zzrfVar;
        zzadk.zzG(zzrf.class, zzrfVar);
    }

    private zzrf() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0002\u0000\u0001\u0010\u0011\u0002\u0000\u0000\u0000\u0010ဌ\u0000\u0011ခ\u0001", new Object[]{"zze", "zzf", zzne.zza, "zzg"});
        }
        if (i11 == 3) {
            return new zzrf();
        }
        zzph zzphVar = null;
        if (i11 == 4) {
            return new zzre(zzphVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
