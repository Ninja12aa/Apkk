package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
public final class zzj extends zzadk implements zzaes {
    private static final zzj zzb;
    private int zze;
    private zzaa zzf;
    private int zzg;

    static {
        zzj zzjVar = new zzj();
        zzb = zzjVar;
        zzadk.zzG(zzj.class, zzjVar);
    }

    private zzj() {
    }

    @Override // com.google.android.libraries.places.internal.zzadk
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzadk.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဌ\u0001", new Object[]{"zze", "zzf", "zzg", zzi.zza});
        }
        if (i11 == 3) {
            return new zzj();
        }
        zza zzaVar = null;
        if (i11 == 4) {
            return new zzh(zzaVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
