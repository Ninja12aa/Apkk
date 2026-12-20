package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzrk extends zzadk implements zzaes {
    private static final zzrk zzb;
    private int zze;
    private int zzf;

    static {
        zzrk zzrkVar = new zzrk();
        zzb = zzrkVar;
        zzadk.zzG(zzrk.class, zzrkVar);
    }

    private zzrk() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဌ\u0000", new Object[]{"zze", "zzf", zzsk.zza});
        }
        if (i11 == 3) {
            return new zzrk();
        }
        zzri zzriVar = null;
        if (i11 == 4) {
            return new zzrj(zzriVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
