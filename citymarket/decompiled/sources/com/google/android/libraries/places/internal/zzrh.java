package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzrh extends zzadk implements zzaes {
    private static final zzrh zzb;
    private int zze;
    private float zzf;
    private int zzg;

    static {
        zzrh zzrhVar = new zzrh();
        zzb = zzrhVar;
        zzadk.zzG(zzrh.class, zzrhVar);
    }

    private zzrh() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ခ\u0000\u0002င\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzrh();
        }
        zzph zzphVar = null;
        if (i11 == 4) {
            return new zzrg(zzphVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
