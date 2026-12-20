package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzu extends zzadk implements zzaes {
    private static final zzu zzb;
    private int zze;
    private zzaa zzf;

    static {
        zzu zzuVar = new zzu();
        zzb = zzuVar;
        zzadk.zzG(zzu.class, zzuVar);
    }

    private zzu() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zze", "zzf"});
        }
        if (i11 == 3) {
            return new zzu();
        }
        zza zzaVar = null;
        if (i11 == 4) {
            return new zzt(zzaVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
