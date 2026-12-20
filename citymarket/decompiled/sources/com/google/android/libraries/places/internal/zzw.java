package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzw extends zzadk implements zzaes {
    private static final zzw zzb;
    private int zze;
    private zzaa zzf;

    static {
        zzw zzwVar = new zzw();
        zzb = zzwVar;
        zzadk.zzG(zzw.class, zzwVar);
    }

    private zzw() {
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
            return new zzw();
        }
        zza zzaVar = null;
        if (i11 == 4) {
            return new zzv(zzaVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
