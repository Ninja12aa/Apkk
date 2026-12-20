package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzp extends zzadk implements zzaes {
    private static final zzp zzb;
    private int zze;
    private zzaa zzf;
    private int zzg;

    static {
        zzp zzpVar = new zzp();
        zzb = zzpVar;
        zzadk.zzG(zzp.class, zzpVar);
    }

    private zzp() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဌ\u0001", new Object[]{"zze", "zzf", "zzg", zzo.zza});
        }
        if (i11 == 3) {
            return new zzp();
        }
        zza zzaVar = null;
        if (i11 == 4) {
            return new zzn(zzaVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
